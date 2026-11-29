package com.windukk.mod.hooks;
import Z.*;

import com.windukk.hook.HookMethod;
import java.util.function.Supplier;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class StoryEngagementHooks extends HookMethod {
    final  Supplier a;

    public StoryEngagementHooks(Supplier supplier) {
        this.a = supplier;
    }

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        ac.a().getClass();
        ac.e();
        hookMethodParam.setResult(this.a.get());
    }
}
