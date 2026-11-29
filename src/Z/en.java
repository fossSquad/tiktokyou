package Z;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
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
