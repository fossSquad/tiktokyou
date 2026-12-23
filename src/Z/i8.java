package Z;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.reflect.Method;
import ni.shikatu.kotlin.jvm.functions.Function0;

public final class i8 implements Function0 {
    public final  Method a;
    public final  Object b;

    public i8(Method method, Object obj) {
        this.a = method;
        this.b = obj;
    }

    public final Object invoke() {
        try {
            Object invoke = this.a.invoke(this.b, null);
            if (invoke instanceof Aweme) {
                return (Aweme) invoke;
            }
            return null;
        } catch (ReflectiveOperationException sneaky) {
            throw SneakyThrow.sneakyThrow(sneaky);
        }
    }
}
