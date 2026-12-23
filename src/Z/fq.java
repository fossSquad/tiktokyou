package Z;
import com.windukk.mod.hooks.DmFeedHooks;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.internal.FunctionReferenceImpl;

public final  class fq extends FunctionReferenceImpl implements Function0 {
    public fq(Object obj) {
        super(0, obj, DmFeedHooks.class, "updateTab", "updateTab()V", 0);
    }

    public final Object invoke() {
        DmFeedHooks rqVar = (DmFeedHooks) ((FunctionReferenceImpl) this).receiver;
        DmFeedHooks rqVar2 = DmFeedHooks.a;
        rqVar.getClass();
        DmFeedHooks.q();
        return Unit.INSTANCE;
    }
}
