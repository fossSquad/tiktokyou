package com.windukk.mod.hooks;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.windukk.hook.HookBridge;
import com.windukk.mod.Main;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledExecutorService;
import ni.shikatu.kotlin.Lazy;
import ni.shikatu.kotlin.LazyKt;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class DmFeedHooks {
    public static final DmFeedHooks a;
    public static final WeakHashMap b;
    public static volatile WeakReference c;
    public static WeakReference d;

    static {
        a = new DmFeedHooks();
        b = new WeakHashMap();
        c = new WeakReference(null);
        d = new WeakReference(null);
    }

    public static final ur a(DmFeedHooks rqVar, Object obj) {
        ur urVar;
        rqVar.getClass();
        WeakHashMap weakHashMap = b;
        synchronized (weakHashMap) {
            Object obj2 = weakHashMap.get(obj);
            if (obj2 == null) {
                obj2 = new ur();
                weakHashMap.put(obj, obj2);
            }
            urVar = (ur) obj2;
        }
        return urVar;
    }

    public static final Integer b(DmFeedHooks rqVar, Object obj) {
        rqVar.getClass();
        if (Intrinsics.areEqual(obj, "TopicDM")) {
            return 1002;
        }
        return (Intrinsics.areEqual(obj, "FRIENDS_TAB") && p()) ? 1003 : null;
    }

    public static void c() throws ReflectiveOperationException {
        Class a2 = com.windukk.mod.v0.i.a();
        Field a3 = com.windukk.mod.v0.j.a(a2);
        Field a4 = com.windukk.mod.v0.k.a(a2);
        Field a5 = com.windukk.mod.v0.l.a(a2);
        Method a6 = se.a(a2, "getIndicatorPosition", new Class[0]);
        Class a7 = com.windukk.mod.v0.m.a();
        Method a8 = se.a(a7, "getTab", new Class[0]);
        v9 v9Var = com.windukk.mod.v0.n;
        Class<?> cls = Class.forName(v9Var.a.b);
        Method a9 = se.a(a2, "draw", Canvas.class);
        HookBridge.hookMethod(a9, new DmFeedHooks$before$1(a6, a7, v9Var.a(cls, new Class[0]), a8, a5, se.a(a7, "getCustomTextView", new Class[0]), a3, a4, new int[2]));
    }

    public static void d() throws ReflectiveOperationException {
        Class a2 = com.windukk.mod.v0.X.a();
        Field a3 = com.windukk.mod.v0.Y.a(a2);
        Class<?> cls = Class.forName("X.03z4", false, w7.class.getClassLoader());
        Constructor constructor = com.windukk.mod.v0.a0.a().getConstructor(List.class);
        Constructor constructor2 = com.windukk.mod.v0.f0Z.a().getConstructor(Object.class, Object.class, List.class);
        Constructor constructor3 = com.windukk.mod.v0.b0.a().getConstructor(Throwable.class);
        Method a4 = se.a(a2, "whenRefresh", cls);
        Method a5 = se.a(a2, "whenLoadMore", Object.class, cls);
        Field a6 = com.windukk.mod.v0.I.a(com.windukk.mod.v0.H.a());
        for (v9 v9Var : CollectionsKt.listOf(new v9[]{com.windukk.mod.v0.J, com.windukk.mod.v0.K})) {
            Method a7 = v9Var.a(Class.forName(v9Var.a.b), List.class, Boolean.TYPE);
            HookBridge.hookMethod(a7, new DmFeedHooks$before$2(a6, a3));
        }
        for (Method method : CollectionsKt.listOf(new Method[]{a4, a5})) {
            Constructor constructor4 = constructor;
            HookBridge.hookMethod(method, new DmFeedHooks$before$3(a3, constructor4, method, a4, constructor2, constructor3));
            constructor = constructor4;
        }
    }

    public static void e() throws ReflectiveOperationException {
        Class a2 = com.windukk.mod.v0.O.a();
        Method a3 = com.windukk.mod.v0.R.a(a2, new Class[0]);
        Method a4 = com.windukk.mod.v0.S.a(a2, new Class[0]);
        Method a5 = se.a(a2, "getImageView", new Class[0]);
        Method a6 = com.windukk.mod.v0.Q.a(a2, com.windukk.mod.v0.P.a());
        HookBridge.hookMethod(a6, new DmFeedHooks$after$1(a3, a5, a4));
    }

    public static void f() throws ReflectiveOperationException {
        Class<?> a2 = com.windukk.mod.v0.f.a();
        Class a3 = com.windukk.mod.v0.g.a();
        Class a4 = com.windukk.mod.v0.E.a();
        Method a5 = se.a(a2, "getTag", new Class[0]);
        e9 e9Var = com.windukk.mod.v0.e;
        w7 w7Var = com.windukk.mod.v0.d;
        Field a6 = e9Var.a(w7Var.a());
        char c2 = 2;
        Constructor constructor = w7Var.a().getConstructor(Context.class, a2);
        Class<?> cls = Integer.TYPE;
        char c3 = 3;
        Constructor constructor2 = a3.getConstructor(cls, Class.class, String.class, String.class, cls);
        v9 v9Var = com.windukk.mod.v0.h;
        Method a7 = v9Var.a(Class.forName(v9Var.a.b), Context.class);
        HookBridge.hookMethod(a7, new DmFeedHooks$before$4(a5));
        v9 v9Var2 = com.windukk.mod.v0.C;
        Method a8 = v9Var2.a(Class.forName(v9Var2.a.b), cls);
        HookBridge.hookMethod(a8, new DmFeedHooks$before$5());
        v9 v9Var3 = com.windukk.mod.v0.D;
        Method a9 = v9Var3.a(Class.forName(v9Var3.a.b), cls);
        HookBridge.hookMethod(a9, new DmFeedHooks$before$6());
        Class a10 = com.windukk.mod.v0.a.a();
        WeakHashMap weakHashMap = new WeakHashMap();
        Field[] declaredFields = w7Var.a().getDeclaredFields();
        int length = declaredFields.length;
        int i = 0;
        while (i < length) {
            char c4 = c2;
            Field field = declaredFields[i];
            char c5 = c3;
            if (Intrinsics.areEqual(field.getType(), a2)) {
                field.setAccessible(true);
                v9 v9Var4 = com.windukk.mod.v0.c;
                Class a11 = com.windukk.mod.v0.b.a();
                Class[] clsArr = new Class[4];
                clsArr[0] = a10;
                clsArr[1] = a11;
                clsArr[c4] = List.class;
                clsArr[c5] = List.class;
                Method a12 = v9Var4.a(Class.forName(v9Var4.a.b), clsArr);
                HookBridge.hookMethod(a12, new DmFeedHooks$before$7(a6, weakHashMap, field, a5, constructor2, a4, constructor));
                return;
            }
            i++;
            a6 = a6;
            constructor2 = constructor2;
            c2 = c4;
            c3 = c5;
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static void g() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        if (o() == 0) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            d();
            b();
            f();
            obj = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("DM feed unavailable", new Object[0]), th2);
        }
        if (p()) {
            try {
                Result.Companion companion3 = Result.Companion;
                j();
                obj8 = ResultCompat.constructor(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.Companion;
                obj8 = ResultCompat.constructor(ResultKt.createFailure(th3));
            }
            Throwable th4 = ResultCompat.exceptionOrNull(obj8);
            if (th4 != null) {
                g7.a(6, g7.a("DM tab icon unavailable", new Object[0]), th4);
            }
            try {
                Result.Companion companion5 = Result.Companion;
                l();
                obj9 = ResultCompat.constructor(Unit.INSTANCE);
            } catch (Throwable th5) {
                Result.Companion companion6 = Result.Companion;
                obj9 = ResultCompat.constructor(ResultKt.createFailure(th5));
            }
            Throwable th6 = ResultCompat.exceptionOrNull(obj9);
            if (th6 != null) {
                g7.a(6, g7.a("DM tab avatar hook unavailable", new Object[0]), th6);
            }
            try {
                Result.Companion companion7 = Result.Companion;
                m();
                obj10 = ResultCompat.constructor(Unit.INSTANCE);
            } catch (Throwable th7) {
                Result.Companion companion8 = Result.Companion;
                obj10 = ResultCompat.constructor(ResultKt.createFailure(th7));
            }
            Throwable th8 = ResultCompat.exceptionOrNull(obj10);
            if (th8 != null) {
                g7.a(6, g7.a("DM friends tab unavailable", new Object[0]), th8);
            }
        }
        try {
            Result.Companion companion9 = Result.Companion;
            or orVar = or.a;
            Function1 function1 = new Function1() {
                public final Object invoke(Object obj11) {
                    return Boolean.valueOf(DmFeedHooks.a((Aweme) obj11));
                }
            };
            orVar.getClass();
            or.a(function1);
            obj2 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th9) {
            Result.Companion companion10 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th9));
        }
        Throwable th10 = ResultCompat.exceptionOrNull(obj2);
        if (th10 != null) {
            g7.a(6, g7.a("DM native reply unavailable", new Object[0]), th10);
        }
        try {
            Result.Companion companion11 = Result.Companion;
            n();
            obj3 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th11) {
            Result.Companion companion12 = Result.Companion;
            obj3 = ResultCompat.constructor(ResultKt.createFailure(th11));
        }
        Throwable th12 = ResultCompat.exceptionOrNull(obj3);
        if (th12 != null) {
            g7.a(6, g7.a("DM tab title unavailable", new Object[0]), th12);
        }
        try {
            Result.Companion companion13 = Result.Companion;
            c();
            obj4 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th13) {
            Result.Companion companion14 = Result.Companion;
            obj4 = ResultCompat.constructor(ResultKt.createFailure(th13));
        }
        Throwable th14 = ResultCompat.exceptionOrNull(obj4);
        if (th14 != null) {
            g7.a(6, g7.a("DM indicator unavailable", new Object[0]), th14);
        }
        try {
            Result.Companion companion15 = Result.Companion;
            a();
            obj5 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th15) {
            Result.Companion companion16 = Result.Companion;
            obj5 = ResultCompat.constructor(ResultKt.createFailure(th15));
        }
        Throwable th16 = ResultCompat.exceptionOrNull(obj5);
        if (th16 != null) {
            g7.a(6, g7.a("DM end swipe unavailable", new Object[0]), th16);
        }
        try {
            Result.Companion companion17 = Result.Companion;
            e();
            obj6 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th17) {
            Result.Companion companion18 = Result.Companion;
            obj6 = ResultCompat.constructor(ResultKt.createFailure(th17));
        }
        Throwable th18 = ResultCompat.exceptionOrNull(obj6);
        if (th18 != null) {
            g7.a(6, g7.a("DM photo display unavailable", new Object[0]), th18);
        }
        try {
            Result.Companion companion19 = Result.Companion;
            fr.a();
            obj7 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th19) {
            Result.Companion companion20 = Result.Companion;
            obj7 = ResultCompat.constructor(ResultKt.createFailure(th19));
        }
        Throwable th20 = ResultCompat.exceptionOrNull(obj7);
        if (th20 != null) {
            g7.a(6, g7.a("DM read counters unavailable", new Object[0]), th20);
        }
    }

    public static void h() {
        if (o() == 0) {
            return;
        }
        ScheduledExecutorService scheduledExecutorService = ur.r;
        tr.a(new Function0() {
            public final Object invoke() {
                return Boolean.valueOf(DmFeedHooks.i());
            }
        });
    }

    public static final boolean i() {
        return c.get() == null;
    }

    public static void j() {
        e9 e9Var = com.windukk.mod.v0.e0;
        Field a2 = e9Var.a(Class.forName(e9Var.a.b));
        Method a3 = se.a(a2.getType(), "getIconData", new Class[0]);
        e9 e9Var2 = com.windukk.mod.v0.f0;
        Field a4 = e9Var2.a(Class.forName(e9Var2.a.b));
        Method a5 = se.a(a2.getType(), "getTabIcon", new Class[0]);
        Method a6 = se.a(a2.getType(), "getTabTitleView", new Class[0]);
        Lazy lazy = LazyKt.lazy(new Function0() {
            public final Object invoke() {
                return DmFeedHooks.k();
            }
        });
        v9 v9Var = com.windukk.mod.v0.d0;
        Method a7 = v9Var.a(Class.forName(v9Var.a.b), new Class[0]);
        HookBridge.hookMethod(a7, new DmFeedHooks$after$2(a5, a6, a2, a4, a3, lazy));
        v9 v9Var2 = com.windukk.mod.v0.h0;
        Method a8 = v9Var2.a(Class.forName(v9Var2.a.b), com.windukk.mod.v0.g0.a(), a2.getDeclaringClass());
        HookBridge.hookMethod(a8, new DmFeedHooks$before$8(a2, a4, a3));
    }

    public static final Drawable.ConstantState k() {
        Bitmap a2;
        Context a3 = Main.getApplicationContext();
        Bitmap a4 = hi.a(a3, "dm_feed/tab_outline");
        if (a4 == null || (a2 = hi.a(a3, "dm_feed/tab")) == null) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_selected}, new BitmapDrawable(a3.getResources(), a2));
        stateListDrawable.addState(new int[0], new BitmapDrawable(a3.getResources(), a4));
        return stateListDrawable.getConstantState();
    }

    public static void l() {
        v9 v9Var = com.windukk.mod.v0.k0;
        Method a2 = v9Var.a(Class.forName(v9Var.a.b), com.windukk.mod.v0.i0.a(), com.windukk.mod.v0.j0.a());
        HookBridge.hookMethod(a2, new DmFeedHooks$before$9());
    }

    public static void m() throws ReflectiveOperationException {
        Class a2 = com.windukk.mod.v0.E.a();
        Class a3 = com.windukk.mod.x0.a.a();
        String str = com.windukk.mod.x0.d.c[0];
        Method[] declaredMethods = a3.getDeclaredMethods();
        for (Method method : declaredMethods) {
            if (Modifier.isStatic(method.getModifiers()) && Intrinsics.areEqual(method.getName(), str) && method.getParameterTypes().length == 1) {
                method.setAccessible(true);
                Method a4 = com.windukk.mod.x0.e.a(a3, String.class);
                Method a5 = com.windukk.mod.x0.f.a(a3, Bundle.class, String.class, Boolean.TYPE);
                v9 v9Var = com.windukk.mod.v0.o0;
                Method a6 = v9Var.a(Class.forName(v9Var.a.b), new Class[0]);
                HookBridge.hookMethod(a6, new DmFeedHooks$before$10());
                v9 v9Var2 = com.windukk.mod.v0.l0;
                Method a7 = v9Var2.a(Class.forName(v9Var2.a.b), new Class[0]);
                HookBridge.hookMethod(a7, new DmFeedHooks$before$11(a2));
                v9 v9Var3 = com.windukk.mod.v0.m0;
                Method a8 = v9Var3.a(Class.forName(v9Var3.a.b), Context.class);
                HookBridge.hookMethod(a8, new DmFeedHooks$before$12());
                v9 v9Var4 = com.windukk.mod.v0.n0;
                Method a9 = v9Var4.a(Class.forName(v9Var4.a.b), Context.class);
                HookBridge.hookMethod(a9, new DmFeedHooks$before$13());
                v9 v9Var5 = com.windukk.mod.v0.p0;
                Method a10 = v9Var5.a(Class.forName(v9Var5.a.b), Context.class);
                HookBridge.hookMethod(a10, new DmFeedHooks$before$14(method, a4, a5));
                return;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static void n() {
        Class a2 = com.windukk.mod.v0.m.a();
        Method a3 = se.a(a2, "getTab", new Class[0]);
        v9 v9Var = com.windukk.mod.v0.n;
        Method a4 = v9Var.a(Class.forName(v9Var.a.b), new Class[0]);
        Method a5 = se.a(a2, "getCustomTextView", new Class[0]);
        Method a6 = se.a(a2, "setTab", com.windukk.mod.v0.c0.a());
        HookBridge.hookMethod(a6, new DmFeedHooks$after$3(a5, a3, a4));
        Method a7 = se.a(a2, "setSelected", Boolean.TYPE);
        HookBridge.hookMethod(a7, new DmFeedHooks$after$4(a5, a3, a4));
        Method a8 = se.a(a2, "performClick", new Class[0]);
        HookBridge.hookMethod(a8, new DmFeedHooks$before$15(a3, a4));
    }

    public static int o() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            ac.a().getClass();
            obj = ResultCompat.constructor(Integer.valueOf(ac.e().S));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(obj)) {
            obj = 1;
        }
        return ((Number) obj).intValue();
    }

    public static boolean p() {
        int o = o();
        return o == 2 || o == 3;
    }

    public static void q() {

        throw new UnsupportedOperationException("Method not decompiled: Z.rq.q():void");
    }

    public static void b() {
        Class a2 = com.windukk.mod.v0.E.a();
        Method a3 = se.a(a2, "getHoxNodeTag", new Class[0]);
        v9 v9Var = com.windukk.mod.v0.F;
        Method a4 = v9Var.a(Class.forName(v9Var.a.b), new Class[0]);
        v9 v9Var2 = com.windukk.mod.v0.G;
        Method a5 = v9Var2.a(Class.forName(v9Var2.a.b), new Class[0]);
        v9 v9Var3 = com.windukk.mod.v0.M;
        Method a6 = v9Var3.a(Class.forName(v9Var3.a.b), new Class[0]);
        v9 v9Var4 = com.windukk.mod.v0.N;
        Method a7 = v9Var4.a(Class.forName(v9Var4.a.b), new Class[0]);
        Method a8 = se.a(a7.getReturnType(), "getScrollState", new Class[0]);
        w7 w7Var = com.windukk.mod.v0.X;
        Method a9 = se.a(w7Var.a(), "manualListRefresh", new Class[0]);
        Method a10 = se.a(w7Var.a(), "manualListLoadMore", Object.class);
        WeakHashMap weakHashMap = new WeakHashMap();
        Method a11 = se.a(a2, "onNodeShow", Bundle.class);
        Method a12 = se.a(a2, "onNodeHide", Bundle.class);
        Method a13 = se.a(a2, "onDestroyView", new Class[0]);
        Method a14 = se.a(a2, "onViewCreated", View.class, Bundle.class);
        Field a15 = com.windukk.mod.v0.Y.a(w7Var.a());
        HookBridge.hookMethod(a14, new DmFeedHooks$before$16(a3, a15, a4));
        HookBridge.hookMethod(a14, new DmFeedHooks$after$5(a3, a4, a5, a15, weakHashMap, a9, a10, a6, a7, a8));
        HookBridge.hookMethod(a11, new DmFeedHooks$after$6(a3, a4, weakHashMap));
        HookBridge.hookMethod(a12, new DmFeedHooks$before$17(a3, a4, weakHashMap));
        HookBridge.hookMethod(a13, new DmFeedHooks$before$18(weakHashMap));
        Method a16 = se.a(com.windukk.mod.v0.H.a(), "onRenderFirstFrame", String.class);
        HookBridge.hookMethod(a16, new DmFeedHooks$after$7());
        Method a17 = se.a(com.windukk.mod.v0.L.a(), "onPageScrollStateChanged", Integer.TYPE);
        HookBridge.hookMethod(a17, new DmFeedHooks$after$8());
        v9 v9Var5 = com.windukk.mod.g0.b;
        Class cls = Long.TYPE;
        Method a18 = v9Var5.a(Class.forName(v9Var5.a.b), String.class, cls, cls);
        HookBridge.hookMethod(a18, new DmFeedHooks$after$9());
    }

    public static final boolean a(Aweme aweme) {
        boolean z;
        WeakHashMap weakHashMap = b;
        synchronized (weakHashMap) {
            Collection values = weakHashMap.values();
            if (!(values instanceof Collection) || !values.isEmpty()) {
                Iterator it = values.iterator();
                while (it.hasNext()) {
                    if (((ur) it.next()).a(aweme)) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
        }
        return z;
    }

    public static final void a(Method method, Method method2, Method method3, Object obj) throws ReflectiveOperationException {
        Object invoke = method.invoke(obj, null);
        TextView textView = invoke instanceof TextView ? (TextView) invoke : null;
        if (textView == null) {
            return;
        }
        Object invoke2 = method2.invoke(obj, null);
        if (Intrinsics.areEqual(invoke2 != null ? method3.invoke(invoke2, null) : null, "TopicDM")) {
            d = new WeakReference(textView);
            a.getClass();
            q();
        } else if (d.get() == textView) {
            textView.setCompoundDrawablesRelative(null, null, null, null);
            d.clear();
        }
    }

    public static void a() throws ReflectiveOperationException {
        Class a2 = com.windukk.mod.v0.U.a();
        Field a3 = com.windukk.mod.v0.V.a(a2);
        Field a4 = com.windukk.mod.v0.W.a(a2);
        Method a5 = se.a(a2, "onInterceptTouchEvent", MotionEvent.class);
        HookBridge.hookMethod(a5, new DmFeedHooks$after$10(a3, a4));
    }
}
