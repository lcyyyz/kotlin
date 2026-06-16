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

private var g1: Any? = null

fun fun2(localsCount: Int, l0: Any?, l1: Any?): Any? {
    g1 = l0
    l1?.storeField(0, g1?.loadField(1))
    spawnThread {
        val localsCount = 0
        call(localsCount, 3, { fun3(it, l1) })
    }
    return null
}

fun fun3(localsCount: Int, l0: Any?): Any? {
    var l1: Any? = Class0(null, null)
    var l2: Any? = call(localsCount, 2, { fun2(it, l0, null) })
    return l0?.loadField(1)?.loadField(3)?.loadField(4)
}

private fun mainBodyImpl(localsCount: Int) {
    var l0: Any? = Class0(null, null)
    var l1: Any? = l0
    var l2: Any? = call(localsCount, 3, { fun3(it, l0) })
    var l3: Any? = call(localsCount, 2, { fun2(it, null, null) })
}

fun mainBody() {
    val localsCount = 0
    call(localsCount, 4, { mainBodyImpl(it) })
}

fun main() {
    for (i in 0 until 100000) {
        mainBody()
    }
}
