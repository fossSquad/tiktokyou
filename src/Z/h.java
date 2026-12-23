package Z;

import android.view.View;
import com.windukk.hook.HookMethod;

public class h extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) throws Throwable {
        m a;
        View view = (View) hookMethodParam.args[0];
        if (view == null) {
            return;
        }
        n.a(view.getContext());
        if (n.g == 0 || (a = n.a(view, true)) == null) {
            return;
        }
        a.i = true;
        n.c(a, false);
        n.b(a, true);
        n.a(a, 300L, false);
        n.a(a, 1000L, false);
    }
}
