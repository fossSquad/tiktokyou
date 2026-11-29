package Z;

import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class o1 extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        ae aeVar = (ae) v1.u.get();
        if (aeVar != null) {
            Object result = hookMethodParam.getResult();
            if (result instanceof String) {
                String str = (String) result;
                if (v1.a(aeVar, str)) {
                    hookMethodParam.setResult(v1.a(aeVar.a, str));
                }
            }
        }
    }
}
