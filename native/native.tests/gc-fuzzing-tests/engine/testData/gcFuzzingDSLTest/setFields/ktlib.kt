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

class Class0(f0: Any?, f1: Any?) : KotlinIndexAccess {
    var f0: Any? = f0
    var f1: Any? = f1
    override fun loadKotlinField(index: Int): Any? {
        return when (index % 2) {
            0 -> f0
            1 -> f1
            else -> null
        }
    }

    override fun storeKotlinField(index: Int, value: Any?) {
        when (index % 2) {
            0 -> f0 = value
            1 -> f1 = value
        }
    }
}


fun fun1(localsCount: Int): Any? {
    var l0: Any? = Class0(null, null)
    l0?.storeField(0, l0?.loadField(1))
    l0?.storeField(1, l0?.loadField(0))
    return null
}

private fun mainBodyImpl(localsCount: Int) {
    var l0: Any? = call(localsCount, 1, { fun1(it) })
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
