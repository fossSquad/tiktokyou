package Z;

import android.app.Activity;
import com.windukk.hook.HookMethod;

public class d extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object[] objArr = hookMethodParam.args;
        if (objArr == null || objArr.length <= 0) {
            return;
        }
        Object obj = objArr[0];
        if (obj instanceof Activity) {
            n.m.put((Activity) obj, hookMethodParam.thisObject);
            n.a(false);
        }
    }
}
