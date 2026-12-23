package Z;

import com.windukk.hook.HookMethod;
import com.windukk.hook.ReplaceMethod;

public class c7 extends ReplaceMethod {
    public Object replaceHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        if (y5.a().j) {
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }
}
