package Z;
import com.windukk.hook.HookMethod;

public class qc extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        try {
            Object invoke = yc.b.invoke(null, null);
            if (invoke == null) {
                return;
            }
            if (yc.c == null) {
                yc.c = se.a(invoke.getClass(), "getInt", String.class, Integer.TYPE);
            }
            Integer num = (Integer) yc.d.invoke(null, null);
            num.intValue();
            Integer num2 = (Integer) yc.c.invoke(invoke, "keva_cache_count", num);
            num2.intValue();
            hookMethodParam.setResult(num2);
        } catch (Throwable th) {
            String decrypt = "Cache-count restore (runtime) error: ";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }
}
