package Z;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.text.StringsKt;

public final class e0 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final boolean e;

    public e0(int i, String str, String str2, String str3, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = z;
    }

    public final String a() {
        String str = this.b;
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.areEqual(this.a, e0Var.a) && Intrinsics.areEqual(this.b, e0Var.b) && Intrinsics.areEqual(this.c, e0Var.c) && this.d == e0Var.d && this.e == e0Var.e;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return Boolean.hashCode(this.e) + ((Integer.hashCode(this.d) + ((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        int i = this.d;
        return qp.a("cFC85FiXOQaha547sTgwJgp+QAp6ruYJj7ZgzNKmRg8=", "9kxz3WX3wdGcrjm6", "aes", qp.a("9ca4bgeBWs8l39+A3cyT+nXPU5pHkyqoprXI1xmAw8g=", "2c36eMDMuMzxKds1", "aes", qp.a("JUIOmAFNQhK5Jgv4On7sf8FnEOlNWH2DOo2CciipfqJOav/jY+O2MjM4B4KsUInH", "ptDDzIW5461tjfV9", "aes", new StringBuilder(), str), str2), str3).append(", streakDays=").append(i).append(", isGroup=").append(this.e).append(")").toString();
    }
}
