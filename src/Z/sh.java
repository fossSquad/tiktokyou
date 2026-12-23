package Z;

import android.content.res.ColorStateList;
import com.windukk.hook.HookMethod;

public class sh extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        ColorStateList colorStateList;
        ColorStateList a;
        if (ac.a().g()) {
            Object obj = hookMethodParam.args[0];
            if (obj instanceof Integer) {
                int intValue = ((Integer) obj).intValue();
                int a2 = zh.a(intValue);
                if (a2 != intValue) {
                    hookMethodParam.args[0] = Integer.valueOf(a2);
                    return;
                }
                return;
            }
            if (!(obj instanceof ColorStateList) || (a = zh.a((colorStateList = (ColorStateList) obj))) == colorStateList) {
                return;
            }
            hookMethodParam.args[0] = a;
        }
    }
}
