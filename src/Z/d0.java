package Z;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class d0 {
    public final String a;
    public final String b;
    public final Object c;

    public d0(Object obj, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Intrinsics.areEqual(this.a, d0Var.a) && Intrinsics.areEqual(this.b, d0Var.b) && Intrinsics.areEqual(this.c, d0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        return io.a("UsoHIGgPgxiv/vduaDdZoYThiHn09VF+NNkdL5oSCLky+RmZBV7KsSX18u4wmw2k", "HcEqkFMo01gASCju", "aes", io.a("Ykkp5NqsFzVgdyz4xUcd/mneEM8zsYSTQ/4M9TSzrqRUNoOLGbfYONW0dISP/lWF", "Ru6uJBSW6kCeHgQA", "aes", new StringBuilder(), str), str2).append(", streakData=").append(this.c).append(")").toString();
    }
}
