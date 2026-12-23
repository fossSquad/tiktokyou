package com.windukk.mod.hooks;
import com.windukk.hook.HookMethod;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import ni.shikatu.kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$after$1", "Lcom/windukk/hook/HookMethod;", "afterHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)

public final class DmFeedHooks$after$6 extends HookMethod {
    final  Method a;
    final  Method b;
    final  WeakHashMap c;

    public DmFeedHooks$after$6(Method method, Method method2, WeakHashMap weakHashMap) {
        this.a = method;
        this.b = method2;
        this.c = weakHashMap;
    }

    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object invoke;
        try {
            DmFeedHooks rqVar = DmFeedHooks.a;
            if (DmFeedHooks.b(rqVar, this.a.invoke(hookMethodParam.thisObject, null)) != null && (invoke = this.b.invoke(hookMethodParam.thisObject, null)) != null) {
                ur a = DmFeedHooks.a(rqVar, invoke);
                WeakReference weakReference = (WeakReference) this.c.get(hookMethodParam.thisObject);
                vp vpVar = weakReference != null ? (vp) weakReference.get() : null;
                DmFeedHooks.c = new WeakReference(vpVar);
                if (vpVar != null) {
                    a.a(vpVar);
                } else {
                    a.a = true;
                    vp vpVar2 = (vp) a.g.get();
                    if (vpVar2 != null) {
                        vpVar2.e();
                    }
                }
                DmFeedHooks.q();
            }
        } catch (Throwable th) {
            g7.a(6, g7.a(dm.a("KXQvSgk/1wSFtMgUrKmOVGJ6O0IN5MMpcysgJXp0QPBgK/ESywSc7prShxF4wLqg", "giFaChW2kcxvJCkl", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th);
        }
    }
}
