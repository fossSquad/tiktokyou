package Z;

import android.graphics.Typeface;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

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
