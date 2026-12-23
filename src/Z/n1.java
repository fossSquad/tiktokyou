package Z;

import com.windukk.hook.HookMethod;

public class n1 extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        ThreadLocal threadLocal = v1.v;
        int max = Math.max(0, ((Integer) threadLocal.get()).intValue() - 1);
        if (max == 0) {
            v1.u.remove();
            threadLocal.remove();
        } else {
            threadLocal.set(Integer.valueOf(max));
        }
    }

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        ThreadLocal threadLocal = v1.v;
        threadLocal.set(Integer.valueOf(((Integer) threadLocal.get()).intValue() + 1));
        ae a = v1.a(hookMethodParam.thisObject);
        if (a != null) {
            v1.u.set(a);
        }
    }
}
