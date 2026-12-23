package Z;
import java.util.Set;
import ni.shikatu.kotlin.collections.CollectionsKt;

public final class bt {
    public final Set a;
    public boolean b;

    public bt(Set set) {
        Set mutableSet = CollectionsKt.toMutableSet(set);
        this.a = mutableSet;
        this.b = mutableSet.isEmpty();
    }
}
