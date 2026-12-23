package Z;

import com.windukk.hook.HookMethod;

public class qf extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object[] objArr;
        if (ac.a() == null || !ac.e().p || (objArr = hookMethodParam.args) == null || objArr.length == 0) {
            return;
        }
        Object obj = objArr[0];
        if (obj instanceof Number) {
            int intValue = ((Number) obj).intValue();
            if (intValue == 3 || intValue == 4) {
                hookMethodParam.args[0] = 0;
            }
        }
    }
}
