package com.windukk.mod.hooks;

import com.windukk.hook.HookMethod;
import com.windukk.hook.ReplaceMethod;

class FeedHooks extends ReplaceMethod {
    public Object replaceHookedMethod(HookMethod.HookMethodParam hookMethodParam) throws Throwable {
        return 2;
    }
}
