package Z;

import com.windukk.hook.HookMethod;
import java.util.List;

public class q5 extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object[] objArr = hookMethodParam.args;
        Object obj = objArr[2];
        if (obj instanceof List) {
            objArr[2] = m5.a((List) obj, true);
        }
    }
}
