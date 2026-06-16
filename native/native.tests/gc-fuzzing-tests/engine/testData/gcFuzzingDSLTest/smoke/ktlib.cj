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

private var g1: ?Object = None

func fun2(localsCount: Int64, l0: ?Object, l1: ?Object): ?Object {
    g1 = l0;
    l1?.storeField(0, g1?.loadField(1));
    spawn { =>
        let localsCount: Int64 = 0
        call(localsCount, 3, { x => fun3(x, l1) });
    }
    return None;
}

func fun3(localsCount: Int64, l0: ?Object): ?Object {
    var l1: ?Object = Class0(None, None);
    var l2: ?Object = call(localsCount, 2, { x => fun2(x, l0, None) });
    return l0?.loadField(1)?.loadField(3)?.loadField(4);
}

func mainBodyImpl(localsCount: Int64): ?Object {
    var l0: ?Object = Class0(None, None);
    var l1: ?Object = l0;
    var l2: ?Object = call(localsCount, 3, { x => fun3(x, l0) });
    var l3: ?Object = call(localsCount, 2, { x => fun2(x, None, None) });
    return None
}

func mainBody(): Unit {
    let localsCount = 0
    call(localsCount, 4, { x => mainBodyImpl(x) });
}

main(): Int64 {
    for (i in 0..100000) {
        mainBody()
    }
    return 0
}
