import std.ref.*

interface IndexAccess {
    func loadField(index: Int64): ?Object
    func storeField(index: Int64, value: ?Object): Unit
}

extend Object {
    public func loadField(index: Int64): ?Object {
        match (this) {
            case k: IndexAccess => k.loadField(index)
            case _ => None
        }
    }

    public func storeField(index: Int64, value: ?Object): Unit {
        match (this) {
            case k: IndexAccess => k.storeField(index, value)
            case _ => ()
        }
    }
}

func call(localsCount: Int64, blockLocalsCount: Int64, block: (Int64) -> ?Object): ?Object {
    let nextLocalsCount = localsCount + blockLocalsCount
    if (nextLocalsCount > 200) {
        return None
    }
    return block(nextLocalsCount)
}

class Class0 <: IndexAccess {
    var f0: ?Object
    var f1: ?Object
    var f2: ?Object
    var f3: ?Object
    var f4: ?Object
    var f5: ?Object
    var f6: ?Object
    var f7: ?Object
    var f8: ?Object
    var f9: ?Object

    public init(f0!: ?Object,
        f1!: ?Object,
        f2!: ?Object,
        f3!: ?Object,
        f4!: ?Object,
        f5!: ?Object,
        f6!: ?Object,
        f7!: ?Object,
        f8!: ?Object,
        f9!: ?Object,
    ) {
        this.f0 = f0
        this.f1 = f1
        this.f2 = f2
        this.f3 = f3
        this.f4 = f4
        this.f5 = f5
        this.f6 = f6
        this.f7 = f7
        this.f8 = f8
        this.f9 = f9
    }

    public func loadField(index: Int64): ?Object {
        match (index % 10) {
            case 0 => f0
            case 1 => f1
            case 2 => f2
            case 3 => f3
            case 4 => f4
            case 5 => f5
            case 6 => f6
            case 7 => f7
            case 8 => f8
            case 9 => f9
            case _ => None
        }
    }

    public func storeField(index: Int64, value: ?Object): Unit {
        match (index % 10) {
            case 0 => f0 = value
            case 1 => f1 = value
            case 2 => f2 = value
            case 3 => f3 = value
            case 4 => f4 = value
            case 5 => f5 = value
            case 6 => f6 = value
            case 7 => f7 = value
            case 8 => f8 = value
            case 9 => f9 = value
            case _ => ()
        }
    }
}


func fun1(localsCount: Int64, l0: ?Object): ?Object {
    var l1: ?Object = Class0(None, None, None, None, None, None, None, None, None, None);
    l0?.storeField(0, l1);
    var l2: ?Object = Class0(None, None, None, None, None, None, None, None, None, None);
    l0?.storeField(1, l2);
    var l3: ?Object = Class0(None, None, None, None, None, None, None, None, None, None);
    l0?.storeField(2, l3);
    var l4: ?Object = Class0(None, None, None, None, None, None, None, None, None, None);
    l0?.storeField(3, l4);
    var l5: ?Object = Class0(None, None, None, None, None, None, None, None, None, None);
    l0?.storeField(4, l5);
    var l6: ?Object = Class0(None, None, None, None, None, None, None, None, None, None);
    l0?.storeField(5, l6);
    var l7: ?Object = Class0(None, None, None, None, None, None, None, None, None, None);
    l0?.storeField(6, l7);
    var l8: ?Object = Class0(None, None, None, None, None, None, None, None, None, None);
    l0?.storeField(7, l8);
    var l9: ?Object = Class0(None, None, None, None, None, None, None, None, None, None);
    l0?.storeField(8, l9);
    var l10: ?Object = Class0(None, None, None, None, None, None, None, None, None, None);
    l0?.storeField(9, l10);
    return l0?.loadField(9);
}

