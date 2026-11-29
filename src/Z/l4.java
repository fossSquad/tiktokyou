package Z;
import java.util.concurrent.atomic.AtomicBoolean;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.internal.FunctionReferenceImpl;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final  class l4 extends FunctionReferenceImpl implements Function0 {
    public final  AtomicBoolean a;
    public final  fc b;
    public final  p3 c;

    public l4(AtomicBoolean atomicBoolean, fc fcVar, p3 p3Var) {
        super(0, Intrinsics.Kotlin.class, "unavailable", "showNow$lambda$0$unavailable(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/windukk/mod/utils/ModSheet;Lcom/windukk/mod/hooks/download/DownloadQualityBottomSheet$Callback;)V", 0);
        this.a = atomicBoolean;
        this.b = fcVar;
        this.c = p3Var;
    }

    public final Object invoke() {
        m4.a(this.a, this.b, this.c);
        return Unit.INSTANCE;
    }
}
