@file:OptIn(
    kotlin.native.runtime.NativeRuntimeApi::class,
    kotlin.experimental.ExperimentalNativeApi::class
)
import kotlin.native.concurrent.Worker
import kotlin.native.ref.WeakReference

interface KotlinIndexAccess {
   fun loadKotlinField(index: Int): Any?
   fun storeKotlinField(index: Int, value: Any?)
}

private fun Any.loadField(index: Int) = when (this) {
    is KotlinIndexAccess -> loadKotlinField(index)
    else -> error("Invalid loadField call " + this)
}

private fun Any.storeField(index: Int, value: Any?) = when (this) {
    is KotlinIndexAccess -> storeKotlinField(index, value)
    else -> error("Invalid storeField call " + this)
}

private fun spawnThread(block: () -> Unit) {
   Worker.start().executeAfter(0L) { block() }
}

private inline fun call(localsCount: Int, blockLocalsCount: Int, block: (Int) -> Any?): Any? {
    val nextLocalsCount = localsCount + blockLocalsCount
    if (nextLocalsCount > 200) {
        return null
    }
    return block(nextLocalsCount)
}

class Class0(f0: Any?) : KotlinIndexAccess {
    var f0: Any? = f0
    override fun loadKotlinField(index: Int): Any? {
        return when (index % 1) {
            0 -> f0
            else -> null
        }
    }

    override fun storeKotlinField(index: Int, value: Any?) {
        when (index % 1) {
            0 -> f0 = value
        }
    }
}

private var g1: Any? = null

fun fun2(localsCount: Int, l0: Any?): Any? {
    var l1: Any? = Class0(l0)
    var l2: Any? = Class0(l1)
    var l3: Any? = Class0(l0)
    return null
}

fun fun3(localsCount: Int, l0: Any?): Any? {
    var l1: Any? = call(localsCount, 4, { fun2(it, l0) })
    var l2: Any? = call(localsCount, 4, { fun2(it, l1) })
    var l3: Any? = call(localsCount, 4, { fun2(it, l0) })
    return null
}

fun fun4(localsCount: Int, l0: Any?): Any? {
    var l1: Any? = l0
    var l2: Any? = l1
    var l3: Any? = l0
    return null
}

fun fun5(localsCount: Int, l0: Any?): Any? {
    var l1: Any? = null
    l1 = null
    l1 = null
    l1 = null
    return null
}

private fun mainBodyImpl(localsCount: Int) {
    var l0: Any? = call(localsCount, 4, { fun2(it, null) })
}

fun mainBody() {
    val localsCount = 0
    call(localsCount, 1, { mainBodyImpl(it) })
}

fun main() {
    for (i in 0 until 100000) {
        mainBody()
    }
}
