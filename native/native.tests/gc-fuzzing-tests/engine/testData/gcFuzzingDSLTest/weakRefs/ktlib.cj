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
        return None
    }
    return block(nextLocalsCount)
}

private var _g0: WeakRef<Object> = WeakRef<Object>(None ?? Object(), EAGER)
private prop g0: ?Object {
    get() { _g0.value }
    set(v) { _g0 = WeakRef<Object>(v ?? Object(), EAGER) }
}
class Class1 <: IndexAccess {
    var f0: ?Object
    var f1: ?Object

    public init(f0: ?Object, f1: ?Object) {
        this.f0 = f0
        this.f1 = f1
    }

    public func indexLoad(index: Int64): ?Object {
        match (index % 2) {
            case 0 => f0
            case 1 => f1
            case _ => None
        }
    }

    public func indexStore(index: Int64, value: ?Object): Unit {
        match (index % 2) {
            case 0 => f0 = value
            case 1 => f1 = value
            case _ => ()
        }
    }
}


func fun2(localsCount: Int64): ?Object {
    let l0: ?Object = Class1(g0, None);
    storeField(l0, 0, loadField(l0, 1));
    storeField(l0, 1, loadField(l0, 0));
    return None;
}

func mainBodyImpl(localsCount: Int64): ?Object {
    let l0: ?Object = Class1(None, None);
    g0 = l0;
    let l1: ?Object = call(localsCount, 1, { x => fun2(x) });
    return None
}

func mainBody(): Unit {
    let localsCount = 0
    call(localsCount, 2, { x => mainBodyImpl(x) });
}

main(): Int64 {
    for (_ in 0..100000) {
        mainBody()
    }
    return 0
}
