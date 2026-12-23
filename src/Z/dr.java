package Z;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class dr {
    public final String a;
    public final long b;

    public dr(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dr)) {
            return false;
        }
        dr drVar = (dr) obj;
        return Intrinsics.areEqual(this.a, drVar.a) && this.b == drVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str = this.a;
        return qp.a("Mbu/uQTXPkfwHXVAWdGtgT/IPY+OP2VqcA/xLKrNWoM=", "gH6SmTy1jGseVLkv", "aes", new StringBuilder(), str).append(", index=").append(this.b).append(")").toString();
    }
}
