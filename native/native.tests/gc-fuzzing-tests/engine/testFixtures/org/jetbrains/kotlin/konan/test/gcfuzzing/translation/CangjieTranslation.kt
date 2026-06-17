/*
 * Copyright 2010-2025 JetBrains s.r.o. and Kotlin Programming Language contributors.
 * Use of this source code is governed by the Apache 2.0 license that can be found in the license/LICENSE.txt file.
 */

package org.jetbrains.kotlin.konan.test.gcfuzzing.translation

import org.jetbrains.kotlin.konan.test.gcfuzzing.dsl.*
import kotlin.time.Duration

class CangjieOutput(
    val filename: String,
    val contents: String,
    val args: List<String>,
)

class CangjieConfig(
    val moduleName: String,
    val maximumStackDepth: Int,
    val mainLoopRepeatCount: Int,
    val maxThreadCount: Int,
    val softTimeout: Duration,
)

fun Program.produceCangjie(config: CangjieConfig): CangjieOutput {
    val context = CangjieTranslationContext(config, GlobalScopeResolver(this))
    context.translate(this)
    return CangjieOutput(
        filename = "${config.moduleName}.cj",
        contents = context.contents.toString(),
        args = emptyList(),
    )
}

private class CangjieTranslationContext(
    private val config: CangjieConfig,
    private val scopeResolver: GlobalScopeResolver,
    val contents: OutputFileBuilder = OutputFileBuilder(),
) {
    fun translate(program: Program) {
        contents.apply {
            raw(
                """
            |import std.ref.*
            |import std.sync.*
            |
            |let maxThreads: Int64 = ${config.maxThreadCount}
            |var _threadCount: AtomicInt64 = AtomicInt64(maxThreads)
            |
            |func tryRegisterThread(): Bool {
            |    if (_threadCount.fetchSub(1) <= 0) {
            |        _threadCount.fetchAdd(1)
            |        return false
            |    }
            |    return true
            |}
            |
            |func unregisterThread(): Unit {
            |    _threadCount.fetchAdd(1)
            |}
            |
            |interface IndexAccess {
            |    func indexLoad(index: Int64): ?Object
            |    func indexStore(index: Int64, value: ?Object): Unit
            |}
            |
            |func loadField(obj: ?Object, index: Int64): ?Object {
            |    match (obj) {
            |        case Some(o) => match (o) {
            |            case k: IndexAccess => k.indexLoad(index)
            |            case _ => None
            |        }
            |        case None => None
            |    }
            |}
            |
            |func storeField(obj: ?Object, index: Int64, value: ?Object): Unit {
            |    match (obj) {
            |        case Some(o) => match (o) {
            |            case k: IndexAccess => k.indexStore(index, value)
            |            case _ => ()
            |        }
            |        case None => ()
            |    }
            |}
            |
            |func call(localsCount: Int64, blockLocalsCount: Int64, block: (Int64) -> ?Object): ?Object {
            |    let nextLocalsCount = localsCount + blockLocalsCount
            |    if (nextLocalsCount > ${config.maximumStackDepth}) {
            |        return None<Object>
            |    }
            |    return block(nextLocalsCount)
            |}
            |
            |
            """.trimMargin()
            )
        }

        program.definitions.forEach {
            when (it) {
                is Definition.Function -> translateFunctionDefinition(it)
                is Definition.Global -> translateGlobalDefinition(it)
                is Definition.Class -> translateClassDefinition(it)
            }
        }
        translateMainFunction(program.mainBody)
        translateMainEntryPoint()
    }

    private fun translateField(field: Field, name: String, init: String, isPrivate: Boolean, isGlobal: Boolean = false) {
        when (field) {
            is Field.StrongRef -> {
                contents.lineEnd {
                    if (isPrivate) append("private ")
                    append("var $name: ?Object = $init")
                }
            }
            is Field.WeakRef -> {
                if (isGlobal) {
                    // Cangjie doesn't allow 'prop' at top-level.
                    // For global WeakRef, fall back to StrongRef to keep code simple.
                    contents.lineEnd {
                        if (isPrivate) append("private ")
                        append("var $name: ?Object = $init")
                    }
                } else {
                    contents.lineEnd {
                        if (isPrivate) append("private ")
                        append("var _${name}: WeakRef<Object> = WeakRef<Object>(${init} ?? Object(), EAGER)")
                    }
                    contents.lineEnd {
                        if (isPrivate) append("private ")
                        append("prop $name: ?Object {")
                    }
                    contents.lineEnd("    get() { _${name}.value }")
                    contents.lineEnd("    set(v) { _${name} = WeakRef<Object>(v ?? Object(), EAGER) }")
                    contents.lineEnd("}")
                }
            }
        }
    }

    private fun translateGlobalDefinition(definition: Definition.Global) {
        translateField(
            definition.field,
            scopeResolver.computeName(definition),
            "None<Object>",
            !scopeResolver.isExported(definition),
            isGlobal = true
        )
    }

    private fun translateClassDefinition(definition: Definition.Class) {
        contents.line {
            if (!scopeResolver.isExported(definition)) append("private ")
            append("class ${scopeResolver.computeName(definition)} <: IndexAccess")
        }
        contents.braces {
            definition.fields.forEachIndexed { index, field ->
                val name = "f${index}"
                contents.lineEnd("var $name: ?Object")
            }
            contents.lineEnd()

            // init with non-named parameters
            if (definition.fields.isNotEmpty()) {
                contents.line {
                    append("public init(")
                    definition.fields.forEachIndexed { index, _ ->
                        append("f${index}: ?Object")
                        if (index < definition.fields.size - 1) append(", ")
                    }
                    append(")")
                }
                contents.braces {
                    definition.fields.forEachIndexed { index, _ ->
                        contents.lineEnd("this.f${index} = f${index}")
                    }
                }
            }

            contents.lineEnd()
            contents.line("public func indexLoad(index: Int64): ?Object")
            contents.braces {
                if (definition.fields.isEmpty()) {
                    contents.lineEnd("return None<Object>")
                } else {
                    contents.line("match (index % ${definition.fields.size})")
                    contents.braces {
                        definition.fields.forEachIndexed { index, _ ->
                            contents.lineEnd("case $index => f${index}")
                        }
                        contents.lineEnd("case _ => None")
                    }
                }
            }
            contents.lineEnd()
            contents.line("public func indexStore(index: Int64, value: ?Object): Unit")
            contents.braces {
                if (definition.fields.isNotEmpty()) {
                    contents.line("match (index % ${definition.fields.size})")
                    contents.braces {
                        definition.fields.forEachIndexed { index, _ ->
                            contents.lineEnd("case $index => f${index} = value")
                        }
                        contents.lineEnd("case _ => ()")
                    }
                }
            }
        }
        contents.lineEnd()
    }

    private fun translateFunctionDefinition(definition: Definition.Function) {
        contents.lineEnd()
        contents.line {
            if (!scopeResolver.isExported(definition)) append("private ")
            append("func ")
            append(scopeResolver.computeName(definition))
            parens {
                arg("localsCount: Int64")
                definition.parameters.forEachIndexed { index, _ ->
                    arg("l${index}: ?Object")
                }
            }
            append(": ?Object")
        }
        contents.braces {
            bodyContext(definition.parameters) {
                translateFunctionBody(definition.body)
            }
        }
    }

    private fun translateMainFunction(body: Body) {
        contents.lineEnd()
        contents.line("func mainBodyImpl(localsCount: Int64): ?Object")
        contents.braces {
            bodyContext(emptyList()) {
                translateBody(body)
                contents.lineEnd("return None<Object>")
            }
        }
        contents.lineEnd()
        contents.line("func mainBody(): Unit")
        contents.braces {
            bodyContext(emptyList()) {
                contents.lineEnd("let localsCount = 0")
                contents.lineEnd {
                    expressionContext {
                        translateFunctionCallExpressionImpl("mainBodyImpl", body.estimateLocalsCount(), emptyList())
                    }
                    append(";")
                }
            }
        }
    }

    private fun translateMainEntryPoint() {
        contents.lineEnd()
        contents.line("main(): Int64")
        contents.braces {
            contents.line("for (_ in 0..${config.mainLoopRepeatCount})")
            contents.braces {
                contents.lineEnd("mainBody()")
            }
            contents.lineEnd("return 0")
        }
    }

    private inline fun bodyContext(initialScope: List<Parameter>, block: CangjieBodyTranslationContext.() -> Unit) =
        CangjieBodyTranslationContext(
            LocalScopeResolver(scopeResolver, initialScope),
            contents,
        ).run(block)
}

