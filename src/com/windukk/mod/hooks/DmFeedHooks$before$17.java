package com.windukk.mod.hooks;
import com.windukk.hook.HookMethod;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import ni.shikatu.kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$before$1", "Lcom/windukk/hook/HookMethod;", "beforeHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)

public final class DmFeedHooks$before$17 extends HookMethod {
    final  Method a;
    final  Method b;
    final  WeakHashMap c;

    public DmFeedHooks$before$17(Method method, Method method2, WeakHashMap weakHashMap) {
        this.a = method;
        this.b = method2;
        this.c = weakHashMap;
    }

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object invoke;
        try {
            DmFeedHooks rqVar = DmFeedHooks.a;
            if (DmFeedHooks.b(rqVar, this.a.invoke(hookMethodParam.thisObject, null)) != null && (invoke = this.b.invoke(hookMethodParam.thisObject, null)) != null) {
                ur a = DmFeedHooks.a(rqVar, invoke);
                a.a = false;
                vp vpVar = (vp) a.g.get();
                if (vpVar != null) {
                    vpVar.e();
                }
                Object obj = DmFeedHooks.c.get();
                WeakReference weakReference = (WeakReference) this.c.get(hookMethodParam.thisObject);
                if (obj == (weakReference != null ? (vp) weakReference.get() : null)) {
                    DmFeedHooks.c.clear();
                    DmFeedHooks.q();
                }
            }
        } catch (Throwable th) {
            g7.a(6, g7.a(dm.a("oTD0cyh81u/v4TNwgD4WE1ZiONKBwvU6et2YoHj34vnSPjfRaUfbr+Eu1eDYpEYo", "KeJlI5C7BB79SRdL", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th);
        }
    }
}
