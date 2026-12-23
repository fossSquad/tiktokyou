package Z;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.internal.FunctionReferenceImpl;

public final  class c3 extends FunctionReferenceImpl implements Function0 {
    public c3(vp vpVar) {
        super(0, vpVar, vp.class, "showSenders", "showSenders()V", 0);
    }

    public final Object invoke() {
        ((vp) ((FunctionReferenceImpl) this).receiver).d();
        return Unit.INSTANCE;
    }
}
