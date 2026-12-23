package com.windukk.mod.hooks;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.windukk.hook.HookMethod;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import ni.shikatu.kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$after$1", "Lcom/windukk/hook/HookMethod;", "afterHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)

public final class DmFeedHooks$after$1 extends HookMethod {
    final  Method a;
    final  Method b;
    final  Method c;

    public DmFeedHooks$after$1(Method method, Method method2, Method method3) {
        this.a = method;
        this.b = method2;
        this.c = method3;
    }

    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        try {
            vp vpVar = (vp) DmFeedHooks.c.get();
            if (vpVar == null) {
                return;
            }
            Object invoke = this.a.invoke(hookMethodParam.thisObject, null);
            Aweme aweme = invoke instanceof Aweme ? (Aweme) invoke : null;
            if (aweme == null) {
                return;
            }
            Object invoke2 = this.b.invoke(hookMethodParam.thisObject, null);
            View view = invoke2 instanceof View ? (View) invoke2 : null;
            if (view == null) {
                return;
            }
            vpVar.a(aweme, view, new mq(new WeakReference(hookMethodParam.thisObject), this.a, aweme, this.c));
        } catch (Throwable th) {
            g7.a(6, g7.a(dm.a("fTyRIAqivQtYseWCvcbeha/4wx4xbdL/KGq7aKhrOM+YDODs0KuIPRpI5NNjtrjg", "KoPTWDvQLWc0nYv3", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th);
        }
    }
}
