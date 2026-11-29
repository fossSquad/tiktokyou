package Z;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class k0 implements l0 {
    public final String a;

    public k0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k0) && Intrinsics.areEqual(this.a, ((k0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return io.a("wsNQgoqT+rVRS0zDRD2zeOUrON/QPsUtGALluvquAS9bKGVK2rFh6CQu21VblxVN", "4VCax47cRehHN7gf", "aes", new StringBuilder(), this.a).append(")").toString();
    }
}
