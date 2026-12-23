package Z;

public final class cp implements com.windukk.mod.utils.a {
    public final  ep a;

    public cp(ep epVar) {
        this.a = epVar;
    }

    @Override
    public final int a(int i) {
        return this.a.b(i);
    }

    @Override
    public final void start() {
        ep epVar = this.a;
        if (epVar.h <= epVar.g) {
            return;
        }
        epVar.a();
        epVar.j = true;
    }

    @Override
    public final void a(float f) {
        this.a.a(f);
    }
}
