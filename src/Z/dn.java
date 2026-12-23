package Z;
import java.util.List;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.FunctionReferenceImpl;

public final  class dn extends FunctionReferenceImpl implements Function1 {
    public dn(fn fnVar) {
        super(1, fnVar, fn.class, "showConfirmation", "showConfirmation(Ljava/util/List;)V", 0);
    }

    public final Object invoke(Object obj) {
        ((fn) ((FunctionReferenceImpl) this).receiver).a((List) obj);
        return Unit.INSTANCE;
    }
}
