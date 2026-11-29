package Z;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class sm {
    public final String a;
    public final String b;

    public sm(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sm)) {
            return false;
        }
        sm smVar = (sm) obj;
        return Intrinsics.areEqual(this.a, smVar.a) && Intrinsics.areEqual(this.b, smVar.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str = this.a;
        return io.a("BKgnVoYX2bIJTMu1UC1sJVuTm5bCl3+ufHHUQvBUE90=", "IoNZnlLsEcfzPaIA", "aes", io.a("DNtC2vl4toZ15isnN21zm7fgL+1+34q8QFk2Pxd+KuI=", "8sZpknyInm5CvOXH", "aes", new StringBuilder(), str), this.b).append(")").toString();
    }
}
