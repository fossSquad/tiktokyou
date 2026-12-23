package com.windukk.mod.hooks;

import Z.m5;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

public class i extends HookMethod {
    final  Field a;
    final  Field b;
    final  Field c;
    final  Class d;
    final  Method e;
    final  Method f;

    public i(Field field, Field field2, Field field3, Class cls, Method method, Method method2) {
        this.a = field;
        this.b = field2;
        this.c = field3;
        this.d = cls;
        this.e = method;
        this.f = method2;
    }

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) throws Throwable {
        Field field;
        Field field2;
        if (hookMethodParam.args[0] instanceof List) {
            Field field3 = this.a;
            List list = null;
            Object obj = field3 != null ? field3.get(hookMethodParam.thisObject) : null;
            Object obj2 = (obj == null || (field2 = this.b) == null) ? null : field2.get(obj);
            if (obj != null && (field = this.c) != null) {
                Object obj3 = field.get(obj);
                String str = m5.a;
                if (obj3 instanceof List) {
                    list = (List) obj3;
                }
            }
            Object[] objArr = hookMethodParam.args;
            objArr[0] = m5.a((List) objArr[0], list, obj, this.c, this.d, this.e, this.f, obj2, true);
        }
    }
}
