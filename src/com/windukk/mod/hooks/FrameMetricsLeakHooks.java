package com.windukk.mod.hooks;
import Z.*;

import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class FrameMetricsLeakHooks extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        int intValue;
        int a;
        if (ac.a().g()) {
            Object[] objArr = hookMethodParam.args;
            if (objArr.length > 0) {
                Object obj = objArr[0];
                if (!(obj instanceof Integer) || (a = zh.a((intValue = ((Integer) obj).intValue()))) == intValue) {
                    return;
                }
                hookMethodParam.args[0] = Integer.valueOf(a);
            }
        }
    }
}
