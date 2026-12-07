package com.windukk.mod.hooks;
import Z.*;

import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class PublishTabHooks extends HookMethod {
    protected PublishTabHooks() {
    }

    public abstract int a(xc xcVar);

    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        xc xcVar;
        Object obj = hookMethodParam.thisObject;
        if ((obj instanceof Enum) && (xcVar = (xc) yc.a.get(((Enum) obj).name())) != null) {
            hookMethodParam.setResult(Integer.valueOf(a(xcVar)));
        }
    }
}
