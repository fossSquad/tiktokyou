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
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.windukk.hook.HookBridge;
import com.windukk.mod.hooks.CommentSelectionHooks;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;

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
    public static final String[] j;
    public static Class k;
    public static Constructor l;

    static {
        a = new String[]{"icon_multiple_select", "icon_checkbox_on_rectangle", "icon_image"};
        j = new String[]{"icon_arrow_turn_up_right", "icon_paperplane"};
        b = new String[]{"com.zhiliaoapp.musically", "com.ss.android.ugc.trill"};
        c = new Handler(Looper.getMainLooper());
    }

    public static java.util.ArrayList a(final androidx.fragment.app.Fragment r32, java.lang.Object r33, final com.ss.android.ugc.aweme.comment.model.Comment r34, java.lang.Object r35, java.lang.Object r36, final java.lang.ref.WeakReference r37, boolean r38) {

        throw new UnsupportedOperationException("Method not decompiled: Z.el.a(androidx.fragment.app.Fragment, java.lang.Object, com.ss.android.ugc.aweme.comment.model.Comment, java.lang.Object, java.lang.Object, java.lang.ref.WeakReference, boolean):java.util.ArrayList");
    }

    public static void a(Context context, List list, Comment comment) {
        com.windukk.mod.hooks.commentimage.a aVar;
        CommentSelectionHooks.a();
        try {
            ExecutorService executorService = fl.a;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    aVar = null;
                    break;
                } else {
                    aVar = fl.a((View) it.next(), comment);
                    if (aVar != null) {
                        break;
                    }
                }
            }
            if (aVar == null) {
                fl.b(context, k7.a("comment_image_failed", "Не удалось сохранить комментарий"));
                return;
            }
            lp lpVar = CommentSelectionHooks.a;
            if (lpVar != null && !lpVar.t) {
                if (lpVar.b == aVar.a) {
                    RecyclerView.ViewHolder viewHolder = aVar.b;
                    if (!lpVar.c.containsKey(fl.a(comment))) {
                        lpVar.b(viewHolder, comment);
                    }
                    lpVar.f();
                    lpVar.e();
                    kp kpVar = lpVar.n;
                    if (kpVar != null) {
                        kpVar.invalidateSelf();
                    }
                    lpVar.b.invalidate();
                    return;
                }
                lpVar.a(true);
            }
            lp lpVar2 = new lp(context, aVar.a);
            if (!lpVar2.a(aVar.b, comment)) {
                lpVar2.a(true);
                fl.b(context, k7.a("comment_image_failed", "Не удалось сохранить комментарий"));
            } else {
                CommentSelectionHooks.a = lpVar2;
            }
        } catch (Throwable th) {
            String decrypt = "Comment selection overlay start failed";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
            fl.b(context, k7.a("comment_image_failed", "Не удалось сохранить комментарий"));
        }
    }

    public static Object a(final Fragment fragment, Context context, final Object obj) throws ReflectiveOperationException {
        v9 v9Var = com.windukk.mod.r0.d;
        final Method a2 = v9Var.a(Class.forName(v9Var.a.b), new Class[0]);
        String decrypt = "ttu_share_comment";
        return g.newInstance(decrypt, a(context.getResources(), context.getPackageName(), j), k7.a("comment_share", "Поделиться"), a(decrypt, new Runnable() {
            @Override
            public final void run() {
                el.a(fragment, a2, obj);
            }
        }), null, 48);
    }

    public static void a(Fragment fragment, Method method, Object obj) {
        try {
            a(fragment);
            method.invoke(obj, null);
        } catch (ReflectiveOperationException e2) {
            String decrypt = "Comment share click error";
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(decrypt), e2);
        }
    }

    public static Object a(final Fragment fragment, Context context, Comment comment, Object obj, final Object target) throws ReflectiveOperationException {
        Class<?> cls = obj.getClass();
        if (com.windukk.mod.l.d.a(cls).getBoolean(obj) || com.windukk.mod.l.b.a(cls).getBoolean(obj) || com.windukk.mod.l.e.a(cls).getInt(obj) != 0) {
            return null;
        }
        e9 awemeField = com.windukk.mod.i.d;
        Object aweme = awemeField.a(Class.forName(awemeField.a.b)).get(null);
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

    public static void a(ArrayList arrayList) {
        Constructor constructor = l;
        if (constructor == null) {
            return;
        }
        try {
            arrayList.add(constructor.newInstance(3));
        } catch (Throwable th) {
            String decrypt = "Comment menu spacer create error";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    public static boolean a(Object obj) {
        return (obj == null || k == null || obj.getClass() != k) ? false : true;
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
            String a2 = new StringBuilder().append("Comment menu click error for ").append(str).toString();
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
                Class<?> cls = Class.forName("X.1Mwd");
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
                el.a(context, arrayList, comment);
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

    public static void a(v9 v9Var, e9 e9Var, e9 e9Var2, e9 e9Var3, e9 e9Var4, boolean z) {
        try {
            Class<?> a2 = v9Var.a.a();
            Method a3 = v9Var.a(a2, List.class);
            Field a4 = e9Var2 == null ? null : e9Var2.a(a2);
            HookBridge.hookMethod(a3, new dl(a4, z, e9Var.a(z ? a4.getType() : a2), e9Var3 == null ? null : e9Var3.a(a2), e9Var4 == null ? null : e9Var4.a(a2)));
            a2.getClass();
            a3.getName();
        } catch (Throwable th) {
            String str = "Comment image menu hook error on " + v9Var.a.b;
            Object obj = g7.a;
            g7.a(6, String.valueOf(str), th);
        }
    }
}
