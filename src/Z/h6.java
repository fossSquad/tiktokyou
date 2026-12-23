package Z;

import android.graphics.Typeface;
import com.windukk.hook.HookMethod;
import com.windukk.mod.hooks.MandatoryLoginHooks;

public class h6 extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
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
            Typeface typeface = (Typeface) hookMethodParam.args[0];
            Typeface a = MandatoryLoginHooks.a(typeface != null ? typeface.getStyle() : 0, f);
            if (a != null) {
                hookMethodParam.args[0] = a;
            }
            threadLocal.set(Boolean.FALSE);
        } catch (Throwable th) {
            MandatoryLoginHooks.d.set(Boolean.FALSE);
            throw th;
        }
    }
}
