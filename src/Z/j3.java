package Z;
import java.util.concurrent.atomic.AtomicLong;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final  class j3 extends FunctionReferenceImpl implements Function0 {
    public j3(u3 u3Var) {
        super(0, u3Var, u3.class, "onSuccess", "onSuccess()V", 0);
    }

    public final Object invoke() {
        u3 u3Var = (u3) ((FunctionReferenceImpl) this).receiver;
        u3Var.getClass();
        AtomicLong atomicLong = r4.a;
        r4.a(u3Var.a);
        return Unit.INSTANCE;
    }
}
