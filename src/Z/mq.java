package Z;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class mq implements Function0 {
    public final  WeakReference a;
    public final  Method b;
    public final  Aweme c;
    public final  Method d;

    public mq(WeakReference weakReference, Method method, Aweme aweme, Method method2) {
        this.a = weakReference;
        this.b = method;
        this.c = aweme;
        this.d = method2;
    }

    public final Object invoke() {
        try {
            Object obj = this.a.get();
            return Boolean.valueOf(obj != null && this.b.invoke(obj, null) == this.c && Intrinsics.areEqual(this.d.invoke(obj, null), Boolean.TRUE));
        } catch (ReflectiveOperationException sneaky) {
            throw SneakyThrow.sneakyThrow(sneaky);
        }
    }
}
