package Z;

import android.graphics.Typeface;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class gk {
    public final Typeface a;
    public final Typeface b;
    public final Typeface c;

    public gk(Typeface typeface, Typeface typeface2, Typeface typeface3) {
        this.a = typeface;
        this.b = typeface2;
        this.c = typeface3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gk)) {
            return false;
        }
        gk gkVar = (gk) obj;
        return Intrinsics.areEqual(this.a, gkVar.a) && Intrinsics.areEqual(this.b, gkVar.b) && Intrinsics.areEqual(this.c, gkVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Fonts(medium=" + this.a + ", semibold=" + this.b + ", bold=" + this.c + ")";
    }
}
