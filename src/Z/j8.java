package Z;

import java.lang.reflect.Method;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class j8 implements Function0 {
    public final  Method a;
    public final  Object b;
    public final  Method c;

    public j8(Method method, Object obj, Method method2) {
        this.a = method;
        this.b = obj;
        this.c = method2;
    }

    public final Object invoke() {
        try {
            Object invoke = this.a.invoke(this.b, null);
            boolean z = false;
            if (invoke != null && Intrinsics.areEqual(this.c.invoke(invoke, null), 0)) {
                z = true;
            }
            return Boolean.valueOf(z);
        } catch (ReflectiveOperationException sneaky) {
            throw SneakyThrow.sneakyThrow(sneaky);
        }
    }
}
