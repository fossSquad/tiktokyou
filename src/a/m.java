package a;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final b f21a;

    /* renamed from: b, reason: collision with root package name */
    public volatile c.b f22b;

    public m(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "boot");
        this.f21a = bVar;
        this.f22b = bVar.f5a;
    }

    public final void a(c.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "document");
        Intrinsics.checkNotNullParameter(bVar, "document");
        if (!this.f21a.f7c) {
            long j = bVar.f25b;
            c.b bVar2 = this.f22b;
            if (j > (bVar2 != null ? bVar2.f25b : 0L)) {
                this.f22b = bVar;
                return;
            }
        }
        throw new IllegalStateException("Check failed.");
    }
}
