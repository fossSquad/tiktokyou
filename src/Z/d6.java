package Z;

import com.windukk.hook.HookMethod;

class d6 extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) throws Throwable {
        int intValue = ((Integer) hookMethodParam.args[0]).intValue();
        int intValue2 = ((Integer) hookMethodParam.args[1]).intValue() & (-8193);
        hookMethodParam.args[0] = Integer.valueOf(intValue & (-8193));
        hookMethodParam.args[1] = Integer.valueOf(intValue2);
    }
}
