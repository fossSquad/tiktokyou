package Z;

import com.windukk.hook.HookMethod;

public class dh extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        int intValue;
        int a;
        if (ac.a().g()) {
            Object[] objArr = hookMethodParam.args;
            if (objArr.length >= 2) {
                Object obj = objArr[1];
                if (!(obj instanceof Integer) || (a = zh.a((intValue = ((Integer) obj).intValue()))) == intValue) {
                    return;
                }
                hookMethodParam.args[1] = Integer.valueOf(a);
            }
        }
    }
}