func mainBodyImpl(localsCount: Int64): ?Object {
    var l0: ?Object = Class0(None, None, None, None, None, None, None, None, None, None);
    var l1: ?Object = call(localsCount, 11, { x => fun1(x, l0) });
    var l2: ?Object = call(localsCount, 11, { x => fun1(x, l0) });
    var l3: ?Object = call(localsCount, 11, { x => fun1(x, l1) });
    var l4: ?Object = call(localsCount, 11, { x => fun1(x, l2) });
    var l5: ?Object = call(localsCount, 11, { x => fun1(x, l3) });
    var l6: ?Object = call(localsCount, 11, { x => fun1(x, l4) });
    var l7: ?Object = call(localsCount, 11, { x => fun1(x, l5) });
    var l8: ?Object = call(localsCount, 11, { x => fun1(x, l6) });
    var l9: ?Object = call(localsCount, 11, { x => fun1(x, l7) });
    var l10: ?Object = call(localsCount, 11, { x => fun1(x, l8) });
    var l11: ?Object = call(localsCount, 11, { x => fun1(x, l9) });
    var l12: ?Object = call(localsCount, 11, { x => fun1(x, l10) });
    var l13: ?Object = call(localsCount, 11, { x => fun1(x, l11) });
    var l14: ?Object = call(localsCount, 11, { x => fun1(x, l12) });
    var l15: ?Object = call(localsCount, 11, { x => fun1(x, l13) });
    var l16: ?Object = call(localsCount, 11, { x => fun1(x, l14) });
    var l17: ?Object = call(localsCount, 11, { x => fun1(x, l15) });
    var l18: ?Object = call(localsCount, 11, { x => fun1(x, l16) });
    var l19: ?Object = call(localsCount, 11, { x => fun1(x, l17) });
    var l20: ?Object = call(localsCount, 11, { x => fun1(x, l18) });
    var l21: ?Object = call(localsCount, 11, { x => fun1(x, l19) });
    var l22: ?Object = call(localsCount, 11, { x => fun1(x, l20) });
    var l23: ?Object = call(localsCount, 11, { x => fun1(x, l21) });
    var l24: ?Object = call(localsCount, 11, { x => fun1(x, l22) });
    var l25: ?Object = call(localsCount, 11, { x => fun1(x, l23) });
    var l26: ?Object = call(localsCount, 11, { x => fun1(x, l24) });
    var l27: ?Object = call(localsCount, 11, { x => fun1(x, l25) });
    var l28: ?Object = call(localsCount, 11, { x => fun1(x, l26) });
    var l29: ?Object = call(localsCount, 11, { x => fun1(x, l27) });
    var l30: ?Object = call(localsCount, 11, { x => fun1(x, l28) });
    var l31: ?Object = call(localsCount, 11, { x => fun1(x, l29) });
    var l32: ?Object = call(localsCount, 11, { x => fun1(x, l30) });
    var l33: ?Object = call(localsCount, 11, { x => fun1(x, l31) });
    var l34: ?Object = call(localsCount, 11, { x => fun1(x, l32) });
    var l35: ?Object = call(localsCount, 11, { x => fun1(x, l33) });
    var l36: ?Object = call(localsCount, 11, { x => fun1(x, l34) });
    var l37: ?Object = call(localsCount, 11, { x => fun1(x, l35) });
    var l38: ?Object = call(localsCount, 11, { x => fun1(x, l36) });
    var l39: ?Object = call(localsCount, 11, { x => fun1(x, l37) });
    var l40: ?Object = call(localsCount, 11, { x => fun1(x, l38) });
    var l41: ?Object = call(localsCount, 11, { x => fun1(x, l39) });
    var l42: ?Object = call(localsCount, 11, { x => fun1(x, l40) });
    var l43: ?Object = call(localsCount, 11, { x => fun1(x, l41) });
    var l44: ?Object = call(localsCount, 11, { x => fun1(x, l42) });
    var l45: ?Object = call(localsCount, 11, { x => fun1(x, l43) });
    var l46: ?Object = call(localsCount, 11, { x => fun1(x, l44) });
    var l47: ?Object = call(localsCount, 11, { x => fun1(x, l45) });
    var l48: ?Object = call(localsCount, 11, { x => fun1(x, l46) });
    var l49: ?Object = call(localsCount, 11, { x => fun1(x, l47) });
    var l50: ?Object = call(localsCount, 11, { x => fun1(x, l48) });
    var l51: ?Object = call(localsCount, 11, { x => fun1(x, l49) });
    var l52: ?Object = call(localsCount, 11, { x => fun1(x, l50) });
    var l53: ?Object = call(localsCount, 11, { x => fun1(x, l51) });
    var l54: ?Object = call(localsCount, 11, { x => fun1(x, l52) });
    var l55: ?Object = call(localsCount, 11, { x => fun1(x, l53) });
    var l56: ?Object = call(localsCount, 11, { x => fun1(x, l54) });
    var l57: ?Object = call(localsCount, 11, { x => fun1(x, l55) });
    var l58: ?Object = call(localsCount, 11, { x => fun1(x, l56) });
    var l59: ?Object = call(localsCount, 11, { x => fun1(x, l57) });
    var l60: ?Object = call(localsCount, 11, { x => fun1(x, l58) });
    var l61: ?Object = call(localsCount, 11, { x => fun1(x, l59) });
    var l62: ?Object = call(localsCount, 11, { x => fun1(x, l60) });
    var l63: ?Object = call(localsCount, 11, { x => fun1(x, l61) });
    var l64: ?Object = call(localsCount, 11, { x => fun1(x, l62) });
    var l65: ?Object = call(localsCount, 11, { x => fun1(x, l63) });
    var l66: ?Object = call(localsCount, 11, { x => fun1(x, l64) });
    var l67: ?Object = call(localsCount, 11, { x => fun1(x, l65) });
    var l68: ?Object = call(localsCount, 11, { x => fun1(x, l66) });
    var l69: ?Object = call(localsCount, 11, { x => fun1(x, l67) });
    var l70: ?Object = call(localsCount, 11, { x => fun1(x, l68) });
    var l71: ?Object = call(localsCount, 11, { x => fun1(x, l69) });
    var l72: ?Object = call(localsCount, 11, { x => fun1(x, l70) });
    var l73: ?Object = call(localsCount, 11, { x => fun1(x, l71) });
    var l74: ?Object = call(localsCount, 11, { x => fun1(x, l72) });
    var l75: ?Object = call(localsCount, 11, { x => fun1(x, l73) });
    var l76: ?Object = call(localsCount, 11, { x => fun1(x, l74) });
    var l77: ?Object = call(localsCount, 11, { x => fun1(x, l75) });
    var l78: ?Object = call(localsCount, 11, { x => fun1(x, l76) });
    var l79: ?Object = call(localsCount, 11, { x => fun1(x, l77) });
    var l80: ?Object = call(localsCount, 11, { x => fun1(x, l78) });
    var l81: ?Object = call(localsCount, 11, { x => fun1(x, l79) });
    var l82: ?Object = call(localsCount, 11, { x => fun1(x, l80) });
    var l83: ?Object = call(localsCount, 11, { x => fun1(x, l81) });
    var l84: ?Object = call(localsCount, 11, { x => fun1(x, l82) });
    var l85: ?Object = call(localsCount, 11, { x => fun1(x, l83) });
    var l86: ?Object = call(localsCount, 11, { x => fun1(x, l84) });
    var l87: ?Object = call(localsCount, 11, { x => fun1(x, l85) });
    var l88: ?Object = call(localsCount, 11, { x => fun1(x, l86) });
    var l89: ?Object = call(localsCount, 11, { x => fun1(x, l87) });
    var l90: ?Object = call(localsCount, 11, { x => fun1(x, l88) });
    var l91: ?Object = call(localsCount, 11, { x => fun1(x, l89) });
    var l92: ?Object = call(localsCount, 11, { x => fun1(x, l90) });
    var l93: ?Object = call(localsCount, 11, { x => fun1(x, l91) });
    var l94: ?Object = call(localsCount, 11, { x => fun1(x, l92) });
    var l95: ?Object = call(localsCount, 11, { x => fun1(x, l93) });
    var l96: ?Object = call(localsCount, 11, { x => fun1(x, l94) });
    var l97: ?Object = call(localsCount, 11, { x => fun1(x, l95) });
    var l98: ?Object = call(localsCount, 11, { x => fun1(x, l96) });
    var l99: ?Object = call(localsCount, 11, { x => fun1(x, l97) });
    var l100: ?Object = call(localsCount, 11, { x => fun1(x, l98) });
    return None
}

func mainBody(): Unit {
    let localsCount = 0
    call(localsCount, 101, { x => mainBodyImpl(x) });
}

main(): Int64 {
    for (i in 0..100000) {
        mainBody()
    }
    return 0
}
