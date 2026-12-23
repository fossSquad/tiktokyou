package Z;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import com.windukk.hook.HookMethod;

public class f extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object[] objArr;
        Activity activity;
        Context baseContext;
        if (n.j == -1 || (objArr = hookMethodParam.args) == null || objArr.length == 0) {
            return;
        }
        Object obj = hookMethodParam.thisObject;
        if (obj instanceof View) {
            View view = (View) obj;
            if (view.getId() == n.j && y5.a().g) {
                Context context = view.getContext();
                int i = 0;
                while (i < 12 && context != null) {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    } else {
                        if (!(context instanceof ContextWrapper) || (baseContext = ((ContextWrapper) context).getBaseContext()) == context) {
                            break;
                        }
                        i++;
                        context = baseContext;
                    }
                }
                activity = null;
                if (n.a(view, activity, true) == null) {
                    return;
                }
                Object obj2 = hookMethodParam.args[0];
                if (!(obj2 instanceof Integer) || ((Integer) obj2).intValue() == 0) {
                    return;
                }
                hookMethodParam.args[0] = 0;
            }
        }
    }
}
