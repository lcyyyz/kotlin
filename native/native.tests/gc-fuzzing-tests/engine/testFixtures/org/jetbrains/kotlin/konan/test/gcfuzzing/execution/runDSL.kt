/*
 * Copyright 2010-2025 JetBrains s.r.o. and Kotlin Programming Language contributors.
 * Use of this source code is governed by the Apache 2.0 license that can be found in the license/LICENSE.txt file.
 */

package org.jetbrains.kotlin.konan.test.gcfuzzing.execution

import org.jetbrains.kotlin.konan.test.blackbox.AbstractNativeSimpleTest
import org.jetbrains.kotlin.konan.test.blackbox.buildDir
import org.jetbrains.kotlin.konan.test.blackbox.generateTestCaseWithSingleFile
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

    // Write the Kotlin source file
    val kotlinFile = baseDir.resolve(dslOutput.kotlin.filename)
    kotlinFile.writeText(dslOutput.kotlin.contents)

    // Create a test case for standalone executable compilation
    val testCase = generateTestCaseWithSingleFile(
        sourceFile = kotlinFile,
        moduleName = dslOutput.kotlin.filename.removeSuffix(".kt"),
        freeCompilerArgs = TestCompilerArgs(dslOutput.kotlin.args),
        testKind = TestKind.STANDALONE_NO_TR,
        extras = TestCase.NoTestRunnerExtras(),
        checks = TestRunChecks(
            executionTimeoutCheck = ExecutionTimeout.ShouldNotExceed(executionTimeout),
            testFiltering = TestFiltering(TestOutputFilter.NO_FILTERING),
            exitCodeCheck = ExitCode.Expected(0),
            outputDataFile = null,
            outputMatcher = null,
            fileCheckMatcher = null,
        )
    )

    // Compile .kt -> executable in one stage
    val target = testRunSettings.get<KotlinNativeTargets>().testTarget
    val expectedArtifact = TestCompilationArtifact.Executable(
        baseDir.resolve("app.${target.family.exeSuffix}")
    )
    val compilation = ExecutableCompilation(
        settings = testRunSettings,
        freeCompilerArgs = testCase.freeCompilerArgs,
        sourceModules = testCase.modules,
        extras = testCase.extras,
        dependencies = emptyList(),
        expectedArtifact = expectedArtifact,
        tryPassSystemCacheDirectory = true
    )
    val result = compilation.result.assertSuccess()

    // Run and verify
    val testExecutable = TestExecutable(
        result.resultingArtifact,
        result.loggedData,
        listOf(TestName(testName))
    )
    runExecutableAndVerify(testCase, testExecutable)
}
