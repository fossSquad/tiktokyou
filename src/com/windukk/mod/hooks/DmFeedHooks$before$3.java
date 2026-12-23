package com.windukk.mod.hooks;

import com.windukk.hook.HookMethod;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import ni.shikatu.kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$before$1", "Lcom/windukk/hook/HookMethod;", "beforeHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)

public final class DmFeedHooks$before$3 extends HookMethod {
    final  Field a;
    final  Constructor b;
    final  Method c;
    final  Method d;
    final  Constructor e;
    final  Constructor f;

    public DmFeedHooks$before$3(Field field, Constructor constructor, Method method, Method method2, Constructor constructor2, Constructor constructor3) {
        this.a = field;
        this.b = constructor;
        this.c = method;
        this.d = method2;
        this.e = constructor2;
        this.f = constructor3;
    }

    public void beforeHookedMethod(com.windukk.hook.HookMethod.HookMethodParam r10) {

        throw new UnsupportedOperationException("Method not decompiled: Z.rq$before$3.beforeHookedMethod(com.windukk.hook.HookMethod$HookMethodParam):void");
    }
}
