package Z;
import com.windukk.hook.HookMethod;

class oc extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object[] objArr = hookMethodParam.args;
        if (objArr.length != 0) {
            Object obj = objArr[0];
            if (obj instanceof String) {
                String str = (String) obj;
                CharSequence b = v1.b((CharSequence) str);
                String obj2 = b != null ? b.toString() : null;
                if (obj2 == null || obj2.equals(str)) {
                    return;
                }
                hookMethodParam.args[0] = obj2;
                hookMethodParam.method.getName();
            }
        }
    }
}
