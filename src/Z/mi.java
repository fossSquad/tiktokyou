package Z;

import android.app.Notification;
import android.graphics.drawable.Icon;
import com.windukk.hook.HookBridge;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import ni.shikatu.kotlin.Pair;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.TuplesKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.ArraysKt;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class mi {
    public static final mi a;
    public static volatile Object b;
    public static volatile Object c;
    public static volatile boolean d;
    public static volatile boolean e;
    public static volatile boolean f;

    static {
        a = new mi();
    }

    public static final boolean a(mi miVar, Object obj) {
        Object obj2;
        miVar.getClass();
        String decrypt = "ttmod_settings";
        e9 e9Var = ab.b;
        if (obj != null) {
            try {
                Result.Companion companion = Result.Companion;
                Object obj3 = e9Var.a(obj.getClass()).get(obj);
                obj2 = ResultCompat.constructor(obj3 instanceof String ? (String) obj3 : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            r1 = (String) (ResultCompat.isFailure(obj2) ? null : obj2);
        }
        return Intrinsics.areEqual(decrypt, r1);
    }

    public static void b() {
        Object obj;
        Class<?> cls;
        ArrayList arrayList;
        v9 v9Var = xa.a;
        Class<?> cls2 = Class.forName("X.1Cji");
        ClassLoader classLoader = cls2.getClassLoader();
        if (classLoader != null) {
            Class<?> cls3 = Class.forName("X.1Cj5", false, classLoader);
            Class<?> cls4 = Class.forName("X.1CdG", false, classLoader);
            v9 v9Var2 = bb.a;
            Class<?> cls5 = Class.forName("X.1CjB", false, classLoader);
            v9 v9Var3 = ab.a;
            Class<?> cls6 = Class.forName("com.ss.android.ugc.aweme.setting.ui.rvmpcompose.group.privacy.cell.PrivacyItemVM", false, classLoader);
            v9 v9Var4 = xa.a;
            String str = v9Var4.c[0];
            Set hookAllMethods = HookBridge.hookAllMethods(cls2, str, new mi$after$1(cls3, cls4));
            if (!hookAllMethods.isEmpty()) {
                v9 v9Var5 = bb.a;
                String str2 = v9Var5.c[0];
                Set hookAllMethods2 = HookBridge.hookAllMethods(cls5, str2, new mi$before$1());
                if (!hookAllMethods2.isEmpty()) {
                    v9 v9Var6 = ab.a;
                    String str3 = v9Var6.c[0];
                    Set hookAllMethods3 = HookBridge.hookAllMethods(cls6, str3, new mi$before$2(classLoader));
                    if (!hookAllMethods3.isEmpty()) {
                        w7 w7Var = wa.a;
                        Pair pair = TuplesKt.to(w7Var, wa.b);
                        Pair pair2 = TuplesKt.to(w7Var, wa.c);
                        w7 w7Var2 = za.a;
                        for (Pair pair3 : CollectionsKt.listOf(new Pair[]{pair, pair2, TuplesKt.to(w7Var2, za.c), TuplesKt.to(w7Var2, za.b)})) {
                            w7 w7Var3 = (w7) pair3.component1();
                            v9 v9Var7 = (v9) pair3.component2();
                            try {
                                Result.Companion companion = Result.Companion;
                                cls = Class.forName(w7Var3.b, false, classLoader);
                                String[] strArr = (String[]) v9Var7.c.clone();
                                Set set = ArraysKt.toSet(strArr);
                                Method[] declaredMethods = cls.getDeclaredMethods();
                                arrayList = new ArrayList();
                                for (Method method : declaredMethods) {
                                    if (set.contains(method.getName())) {
                                        arrayList.add(method);
                                    }
                                }
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.Companion;
                                obj = ResultCompat.constructor(ResultKt.createFailure(th));
                            }
                            if (!arrayList.isEmpty()) {
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj2 = arrayList.get(i);
                                    i++;
                                    Method method2 = (Method) obj2;
                                    if (!HookBridge.deoptimizeMethod(method2)) {
                                        throw new IllegalStateException(("Failed to deoptimize " + cls.getName() + "#" + method2.getName()).toString());
                                    }
                                }
                                arrayList.size();
                                obj = ResultCompat.constructor(Unit.INSTANCE);
                                Throwable th2 = ResultCompat.exceptionOrNull(obj);
                                if (th2 != null) {
                                    g7.a(6, g7.a("Unable to deoptimize settings caller " + v9Var7, new Object[0]), th2);
                                }
                            } else {
                                throw new IllegalStateException(("No methods matched " + v9Var7).toString());
                            }
                        }
                        v9 v9Var8 = xa.a;
                        v9 v9Var9 = ab.a;
                        return;
                    }
                    throw new IllegalStateException(("No methods matched " + v9Var6).toString());
                }
                throw new IllegalStateException(("No methods matched " + v9Var5).toString());
            }
            throw new IllegalStateException(("No methods matched " + v9Var4).toString());
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public static final void c() {
        Object obj;
        Object obj2;
        mi miVar = a;
        try {
            Result.Companion companion = Result.Companion;
            miVar.getClass();
            a();
            obj = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Notification icon hook unavailable", new Object[0]), th2);
        }
        mi miVar2 = a;
        try {
            Result.Companion companion3 = Result.Companion;
            miVar2.getClass();
            b();
            obj2 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th3));
        }
        Throwable th4 = ResultCompat.exceptionOrNull(obj2);
        if (th4 != null) {
            g7.a(6, g7.a("Settings row hook unavailable", new Object[0]), th4);
        }
    }

    public static void c(java.lang.Object[] r4) {
        /*
            java.lang.Object r4 = ni.shikatu.kotlin.collections.ArraysKt.firstOrNull(r4)
            if (r4 == 0) goto L5b
            boolean r0 = r4 instanceof android.content.Context
            if (r0 == 0) goto Ld
            android.content.Context r4 = (android.content.Context) r4
            goto L59
        Ld:
            r0 = 0
            ni.shikatu.kotlin.Result$Companion r1 = ni.shikatu.kotlin.Result.Companion     // Catch: java.lang.Throwable -> L43
            Z.e9 r1 = Z.va.a     // Catch: java.lang.Throwable -> L43
            java.lang.Class r1 = r4.getClass()     // Catch: java.lang.Throwable -> L43
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch: java.lang.Throwable -> L43
            java.lang.String r2 = "X.0mik"
            r3 = 0
            java.lang.Class r1 = java.lang.Class.forName(r2, r3, r1)     // Catch: java.lang.Throwable -> L43
            boolean r1 = r1.isInstance(r4)     // Catch: java.lang.Throwable -> L43
            if (r1 != 0) goto L28
            goto L3d
        L28:
            Z.e9 r1 = Z.va.a     // Catch: java.lang.Throwable -> L43
            java.lang.Class r2 = r4.getClass()     // Catch: java.lang.Throwable -> L43
            java.lang.reflect.Field r1 = r1.a(r2)     // Catch: java.lang.Throwable -> L43
            java.lang.Object r4 = r1.get(r4)     // Catch: java.lang.Throwable -> L43
            boolean r1 = r4 instanceof android.content.Context     // Catch: java.lang.Throwable -> L43
            if (r1 == 0) goto L3d
            android.content.Context r4 = (android.content.Context) r4     // Catch: java.lang.Throwable -> L43
            goto L3e
        L3d:
            r4 = r0
        L3e:
            java.lang.Object r4 = ni.shikatu.kotlin.Result.constructor-impl(r4)     // Catch: java.lang.Throwable -> L43
            goto L4e
        L43:
            r4 = move-exception
            ni.shikatu.kotlin.Result$Companion r1 = ni.shikatu.kotlin.Result.Companion
            java.lang.Object r4 = ni.shikatu.kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = ni.shikatu.kotlin.Result.constructor-impl(r4)
        L4e:
            boolean r1 = ni.shikatu.kotlin.Result.isFailure-impl(r4)
            if (r1 == 0) goto L55
            goto L56
        L55:
            r0 = r4
        L56:
            r4 = r0
            android.content.Context r4 = (android.content.Context) r4
        L59:
            if (r4 != 0) goto L5f
        L5b:
            android.content.Context r4 = com.windukk.mod.Main.a()
        L5f:
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<Z.sf> r1 = Z.sf.class
            r0.<init>(r4, r1)
            boolean r1 = r4 instanceof android.app.Activity
            if (r1 != 0) goto L6f
            r1 = 268435456(0x10000000, float:2.524355E-29)
            r0.addFlags(r1)
        L6f:
            r4.startActivity(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.mi.c(java.lang.Object[]):void");
    }

    public static final void a(mi miVar, HookMethod.HookMethodParam hookMethodParam, Class cls) {
        miVar.getClass();
        Object result = hookMethodParam.getResult();
        List list = result instanceof List ? (List) result : null;
        if (list == null) {
            return;
        }
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (a(it.next())) {
                    return;
                }
            }
        }
        ArrayList arrayList = new ArrayList(list.size() + 1);
        arrayList.addAll(list);
        arrayList.add(a.a(cls));
        hookMethodParam.setResult(arrayList);
        if (e) {
            return;
        }
        e = true;
    }

    public static void a() {
        Method method = Notification.Builder.class.getMethod("setSmallIcon", Icon.class);
        HookBridge.hookMethod(method, new mi$before$3());
    }

    public final Object a(Class cls) {
        Object obj;
        Object obj2 = b;
        if (obj2 != null) {
            return obj2;
        }
        synchronized (this) {
            obj = b;
            if (obj == null) {
                obj = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() {
                    @Override
                    public final Object invoke(Object obj3, Method method, Object[] objArr) {
                        return mi.a(obj3, method, objArr);
                    }
                });
                b = obj;
            }
        }
        return obj;
    }

    public static final Object a(Object obj, Method method, Object[] objArr) {
        if (Intrinsics.areEqual(method.getDeclaringClass(), Object.class)) {
            mi miVar = a;
            String decrypt = "TTModSettingsItem";
            miVar.getClass();
            return a(obj, method, objArr, decrypt);
        }
        String name = method.getName();
        if (name == null) {
            return null;
        }
        switch (name.hashCode()) {
            case -1916181345:
                if (!name.equals("getIdentifier")) {
                    return null;
                }
                break;
            case -1249358039:
                if (!name.equals("getKey")) {
                    return null;
                }
                break;
            case -1249349532:
                if (!name.equals("getTag")) {
                    return null;
                }
                break;
            case -1029400035:
                if (name.equals("getContentType")) {
                    return "ttmod_settings_cell";
                }
                return null;
            case -309468417:
                if (name.equals("getHeadingItem")) {
                    return Boolean.FALSE;
                }
                return null;
            default:
                return null;
        }
        return "ttmod_settings";
    }

    public static final Unit a(Object[] objArr) {
        a.getClass();
        c(objArr);
        return Unit.INSTANCE;
    }

    public static boolean a(Object obj) {
        Object obj2;
        if (obj != b) {
            String decrypt = "ttmod_settings";
            v9 v9Var = ya.a;
            if (obj != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    Object invoke = v9Var.a(obj.getClass(), new Class[0]).invoke(obj, null);
                    obj2 = ResultCompat.constructor(invoke instanceof String ? (String) invoke : null);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = ResultCompat.constructor(ResultKt.createFailure(th));
                }
                r3 = (String) (ResultCompat.isFailure(obj2) ? null : obj2);
            }
            if (!Intrinsics.areEqual(decrypt, r3)) {
                return false;
            }
        }
        return true;
    }

    public static Object a(final ClassLoader classLoader, Class cls, final String str, final Function1 function1) {
        Object newProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() {
            @Override
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                return mi.a(str, function1, classLoader, obj, method, objArr);
            }
        });
        return newProxyInstance;
    }

    public static final Object a(String str, Function1 function1, ClassLoader classLoader, Object obj, Method method, Object[] objArr) {
        Object obj2;
        Object obj3;
        Object obj4;
        if (Intrinsics.areEqual(method.getDeclaringClass(), Object.class)) {
            a.getClass();
            return a(obj, method, objArr, str);
        }
        if (!Intrinsics.areEqual(method.getName(), "invoke")) {
            return null;
        }
        if (objArr == null) {
            objArr = new Object[0];
        }
        function1.invoke(objArr);
        a.getClass();
        try {
            Result.Companion companion = Result.Companion;
            e9 e9Var = p9.a;
            obj2 = ResultCompat.constructor(Class.forName("kotlin.Unit", false, classLoader));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(obj2)) {
            obj2 = null;
        }
        Class cls = (Class) obj2;
        if (cls == null) {
            return null;
        }
        try {
            Result.Companion companion3 = Result.Companion;
            obj3 = ResultCompat.constructor(cls.getField("INSTANCE").get(null));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj3 = ResultCompat.constructor(ResultKt.createFailure(th2));
        }
        if (ResultCompat.exceptionOrNull(obj3) == null) {
            return obj3;
        }
        try {
            Result.Companion companion5 = Result.Companion;
            obj4 = ResultCompat.constructor(p9.a.a(cls).get(null));
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.Companion;
            obj4 = ResultCompat.constructor(ResultKt.createFailure(th3));
        }
        if (ResultCompat.isFailure(obj4)) {
            return null;
        }
        return obj4;
    }

    public static Object a(Object obj, Method method, Object[] objArr, String str) {
        String name = method.getName();
        if (name != null) {
            int hashCode = name.hashCode();
            if (hashCode != -1776922004) {
                if (hashCode != -1295482945) {
                    if (hashCode == 147696667 && name.equals("hashCode")) {
                        return Integer.valueOf(System.identityHashCode(obj));
                    }
                } else if (name.equals("equals")) {
                    return Boolean.valueOf(obj == (objArr != null ? ArraysKt.firstOrNull(objArr) : null));
                }
            } else if (name.equals("toString")) {
                return str;
            }
        }
        return null;
    }

    public static void a(Throwable th) {
        if (d) {
            return;
        }
        d = true;
        g7.a(6, g7.a("Settings row error", new Object[0]), th);
    }

    public static Object a(ClassLoader classLoader) {
        Object obj;
        Class<?> cls = Class.forName("X.0BMm", false, classLoader);
        Class<?> cls2 = Class.forName("X.1CdZ", false, classLoader);
        Class<?> cls3 = Class.forName("kotlin.jvm.functions.Function1", false, classLoader);
        Class<?> cls4 = Class.forName("kotlin.jvm.functions.Function2", false, classLoader);
        Constructor<?> declaredConstructor = cls2.getDeclaredConstructor(cls, cls, String.class, String.class, String.class, cls3, cls4);
        declaredConstructor.setAccessible(true);
        Object a2 = a(classLoader, cls3, "TTModSettingsClick", new Function1() {
            public final Object invoke(Object obj2) {
                return mi.a((Object[]) obj2);
            }
        });
        Object a3 = a(classLoader, cls4, "TTModSettingsAction", new Function1() {
            public final Object invoke(Object obj2) {
                return mi.b((Object[]) obj2);
            }
        });
        try {
            Constructor<?> declaredConstructor2 = cls.getDeclaredConstructor(Integer.TYPE);
            declaredConstructor2.setAccessible(true);
            obj = declaredConstructor2.newInstance(2130976933);
        } catch (Throwable th) {
            a(th);
            obj = null;
        }
        Object newInstance = declaredConstructor.newInstance(obj, null, "", "ttmod_settings", k7.a("settings_title", "Mod Settings"), a2, a3);
        return newInstance;
    }

    public static final Unit b(Object[] objArr) {
        a.getClass();
        c(objArr);
        return Unit.INSTANCE;
    }
}
