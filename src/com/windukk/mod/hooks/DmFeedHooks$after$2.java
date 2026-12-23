package com.windukk.mod.hooks;

import com.windukk.hook.HookMethod;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import ni.shikatu.kotlin.Lazy;
import ni.shikatu.kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$after$1", "Lcom/windukk/hook/HookMethod;", "afterHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)

public final class DmFeedHooks$after$2 extends HookMethod {
    final  Method a;
    final  Method b;
    final  Field c;
    final  Field d;
    final  Method e;
    final  Lazy f;

    public DmFeedHooks$after$2(Method method, Method method2, Field field, Field field2, Method method3, Lazy lazy) {
        this.a = method;
        this.b = method2;
        this.c = field;
        this.d = field2;
        this.e = method3;
        this.f = lazy;
    }

    public void afterHookedMethod(com.windukk.hook.HookMethod.HookMethodParam r7) {

        throw new UnsupportedOperationException("Method not decompiled: Z.rq$after$2.afterHookedMethod(com.windukk.hook.HookMethod$HookMethodParam):void");
    }
}