private class CangjieBodyTranslationContext(
    private val scopeResolver: LocalScopeResolver,
    private val contents: OutputFileBuilder,
) {
    private fun OutputFileBuilder.lineWithNewLocal(block: LineBuilder.() -> Unit) = lineEnd {
        scopeResolver.allocateLocal { name ->
            append("let $name: ?Object = ")
            block()
            append(";")
        }
    }

    fun translateBody(body: Body) {
        body.statements.forEach {
            when (it) {
                is BodyStatement.Alloc -> translateAllocStatement(it)
                is BodyStatement.Load -> translateLoadStatement(it)
                is BodyStatement.Store -> translateStoreStatement(it)
                is BodyStatement.Call -> translateCallStatement(it)
                is BodyStatement.SpawnThread -> translateSpawnThreadStatement(it)
            }
        }
    }

    fun translateFunctionBody(body: BodyWithReturn) {
        translateBody(body.body)
        translateReturnStatement(body.returnExpression)
    }

    private fun translateAllocStatement(statement: BodyStatement.Alloc) {
        contents.lineWithNewLocal {
            expressionContext {
                translateConstructorCallExpression(statement.classId, statement.args)
            }
        }
    }

    private fun translateLoadStatement(statement: BodyStatement.Load) {
        contents.lineWithNewLocal {
            expressionContext {
                translateLoadExpression(statement.from)
            }
        }
    }

    private fun translateStoreStatement(statement: BodyStatement.Store) {
        when (statement.to) {
            is StoreExpression.Global -> {
                val definition = scopeResolver.resolveGlobal(statement.to.globalId) ?: return
                translateStoreStatementWithPath(scopeResolver.computeName(definition), statement.to.path, statement.from)
            }
            is StoreExpression.Local -> {
                val definition =
                    scopeResolver.resolveLocal(statement.to.localId, onlyMutable = statement.to.path.accessors.isEmpty()) ?: return
                translateStoreStatementWithPath(scopeResolver.computeName(definition), statement.to.path, statement.from)
            }
        }
    }

    private fun translateStoreStatementWithPath(name: String, path: Path, from: LoadExpression) {
        val loadAccessors = path.accessors.dropLast(1)
        val storeAccessor = path.accessors.lastOrNull()
        if (storeAccessor != null) {
            contents.lineEnd {
                expressionContext {
                    functionCall {
                        name("storeField")
                        arg {
                            chainLoad(name, loadAccessors)
                        }
                        arg(storeAccessor.asString)
                        arg {
                            translateLoadExpression(from)
                        }
                    }
                }
                append(";")
            }
        } else {
            check(loadAccessors.isEmpty())
            contents.lineEnd {
                append(name)
                append(" = ")
                expressionContext {
                    translateLoadExpression(from)
                }
                append(";")
            }
        }
    }

    private fun translateCallStatement(statement: BodyStatement.Call) {
        contents.lineWithNewLocal {
            expressionContext {
                translateFunctionCallExpression(statement.functionId, statement.args)
            }
        }
    }

    private fun translateSpawnThreadStatement(statement: BodyStatement.SpawnThread) {
        contents.lineEnd("spawn { =>")
        contents.indent {
            contents.lineEnd("if (!tryRegisterThread()) { return }")
            contents.lineEnd("let localsCount: Int64 = 0")
            contents.lineEnd {
                expressionContext {
                    translateFunctionCallExpression(statement.functionId, statement.args)
                }
                append(";")
            }
            contents.lineEnd("unregisterThread()")
        }
        contents.lineEnd("}")
    }

    private fun translateReturnStatement(arg: LoadExpression) {
        contents.lineEnd {
            append("return ")
            expressionContext {
                translateLoadExpression(arg)
            }
            append(";")
        }
    }

    fun <R> LineBuilder.expressionContext(block: CangjieExpressionTranslationContext.() -> R): R =
        CangjieExpressionTranslationContext(
            scopeResolver,
            this,
        ).run(block)
}

