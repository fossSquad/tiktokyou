package com.windukk.mod.hooks;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import ni.shikatu.kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$before$1", "Lcom/windukk/hook/HookMethod;", "beforeHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)

public final class DmFeedHooks$before$16 extends HookMethod {
    final  Method a;
    final  Field b;
    final  Method c;

    public DmFeedHooks$before$16(Method method, Field field, Method method2) {
        this.a = method;
        this.b = field;
        this.c = method2;
    }

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        try {
            Integer b = DmFeedHooks.b(DmFeedHooks.a, this.a.invoke(hookMethodParam.thisObject, null));
            if (b != null) {
                this.b.setInt(this.c.invoke(hookMethodParam.thisObject, null), b.intValue());
            }
        } catch (Throwable th) {
            g7.a(6, g7.a(dm.a("JRY6V6LeXY85idKWSsS5vTvW+MORUrbTMvxqFNHqnp54dq7jT4PFqrXMbo2C7ZdW", "HVh7lbRq4CCFJBtb", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th);
        }
    }
}
