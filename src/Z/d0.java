package Z;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class d0 {
    public final String a;
    public final String b;
    public final Object c;
    public final boolean d;
    public final String e;

    public d0(String str, String str2, Object obj, boolean z, String str3) {
        this.a = str;
        this.b = str2;
        this.c = obj;
        this.d = z;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Intrinsics.areEqual(this.a, d0Var.a) && Intrinsics.areEqual(this.b, d0Var.b) && Intrinsics.areEqual(this.c, d0Var.c) && this.d == d0Var.d && Intrinsics.areEqual(this.e, d0Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((Boolean.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        Object obj = this.c;
        boolean z = this.d;
        return qp.a("2Ecjmha2pxpSPw332VkU8LVTOyq6mqyX4Z6MfyruPk8=", "a9AI70C3NpeCSC0J", "aes", qp.a("AAYeYQDdo90OBV0YllbgdM9Hfj+3FnC+GYdEw0PLT8S1xKA6byKxHT28ak0RWAx/", "51Cd0ZknMdq0pfGm", "aes", qp.a("y43wRQj9GPBxsNy2TwbvvyjQyZNtFTaxVupuUwKNNHesKql8kw1xglWenD9KlTAT", "iYjys5k7vMdRfk5q", "aes", new StringBuilder(), str), str2).append(", streakData=").append(obj).append(", isGroup=").append(z), this.e).append(")").toString();
    }
}
