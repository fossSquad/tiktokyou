package Z;
import java.util.ArrayList;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class um {
    public final ArrayList a;
    public final Long b;

    public um(ArrayList arrayList, Long l) {
        this.a = arrayList;
        this.b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof um)) {
            return false;
        }
        um umVar = (um) obj;
        return Intrinsics.areEqual(this.a, umVar.a) && Intrinsics.areEqual(this.b, umVar.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Long l = this.b;
        return hashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "Page(items=" + this.a + ", nextCursor=" + this.b + ")";
    }
}
