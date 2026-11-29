package Z;

import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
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
