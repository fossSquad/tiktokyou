package Z;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.windukk.hook.HookBridge;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class el {
    public static final String[] a;
    public static final String[] b;
    public static final Handler c;
    public static Field d;
    public static Field e;
    public static Field f;
    public static Constructor g;
    public static Class h;
    public static Object i;

    static {
        a = new String[]{"icon_image", "icon_arrow_down_to_line"};
        b = new String[]{"com.zhiliaoapp.musically", "com.ss.android.ugc.trill"};
        c = new Handler(Looper.getMainLooper());
    }

    public static ArrayList a(final Fragment fragment, Object obj, final Comment comment, final WeakReference weakReference) throws ReflectiveOperationException {
        int i2;
        Constructor<?> constructor;
        Object obj2;
        Context context;
        if (!(obj instanceof List)) {
            return null;
        }
        synchronized (el.class) {
            if (g == null) {
                e9 e9Var = com.windukk.mod.j.a;
                Class<?> cls = Class.forName("X.17d6");
                ClassLoader classLoader = cls.getClassLoader();
                Class<?> cls2 = Class.forName("kotlin.jvm.functions.Function0", false, classLoader);
                Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
                int length = declaredConstructors.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        constructor = null;
                        break;
                    }
                    constructor = declaredConstructors[i3];
                    Class<?>[] parameterTypes = constructor.getParameterTypes();
                    if (parameterTypes.length == 6 && parameterTypes[0] == String.class && parameterTypes[1] == Integer.class && parameterTypes[2] == String.class && parameterTypes[3] == cls2 && parameterTypes[5] == Integer.TYPE) {
                        break;
                    }
                    i3++;
                }
                if (constructor != null) {
                    constructor.setAccessible(true);
                    d = com.windukk.mod.j.a.a(cls);
                    e = com.windukk.mod.j.b.a(cls);
                    f = com.windukk.mod.k.a.a(e.getType());
                    h = cls2;
                    try {
                        e9 e9Var2 = p9.a;
                        Class<?> cls3 = Class.forName("kotlin.Unit", false, classLoader);
                        try {
                            obj2 = cls3.getField("INSTANCE").get(null);
                        } catch (Throwable th) {
                            obj2 = p9.a.a(cls3).get(null);
                        }
                    } catch (Throwable th2) {
                        obj2 = null;
                    }
                    i = obj2;
                    g = constructor;
                } else {
                    throw new NoSuchMethodException(cls.getName() + " default-mask constructor");
                }
            }
        }
        List list = (List) obj;
        int i4 = -1;
        for (i2 = 0; i2 < list.size(); i2++) {
            Object obj3 = list.get(i2);
            if (g.getDeclaringClass().isInstance(obj3)) {
                Object obj4 = d.get(obj3);
                if ("ttu_save_comment_image".equals(obj4)) {
                    return null;
                }
                if ("copy".equals(obj4) && i4 < 0) {
                    i4 = i2;
                }
            }
        }
        if (i4 < 0 || (context = fragment.getContext()) == null) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        String decrypt = "ttu_save_comment_image";
        return a(list, i4 + 1, g.newInstance(decrypt, a(context.getResources(), context.getPackageName(), a), k7.a("comment_save_image", "Сохранить как изображение"), a(decrypt, new Runnable() {
            @Override
            public final void run() {
                el.a(fragment, weakReference, applicationContext, comment);
            }
        }), null, 48), list.get(i4), 16);
    }

    public static ArrayList a(Fragment fragment, Object obj, Comment comment, Object obj2) throws ReflectiveOperationException {
        Object a2;
        if (obj instanceof List) {
            Boolean bool = Boolean.TRUE;
            v9 v9Var = com.windukk.mod.s0.a;
            if (bool.equals(v9Var.a(Class.forName(v9Var.a.b), new Class[0]).invoke(null, null))) {
                List list = (List) obj;
                int i2 = -1;
                int i3 = -1;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    Object obj3 = list.get(i4);
                    if (g.getDeclaringClass().isInstance(obj3)) {
                        Object obj4 = d.get(obj3);
                        if ("repost".equals(obj4)) {
                            return null;
                        }
                        if (i3 < 0) {
                            i3 = i4;
                        }
                        if ("ttu_save_comment_image".equals(obj4)) {
                            i2 = i4;
                        }
                    }
                }
                Context context = fragment.getContext();
                if (context == null || (a2 = a(fragment, context, comment, obj2)) == null) {
                    return null;
                }
                if (i2 >= 0) {
                    return a(list, i2 + 1, a2, list.get(i2), 16);
                }
                if (i3 >= 0) {
                    return a(list, i3, a2, list.get(i3), 1);
                }
                return a(list, 0, a2, (Object) null, 17);
            }
        }
        return null;
    }

    public static Object a(final Fragment fragment, Context context, Comment comment, Object obj) throws ReflectiveOperationException {
        Class<?> cls = obj.getClass();
        if (com.windukk.mod.l.d.a(cls).getBoolean(obj) || com.windukk.mod.l.b.a(cls).getBoolean(obj) || com.windukk.mod.l.e.a(cls).getInt(obj) != 0) {
            return null;
        }
        e9 awemeField = com.windukk.mod.i.d;
        Object aweme = awemeField.a(Class.forName(awemeField.a.b)).get(null);
        e9 targetField = com.windukk.mod.i.e;
        final Object target = targetField.a(Class.forName(targetField.a.b)).get(null);
        if (aweme == null || target == null) {
            return null;
        }
        boolean flag = com.windukk.mod.l.c.a(cls).getBoolean(obj);
        v9 canRepost = com.windukk.mod.r0.a;
        Method canRepostMethod = canRepost.a(Class.forName(canRepost.a.b), new Class[]{Comment.class, com.ss.android.ugc.aweme.feed.model.Aweme.class, Boolean.TYPE});
        if (!Boolean.TRUE.equals(canRepostMethod.invoke(null, comment, aweme, Boolean.valueOf(flag)))) {
            return null;
        }
        Object repostState = com.windukk.mod.l.f.a(cls).get(obj);
        boolean reposted = false;
        if (repostState != null) {
            e9 repostedField = com.windukk.mod.r0.c;
            reposted = repostedField.a(Class.forName(repostedField.a.b)).getBoolean(repostState);
        }
        String label = reposted
                ? k7.a("comment_remove_repost", "Удалить репост комментария")
                : k7.a("comment_repost", "Репост комментария");
        String icon = reposted ? "icon_repost_tick" : "icon_repost";
        v9 repostAction = com.windukk.mod.r0.b;
        final Method repostMethod = repostAction.a(Class.forName(repostAction.a.b), new Class[0]);
        String key = "repost";
        Integer iconId = a(context.getResources(), context.getPackageName(), icon);
        Constructor constructor = g;
        Object listener = a(key, new Runnable() {
            @Override
            public final void run() {
                el.a(repostMethod, target, fragment);
            }
        });
        return constructor.newInstance(key, iconId, label, listener, null, Integer.valueOf(48));
    }

    public static void a(Method method, Object obj, Fragment fragment) {
        try {
            method.invoke(obj, null);
            a(fragment);
        } catch (ReflectiveOperationException e2) {
            String decrypt = "Comment repost click error";
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(decrypt), e2);
        }
    }

    public static ArrayList a(List list, int i2, Object obj, Object obj2, int i3) throws IllegalAccessException {
        Object obj3 = e.get(obj);
        Object obj4 = obj2 == null ? null : e.get(obj2);
        if (obj3 != null) {
            if (obj2 == null) {
                Field field = f;
                field.setInt(obj3, i3 | field.getInt(obj3));
            } else if (obj4 != null) {
                int i4 = f.getInt(obj4);
                f.setInt(obj4, (~i3) & i4);
                Field field2 = f;
                field2.setInt(obj3, (i4 & i3) | field2.getInt(obj3));
            }
        }
        try {
            list.add(i2, obj);
            return null;
        } catch (UnsupportedOperationException e2) {
            ArrayList arrayList = new ArrayList(list);
            arrayList.add(i2, obj);
            return arrayList;
        }
    }

    public static Object a(final String str, final Runnable runnable) {
        return Proxy.newProxyInstance(h.getClassLoader(), new Class[]{h}, new InvocationHandler() {
            @Override
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                return el.a(str, runnable, obj, method, objArr);
            }
        });
    }

    public static Object a(String str, Runnable runnable, Object obj, Method method, Object[] objArr) {
        if (method.getDeclaringClass() == Object.class) {
            String name = method.getName();
            int hashCode = name.hashCode();
            if (hashCode != -1776922004) {
                if (hashCode != -1295482945) {
                    if (hashCode == 147696667 && name.equals("hashCode")) {
                        return Integer.valueOf(System.identityHashCode(obj));
                    }
                } else if (name.equals("equals")) {
                    boolean z = false;
                    if (objArr != null && objArr.length == 1 && obj == objArr[0]) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
            } else if (name.equals("toString")) {
                return str;
            }
            return null;
        }
        if (!"invoke".equals(method.getName())) {
            return null;
        }
        try {
            runnable.run();
        } catch (Throwable th) {
            String a2 = dm.a("FBPWonJ1FtmHTJo5+WsoT8XbKyJIn49KEHIbaN8KCWYD8CFm+B2nDyPKVJya/xDM", "UxTnl02HCxX81C8k", "aes", new StringBuilder(), str);
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(a2), th);
        }
        return i;
    }

    public static Integer a(Resources resources, String str, String... strArr) {
        for (String str2 : strArr) {
            int identifier = resources.getIdentifier(str2, "raw", str);
            int i2 = 0;
            while (identifier == 0) {
                String[] strArr2 = b;
                if (i2 >= strArr2.length) {
                    break;
                }
                identifier = resources.getIdentifier(str2, "raw", strArr2[i2]);
                i2++;
            }
            if (identifier != 0) {
                return Integer.valueOf(identifier);
            }
        }
        return null;
    }

    public static void a(Fragment fragment, WeakReference weakReference, final Context context, final Comment comment) {
        View view;
        Activity activity;
        Context baseContext;
        View view2;
        final ArrayList arrayList = new ArrayList();
        if (weakReference != null) {
            Object obj = weakReference.get();
            if ((obj instanceof Fragment) && (view2 = ((Fragment) obj).getView()) != null) {
                arrayList.add(view2);
            }
        } else {
            try {
                e9 e9Var = x7.a;
                Class<?> cls = Class.forName("X.17lx");
                Field a2 = x7.a.a(cls);
                for (Class<?> cls2 = fragment.getClass(); cls2 != null && cls2 != Fragment.class; cls2 = cls2.getSuperclass()) {
                    for (Field field : cls2.getDeclaredFields()) {
                        field.setAccessible(true);
                        Object obj2 = field.get(fragment);
                        if (cls.isInstance(obj2)) {
                            Object obj3 = a2.get(obj2);
                            if (obj3 instanceof WeakReference) {
                                Object obj4 = ((WeakReference) obj3).get();
                                if ((obj4 instanceof Fragment) && (view = ((Fragment) obj4).getView()) != null) {
                                    arrayList.add(view);
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                String decrypt = "Comment image list fragment lookup error";
                Object obj5 = g7.a;
                g7.a(6, String.valueOf(decrypt), th);
            }
        }
        Context context2 = fragment.getContext();
        while (context2 != null) {
            if (context2 instanceof Activity) {
                activity = (Activity) context2;
                break;
            } else if (!(context2 instanceof ContextWrapper) || (baseContext = ((ContextWrapper) context2).getBaseContext()) == context2) {
                break;
            } else {
                context2 = baseContext;
            }
        }
        activity = null;
        if (activity != null && activity.getWindow() != null) {
            arrayList.add(activity.getWindow().getDecorView());
        }
        a(fragment);
        c.postDelayed(new Runnable() {
            @Override
            public final void run() {
                fl.a(context, arrayList, comment);
            }
        }, 350L);
    }

    public static void a(Fragment fragment) {
        for (Fragment fragment2 = fragment; fragment2 != null; fragment2 = fragment2.getParentFragment()) {
            try {
                if (fragment2 instanceof DialogFragment) {
                    ((DialogFragment) fragment2).dismissAllowingStateLoss();
                    return;
                }
            } catch (Throwable th) {
                String decrypt = "Comment image panel dismiss error";
                Object obj = g7.a;
                g7.a(6, String.valueOf(decrypt), th);
                return;
            }
        }
        for (Class<?> cls = fragment.getClass(); cls != null && cls != Fragment.class; cls = cls.getSuperclass()) {
            for (Field field : cls.getDeclaredFields()) {
                if (DialogFragment.class.isAssignableFrom(field.getType())) {
                    field.setAccessible(true);
                    Object obj2;
                    try {
                        obj2 = field.get(fragment);
                    } catch (IllegalAccessException e) {
                        throw SneakyThrow.sneakyThrow(e);
                    }
                    if (obj2 instanceof DialogFragment) {
                        ((DialogFragment) obj2).dismissAllowingStateLoss();
                        return;
                    }
                }
            }
        }
    }

    public static void a(v9 v9Var, e9 e9Var, e9 e9Var2, e9 e9Var3) {
        try {
            Class<?> a2 = v9Var.a.a();
            Method a3 = v9Var.a(a2, List.class);
            Field field = null;
            Field a4 = e9Var2 == null ? null : e9Var2.a(a2);
            Field a5 = e9Var.a(a4 == null ? a2 : a4.getType());
            if (e9Var3 != null) {
                field = e9Var3.a(a2);
            }
            HookBridge.hookMethod(a3, new dl(a4, a5, field));
            a2.getClass();
            a3.getName();
        } catch (Throwable th) {
            String str = "Comment image menu hook error on " + v9Var.a.b;
            Object obj = g7.a;
            g7.a(6, String.valueOf(str), th);
        }
    }
}