private class CangjieExpressionTranslationContext(
    private val scopeResolver: LocalScopeResolver,
    private val contents: LineBuilder,
) {
    fun translateLoadExpression(expression: LoadExpression) {
        when (expression) {
            is LoadExpression.Default -> contents.append("None<Object>")
            is LoadExpression.Global -> {
                val definition = scopeResolver.resolveGlobal(expression.globalId)
                if (definition == null) {
                    contents.append("None")
                } else {
                    chainLoad(scopeResolver.computeName(definition), expression.path.accessors)
                }
            }
            is LoadExpression.Local -> {
                val definition = scopeResolver.resolveLocal(expression.localId)
                if (definition == null) {
                    contents.append("None")
                } else {
                    chainLoad(scopeResolver.computeName(definition), expression.path.accessors)
                }
            }
        }
    }

    fun translateConstructorCallExpression(classId: EntityId, args: List<LoadExpression>) {
        val clazz = scopeResolver.resolveClass(classId)
        if (clazz == null) {
            translateLoadExpression(LoadExpression.Default)
            return
        }
        contents.functionCall {
            name(scopeResolver.computeName(clazz))
            clazz.fields.forEachIndexed { index, _ ->
                arg {
                    translateLoadExpression(args.getOrNull(index) ?: LoadExpression.Default)
                }
            }
        }
    }

    fun translateFunctionCallExpressionImpl(
        functionName: String,
        functionLocalsCount: Int,
        args: List<LoadExpression>
    ) {
        contents.functionCall {
            name("call")
            arg("localsCount")
            arg(functionLocalsCount.toString())
            arg {
                append("{ x => ")
                append(functionName)
                parens {
                    arg("x")
                    args.forEach {
                        arg {
                            translateLoadExpression(it)
                        }
                    }
                }
                append(" }")
            }
        }
    }

    fun translateFunctionCallExpression(functionId: EntityId, args: List<LoadExpression>) {
        val function = scopeResolver.resolveFunction(functionId)
        if (function == null) {
            translateLoadExpression(LoadExpression.Default)
            return
        }
        translateFunctionCallExpressionImpl(
            scopeResolver.computeName(function),
            function.estimateLocalsCount(),
            function.parameters.mapIndexed { index, _ -> args.getOrNull(index) ?: LoadExpression.Default },
        )
    }

    fun chainLoad(name: String, accessors: List<EntityId>) {
        // Generate nested loadField calls: loadField(loadField(name, 1), 3)
        var current = name
        accessors.forEachIndexed { index, _ ->
            contents.append("loadField(")
        }
        contents.append(current)
        accessors.forEach {
            contents.append(", ${it.asString})")
        }
    }
}

private fun LineBuilder.chainLoadCj(name: String, accessors: List<EntityId>) {
    // Generate nested loadField calls: loadField(loadField(name, 1), 3)
    var current = name
    accessors.forEachIndexed { index, _ ->
        append("loadField(")
    }
    append(current)
    accessors.forEach {
        append(", ${it.asString})")
    }
}
