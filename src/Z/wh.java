package Z;

import com.windukk.hook.HookMethod;

public class wh extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        int intValue;
        int a;
        if (ac.a().g() && (a = zh.a((intValue = ((Integer) hookMethodParam.args[0]).intValue()))) != intValue) {
            hookMethodParam.args[0] = Integer.valueOf(a);
        }
    }
}
