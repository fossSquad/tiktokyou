package Z;

import android.view.View;
import com.windukk.hook.HookMethod;
import java.util.Map;

public class gg extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        View view;
        try {
            Object[] objArr = hookMethodParam.args;
            Map map = kg.a;
            if (objArr != null) {
                for (Object obj : objArr) {
                    if (obj instanceof View) {
                        view = (View) obj;
                        break;
                    }
                }
            }
            view = null;
            if (view != null) {
                kg.a(hookMethodParam.thisObject, view);
            }
        } catch (Throwable th) {
            String decrypt = "Story digg count view failed";
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }
}
