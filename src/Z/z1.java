package Z;
import com.windukk.mod.hooks.BrowserHooks;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlinx.serialization.internal.PluginExceptionsKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class z1 {
    public final String a;
    public final boolean b;
    public final String c;
    public final String d;
    public final Boolean e;
    public final String f;
    public final String g;

    public z1(int i, String str, boolean z, String str2, String str3, Boolean bool, String str4, String str5) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, BrowserHooks.b);
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = false;
        } else {
            this.b = z;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = bool;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) obj;
        return Intrinsics.areEqual(this.a, z1Var.a) && this.b == z1Var.b && Intrinsics.areEqual(this.c, z1Var.c) && Intrinsics.areEqual(this.d, z1Var.d) && Intrinsics.areEqual(this.e, z1Var.e) && Intrinsics.areEqual(this.f, z1Var.f) && Intrinsics.areEqual(this.g, z1Var.g);
    }

    public final int hashCode() {
        int hashCode = (Boolean.hashCode(this.b) + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.e;
        int hashCode4 = (hashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.f;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        return hashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.a;
        boolean z = this.b;
        String str2 = this.c;
        String str3 = this.d;
        Boolean bool = this.e;
        String str4 = this.f;
        return io.a("tmoFoJOFgm60he+pWHb2U2fDBQIwkxG3HGAoGknMuBs=", "C4B3VYWjpUSPrVPh", "aes", io.a("XneXMyf8swqg0mcVKmnOry20lvyqOS40UhDr566We18=", "zl0vTggxjXu0wnfN", "aes", io.a("z5DL2f1/c9cXje4Ni2I4KG2j2rQLXrd6XlmvAkm0Wdo=", "gmeXrdux1alWjoN8", "aes", io.a("zEE/SZdUky4rzxeHW77qkz38ihXqhywu+5AHwQsYQ/k=", "kB61DbOC891waU8o", "aes", io.a("k0Z+tnUL0Aem051mCr2AYzXgRGw5zLm2SkdSXcNXew0C+Op2ue+qhTA5L9YJqUCA", "dtqLszTAmmK5bRAo", "aes", new StringBuilder(), str).append(", isDeveloper=").append(z), str2), str3).append(", tinted=").append(bool), str4), this.g).append(")").toString();
    }
}
