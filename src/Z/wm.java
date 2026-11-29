package Z;

import ni.shikatu.kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class wm {
    public final String a;
    public final String b;

    public wm(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wm)) {
            return false;
        }
        wm wmVar = (wm) obj;
        return Intrinsics.areEqual(this.a, wmVar.a) && Intrinsics.areEqual(this.b, wmVar.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str = this.a;
        return io.a("CC2hw9iOS5/z8tWx6EN9Qow0OxVGSnZb6zB3gf8rGVI=", "w90l7V1Avj5b0L0D", "aes", io.a("Nk3Vm50Z5MGBzsK75G+IWQLb0IOWpjh+RkXU/5OVC7cJ/ysh7m39JL7R7g3O4LS9", "I0eDcoimLIKC0pbY", "aes", new StringBuilder(), str), this.b).append(")").toString();
    }
}
