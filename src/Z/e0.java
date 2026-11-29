package Z;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.text.StringsKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class e0 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;

    public e0(String str, String str2, String str3, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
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
        return Intrinsics.areEqual(this.a, e0Var.a) && Intrinsics.areEqual(this.b, e0Var.b) && Intrinsics.areEqual(this.c, e0Var.c) && this.d == e0Var.d;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return Integer.hashCode(this.d) + ((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        return io.a("9rtCzID0hxLtp5xnaT6EQ+JduYV70rb7yL2CkfP8d6M=", "gimXagxIbJu7oUmp", "aes", io.a("sZS56JNmjBYCvJWJc+VW/11b1OdJ5/AzzUaTu4CcLc8=", "isrDiqFItxfTqwWY", "aes", io.a("ByLg+6rytn3LPxcEn5kvJG0oPlSv1QWW1CBOyZYr+OPUxGQFlQr+TB84/5wHmfLO", "Pm3b0tLdZoFfBPSe", "aes", new StringBuilder(), str), str2), str3).append(", streakDays=").append(this.d).append(")").toString();
    }
}
