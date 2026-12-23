package Z;

import com.windukk.hook.HookMethod;
import java.util.Collections;

class g5 extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        if (ve.a()) {
            hookMethodParam.args[0] = Collections.EMPTY_LIST;
        }
    }
}
