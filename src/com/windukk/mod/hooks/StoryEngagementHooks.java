package com.windukk.mod.hooks;
import com.windukk.hook.HookMethod;
import com.windukk.stable.RemoteConfig;
import java.util.function.Supplier;

class StoryEngagementHooks extends HookMethod {
    final  Supplier a;

    public StoryEngagementHooks(Supplier supplier) {
        this.a = supplier;
    }

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        ac.a().getClass();
        ac.e();
        if (RemoteConfig.isFeatureEnabled("region_spoof")) {
            hookMethodParam.setResult(this.a.get());
        }
    }
}
