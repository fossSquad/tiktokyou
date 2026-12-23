package Z;

import com.windukk.hook.HookMethod;

public class mh extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        int intValue;
        int a;
        if (ac.a().g() && (a = zh.a((intValue = ((Integer) hookMethodParam.getResult()).intValue()))) != intValue) {
            hookMethodParam.setResult(Integer.valueOf(a));
        }
    }
}
