package com.windukk.mod.hooks;

import Z.m5;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class g extends HookMethod {
    final  Field a;
    final  Field b;
    final  Field c;
    final  Field d;
    final  Class e;
    final  Method f;
    final  Method g;

    public g(Field field, Field field2, Field field3, Field field4, Class cls, Method method, Method method2) {
        this.a = field;
        this.b = field2;
        this.c = field3;
        this.d = field4;
        this.e = cls;
        this.f = method;
        this.g = method2;
    }

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        m5.a(hookMethodParam.args[0], this.a, this.b, this.c, this.d, this.e, this.f, this.g);
    }
}
