package Z;

import android.content.res.ColorStateList;
import com.windukk.hook.HookMethod;

public class hh extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        ColorStateList colorStateList;
        ColorStateList a;
        if (ac.a().g() && (a = zh.a((colorStateList = (ColorStateList) hookMethodParam.getResult()))) != colorStateList) {
            hookMethodParam.setResult(a);
        }
    }
}
