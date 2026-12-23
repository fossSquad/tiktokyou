package Z;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.internal.FunctionReferenceImpl;

public final  class d3 extends FunctionReferenceImpl implements Function0 {
    public d3(vp vpVar) {
        super(0, vpVar, vp.class, "openChat", "openChat()V", 0);
    }

    public final Object invoke() {
        ((vp) ((FunctionReferenceImpl) this).receiver).b();
        return Unit.INSTANCE;
    }
}
