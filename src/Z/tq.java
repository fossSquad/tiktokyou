package Z;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.ArraysKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.functions.Function2;

public final class tq {
    public final Function2 a;
    public final Function0 b;
    public final Function0 c;
    public final Function1 d;
    public final long[] e;

    public tq(Function2 function2, Function0 function0, Function0 function02, Function1 function1) {
        this.a = function2;
        this.b = function0;
        this.c = function02;
        this.d = function1;
        this.e = new long[]{0, 300, 600, 1000, 1500, 2000, 3000};
    }

    public final void a(final int i) {
        this.a.invoke(Long.valueOf(this.e[i]), new Function0() {
            public final Object invoke() {
                return tq.a(tq.this, i);
            }
        });
    }

    public static final Unit a(tq tqVar, int i) {
        if (!((Boolean) tqVar.b.invoke()).booleanValue()) {
            return Unit.INSTANCE;
        }
        Boolean bool = (Boolean) tqVar.c.invoke();
        boolean booleanValue = bool.booleanValue();
        if (!((Boolean) tqVar.b.invoke()).booleanValue()) {
            return Unit.INSTANCE;
        }
        if (!booleanValue && i != ArraysKt.getLastIndex(tqVar.e)) {
            tqVar.a(i + 1);
        } else {
            tqVar.d.invoke(bool);
        }
        return Unit.INSTANCE;
    }
}
