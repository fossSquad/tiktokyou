package com.windukk.mod.hooks.commentsticker;
import com.windukk.hook.HookMethod;

public class a extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        if (Boolean.FALSE.equals(hookMethodParam.getResult())) {
            hookMethodParam.setResult(Boolean.TRUE);
        }
    }
}
