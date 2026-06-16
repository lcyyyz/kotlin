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

class Class0(f0: Any?, f1: Any?, f2: Any?, f3: Any?, f4: Any?, f5: Any?, f6: Any?, f7: Any?, f8: Any?, f9: Any?) : KotlinIndexAccess {
    var f0: Any? = f0
    var f1: Any? = f1
    var f2: Any? = f2
    var f3: Any? = f3
    var f4: Any? = f4
    var f5: Any? = f5
    var f6: Any? = f6
    var f7: Any? = f7
    var f8: Any? = f8
    var f9: Any? = f9
    override fun loadKotlinField(index: Int): Any? {
        return when (index % 10) {
            0 -> f0
            1 -> f1
            2 -> f2
            3 -> f3
            4 -> f4
            5 -> f5
            6 -> f6
            7 -> f7
            8 -> f8
            9 -> f9
            else -> null
        }
    }

    override fun storeKotlinField(index: Int, value: Any?) {
        when (index % 10) {
            0 -> f0 = value
            1 -> f1 = value
            2 -> f2 = value
            3 -> f3 = value
            4 -> f4 = value
            5 -> f5 = value
            6 -> f6 = value
            7 -> f7 = value
            8 -> f8 = value
            9 -> f9 = value
        }
    }
}


fun fun1(localsCount: Int, l0: Any?): Any? {
    var l1: Any? = Class0(null, null, null, null, null, null, null, null, null, null)
    l0?.storeField(0, l1)
    var l2: Any? = Class0(null, null, null, null, null, null, null, null, null, null)
    l0?.storeField(1, l2)
    var l3: Any? = Class0(null, null, null, null, null, null, null, null, null, null)
    l0?.storeField(2, l3)
    var l4: Any? = Class0(null, null, null, null, null, null, null, null, null, null)
    l0?.storeField(3, l4)
    var l5: Any? = Class0(null, null, null, null, null, null, null, null, null, null)
    l0?.storeField(4, l5)
    var l6: Any? = Class0(null, null, null, null, null, null, null, null, null, null)
    l0?.storeField(5, l6)
    var l7: Any? = Class0(null, null, null, null, null, null, null, null, null, null)
    l0?.storeField(6, l7)
    var l8: Any? = Class0(null, null, null, null, null, null, null, null, null, null)
    l0?.storeField(7, l8)
    var l9: Any? = Class0(null, null, null, null, null, null, null, null, null, null)
    l0?.storeField(8, l9)
    var l10: Any? = Class0(null, null, null, null, null, null, null, null, null, null)
    l0?.storeField(9, l10)
    return l0?.loadField(9)
}

