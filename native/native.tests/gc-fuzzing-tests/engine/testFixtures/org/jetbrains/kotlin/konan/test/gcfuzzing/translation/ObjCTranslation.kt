/*
 * Copyright 2010-2025 JetBrains s.r.o. and Kotlin Programming Language contributors.
 * Use of this source code is governed by the Apache 2.0 license that can be found in the license/LICENSE.txt file.
 */

// This file is no longer used since ObjC support was removed.
// Kept as a placeholder in case it's needed in the future.

package org.jetbrains.kotlin.konan.test.gcfuzzing.translation

import org.jetbrains.kotlin.konan.test.gcfuzzing.dsl.Program
import kotlin.time.Duration

class ObjCOutput(
    val filename: String,
    val contents: String,
    val args: List<String>,
)

class ObjCConfig(
    val basename: String,
)

@Suppress("UNUSED_PARAMETER")
fun Program.produceObjC(config: ObjCConfig): ObjCOutput {
    return ObjCOutput(
        filename = "${config.basename}.m",
        contents = "",
        args = emptyList(),
    )
}
