package Z;

import android.content.res.ColorStateList;
import com.windukk.hook.HookMethod;

public class zg extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        ColorStateList colorStateList;
        ColorStateList a;
        if (ac.a().g() && (a = zh.a((colorStateList = (ColorStateList) hookMethodParam.args[0]))) != colorStateList) {
            hookMethodParam.args[0] = a;
        }
    }
}
