/*
 * Copyright 2010-2025 JetBrains s.r.o. and Kotlin Programming Language contributors.
 * Use of this source code is governed by the Apache 2.0 license that can be found in the license/LICENSE.txt file.
 */

// This file is no longer used since ObjC support was removed.
// Kept as a placeholder in case it's needed in the future.

package org.jetbrains.kotlin.konan.test.gcfuzzing.translation

import org.jetbrains.kotlin.konan.test.gcfuzzing.dsl.Program

class CInteropOutput(
    val defFilename: String,
    val defContents: String,
    val headerFilename: String,
    val headerContents: String,
    val args: List<String>,
)

class CInteropConfig(
    val moduleName: String,
)

val CInteropConfig.headerFilename: String
    get() = "$moduleName.h"

@Suppress("UNUSED_PARAMETER")
fun Program.produceCInterop(config: CInteropConfig): CInteropOutput {
    return CInteropOutput(
        defFilename = "${config.moduleName}.def",
        defContents = "",
        headerFilename = config.headerFilename,
        headerContents = "",
        args = emptyList(),
    )
}
