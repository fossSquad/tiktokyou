package Z;

import com.windukk.hook.HookMethod;

public class mk extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) throws Throwable {
        pk.a(hookMethodParam.thisObject, (String) hookMethodParam.args[0]);
    }
}
