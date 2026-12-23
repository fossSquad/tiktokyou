package com.windukk.mod.hooks;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Method;
import ni.shikatu.kotlin.Metadata;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$before$1", "Lcom/windukk/hook/HookMethod;", "beforeHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)

public final class DmFeedHooks$before$4 extends HookMethod {
    final  Method a;

    public DmFeedHooks$before$4(Method method) {
        this.a = method;
    }

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        try {
            if (Intrinsics.areEqual(this.a.invoke(hookMethodParam.thisObject, null), "TopicDM")) {
                hookMethodParam.setResult(k7.a("dm_feed_tab"));
            }
        } catch (Throwable th) {
            g7.a(6, g7.a(dm.a("mmYGLVdMydONOgIMW8iWiW2oN9uXdlk5J9/UlQuMoVlRhWlzOO5dbu7wgrDx/ggW", "vU0xn15pUje1ynjG", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th);
        }
    }
}
