package com.windukk.mod.hooks;

import Z.m5;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.ranges.RangesKt;

public class c extends HookMethod {
    final  Class a;
    final  Method b;
    final  Field c;
    final  Field d;
    final  Field e;
    final  Field f;
    final  Method g;

    public c(Field field, Field field2, Field field3, Field field4, Class cls, Method method, Method method2) {
        this.c = field;
        this.d = field2;
        this.e = field3;
        this.f = field4;
        this.a = cls;
        this.b = method;
        this.g = method2;
    }

    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        m5.a(hookMethodParam.thisObject, this.c, this.d, this.e, this.f, this.a, this.b, this.g);
    }
}
