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

private var g1: ?Object = None<Object>

func fun2(localsCount: Int64, l0: ?Object, l1: ?Object): ?Object {
    g1 = l0;
    storeField(l1, 0, loadField(g1, 1));
    spawn { =>
        let localsCount: Int64 = 0
        call(localsCount, 3, { x => fun3(x, l1) });
    }
    return None<Object>;
}

func fun3(localsCount: Int64, l0: ?Object): ?Object {
    let l1: ?Object = Class0(None<Object>, None<Object>);
    let l2: ?Object = call(localsCount, 2, { x => fun2(x, l0, None<Object>) });
    return loadField(loadField(loadField(l0, 1), 3), 4);
}

func mainBodyImpl(localsCount: Int64): ?Object {
    let l0: ?Object = Class0(None<Object>, None<Object>);
    let l1: ?Object = l0;
    let l2: ?Object = call(localsCount, 3, { x => fun3(x, l0) });
    let l3: ?Object = call(localsCount, 2, { x => fun2(x, None<Object>, None<Object>) });
    return None<Object>
}

func mainBody(): Unit {
    let localsCount = 0
    call(localsCount, 4, { x => mainBodyImpl(x) });
}

main(): Int64 {
    for (_ in 0..100000) {
        mainBody()
    }
    return 0
}
