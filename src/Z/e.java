package Z;

import android.view.View;
import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class e extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) throws Throwable {
        m d;
        View view = (View) hookMethodParam.args[0];
        n.a(view.getContext());
        if (n.g == 0 || (d = n.d(view)) == null) {
            return;
        }
        d.i = true;
        n.b(d, true);
        n.a(d, 300L, false);
        n.a(d, 1000L, false);
    }
}
