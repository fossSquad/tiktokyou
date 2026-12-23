package Z;

import android.view.View;
import android.view.ViewGroup;
import com.windukk.hook.HookMethod;

public class i extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) throws Throwable {
        View view = (View) hookMethodParam.thisObject;
        n.a(view.getContext());
        int id = view.getId();
        int i = n.j;
        if (i != -1 && id == i) {
            if (n.a(view, n.b(view.getContext()), false) != null) {
                n.b(view);
                return;
            }
            return;
        }
        if (id == -1 || id == 0) {
            return;
        }
        for (int i2 = 0; i2 < n.g; i2++) {
            if (n.f[i2] == id) {
                m a = n.a(view, false);
                if (a == null || !a.n) {
                    return;
                }
                if ((id != -1 && id != 0 && (id == n.h || id == n.i)) || n.c(view)) {
                    a.g = true;
                    if (view instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) view;
                        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                            n.b(viewGroup.getChildAt(i3), a);
                        }
                        return;
                    }
                    return;
                }
                n.a(view, a);
                n.a(view, a, false);
                return;
            }
        }
    }
}
