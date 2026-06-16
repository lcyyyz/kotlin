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


func mainBodyImpl(localsCount: Int64): ?Object {
    spawn { =>
        let localsCount: Int64 = 0
        None;
    }
    return None
}

func mainBody(): Unit {
    let localsCount = 0
    call(localsCount, 0, { x => mainBodyImpl(x) });
}

main(): Int64 {
    for (i in 0..100000) {
        mainBody()
    }
    return 0
}
