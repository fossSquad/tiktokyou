package c;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f27a;

    /* renamed from: b, reason: collision with root package name */
    public final long f28b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29c;
    public final String d;

    public c(long j, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "tiktok");
        Intrinsics.checkNotNullParameter(str2, "variant");
        this.f27a = 1797959742;
        this.f28b = j;
        this.f29c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f27a == cVar.f27a && this.f28b == cVar.f28b && Intrinsics.areEqual(this.f29c, cVar.f29c) && Intrinsics.areEqual(this.d, cVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.f29c.hashCode() + ((Long.hashCode(this.f28b) + (Integer.hashCode(this.f27a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ConfigTarget(stable=" + this.f27a + ", dynamic=" + this.f28b + ", tiktok=" + this.f29c + ", variant=" + this.d + ")";
    }
}
