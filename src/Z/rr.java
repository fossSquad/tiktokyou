package Z;

import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.internal.FunctionReferenceImpl;

public final  class rr extends FunctionReferenceImpl implements Function0 {
    public rr() {
        super(0, sq.a, sq.class, "account", "account()Ljava/lang/String;", 0);
    }

    public final Object invoke() {
        try {
            ((sq) ((FunctionReferenceImpl) this).receiver).getClass();
            return sq.a();
        } catch (ReflectiveOperationException sneaky) {
            throw SneakyThrow.sneakyThrow(sneaky);
        }
    }
}
