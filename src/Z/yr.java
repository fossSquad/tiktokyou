package Z;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class yr {
    public final String a;
    public final String b;
    public final String c;

    public yr(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yr)) {
            return false;
        }
        yr yrVar = (yr) obj;
        return Intrinsics.areEqual(this.a, yrVar.a) && Intrinsics.areEqual(this.b, yrVar.b) && Intrinsics.areEqual(this.c, yrVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        return new StringBuilder().append("Key(uid=").append(str).append(", message=").append(str2).append(", video=").append(this.c).append(")").toString();
    }
}
