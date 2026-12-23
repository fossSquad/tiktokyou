package Z;

import android.view.View;
import com.windukk.hook.HookMethod;
import java.util.WeakHashMap;

public class i extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) throws Throwable {
        m mVar;
        View view = (View) hookMethodParam.thisObject;
        n.a(view.getContext());
        int id = view.getId();
        int i = n.j;
        boolean z = (i == -1 || i == 0 || id != i) ? false : true;
        if (!z) {
            if (id != -1 && id != 0) {
                for (int i2 = 0; i2 < n.g; i2++) {
                    if (n.f[i2] != id) {
                    }
                }
            }
            WeakHashMap weakHashMap = n.d;
            if (weakHashMap.isEmpty()) {
                return;
            }
            Object parent = view.getParent();
            if (!(parent instanceof View) || (mVar = (m) weakHashMap.get((View) parent)) == null) {
                return;
            }
            mVar.c();
            return;
        }
        m a = n.a(view, false);
        if (a == null) {
            return;
        }
        if (z) {
            n.b(view);
        }
        if (n.d()) {
            a.c();
        }
    }
}
