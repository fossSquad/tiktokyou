package com.windukk.mod.hooks;

import Z.m5;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

public class h extends HookMethod {
    final  Class a;
    final  Field b;
    final  Field c;
    final  Class d;
    final  Method e;
    final  Method f;

    public h(Class cls, Field field, Field field2, Class cls2, Method method, Method method2) {
        this.a = cls;
        this.b = field;
        this.c = field2;
        this.d = cls2;
        this.e = method;
        this.f = method2;
    }

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) throws Throwable {
        Object obj = hookMethodParam.args[0];
        if (obj instanceof List) {
            List list = (List) obj;
            Class cls = this.a;
            String str = m5.a;
            if (cls != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (cls.isInstance(it.next())) {
                        return;
                    }
                }
            }
            Field field = this.b;
            Object obj2 = field != null ? field.get(hookMethodParam.thisObject) : null;
            hookMethodParam.args[0] = m5.a(list, null, null, null, this.d, this.e, this.f, obj2, "long_press".equals(this.c.get(hookMethodParam.thisObject)) || m5.a(obj2));
        }
    }
}
