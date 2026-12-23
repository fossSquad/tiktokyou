package Z;
import java.util.List;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.FunctionReferenceImpl;

public final  class sr extends FunctionReferenceImpl implements Function1 {
    public sr() {
        super(1, sq.a, sq.class, "posts", "posts(Ljava/util/List;)Ljava/util/Map;", 0);
    }

    public final Object invoke(Object obj) {
        ((sq) ((FunctionReferenceImpl) this).receiver).getClass();
        return sq.a((List) obj);
    }
}
