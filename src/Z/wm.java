package Z;

import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class wm {
    public final String a;
    public final String b;

    public wm(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wm)) {
            return false;
        }
        wm wmVar = (wm) obj;
        return Intrinsics.areEqual(this.a, wmVar.a) && Intrinsics.areEqual(this.b, wmVar.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str = this.a;
        return new StringBuilder().append("RemovalTarget(id=").append(str).append(", repostId=").append(this.b).append(")").toString();
    }
}
