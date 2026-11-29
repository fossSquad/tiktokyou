package Z;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class m0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;

    public m0(String str, String str2, String str3, String str4, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return Intrinsics.areEqual(this.a, m0Var.a) && Intrinsics.areEqual(this.b, m0Var.b) && Intrinsics.areEqual(this.c, m0Var.c) && Intrinsics.areEqual(this.d, m0Var.d) && this.e == m0Var.e;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return Boolean.hashCode(this.e) + ((hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        String str4 = this.d;
        return io.a("kXhL9XCbVwbEYXE07kr9VJpQmPNQ26GIlBmkTjaHKiI=", "aKTnr69YWhqdYlDT", "aes", io.a("NMwG+CRVD1bYKyBGCVSqfRf3kAcBL+5hTkVfImwkwf0=", "efuRUfbnMLRyA4xW", "aes", io.a("1Mq0hwzPQIEYKQTMJrr3MIK+a/DVIpR8ArRDJkySi0Y=", "FUiKCNnrKlM6ETVo", "aes", io.a("4wCxgiZGubi55IniUVJvQ9NCXvJxWD2doL+y65JalIzOkMJAhRzUqdIe4nOTvd+Hz4ReNQg29IrN11+scmBv9g==", "67Zl93aNoyVa3fYR", "aes", new StringBuilder(), str), str2), str3), str4).append(", isDefault=").append(this.e).append(")").toString();
    }
}
