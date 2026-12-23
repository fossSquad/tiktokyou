package Z;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.FunctionReferenceImpl;

public final  class en extends FunctionReferenceImpl implements Function1 {
    public static final en a = new en();

    public en() {
        super(1, tm.class, "target", "target()Lcom/windukk/mod/hooks/ProfileCleanupHost$RemovalTarget;", 0);
    }

    public final Object invoke(Object obj) {
        tm tmVar = (tm) obj;
        return new wm(tmVar.a, tmVar.f);
    }
}
