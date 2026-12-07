package Z;

import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.windukk.hook.HookBridge;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class xl {
    public static final xl a;
    public static final ClassLoader b;
    public static Method c;
    public static Method d;
    public static Field e;
    public static Field f;
    public static List g;
    public static final Set h;

    static {
        a = new xl();
        b = xl.class.getClassLoader();
        Set synchronizedSet = Collections.synchronizedSet(new HashSet());
        h = synchronizedSet;
    }

    public static final boolean a(xl xlVar, String str) {
        xlVar.getClass();
        if (StringsKt.endsWith$default(str, "/tiktok/v1/activity_status/report", false, 2, (Object) null)) {
            ac.a.getClass();
            bc bcVar = ac.c;
            return bcVar != null && bcVar.K && bcVar.L;
        }
        if (StringsKt.endsWith$default(str, "/tiktok/user/profile/view_record/add/v1", false, 2, (Object) null)) {
            ac.a.getClass();
            bc bcVar2 = ac.c;
            return bcVar2 != null && bcVar2.K && bcVar2.O;
        }
        if (!StringsKt.endsWith$default(str, "/tiktok/story/view/report/v1", false, 2, (Object) null)) {
            return false;
        }
        ac.a.getClass();
        return ac.h();
    }

    public static final boolean b(xl xlVar, Object obj) {
        xlVar.getClass();
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue() == 1;
        }
        if (obj instanceof String) {
            return Intrinsics.areEqual(obj, "1") || StringsKt.equals((String) obj, "true", true);
        }
        return false;
    }

    public static final String c(xl xlVar, Object obj) {
        xlVar.getClass();
        Method method = c;
        if (method == null) {
            try {
                method = se.a(obj.getClass(), "request", new Class[0]);
            } catch (NoSuchMethodException e) {
                throw SneakyThrow.sneakyThrow(e);
            }
            c = method;
        }
        Object invoke;
        try {
            invoke = method.invoke(obj, null);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        if (invoke == null) {
            return null;
        }
        Method method2 = d;
        if (method2 == null) {
            method2 = null;
        }
        Object invoke2;
        try {
            invoke2 = method2.invoke(invoke, null);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        if (invoke2 instanceof String) {
            return (String) invoke2;
        }
        return null;
    }

    public static void d() throws NoSuchMethodException {
        Class a2 = com.windukk.mod.d.a.a();
        Method a3 = com.windukk.mod.d.b.a(a2, String.class, JSONObject.class);
        HookBridge.hookMethod(a3, new xl$before$1());
        Method a4 = com.windukk.mod.d.c.a(a2, String.class, Map.class);
        HookBridge.hookMethod(a4, new xl$before$2());
        Method a5 = com.windukk.mod.d.d.a(a2, String.class, Bundle.class);
        HookBridge.hookMethod(a5, new xl$before$3());
    }

    public static void e() {
        Class a2 = com.windukk.mod.f.a.a();
        String str = com.windukk.mod.f.b.c[0];
        Class cls = Integer.TYPE;
        Method b2;
        try {
            b2 = se.b(a2, str, null, 7, String.class, cls, String.class, cls, Aweme.class, String.class);
        } catch (NoSuchMethodException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        HookBridge.hookMethod(b2, new xl$before$4());
    }

    public static void f() {
        Method a2;
        try {
            a2 = com.windukk.mod.n0.b.a(com.windukk.mod.n0.a.a(), String.class, String.class);
        } catch (NoSuchMethodException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        HookBridge.hookMethod(a2, new xl$before$5());
    }

    public static final void g() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        xl xlVar = a;
        try {
            Result.Companion companion = Result.Companion;
            xlVar.getClass();
            c();
            obj = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Ghost mode network hook unavailable", new Object[0]), th2);
        }
        xl xlVar2 = a;
        try {
            Result.Companion companion3 = Result.Companion;
            xlVar2.getClass();
            b();
            obj2 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th3));
        }
        Throwable th4 = ResultCompat.exceptionOrNull(obj2);
        if (th4 != null) {
            g7.a(6, g7.a("Ghost mode IM hook unavailable", new Object[0]), th4);
        }
        xl xlVar3 = a;
        try {
            Result.Companion companion5 = Result.Companion;
            xlVar3.getClass();
            a();
            obj3 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th5) {
            Result.Companion companion6 = Result.Companion;
            obj3 = ResultCompat.constructor(ResultKt.createFailure(th5));
        }
        Throwable th6 = ResultCompat.exceptionOrNull(obj3);
        if (th6 != null) {
            g7.a(6, g7.a("Ghost mode activity fetch hook unavailable", new Object[0]), th6);
        }
        xl xlVar4 = a;
        try {
            Result.Companion companion7 = Result.Companion;
            xlVar4.getClass();
            f();
            obj4 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th7) {
            Result.Companion companion8 = Result.Companion;
            obj4 = ResultCompat.constructor(ResultKt.createFailure(th7));
        }
        Throwable th8 = ResultCompat.exceptionOrNull(obj4);
        if (th8 != null) {
            g7.a(6, g7.a("Ghost mode story view hook unavailable", new Object[0]), th8);
        }
        xl xlVar5 = a;
        try {
            Result.Companion companion9 = Result.Companion;
            xlVar5.getClass();
            e();
            obj5 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th9) {
            Result.Companion companion10 = Result.Companion;
            obj5 = ResultCompat.constructor(ResultKt.createFailure(th9));
        }
        Throwable th10 = ResultCompat.exceptionOrNull(obj5);
        if (th10 != null) {
            g7.a(6, g7.a("Ghost mode story stats hook unavailable", new Object[0]), th10);
        }
        xl xlVar6 = a;
        try {
            Result.Companion companion11 = Result.Companion;
            xlVar6.getClass();
            d();
            obj6 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th11) {
            Result.Companion companion12 = Result.Companion;
            obj6 = ResultCompat.constructor(ResultKt.createFailure(th11));
        }
        Throwable th12 = ResultCompat.exceptionOrNull(obj6);
        if (th12 != null) {
            g7.a(6, g7.a("Ghost mode story AppLog hook unavailable", new Object[0]), th12);
        }
    }

    public static void b() throws ReflectiveOperationException {
        String decrypt = "com.bytedance.im.core.proto.Request";
        ClassLoader classLoader = b;
        Class<?> cls;
        try {
            cls = Class.forName(decrypt, false, classLoader);
        } catch (ClassNotFoundException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        Class<?> cls2;
        try {
            cls2 = Class.forName("com.bytedance.im.core.proto.RequestBody", false, classLoader);
        } catch (ClassNotFoundException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        Field a2 = se.a((Class) cls, "body");
        e = a2;
        Field a3 = se.a((Class) cls2, "send_input_status_body");
        f = a3;
        g = CollectionsKt.listOf(new Field[]{se.a((Class) cls2, "mark_conversation_read_body"), se.a((Class) cls2, "batch_mark_read_body")});
        Method b2 = se.b(com.windukk.mod.a0.a.a(), com.windukk.mod.a0.b.c[0], null, 4, cls);
        HookBridge.hookMethod(b2, new xl$before$6());
    }

    public static void c() {
        String decrypt = "com.bytedance.retrofit2.CallServerInterceptor";
        ClassLoader classLoader = b;
        Class<?> cls;
        try {
            cls = Class.forName(decrypt, false, classLoader);
        } catch (ClassNotFoundException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        Method a2;
        try {
            a2 = se.a(Class.forName("com.bytedance.retrofit2.client.Request", false, classLoader), "getPath", new Class[0]);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        d = a2;
        Method[] declaredMethods = cls.getDeclaredMethods();
        Method method = null;
        boolean z = false;
        for (Method method2 : declaredMethods) {
            if (Intrinsics.areEqual(method2.getName(), "intercept") && method2.getParameterTypes().length == 1) {
                if (z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                method = method2;
                z = true;
            }
        }
        if (z) {
            HookBridge.hookMethod(method, new xl$before$7());
            return;
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final boolean a(xl xlVar, Object obj) {
        Object obj2;
        xlVar.getClass();
        if (!(obj instanceof Aweme)) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj2 = ResultCompat.constructor(Boolean.valueOf(((Aweme) obj).isTikTokStory || ((Aweme) obj).story != null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (ResultCompat.isFailure(obj2)) {
            obj2 = bool;
        }
        return ((Boolean) obj2).booleanValue();
    }

    public static void a() {
        v9 v9Var = com.windukk.mod.c.a;
        Class<?> cls;
        try {
            cls = Class.forName("X.02wj", false, w7.class.getClassLoader());
        } catch (ClassNotFoundException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        Class cls2 = Boolean.TYPE;
        Method a2;
        try {
            a2 = v9Var.a(Class.forName(v9Var.a.b), List.class, cls, cls2, cls2);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        HookBridge.hookMethod(a2, new xl$before$8());
    }
}
