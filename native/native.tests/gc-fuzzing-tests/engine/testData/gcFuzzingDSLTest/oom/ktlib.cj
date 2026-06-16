import std.ref.*

interface IndexAccess {
    func indexLoad(index: Int64): ?Object
    func indexStore(index: Int64, value: ?Object): Unit
}

func loadField(obj: ?Object, index: Int64): ?Object {
    match (obj) {
        case Some(o) => match (o) {
            case k: IndexAccess => k.indexLoad(index)
            case _ => None
        }
        case None => None
    }
}

func storeField(obj: ?Object, index: Int64, value: ?Object): Unit {
    match (obj) {
        case Some(o) => match (o) {
            case k: IndexAccess => k.indexStore(index, value)
            case _ => ()
        }
        case None => ()
    }
}

func call(localsCount: Int64, blockLocalsCount: Int64, block: (Int64) -> ?Object): ?Object {
    let nextLocalsCount = localsCount + blockLocalsCount
    if (nextLocalsCount > 200) {
        return None<Object>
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

    public init(f0: ?Object, f1: ?Object, f2: ?Object, f3: ?Object, f4: ?Object, f5: ?Object, f6: ?Object, f7: ?Object, f8: ?Object, f9: ?Object) {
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

    public func indexLoad(index: Int64): ?Object {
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

    public func indexStore(index: Int64, value: ?Object): Unit {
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
    let l1: ?Object = Class0(None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>);
    storeField(l0, 0, l1);
    let l2: ?Object = Class0(None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>);
    storeField(l0, 1, l2);
    let l3: ?Object = Class0(None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>);
    storeField(l0, 2, l3);
    let l4: ?Object = Class0(None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>);
    storeField(l0, 3, l4);
    let l5: ?Object = Class0(None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>);
    storeField(l0, 4, l5);
    let l6: ?Object = Class0(None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>);
    storeField(l0, 5, l6);
    let l7: ?Object = Class0(None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>);
    storeField(l0, 6, l7);
    let l8: ?Object = Class0(None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>);
    storeField(l0, 7, l8);
    let l9: ?Object = Class0(None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>);
    storeField(l0, 8, l9);
    let l10: ?Object = Class0(None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>);
    storeField(l0, 9, l10);
    return loadField(l0, 9);
}

func mainBodyImpl(localsCount: Int64): ?Object {
    let l0: ?Object = Class0(None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>, None<Object>);
    let l1: ?Object = call(localsCount, 11, { x => fun1(x, l0) });
    let l2: ?Object = call(localsCount, 11, { x => fun1(x, l0) });
    let l3: ?Object = call(localsCount, 11, { x => fun1(x, l1) });
    let l4: ?Object = call(localsCount, 11, { x => fun1(x, l2) });
    let l5: ?Object = call(localsCount, 11, { x => fun1(x, l3) });
    let l6: ?Object = call(localsCount, 11, { x => fun1(x, l4) });
    let l7: ?Object = call(localsCount, 11, { x => fun1(x, l5) });
    let l8: ?Object = call(localsCount, 11, { x => fun1(x, l6) });
    let l9: ?Object = call(localsCount, 11, { x => fun1(x, l7) });
    let l10: ?Object = call(localsCount, 11, { x => fun1(x, l8) });
    let l11: ?Object = call(localsCount, 11, { x => fun1(x, l9) });
    let l12: ?Object = call(localsCount, 11, { x => fun1(x, l10) });
    let l13: ?Object = call(localsCount, 11, { x => fun1(x, l11) });
    let l14: ?Object = call(localsCount, 11, { x => fun1(x, l12) });
    let l15: ?Object = call(localsCount, 11, { x => fun1(x, l13) });
    let l16: ?Object = call(localsCount, 11, { x => fun1(x, l14) });
    let l17: ?Object = call(localsCount, 11, { x => fun1(x, l15) });
    let l18: ?Object = call(localsCount, 11, { x => fun1(x, l16) });
    let l19: ?Object = call(localsCount, 11, { x => fun1(x, l17) });
    let l20: ?Object = call(localsCount, 11, { x => fun1(x, l18) });
    let l21: ?Object = call(localsCount, 11, { x => fun1(x, l19) });
    let l22: ?Object = call(localsCount, 11, { x => fun1(x, l20) });
    let l23: ?Object = call(localsCount, 11, { x => fun1(x, l21) });
    let l24: ?Object = call(localsCount, 11, { x => fun1(x, l22) });
    let l25: ?Object = call(localsCount, 11, { x => fun1(x, l23) });
    let l26: ?Object = call(localsCount, 11, { x => fun1(x, l24) });
    let l27: ?Object = call(localsCount, 11, { x => fun1(x, l25) });
    let l28: ?Object = call(localsCount, 11, { x => fun1(x, l26) });
    let l29: ?Object = call(localsCount, 11, { x => fun1(x, l27) });
    let l30: ?Object = call(localsCount, 11, { x => fun1(x, l28) });
    let l31: ?Object = call(localsCount, 11, { x => fun1(x, l29) });
    let l32: ?Object = call(localsCount, 11, { x => fun1(x, l30) });
    let l33: ?Object = call(localsCount, 11, { x => fun1(x, l31) });
    let l34: ?Object = call(localsCount, 11, { x => fun1(x, l32) });
    let l35: ?Object = call(localsCount, 11, { x => fun1(x, l33) });
    let l36: ?Object = call(localsCount, 11, { x => fun1(x, l34) });
    let l37: ?Object = call(localsCount, 11, { x => fun1(x, l35) });
    let l38: ?Object = call(localsCount, 11, { x => fun1(x, l36) });
    let l39: ?Object = call(localsCount, 11, { x => fun1(x, l37) });
    let l40: ?Object = call(localsCount, 11, { x => fun1(x, l38) });
    let l41: ?Object = call(localsCount, 11, { x => fun1(x, l39) });
    let l42: ?Object = call(localsCount, 11, { x => fun1(x, l40) });
    let l43: ?Object = call(localsCount, 11, { x => fun1(x, l41) });
    let l44: ?Object = call(localsCount, 11, { x => fun1(x, l42) });
    let l45: ?Object = call(localsCount, 11, { x => fun1(x, l43) });
    let l46: ?Object = call(localsCount, 11, { x => fun1(x, l44) });
    let l47: ?Object = call(localsCount, 11, { x => fun1(x, l45) });
    let l48: ?Object = call(localsCount, 11, { x => fun1(x, l46) });
    let l49: ?Object = call(localsCount, 11, { x => fun1(x, l47) });
    let l50: ?Object = call(localsCount, 11, { x => fun1(x, l48) });
    let l51: ?Object = call(localsCount, 11, { x => fun1(x, l49) });
    let l52: ?Object = call(localsCount, 11, { x => fun1(x, l50) });
    let l53: ?Object = call(localsCount, 11, { x => fun1(x, l51) });
    let l54: ?Object = call(localsCount, 11, { x => fun1(x, l52) });
    let l55: ?Object = call(localsCount, 11, { x => fun1(x, l53) });
    let l56: ?Object = call(localsCount, 11, { x => fun1(x, l54) });
    let l57: ?Object = call(localsCount, 11, { x => fun1(x, l55) });
    let l58: ?Object = call(localsCount, 11, { x => fun1(x, l56) });
    let l59: ?Object = call(localsCount, 11, { x => fun1(x, l57) });
    let l60: ?Object = call(localsCount, 11, { x => fun1(x, l58) });
    let l61: ?Object = call(localsCount, 11, { x => fun1(x, l59) });
    let l62: ?Object = call(localsCount, 11, { x => fun1(x, l60) });
    let l63: ?Object = call(localsCount, 11, { x => fun1(x, l61) });
    let l64: ?Object = call(localsCount, 11, { x => fun1(x, l62) });
    let l65: ?Object = call(localsCount, 11, { x => fun1(x, l63) });
    let l66: ?Object = call(localsCount, 11, { x => fun1(x, l64) });
    let l67: ?Object = call(localsCount, 11, { x => fun1(x, l65) });
    let l68: ?Object = call(localsCount, 11, { x => fun1(x, l66) });
    let l69: ?Object = call(localsCount, 11, { x => fun1(x, l67) });
    let l70: ?Object = call(localsCount, 11, { x => fun1(x, l68) });
    let l71: ?Object = call(localsCount, 11, { x => fun1(x, l69) });
    let l72: ?Object = call(localsCount, 11, { x => fun1(x, l70) });
    let l73: ?Object = call(localsCount, 11, { x => fun1(x, l71) });
    let l74: ?Object = call(localsCount, 11, { x => fun1(x, l72) });
    let l75: ?Object = call(localsCount, 11, { x => fun1(x, l73) });
    let l76: ?Object = call(localsCount, 11, { x => fun1(x, l74) });
    let l77: ?Object = call(localsCount, 11, { x => fun1(x, l75) });
    let l78: ?Object = call(localsCount, 11, { x => fun1(x, l76) });
    let l79: ?Object = call(localsCount, 11, { x => fun1(x, l77) });
    let l80: ?Object = call(localsCount, 11, { x => fun1(x, l78) });
    let l81: ?Object = call(localsCount, 11, { x => fun1(x, l79) });
    let l82: ?Object = call(localsCount, 11, { x => fun1(x, l80) });
    let l83: ?Object = call(localsCount, 11, { x => fun1(x, l81) });
    let l84: ?Object = call(localsCount, 11, { x => fun1(x, l82) });
    let l85: ?Object = call(localsCount, 11, { x => fun1(x, l83) });
    let l86: ?Object = call(localsCount, 11, { x => fun1(x, l84) });
    let l87: ?Object = call(localsCount, 11, { x => fun1(x, l85) });
    let l88: ?Object = call(localsCount, 11, { x => fun1(x, l86) });
    let l89: ?Object = call(localsCount, 11, { x => fun1(x, l87) });
    let l90: ?Object = call(localsCount, 11, { x => fun1(x, l88) });
    let l91: ?Object = call(localsCount, 11, { x => fun1(x, l89) });
    let l92: ?Object = call(localsCount, 11, { x => fun1(x, l90) });
    let l93: ?Object = call(localsCount, 11, { x => fun1(x, l91) });
    let l94: ?Object = call(localsCount, 11, { x => fun1(x, l92) });
    let l95: ?Object = call(localsCount, 11, { x => fun1(x, l93) });
    let l96: ?Object = call(localsCount, 11, { x => fun1(x, l94) });
    let l97: ?Object = call(localsCount, 11, { x => fun1(x, l95) });
    let l98: ?Object = call(localsCount, 11, { x => fun1(x, l96) });
    let l99: ?Object = call(localsCount, 11, { x => fun1(x, l97) });
    let l100: ?Object = call(localsCount, 11, { x => fun1(x, l98) });
    return None<Object>
}

func mainBody(): Unit {
    let localsCount = 0
    call(localsCount, 101, { x => mainBodyImpl(x) });
}

main(): Int64 {
    for (_ in 0..100000) {
        mainBody()
    }
    return 0
}
