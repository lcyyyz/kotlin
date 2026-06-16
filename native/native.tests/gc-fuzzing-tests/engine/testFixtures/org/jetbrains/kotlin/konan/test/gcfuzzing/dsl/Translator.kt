/*
 * Copyright 2010-2025 JetBrains s.r.o. and Kotlin Programming Language contributors.
 * Use of this source code is governed by the Apache 2.0 license that can be found in the license/LICENSE.txt file.
 */

package org.jetbrains.kotlin.konan.test.gcfuzzing.dsl

import org.jetbrains.kotlin.konan.test.gcfuzzing.translation.CangjieConfig
import org.jetbrains.kotlin.konan.test.gcfuzzing.translation.CangjieOutput
import org.jetbrains.kotlin.konan.test.gcfuzzing.translation.produceCangjie
import java.io.File
import kotlin.time.Duration
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds

class Config(
    val maximumStackDepth: Int,
    val mainLoopRepeatCount: Int,
    val maxThreadCount: Int,
    val softTimeout: Duration,
) {
    companion object {
        val DEFAULT = Config(
            maximumStackDepth = 200,
            mainLoopRepeatCount = 100000,
            maxThreadCount = 100,
            softTimeout = 1.minutes,
        )
    }
}

class Output(
    val cangjie: CangjieOutput,
) {
    fun save(root: File) {
        root.mkdirs()
        root.resolve(cangjie.filename).writeText(cangjie.contents)
    }
}

fun Program.translate(config: Config = Config.DEFAULT): Output {
    val cangjieConfig = CangjieConfig(
        moduleName = "ktlib",
        maximumStackDepth = config.maximumStackDepth,
        mainLoopRepeatCount = config.mainLoopRepeatCount,
        maxThreadCount = config.maxThreadCount,
        softTimeout = config.softTimeout,
    )
    val cangjie = produceCangjie(cangjieConfig)
    return Output(cangjie)
}
