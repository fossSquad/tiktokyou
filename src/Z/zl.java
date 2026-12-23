package Z;

import com.windukk.hook.HookMethod;

public class zl extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        int i = 0;
        while (true) {
            Object[] objArr = hookMethodParam.args;
            if (i >= objArr.length) {
                return;
            }
            Object obj = objArr[i];
            if (obj instanceof String) {
                String str = (String) obj;
                CharSequence b = v1.b((CharSequence) str);
                String obj2 = b != null ? b.toString() : null;
                if (obj2 != null && !obj2.equals(str)) {
                    hookMethodParam.args[i] = obj2;
                }
            }
            i++;
        }
    }
}
