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


func mainBodyImpl(localsCount: Int64): ?Object {
    spawn { =>
        let localsCount: Int64 = 0
        None<Object>;
    }
    return None<Object>
}

func mainBody(): Unit {
    let localsCount = 0
    call(localsCount, 0, { x => mainBodyImpl(x) });
}

main(): Int64 {
    for (_ in 0..100000) {
        mainBody()
    }
    return 0
}
