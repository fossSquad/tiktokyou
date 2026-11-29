package Z;

import android.graphics.Typeface;
import com.windukk.hook.HookMethod;
import com.windukk.mod.hooks.MandatoryLoginHooks;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class l6 extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        ThreadLocal threadLocal = MandatoryLoginHooks.d;
        if (((Boolean) threadLocal.get()).booleanValue()) {
            return;
        }
        ac.a().getClass();
        String f = ac.f();
        if ("default".equals(f)) {
            return;
        }
        threadLocal.set(Boolean.TRUE);
        try {
            int i = 1;
            int intValue = ((Integer) hookMethodParam.args[1]).intValue();
            boolean booleanValue = ((Boolean) hookMethodParam.args[2]).booleanValue();
            if (intValue >= 600 && booleanValue) {
                i = 3;
            } else if (intValue < 600) {
                i = booleanValue ? 2 : 0;
            }
            Typeface a = MandatoryLoginHooks.a(i, f);
            if (a != null) {
                hookMethodParam.setResult(a);
            }
            threadLocal.set(Boolean.FALSE);
        } catch (Throwable th) {
            MandatoryLoginHooks.d.set(Boolean.FALSE);
            throw th;
        }
    }
}
