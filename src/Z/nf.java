package Z;

import com.windukk.hook.HookMethod;

class nf extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        if (ve.a()) {
            hookMethodParam.setResult((Object) null);
        }
    }
}
