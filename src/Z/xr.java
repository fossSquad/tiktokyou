package Z;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class xr {
    public final Object a;
    public final long b;

    public xr(Object obj, long j) {
        this.a = obj;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xr)) {
            return false;
        }
        xr xrVar = (xr) obj;
        return Intrinsics.areEqual(this.a, xrVar.a) && this.b == xrVar.b;
    }

    public final int hashCode() {
        Object obj = this.a;
        return Long.hashCode(this.b) + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "Entry(video=" + this.a + ", time=" + this.b + ")";
    }
}
