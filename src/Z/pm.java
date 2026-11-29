package Z;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class pm {
    public final int a;
    public final String b;

    public pm(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pm)) {
            return false;
        }
        pm pmVar = (pm) obj;
        return this.a == pmVar.a && Intrinsics.areEqual(this.b, pmVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        int i = this.a;
        return io.a("sCey/l5OGz7ho15EZoPJjlNZgH1Uthtd6nt4OyHzefY=", "X3wqXJ4khMDokybr", "aes", new StringBuilder().append("Tab(index=").append(i), this.b).append(")").toString();
    }
}
