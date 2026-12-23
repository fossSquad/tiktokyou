package Z;
import java.util.concurrent.TimeUnit;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.functions.Function2;

public abstract class tr {
    public static final Unit a(long j, final Function0 function0) {
        ur.r.schedule(new Runnable() {
            @Override
            public final void run() {
                tr.b(function0);
            }
        }, j, TimeUnit.MILLISECONDS);
        return Unit.INSTANCE;
    }

    public static final void b(Function0 function0) {
        function0.invoke();
    }

    public static final boolean c(ni.shikatu.kotlin.jvm.functions.Function0 r7) {

        throw new UnsupportedOperationException("Method not decompiled: Z.tr.c(ni.shikatu.kotlin.jvm.functions.Function0):boolean");
    }

    public static void a(final Function0 function0) {
        new tq(new Function2() {
            public final Object invoke(Object obj, Object obj2) {
                return tr.a(((Long) obj).longValue(), (Function0) obj2);
            }
        }, function0, new Function0() {
            public final Object invoke() {
                return Boolean.valueOf(tr.c(function0));
            }
        }, new Function1() {
            public final Object invoke(Object obj) {
                return tr.a(((Boolean) obj).booleanValue());
            }
        }).a(0);
    }

    public static final Unit a(boolean z) {
        return Unit.INSTANCE;
    }
}
