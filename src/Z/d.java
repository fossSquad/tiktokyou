package Z;

import android.view.View;
import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class d extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object[] objArr;
        if (n.j == -1 || (objArr = hookMethodParam.args) == null || objArr.length == 0) {
            return;
        }
        Object obj = hookMethodParam.thisObject;
        if ((obj instanceof View) && ((View) obj).getId() == n.j && y5.a().g) {
            Object obj2 = hookMethodParam.args[0];
            if (!(obj2 instanceof Integer) || ((Integer) obj2).intValue() == 0) {
                return;
            }
            hookMethodParam.args[0] = 0;
        }
    }
}
