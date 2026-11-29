package Z;
import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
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
