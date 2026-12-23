package Z;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class gm {
    public final im a;
    public final long b;

    public gm(im imVar, long j) {
        this.a = imVar;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gm)) {
            return false;
        }
        gm gmVar = (gm) obj;
        return Intrinsics.areEqual(this.a, gmVar.a) && this.b == gmVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CacheEntry(profile=" + this.a + ", createdAtMs=" + this.b + ")";
    }
}
