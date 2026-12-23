package Z;

import java.lang.reflect.Method;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.jvm.functions.Function0;

public final class gq implements Function0 {
    public final  Method a;
    public final  Object b;

    public gq(Method method, Object obj) {
        this.a = method;
        this.b = obj;
    }

    public final Object invoke() {
        this.a.invoke(this.b, null);
        return Unit.INSTANCE;
    }
}
