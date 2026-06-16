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

private var g0Impl: WeakReference<Any>? = null?.let { WeakReference(it) }
private var g0: Any?
    get() = g0Impl?.value
    set(value) { g0Impl = value?.let { WeakReference(it) } }
class Class1(f0: Any?, f1: Any?) : KotlinIndexAccess {
    var f0: Any? = f0
    private var f1Impl: WeakReference<Any>? = f1?.let { WeakReference(it) }
    var f1: Any?
        get() = f1Impl?.value
        set(value) { f1Impl = value?.let { WeakReference(it) } }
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


fun fun2(localsCount: Int): Any? {
    var l0: Any? = Class1(g0, null)
    l0?.storeField(0, l0?.loadField(1))
    l0?.storeField(1, l0?.loadField(0))
    return null
}

private fun mainBodyImpl(localsCount: Int) {
    var l0: Any? = Class1(null, null)
    g0 = l0
    var l1: Any? = call(localsCount, 1, { fun2(it) })
}

fun mainBody() {
    val localsCount = 0
    call(localsCount, 2, { mainBodyImpl(it) })
}

fun main() {
    for (i in 0 until 100000) {
        mainBody()
    }
}
