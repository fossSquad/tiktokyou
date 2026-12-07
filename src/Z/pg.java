package Z;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.windukk.stable.ResourceOverlay;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import ni.shikatu.kotlin.Lazy;
import ni.shikatu.kotlin.LazyKt;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.ArraysKt;
import ni.shikatu.kotlin.io.CloseableKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class pg {
    public static final pg a;
    public static final ConcurrentHashMap b;
    public static final Object c;
    public static final Lazy d;
    public static final Lazy e;
    public static final Lazy f;
    public static final Lazy g;
    public static long h;

    static {
        a = new pg();
        b = new ConcurrentHashMap();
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
        g = LazyKt.lazy(new Function0() {
            public final Object invoke() {
                return pg.d();
            }
        });
    }

    public static final void a(Activity activity, Aweme aweme) {
        try {
            new ik(activity, aweme).e();
        } catch (Throwable th) {
            g7.a(6, g7.a("Aweme info sheet failed", new Object[0]), th);
        }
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

    public static final Set a() {
        String[] strArr = (String[]) com.windukk.mod.l0.f.c.clone();
        return ArraysKt.toSet(strArr);
    }

    public static Aweme a(Object obj) {
        Object obj2;
        Field field;
        ConcurrentHashMap concurrentHashMap = b;
        Class<?> cls = obj.getClass();
        Object obj3 = concurrentHashMap.get(cls);
        if (obj3 == null) {
            pg pgVar = a;
            pgVar.getClass();
            loop0: for (Class<?> cls2 = obj.getClass(); cls2 != null && !Intrinsics.areEqual(cls2, Object.class); cls2 = cls2.getSuperclass()) {
                Field[] declaredFields = cls2.getDeclaredFields();
                int length = declaredFields.length;
                for (int i = 0; i < length; i++) {
                    field = declaredFields[i];
                    if (!Modifier.isStatic(field.getModifiers()) && Aweme.class.isAssignableFrom(field.getType())) {
                        field.setAccessible(true);
                        break loop0;
                    }
                }
            }
            field = null;
            if (field != null) {
                obj3 = field;
            } else {
                obj3 = c;
            }
            Object putIfAbsent = concurrentHashMap.putIfAbsent(cls, obj3);
            if (putIfAbsent != null) {
                obj3 = putIfAbsent;
            }
        }
        Field field2 = obj3 instanceof Field ? (Field) obj3 : null;
        if (field2 == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            Object obj4 = field2.get(obj);
            obj2 = ResultCompat.constructor(obj4 instanceof Aweme ? (Aweme) obj4 : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        return (Aweme) (ResultCompat.isFailure(obj2) ? null : obj2);
    }

    public static Object a(Class cls, final Object obj, final Aweme aweme, final boolean z) {
        Object newProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() {
            @Override
            public final Object invoke(Object obj2, Method method, Object[] objArr) {
                return pg.a(obj, aweme, z, obj2, method, objArr);
            }
        });
        return newProxyInstance;
    }

    public static final Object a(Object obj, Aweme aweme, boolean z, Object obj2, Method method, Object[] objArr) {
        String decrypt;
        a.getClass();
        String name = method.getName();
        Class<?>[] parameterTypes = method.getParameterTypes();
        if (Intrinsics.areEqual(name, "equals") && parameterTypes.length == 1) {
            return Boolean.valueOf(obj2 == (objArr != null ? objArr[0] : null));
        }
        if (Intrinsics.areEqual(name, "hashCode") && parameterTypes.length == 0) {
            return Integer.valueOf(System.identityHashCode(obj2));
        }
        if (Intrinsics.areEqual(name, "toString") && parameterTypes.length == 0) {
            return "TTModAwemeInfoAction";
        }
        if (Intrinsics.areEqual(name, "key") && parameterTypes.length == 0) {
            return "ttmod_aweme_info";
        }
        if (Intrinsics.areEqual(name, "enable") && parameterTypes.length == 0) {
            return Boolean.TRUE;
        }
        Object value = e.getValue();
        if (Intrinsics.areEqual(name, (String) value) && parameterTypes.length == 0 && Intrinsics.areEqual(method.getReturnType(), String.class)) {
            return k7.a("aweme_info_title");
        }
        Object value2 = f.getValue();
        if (Intrinsics.areEqual(name, (String) value2) && parameterTypes.length == 0 && Intrinsics.areEqual(method.getReturnType(), Integer.TYPE)) {
            return 0;
        }
        Object value3 = g.getValue();
        if (Intrinsics.areEqual(name, (String) value3) && parameterTypes.length == 0 && Intrinsics.areEqual(method.getReturnType(), Boolean.TYPE)) {
            return Boolean.FALSE;
        }
        if (parameterTypes.length == 1 && Intrinsics.areEqual(parameterTypes[0], TextView.class)) {
            Object obj3 = objArr != null ? objArr[0] : null;
            TextView textView = obj3 instanceof TextView ? (TextView) obj3 : null;
            if (textView != null) {
                textView.setText(k7.a("aweme_info_title"));
            }
            return null;
        }
        if (parameterTypes.length == 3 && Intrinsics.areEqual(parameterTypes[0], ImageView.class)) {
            Object obj4 = objArr != null ? objArr[0] : null;
            ImageView imageView = obj4 instanceof ImageView ? (ImageView) obj4 : null;
            if (imageView == null) {
                return null;
            }
            try {
                if (hi.a(imageView.getContext())) {
                    decrypt = "ic_aweme_info_dark";
                } else if (z) {
                    decrypt = "ic_aweme_info_light_long_click_panel";
                } else {
                    decrypt = "ic_aweme_info_light";
                }
                InputStream open = ResourceOverlay.open(imageView.getContext(), "mod_icons/" + decrypt + ".png");
                try {
                    Bitmap decodeStream = BitmapFactory.decodeStream(open);
                    if (decodeStream == null) {
                        CloseableKt.closeFinally(open, (Throwable) null);
                        return null;
                    }
                    Resources resources = imageView.getResources();
                    imageView.setImageDrawable(new BitmapDrawable(resources, decodeStream));
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(open, (Throwable) null);
                    return null;
                } finally {
                }
            } catch (Throwable th) {
                g7.a(6, g7.a("Aweme info icon failed", new Object[0]), th);
                return null;
            }
        } else {
            if (((Set) d.getValue()).contains(name) && parameterTypes.length == 2) {
                a(objArr != null ? objArr[0] : null, aweme);
                return null;
            }
            try {
                if (objArr == null) {
                    objArr = new Object[0];
                }
                return method.invoke(obj, Arrays.copyOf(objArr, objArr.length));
            } catch (InvocationTargetException e2) {
                g7.a(6, g7.a(d3.a("BI7RrbdN/lOlpAvZm0adXN8m5W3UqHg/V1sHvrRKvjk=", "4q1UWAXdECEgcSdb", "aes", io.a("t041kIyfny/HsPk9G50gDYU4aETKzFiHLVfO/Uk61+wT/nbC9KIWa72NcLbkwB6L", "fCw77evHe1srkDYy", "aes", new StringBuilder(), name)), new Object[0]), e2.getTargetException());
                Class<?> returnType = method.getReturnType();
                return a((Class) returnType);
            } catch (Throwable th2) {
                Class<?> returnType2 = method.getReturnType();
                return a((Class) returnType2);
            }
        }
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

    public static void a(Object obj, final Aweme aweme) {
        Object obj2;
        long uptimeMillis = SystemClock.uptimeMillis();
        if (uptimeMillis - h < 600) {
            return;
        }
        h = uptimeMillis;
        Activity activity2 = null;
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
                activity2 = (Activity) obj2;
                break;
            }
            obj2 = ((ContextWrapper) obj2).getBaseContext();
        }
        if (activity2 == null && (activity2 = (Activity) f3.f.get()) == null) {
            return;
        }
        final Activity activity = activity2;
        activity.runOnUiThread(new Runnable() {
            @Override
            public final void run() {
                pg.a(activity, aweme);
            }
        });
    }
}
