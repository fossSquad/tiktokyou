package Z;
import java.util.LinkedHashSet;
import java.util.Map;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class as {
    public final Map a;
    public final LinkedHashSet b;
    public final int c;

    public as(Map map, LinkedHashSet linkedHashSet, int i) {
        this.a = map;
        this.b = linkedHashSet;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof as)) {
            return false;
        }
        as asVar = (as) obj;
        return Intrinsics.areEqual(this.a, asVar.a) && Intrinsics.areEqual(this.b, asVar.b) && this.c == asVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DmVideoPage(items=" + this.a + ", skipped=" + this.b + ", consumed=" + this.c + ")";
    }
}
