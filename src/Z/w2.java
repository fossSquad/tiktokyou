package Z;

import android.view.View;
import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class w2 extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        ThreadLocal threadLocal = z2.a;
        threadLocal.get();
        y2 y2Var = (y2) threadLocal.get();
        if (y2Var == null) {
            return;
        }
        Object[] objArr = hookMethodParam.args;
        try {
            z2.a((View) hookMethodParam.thisObject, (objArr == null || objArr.length <= 0) ? null : objArr[0], y2Var);
        } catch (Throwable th) {
            String decrypt = "Exception during addButton";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }
}
