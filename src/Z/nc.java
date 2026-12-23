package Z;
import com.windukk.hook.HookMethod;

class nc extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object result = hookMethodParam.getResult();
        if (result instanceof String) {
            String str = (String) result;
            CharSequence b = v1.b((CharSequence) str);
            String obj = b != null ? b.toString() : null;
            if (obj == null || obj.equals(str)) {
                return;
            }
            hookMethodParam.setResult(obj);
            hookMethodParam.method.getName();
        }
    }
}
