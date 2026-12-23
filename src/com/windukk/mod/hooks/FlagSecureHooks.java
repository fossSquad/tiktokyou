package com.windukk.mod.hooks;

import com.windukk.hook.HookMethod;

class FlagSecureHooks extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        if (ve.a()) {
            hookMethodParam.setResult(0);
        }
    }
}
