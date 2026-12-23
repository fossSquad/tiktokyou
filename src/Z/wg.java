package Z;

import com.windukk.hook.HookMethod;

public class wg extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        int intValue;
        int a;
        if (ac.a().g()) {
            Object[] objArr = hookMethodParam.args;
            if (objArr.length > 0) {
                Object obj = objArr[0];
                if (!(obj instanceof Integer) || (a = zh.a((intValue = ((Integer) obj).intValue()))) == intValue) {
                    return;
                }
                hookMethodParam.args[0] = Integer.valueOf(a);
            }
        }
    }
}
