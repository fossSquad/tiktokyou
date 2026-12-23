package Z;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.SystemClock;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import ni.shikatu.kotlin.Lazy;
import ni.shikatu.kotlin.LazyKt;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.collections.ArraysKt;
import ni.shikatu.kotlin.collections.SetsKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class pg {
    public static final pg a;
    public static final ConcurrentHashMap b;
    public static final Object c;
    public static final Lazy d;
    public static final Lazy e;
    public static final Lazy f;
    public static final Lazy g;
    public static long h;
    public static final Set i;
    public static final ConcurrentHashMap j;
    public static final ConcurrentHashMap k;
    public static final Lazy l;

    static {
        a = new pg();
        i = SetsKt.setOf(new String[]{"save", "save_photo", "now_save", "save_no_watermark"});
        b = new ConcurrentHashMap();
        j = new ConcurrentHashMap();
        k = new ConcurrentHashMap();
        c = new Object();
        d = LazyKt.lazy(new Function0() {
            public final Object invoke() {
                return pg.a();
            }
        });
        e = LazyKt.lazy(new Function0() {
            public final Object invoke() {
                return pg.c();
            }
        });
        f = LazyKt.lazy(new Function0() {
            public final Object invoke() {
                return pg.b();
            }
        });
        l = LazyKt.lazy(new Function0() {
            public final Object invoke() {
                return pg.e();
            }
        });
        g = LazyKt.lazy(new Function0() {
            public final Object invoke() {
                return pg.d();
            }
        });
    }

    public static final Set a() {
        String[] strArr = (String[]) com.windukk.mod.l0.f.c.clone();
        return ArraysKt.toSet(strArr);
    }

    public static final String b() {
        return com.windukk.mod.l0.d.c[0];
    }

    public static final String c() {
        return com.windukk.mod.l0.c.c[0];
    }

    public static final String d() {
        return com.windukk.mod.l0.e.c[0];
    }

    public static final String e() {
        return com.windukk.mod.l0.g.c[0];
    }

    public static Aweme b(Object obj) {
        Object obj2;
        ConcurrentHashMap concurrentHashMap = b;
        Class<?> cls = obj.getClass();
        Object obj3 = concurrentHashMap.get(cls);
        if (obj3 == null) {
            pg pgVar = a;
            Class<?> cls2 = obj.getClass();
            pgVar.getClass();
            obj3 = a(cls2, Aweme.class);
            if (obj3 == null) {
                obj3 = c;
            }
            Object putIfAbsent = concurrentHashMap.putIfAbsent(cls, obj3);
            if (putIfAbsent != null) {
                obj3 = putIfAbsent;
            }
        }
        Field field = obj3 instanceof Field ? (Field) obj3 : null;
        if (field == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            Object obj4 = field.get(obj);
            obj2 = ResultCompat.constructor(obj4 instanceof Aweme ? (Aweme) obj4 : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        return (Aweme) (ResultCompat.isFailure(obj2) ? null : obj2);
    }

    public static Aweme a(Object obj, Class cls, int i2) {
        Object obj2;
        if (i2 > 3) {
            return null;
        }
        Aweme b2 = b(obj);
        if (b2 != null) {
            return b2;
        }
        ConcurrentHashMap concurrentHashMap = j;
        Class<?> cls2 = obj.getClass();
        Object obj3 = concurrentHashMap.get(cls2);
        if (obj3 == null) {
            pg pgVar = a;
            Class<?> cls3 = obj.getClass();
            pgVar.getClass();
            obj3 = a(cls3, cls);
            if (obj3 == null) {
                obj3 = c;
            }
            Object putIfAbsent = concurrentHashMap.putIfAbsent(cls2, obj3);
            if (putIfAbsent != null) {
                obj3 = putIfAbsent;
            }
        }
        Field field = obj3 instanceof Field ? (Field) obj3 : null;
        if (field == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj2 = ResultCompat.constructor(field.get(obj));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(obj2)) {
            obj2 = null;
        }
        if (obj2 == null || obj2 == obj) {
            return null;
        }
        return a(obj2, cls, i2 + 1);
    }

    public static Aweme a(Object obj) {
        Object obj2;
        String str;
        Object obj3;
        Object obj4;
        if (obj == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = k;
        Class<?> cls = obj.getClass();
        Object obj5 = concurrentHashMap.get(cls);
        Object obj6 = obj5;
        if (obj5 == null) {
            pg pgVar = a;
            String decrypt = "itemType";
            pgVar.getClass();
            for (Class<?> cls2 = obj.getClass(); cls2 != null && !Intrinsics.areEqual(cls2, Object.class); cls2 = cls2.getSuperclass()) {
                try {
                    Result.Companion companion = Result.Companion;
                    obj4 = ResultCompat.constructor(cls2.getDeclaredField(decrypt));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj4 = ResultCompat.constructor(ResultKt.createFailure(th));
                }
                if (ResultCompat.isFailure(obj4)) {
                    obj4 = null;
                }
                Field field = (Field) obj4;
                if (field != null && !Modifier.isStatic(field.getModifiers())) {
                    field.setAccessible(true);
                    obj3 = field;
                    break;
                }
            }
            obj3 = null;
            if (obj3 == null) {
                obj3 = c;
            }
            Object putIfAbsent = concurrentHashMap.putIfAbsent(cls, obj3);
            obj6 = obj3;
            if (putIfAbsent != null) {
                obj6 = putIfAbsent;
            }
        }
        Field field2 = obj6 instanceof Field ? (Field) obj6 : null;
        if (field2 != null) {
            try {
                Result.Companion companion3 = Result.Companion;
                Object obj7 = field2.get(obj);
                obj2 = ResultCompat.constructor(obj7 instanceof String ? (String) obj7 : null);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = ResultCompat.constructor(ResultKt.createFailure(th2));
            }
            if (ResultCompat.isFailure(obj2)) {
                obj2 = null;
            }
            str = (String) obj2;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "comment")) {
            return null;
        }
        return b(obj);
    }

    public static Field a(Class cls, Class cls2) {
        while (cls != null && !Intrinsics.areEqual(cls, Object.class)) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (!Modifier.isStatic(field.getModifiers()) && cls2.isAssignableFrom(field.getType())) {
                    field.setAccessible(true);
                    return field;
                }
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    public static Object a(Class cls, final Object obj, final Aweme aweme, final boolean z, final boolean z2) {
        Object newProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() {
            @Override
            public final Object invoke(Object obj2, Method method, Object[] objArr) {
                return pg.a(obj, aweme, z, z2, obj2, method, objArr);
            }
        });
        return newProxyInstance;
    }

    public static final java.lang.Object a(java.lang.Object r16, com.ss.android.ugc.aweme.feed.model.Aweme r17, boolean r18, boolean r19, java.lang.Object r20, java.lang.reflect.Method r21, java.lang.Object[] r22) {

        throw new UnsupportedOperationException("Method not decompiled: Z.pg.a(java.lang.Object, com.ss.android.ugc.aweme.feed.model.Aweme, boolean, boolean, java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
    }

    public static Object a(Class cls) {
        if (Intrinsics.areEqual(cls, Boolean.TYPE)) {
            return Boolean.FALSE;
        }
        if (Intrinsics.areEqual(cls, Integer.TYPE)) {
            return 0;
        }
        if (Intrinsics.areEqual(cls, Long.TYPE)) {
            return 0L;
        }
        if (Intrinsics.areEqual(cls, Float.TYPE)) {
            return Float.valueOf(0.0f);
        }
        if (Intrinsics.areEqual(cls, Double.TYPE)) {
            return Double.valueOf(0.0d);
        }
        if (Intrinsics.areEqual(cls, Short.TYPE)) {
            return (short) 0;
        }
        if (Intrinsics.areEqual(cls, Byte.TYPE)) {
            return (byte) 0;
        }
        return Intrinsics.areEqual(cls, Character.TYPE) ? (char) 0 : null;
    }

    public static void a(Object obj, final Aweme aweme, final boolean z) {
        Object obj2;
        long uptimeMillis = SystemClock.uptimeMillis();
        if (uptimeMillis - h < 600) {
            return;
        }
        h = uptimeMillis;
        final Activity activity = null;
        if (obj instanceof View) {
            obj2 = ((View) obj).getContext();
        } else {
            obj2 = obj instanceof Context ? (Context) obj : null;
        }
        while (true) {
            if (!(obj2 instanceof ContextWrapper)) {
                break;
            }
            if (obj2 instanceof Activity) {
                activity = (Activity) obj2;
                break;
            }
            obj2 = ((ContextWrapper) obj2).getBaseContext();
        }
        if (activity == null && (activity = (Activity) f3.f.get()) == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() {
            @Override
            public final void run() {
                pg.a(z, activity, aweme);
            }
        });
    }

    public static final void a(boolean z, Activity activity, Aweme aweme) {
        try {
            if (z) {
                mo.a(activity, aweme);
                return;
            }
            new ik(activity, aweme).e();
        } catch (Throwable th) {
            g7.a(6, g7.a("Aweme info sheet failed", new Object[0]), th);
        }
    }
}
