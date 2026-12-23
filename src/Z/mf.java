package Z;

import com.windukk.hook.HookMethod;

class mf extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        if (ve.a()) {
            hookMethodParam.setResult(Boolean.FALSE);
        }
    }
}
