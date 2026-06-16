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

private var _g0: WeakRef<Object> = WeakRef<Object>(None, EAGER)
private prop g0: ?Object {
    get() { _g0.value }
    set(v) { _g0 = WeakRef<Object>(v ?? Object(), EAGER) }
}
class Class1 <: IndexAccess {
    var f0: ?Object
    var f1: ?Object

    public init(f0!: ?Object,
        f1!: ?Object,
    ) {
        this.f0 = f0
        this.f1 = f1
    }

    public func loadField(index: Int64): ?Object {
        match (index % 2) {
            case 0 => f0
            case 1 => f1
            case _ => None
        }
    }

    public func storeField(index: Int64, value: ?Object): Unit {
        match (index % 2) {
            case 0 => f0 = value
            case 1 => f1 = value
            case _ => ()
        }
    }
}


func fun2(localsCount: Int64): ?Object {
    var l0: ?Object = Class1(g0, None);
    l0?.storeField(0, l0?.loadField(1));
    l0?.storeField(1, l0?.loadField(0));
    return None;
}

func mainBodyImpl(localsCount: Int64): ?Object {
    var l0: ?Object = Class1(None, None);
    g0 = l0;
    var l1: ?Object = call(localsCount, 1, { x => fun2(x) });
    return None
}

func mainBody(): Unit {
    let localsCount = 0
    call(localsCount, 2, { x => mainBodyImpl(x) });
}

main(): Int64 {
    for (i in 0..100000) {
        mainBody()
    }
    return 0
}
