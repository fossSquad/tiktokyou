package a;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final c.b f5a;

    /* renamed from: b, reason: collision with root package name */
    public final c.b f6b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f7c;
    public final boolean d;

    public b(c.b bVar, c.b bVar2, boolean z, boolean z2) {
        this.f5a = bVar;
        this.f6b = bVar2;
        this.f7c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.f5a, bVar.f5a) && Intrinsics.areEqual(this.f6b, bVar.f6b) && this.f7c == bVar.f7c && this.d == bVar.d;
    }

    public final int hashCode() {
        c.b bVar = this.f5a;
        int hashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
        c.b bVar2 = this.f6b;
        return Boolean.hashCode(this.d) + ((Boolean.hashCode(this.f7c) + ((hashCode + (bVar2 != null ? bVar2.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "ConfigRecovery(active=" + this.f5a + ", pending=" + this.f6b + ", hold=" + this.f7c + ", trial=" + this.d + ")";
    }
}
