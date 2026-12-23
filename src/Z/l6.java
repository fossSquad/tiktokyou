package Z;

import android.graphics.Typeface;
import com.windukk.hook.HookMethod;
import com.windukk.mod.hooks.MandatoryLoginHooks;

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