private fun mainBodyImpl(localsCount: Int) {
    var l0: Any? = Class0(null, null, null, null, null, null, null, null, null, null)
    var l1: Any? = call(localsCount, 11, { fun1(it, l0) })
    var l2: Any? = call(localsCount, 11, { fun1(it, l0) })
    var l3: Any? = call(localsCount, 11, { fun1(it, l1) })
    var l4: Any? = call(localsCount, 11, { fun1(it, l2) })
    var l5: Any? = call(localsCount, 11, { fun1(it, l3) })
    var l6: Any? = call(localsCount, 11, { fun1(it, l4) })
    var l7: Any? = call(localsCount, 11, { fun1(it, l5) })
    var l8: Any? = call(localsCount, 11, { fun1(it, l6) })
    var l9: Any? = call(localsCount, 11, { fun1(it, l7) })
    var l10: Any? = call(localsCount, 11, { fun1(it, l8) })
    var l11: Any? = call(localsCount, 11, { fun1(it, l9) })
    var l12: Any? = call(localsCount, 11, { fun1(it, l10) })
    var l13: Any? = call(localsCount, 11, { fun1(it, l11) })
    var l14: Any? = call(localsCount, 11, { fun1(it, l12) })
    var l15: Any? = call(localsCount, 11, { fun1(it, l13) })
    var l16: Any? = call(localsCount, 11, { fun1(it, l14) })
    var l17: Any? = call(localsCount, 11, { fun1(it, l15) })
    var l18: Any? = call(localsCount, 11, { fun1(it, l16) })
    var l19: Any? = call(localsCount, 11, { fun1(it, l17) })
    var l20: Any? = call(localsCount, 11, { fun1(it, l18) })
    var l21: Any? = call(localsCount, 11, { fun1(it, l19) })
    var l22: Any? = call(localsCount, 11, { fun1(it, l20) })
    var l23: Any? = call(localsCount, 11, { fun1(it, l21) })
    var l24: Any? = call(localsCount, 11, { fun1(it, l22) })
    var l25: Any? = call(localsCount, 11, { fun1(it, l23) })
    var l26: Any? = call(localsCount, 11, { fun1(it, l24) })
    var l27: Any? = call(localsCount, 11, { fun1(it, l25) })
    var l28: Any? = call(localsCount, 11, { fun1(it, l26) })
    var l29: Any? = call(localsCount, 11, { fun1(it, l27) })
    var l30: Any? = call(localsCount, 11, { fun1(it, l28) })
    var l31: Any? = call(localsCount, 11, { fun1(it, l29) })
    var l32: Any? = call(localsCount, 11, { fun1(it, l30) })
    var l33: Any? = call(localsCount, 11, { fun1(it, l31) })
    var l34: Any? = call(localsCount, 11, { fun1(it, l32) })
    var l35: Any? = call(localsCount, 11, { fun1(it, l33) })
    var l36: Any? = call(localsCount, 11, { fun1(it, l34) })
    var l37: Any? = call(localsCount, 11, { fun1(it, l35) })
    var l38: Any? = call(localsCount, 11, { fun1(it, l36) })
    var l39: Any? = call(localsCount, 11, { fun1(it, l37) })
    var l40: Any? = call(localsCount, 11, { fun1(it, l38) })
    var l41: Any? = call(localsCount, 11, { fun1(it, l39) })
    var l42: Any? = call(localsCount, 11, { fun1(it, l40) })
    var l43: Any? = call(localsCount, 11, { fun1(it, l41) })
    var l44: Any? = call(localsCount, 11, { fun1(it, l42) })
    var l45: Any? = call(localsCount, 11, { fun1(it, l43) })
    var l46: Any? = call(localsCount, 11, { fun1(it, l44) })
    var l47: Any? = call(localsCount, 11, { fun1(it, l45) })
    var l48: Any? = call(localsCount, 11, { fun1(it, l46) })
    var l49: Any? = call(localsCount, 11, { fun1(it, l47) })
    var l50: Any? = call(localsCount, 11, { fun1(it, l48) })
    var l51: Any? = call(localsCount, 11, { fun1(it, l49) })
    var l52: Any? = call(localsCount, 11, { fun1(it, l50) })
    var l53: Any? = call(localsCount, 11, { fun1(it, l51) })
    var l54: Any? = call(localsCount, 11, { fun1(it, l52) })
    var l55: Any? = call(localsCount, 11, { fun1(it, l53) })
    var l56: Any? = call(localsCount, 11, { fun1(it, l54) })
    var l57: Any? = call(localsCount, 11, { fun1(it, l55) })
    var l58: Any? = call(localsCount, 11, { fun1(it, l56) })
    var l59: Any? = call(localsCount, 11, { fun1(it, l57) })
    var l60: Any? = call(localsCount, 11, { fun1(it, l58) })
    var l61: Any? = call(localsCount, 11, { fun1(it, l59) })
    var l62: Any? = call(localsCount, 11, { fun1(it, l60) })
    var l63: Any? = call(localsCount, 11, { fun1(it, l61) })
    var l64: Any? = call(localsCount, 11, { fun1(it, l62) })
    var l65: Any? = call(localsCount, 11, { fun1(it, l63) })
    var l66: Any? = call(localsCount, 11, { fun1(it, l64) })
    var l67: Any? = call(localsCount, 11, { fun1(it, l65) })
    var l68: Any? = call(localsCount, 11, { fun1(it, l66) })
    var l69: Any? = call(localsCount, 11, { fun1(it, l67) })
    var l70: Any? = call(localsCount, 11, { fun1(it, l68) })
    var l71: Any? = call(localsCount, 11, { fun1(it, l69) })
    var l72: Any? = call(localsCount, 11, { fun1(it, l70) })
    var l73: Any? = call(localsCount, 11, { fun1(it, l71) })
    var l74: Any? = call(localsCount, 11, { fun1(it, l72) })
    var l75: Any? = call(localsCount, 11, { fun1(it, l73) })
    var l76: Any? = call(localsCount, 11, { fun1(it, l74) })
    var l77: Any? = call(localsCount, 11, { fun1(it, l75) })
    var l78: Any? = call(localsCount, 11, { fun1(it, l76) })
    var l79: Any? = call(localsCount, 11, { fun1(it, l77) })
    var l80: Any? = call(localsCount, 11, { fun1(it, l78) })
    var l81: Any? = call(localsCount, 11, { fun1(it, l79) })
    var l82: Any? = call(localsCount, 11, { fun1(it, l80) })
    var l83: Any? = call(localsCount, 11, { fun1(it, l81) })
    var l84: Any? = call(localsCount, 11, { fun1(it, l82) })
    var l85: Any? = call(localsCount, 11, { fun1(it, l83) })
    var l86: Any? = call(localsCount, 11, { fun1(it, l84) })
    var l87: Any? = call(localsCount, 11, { fun1(it, l85) })
    var l88: Any? = call(localsCount, 11, { fun1(it, l86) })
    var l89: Any? = call(localsCount, 11, { fun1(it, l87) })
    var l90: Any? = call(localsCount, 11, { fun1(it, l88) })
    var l91: Any? = call(localsCount, 11, { fun1(it, l89) })
    var l92: Any? = call(localsCount, 11, { fun1(it, l90) })
    var l93: Any? = call(localsCount, 11, { fun1(it, l91) })
    var l94: Any? = call(localsCount, 11, { fun1(it, l92) })
    var l95: Any? = call(localsCount, 11, { fun1(it, l93) })
    var l96: Any? = call(localsCount, 11, { fun1(it, l94) })
    var l97: Any? = call(localsCount, 11, { fun1(it, l95) })
    var l98: Any? = call(localsCount, 11, { fun1(it, l96) })
    var l99: Any? = call(localsCount, 11, { fun1(it, l97) })
    var l100: Any? = call(localsCount, 11, { fun1(it, l98) })
}

fun mainBody() {
    val localsCount = 0
    call(localsCount, 101, { mainBodyImpl(it) })
}

fun main() {
    for (i in 0 until 100000) {
        mainBody()
    }
}
