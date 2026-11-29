package Z;

import android.view.View;
import android.view.ViewGroup;
import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class f extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) throws Throwable {
        View view = (View) hookMethodParam.thisObject;
        n.a(view.getContext());
        int id = view.getId();
        int i = n.j;
        if (i != -1 && id == i) {
            n.b(view);
            return;
        }
        if (id == -1 || id == 0) {
            return;
        }
        for (int i2 = 0; i2 < n.g; i2++) {
            if (n.f[i2] == id) {
                m d = n.d(view);
                if (d == null) {
                    return;
                }
                if ((id != -1 && id != 0 && (id == n.h || id == n.i)) || n.c(view)) {
                    d.g = true;
                    if (view instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) view;
                        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                            n.b(viewGroup.getChildAt(i3), d);
                        }
                        return;
                    }
                    return;
                }
                n.a(view, d);
                if (d.h) {
                    n.a(view, d, false);
                    return;
                }
                return;
            }
        }
    }
}
