package Z;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class tm {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final boolean e;
    public final String f;
    public final UrlModel g;

    public tm(String str, String str2, String str3, long j, boolean z, String str4, UrlModel urlModel) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = z;
        this.f = str4;
        this.g = urlModel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tm)) {
            return false;
        }
        tm tmVar = (tm) obj;
        return Intrinsics.areEqual(this.a, tmVar.a) && Intrinsics.areEqual(this.b, tmVar.b) && Intrinsics.areEqual(this.c, tmVar.c) && this.d == tmVar.d && this.e == tmVar.e && Intrinsics.areEqual(this.f, tmVar.f) && Intrinsics.areEqual(this.g, tmVar.g);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int hashCode3 = (Boolean.hashCode(this.e) + ((Long.hashCode(this.d) + ((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31)) * 31;
        String str3 = this.f;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UrlModel urlModel = this.g;
        return hashCode4 + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        long j = this.d;
        boolean z = this.e;
        String str4 = this.f;
        return io.a("YOfSfHF9GGp2xJeDxDy0vVI2rLSI3e9Fr080FkrNVKE=", "tQe9vogA3Fbg0NBp", "aes", io.a("RCM3sBKnnaLF4FaBAOPxh0uh26QpQ9WBkr/uHJzKh5o=", "acZiceVkAADYSagb", "aes", io.a("z50kqVGQJJm7AsvEoN31pg0oVWY67D2yHXk9pvbwtfA=", "kcCX67oUsu7GCK1m", "aes", io.a("8OjBSSGpJkHzBjZH85rjRTfWbgYJuh022oTR1KlmqN4=", "fOFhzSRaQBlkjInW", "aes", new StringBuilder(), str), str2), str3).append(", publishedAt=").append(j).append(", isPrivate=").append(z), str4).append(", cover=").append(this.g).append(")").toString();
    }
}
