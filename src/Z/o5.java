package Z;

import com.windukk.hook.HookMethod;
import com.windukk.mod.hooks.FontHooks;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class o5 extends HookMethod {
    final  boolean a;

    public o5(boolean z) {
        this.a = z;
    }

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        boolean z;
        if (hookMethodParam.args[0] instanceof List) {
            if (this.a) {
                FontHooks.b(hookMethodParam.thisObject);
            }
            if (this.a) {
                z = FontHooks.a(hookMethodParam.thisObject);
            } else {
                Object obj = hookMethodParam.thisObject;
                if (obj == null) {
                    Map map = FontHooks.a;
                    z = false;
                } else {
                    Boolean bool = (Boolean) FontHooks.a.get(obj);
                    z = bool != null && bool.booleanValue();
                }
            }
            Object[] objArr = hookMethodParam.args;
            objArr[0] = m5.a((List) objArr[0], z);
        }
    }
}
