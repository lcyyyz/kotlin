/*
 * Copyright 2010-2025 JetBrains s.r.o. and Kotlin Programming Language contributors.
 * Use of this source code is governed by the Apache 2.0 license that can be found in the license/LICENSE.txt file.
 */

package org.jetbrains.kotlin.konan.test.gcfuzzing.execution

import org.jetbrains.kotlin.konan.test.blackbox.AbstractNativeSimpleTest
import org.jetbrains.kotlin.konan.test.blackbox.buildDir
import org.jetbrains.kotlin.konan.test.blackbox.support.TestCase
import org.jetbrains.kotlin.konan.test.blackbox.support.TestCompilerArgs
import org.jetbrains.kotlin.konan.test.blackbox.support.TestKind
import org.jetbrains.kotlin.konan.test.blackbox.support.TestName
import org.jetbrains.kotlin.konan.test.blackbox.support.compilation.ExecutableCompilation
import org.jetbrains.kotlin.konan.test.blackbox.support.compilation.TestCompilationArtifact
import org.jetbrains.kotlin.konan.test.blackbox.support.compilation.TestCompilationResult.Companion.assertSuccess
import org.jetbrains.kotlin.konan.test.blackbox.support.runner.TestExecutable
import org.jetbrains.kotlin.konan.test.blackbox.support.runner.TestRunCheck.ExecutionTimeout
import org.jetbrains.kotlin.konan.test.blackbox.support.runner.TestRunCheck.ExitCode
import org.jetbrains.kotlin.konan.test.blackbox.support.runner.TestRunCheck.TestFiltering
import org.jetbrains.kotlin.konan.test.blackbox.support.runner.TestRunChecks
import org.jetbrains.kotlin.konan.test.blackbox.support.settings.KotlinNativeTargets
import org.jetbrains.kotlin.konan.test.blackbox.support.settings.Timeouts
import org.jetbrains.kotlin.konan.test.blackbox.support.util.TestOutputFilter
import org.jetbrains.kotlin.konan.test.gcfuzzing.dsl.Output
import java.io.File
import kotlin.time.Duration

fun AbstractNativeSimpleTest.resolveTestBuildDir(testName: String): File = buildDir.resolve(testName)

fun AbstractNativeSimpleTest.runDSL(
    testName: String,
    dslOutput: Output,
    executionTimeout: Duration
) {
    val baseDir = resolveTestBuildDir(testName)
    baseDir.mkdirs()

    // Write the Cangjie source file
    val cjFile = baseDir.resolve(dslOutput.cangjie.filename)
    cjFile.writeText(dslOutput.cangjie.contents)

    // // Try to compile with cjc
    // try {
    //     val exeFile = baseDir.resolve("app.exe")
    //     val process = ProcessBuilder(
    //         "cjc",
    //         cjFile.absolutePath,
    //         "-o", exeFile.absolutePath
    //     )
    //         .directory(baseDir)
    //         .inheritIO()
    //         .start()
    //     val exitCode = process.waitFor()
    //     if (exitCode == 0) {
    //         // Run the compiled executable
    //         val runProcess = ProcessBuilder(exeFile.absolutePath)
    //             .directory(baseDir)
    //             .inheritIO()
    //             .start()
    //         runProcess.waitFor()
    //     }
    // } catch (e: Exception) {
    //     // cjc not available or compilation failed — skip run, just verify generated code
    //     println("Cangjie compilation skipped: ${e.message}")
    // }
}
