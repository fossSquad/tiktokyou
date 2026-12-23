package com.windukk.mod.hooks;

import android.view.ViewGroup;
import com.windukk.hook.HookMethod;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import ni.shikatu.kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$after$1", "Lcom/windukk/hook/HookMethod;", "afterHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)

public final class DmFeedHooks$after$5 extends HookMethod {
    final  Method a;
    final  Method b;
    final  Method c;
    final  WeakHashMap d;
    final  Method e;
    final  Method f;
    final  Method g;
    final  Method h;
    final  Field i;
    final  Method j;

    public DmFeedHooks$after$5(Method method, Method method2, Method method3, Field field, WeakHashMap weakHashMap, Method method4, Method method5, Method method6, Method method7, Method method8) {
        this.a = method;
        this.b = method2;
        this.c = method3;
        this.i = field;
        this.d = weakHashMap;
        this.e = method4;
        this.j = method5;
        this.f = method6;
        this.g = method7;
        this.h = method8;
    }

    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object invoke;
        Object invoke2;
        try {
            DmFeedHooks rqVar = DmFeedHooks.a;
            if (DmFeedHooks.b(rqVar, this.a.invoke(hookMethodParam.thisObject, null)) != null) {
                Object obj = hookMethodParam.args[0];
                ViewGroup viewGroup = obj instanceof ViewGroup ? (ViewGroup) obj : null;
                if (viewGroup != null && (invoke = this.b.invoke(hookMethodParam.thisObject, null)) != null && (invoke2 = this.c.invoke(hookMethodParam.thisObject, null)) != null) {
                    ur a = DmFeedHooks.a(rqVar, invoke);
                    vp vpVar = new vp(viewGroup, a, invoke2, this.i.getInt(invoke) == 1003, new fq(rqVar), new gq(this.e, invoke), new hq(this.j, invoke), new i8(this.f, invoke2), new j8(this.g, invoke2, this.h));
                    this.d.put(hookMethodParam.thisObject, new WeakReference(vpVar));
                    a.g = new WeakReference(vpVar);
                    vpVar.b(a.h);
                    if (a.a) {
                        DmFeedHooks.c = new WeakReference(vpVar);
                        DmFeedHooks.q();
                    }
                }
            }
        } catch (Throwable th) {
            g7.a(6, g7.a(dm.a("m1h7C+34+1KZm7++U2J8cjNP3+ESUE5qzwJB25W6B7nKZyvLTppbUScK9cNODqIg", "DK1DlHnDb8HFv4DM", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th);
        }
    }
}
