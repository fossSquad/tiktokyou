package Z;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import com.ss.android.ugc.aweme.feed.ui.FeedFragment;
import com.windukk.hook.HookBridge;
import com.windukk.mod.Main;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

public abstract class n {
    public static final String[] a;
    public static final WeakHashMap b;
    public static final WeakHashMap c;
    public static final WeakHashMap d;
    public static boolean e;
    public static int[] f;
    public static int g;
    public static int h;
    public static int i;
    public static int j;
    public static Bitmap k;
    public static Bitmap l;
    public static final WeakHashMap m;
    public static boolean n;
    public static Class o;
    public static Field p;
    public static Method q;
    public static Class r;
    public static Field s;
    public static Method t;
    public static Method u;

    static {
        a = new String[]{"widget_container", "title_bar_container", "q47", "gradual_bottom", "title_shadow", "video_sticker_container_area", "video_seek_bar", "e8p"};
        b = new WeakHashMap();
        m = new WeakHashMap();
        c = new WeakHashMap();
        d = new WeakHashMap();
        e = false;
        f = new int[16];
        g = 0;
        h = -1;
        i = -1;
        j = -1;
        n = false;
    }

    public static void a() {
        try {
            if (ac.a() != null && ac.e().g && ac.e().h) {
                ac.e().c(true);
            }
            b();
            HookBridge.hookMethod(View.class.getDeclaredMethod("onAttachedToWindow", null), new i());
            HookBridge.hookMethod(FeedFragment.class.getMethod("onViewCreated", View.class, Bundle.class), new h());
            HookBridge.hookMethod(View.class.getDeclaredMethod("setVisibility", Integer.TYPE), new f());
            HookBridge.hookMethod(ImageView.class.getDeclaredMethod("setImageDrawable", Drawable.class), new g());
        } catch (Throwable th) {
            String decrypt = "Initialization error";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    public static void b() {
        try {
            o = Class.forName("com.ss.android.ugc.aweme.feed.ui.BaseFeedListFragment", false, FeedFragment.class.getClassLoader());
            Class a2 = com.windukk.mod.x0.a.a();
            p = com.windukk.mod.x0.b.a(a2);
            String str = com.windukk.mod.x0.d.c[0];
            String str2 = com.windukk.mod.x0.c.c[0];
            for (Method method : a2.getDeclaredMethods()) {
                if (Modifier.isStatic(method.getModifiers()) && str.equals(method.getName()) && method.getParameterTypes().length == 1) {
                    method.setAccessible(true);
                    q = method;
                } else if (!Modifier.isStatic(method.getModifiers()) && str2.equals(method.getName()) && method.getParameterTypes().length == 3) {
                    HookBridge.hookMethod(method, new d());
                }
            }
            Class a3 = com.windukk.mod.z0.a.a();
            t = com.windukk.mod.z0.b.a(a3, new Class[0]);
            u = com.windukk.mod.z0.c.a(a3, new Class[0]);
            r = com.windukk.mod.y0.a.a();
            s = com.windukk.mod.y0.b.a(r);
            String str3 = com.windukk.mod.y0.c.c[0];
            for (Method method2 : r.getDeclaredMethods()) {
                if (!Modifier.isStatic(method2.getModifiers()) && str3.equals(method2.getName()) && method2.getParameterTypes().length == 4) {
                    HookBridge.hookMethod(method2, new e());
                }
            }
        } catch (Throwable th) {
            String decrypt = "Anti-burnout navigation hook failed";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    public static void c(View view, m mVar) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        int i2 = j;
        if (i2 != -1 && id == i2) {
            b(view);
            return;
        }
        int i3 = 0;
        if (id != -1 && id != 0) {
            for (int i4 = 0; i4 < g; i4++) {
                if (f[i4] == id) {
                    if ((id != -1 && id != 0 && (id == h || id == i)) || c(view)) {
                        if (view instanceof ViewGroup) {
                            ViewGroup viewGroup = (ViewGroup) view;
                            while (i3 < viewGroup.getChildCount()) {
                                b(viewGroup.getChildAt(i3), mVar);
                                i3++;
                            }
                            return;
                        }
                        return;
                    }
                    a(view, mVar);
                    return;
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup2 = (ViewGroup) view;
            while (i3 < viewGroup2.getChildCount()) {
                c(viewGroup2.getChildAt(i3), mVar);
                i3++;
            }
        }
    }

    public static void e(View view) {
        ArrayList arrayList = new ArrayList(b.values());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            m mVar = (m) obj;
            Iterator it = mVar.b.iterator();
            boolean z = false;
            while (it.hasNext()) {
                View view2 = (View) ((WeakReference) it.next()).get();
                if (view2 != null && view2 != view) {
                    Object parent = view.getParent();
                    while (true) {
                        if (!(parent instanceof View)) {
                            break;
                        }
                        if (parent == view2) {
                            Float f2 = (Float) mVar.c.get(view2);
                            view2.animate().cancel();
                            view2.setAlpha(f2 != null ? f2.floatValue() : 1.0f);
                            mVar.c.remove(view2);
                            it.remove();
                            z = true;
                        } else {
                            parent = ((View) parent).getParent();
                        }
                    }
                }
            }
            if (z) {
                mVar.g = true;
                Object parent2 = view.getParent();
                if (parent2 instanceof View) {
                    b((View) parent2, mVar);
                }
            }
        }
    }

    public static void f(android.view.View r8) {

        throw new UnsupportedOperationException("Method not decompiled: Z.n.f(android.view.View):void");
    }

    public static void g(View view) {
        if (view != null) {
            if (view.getParent() != null || view.isAttachedToWindow()) {
                WeakHashMap weakHashMap = d;
                ObjectAnimator objectAnimator = (ObjectAnimator) weakHashMap.get(view);
                if (objectAnimator == null || !objectAnimator.isStarted()) {
                    float a2 = Main.dp(5.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationY", -a2, a2);
                    ofFloat.setDuration(40000L);
                    ofFloat.setRepeatCount(-1);
                    ofFloat.setRepeatMode(2);
                    ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                    ofFloat.start();
                    weakHashMap.put(view, ofFloat);
                }
            }
        }
    }

    public static void a(Context context) {
        if (e || context == null) {
            return;
        }
        for (String str : a) {
            int identifier = context.getResources().getIdentifier(str, "id", context.getPackageName());
            if (identifier != -1 && identifier != 0) {
                int i2 = 0;
                while (true) {
                    int i3 = g;
                    if (i2 < i3) {
                        if (f[i2] == identifier) {
                            break;
                        } else {
                            i2++;
                        }
                    } else {
                        int[] iArr = f;
                        if (i3 == iArr.length) {
                            int[] iArr2 = new int[iArr.length * 2];
                            System.arraycopy(iArr, 0, iArr2, 0, i3);
                            f = iArr2;
                        }
                        int[] iArr3 = f;
                        int i4 = g;
                        iArr3[i4] = identifier;
                        g = i4 + 1;
                    }
                }
            }
        }
        h = context.getResources().getIdentifier("widget_container", "id", context.getPackageName());
        i = context.getResources().getIdentifier("title_bar_container", "id", context.getPackageName());
        j = context.getResources().getIdentifier("ls3", "id", context.getPackageName());
        e = true;
    }

    public static boolean c(View view) {
        if (view != null && j != -1) {
            int id = view.getId();
            int i2 = j;
            if (i2 != -1 && id == i2) {
                return true;
            }
            if (!(view instanceof ViewGroup)) {
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                if (c(viewGroup.getChildAt(i3))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean c(Z.m r4, boolean r5) {

        throw new UnsupportedOperationException("Method not decompiled: Z.n.c(Z.m, boolean):boolean");
    }

    public static m a(View view, boolean z) {
        Activity b2 = b(view.getContext());
        ViewGroup a2 = a(view, b2, z);
        if (a2 == null) {
            return null;
        }
        WeakHashMap weakHashMap = b;
        m mVar = (m) weakHashMap.get(a2);
        if (mVar != null) {
            return mVar;
        }
        m mVar2 = new m(a2, b2);
        mVar2.i = true;
        weakHashMap.put(a2, mVar2);
        a2.addOnLayoutChangeListener(new j(mVar2));
        mVar2.m = new k(mVar2);
        a2.getViewTreeObserver().addOnPreDrawListener(mVar2.m);
        a2.addOnAttachStateChangeListener(new l(a2, mVar2));
        return mVar2;
    }

    public static void c(m mVar) {
        ViewGroup viewGroup;
        if (mVar.i && (viewGroup = (ViewGroup) mVar.a.get()) != null) {
            boolean z = mVar.n && ac.a() != null && ac.e().i;
            if (z || mVar.j) {
                mVar.j = z;
                if (Build.VERSION.SDK_INT >= 30) {
                    WindowInsetsController windowInsetsController = viewGroup.getWindowInsetsController();
                    if (windowInsetsController == null) {
                        return;
                    }
                    if (z) {
                        windowInsetsController.setSystemBarsBehavior(2);
                        windowInsetsController.hide(WindowInsets.Type.systemBars());
                        return;
                    } else {
                        windowInsetsController.show(WindowInsets.Type.systemBars());
                        return;
                    }
                }
                int systemUiVisibility = viewGroup.getSystemUiVisibility();
                viewGroup.setSystemUiVisibility(z ? systemUiVisibility | 4102 : systemUiVisibility & (-4103));
            }
        }
    }

    public static Activity b(Context context) {
        Context baseContext;
        int i2 = 0;
        while (i2 < 12 && context != null) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (!(context instanceof ContextWrapper) || (baseContext = ((ContextWrapper) context).getBaseContext()) == context) {
                return null;
            }
            i2++;
            context = baseContext;
        }
        return null;
    }

    public static void b(View view) {
        if (j == -1 || view == null || !y5.a().g) {
            return;
        }
        WeakHashMap weakHashMap = c;
        if (weakHashMap.containsKey(view)) {
            e(view);
            g(view);
            f(view);
            return;
        }
        weakHashMap.put(view, Boolean.TRUE);
        e(view);
        view.setVisibility(0);
        view.setAlpha(1.0f);
        view.setClickable(true);
        view.setLongClickable(true);
        view.setContentDescription("Anti-burnout");
        view.addOnAttachStateChangeListener(new b());
        view.setOnClickListener(new c());
        view.setOnLongClickListener(new com.windukk.mod.hooks.d());
        g(view);
        f(view);
    }

    public static ViewGroup a(View view, Activity activity, boolean z) {
        if (view != null && activity != null) {
            String name = activity.getClass().getName();
            if ("com.ss.android.ugc.aweme.main.MainActivity".equals(name) || "com.ss.android.ugc.aweme.homepage.msadapt.DoubleFragmentMainActivity".equals(name)) {
                Window window = activity.getWindow();
                View decorView = window != null ? window.getDecorView() : null;
                if (!(decorView instanceof ViewGroup)) {
                    return null;
                }
                if ((!z || view.isAttachedToWindow()) && view.getRootView() != decorView) {
                    return null;
                }
                return (ViewGroup) decorView;
            }
        }
        return null;
    }

    public static void c() {
        Iterator it = c.keySet().iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (view != null && (view.getParent() != null || view.isAttachedToWindow())) {
                g(view);
                f(view);
            } else {
                a(view);
                it.remove();
            }
        }
    }

    public static void a(boolean z) {
        ArrayList arrayList = new ArrayList(b.values());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            c((m) obj, z);
        }
        c();
    }

    public static void a(m mVar, long j2, boolean z) {
        ViewGroup viewGroup = (ViewGroup) mVar.a.get();
        if (viewGroup == null) {
            return;
        }
        if (z && mVar.f) {
            return;
        }
        if (z) {
            mVar.f = true;
        }
        viewGroup.postDelayed(new com.windukk.mod.hooks.f(mVar), j2);
    }

    public static void a(View view, m mVar) {
        if (view != null) {
            int id = view.getId();
            int i2 = j;
            if (i2 == -1 || id != i2) {
                if (c(view)) {
                    if (view instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) view;
                        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                            b(viewGroup.getChildAt(i3), mVar);
                        }
                        return;
                    }
                    return;
                }
                ArrayList arrayList = mVar.b;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    if (((WeakReference) obj).get() == view) {
                        return;
                    }
                }
                mVar.b.add(new WeakReference(view));
                WeakHashMap weakHashMap = mVar.c;
                float alpha = view.getAlpha();
                if (alpha < 0.01f || alpha > 1.0f) {
                    alpha = 1.0f;
                }
                weakHashMap.put(view, Float.valueOf(alpha));
                if (mVar.n) {
                    a(view, mVar, false);
                }
            }
        }
    }

    public static void a(m mVar, boolean z) {
        a(mVar);
        ArrayList arrayList = mVar.b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            View view = (View) ((WeakReference) obj).get();
            if (view != null) {
                a(view, mVar, z);
            }
        }
    }

    public static void a(View view, m mVar, boolean z) {
        float floatValue;
        int i2;
        if (mVar.n) {
            if (!mVar.e) {
                if (ac.a() == null || (i2 = ac.e().s) >= 100) {
                    floatValue = 0.0f;
                } else if (i2 > 0) {
                    floatValue = (100 - i2) / 100.0f;
                }
            }
            floatValue = 1.0f;
        } else {
            Float f2 = (Float) mVar.c.get(view);
            if (f2 != null) {
                floatValue = f2.floatValue();
            }
            floatValue = 1.0f;
        }
        if (Math.abs(view.getAlpha() - floatValue) < 0.01f) {
            return;
        }
        view.animate().cancel();
        if (z) {
            view.animate().alpha(floatValue).setDuration(floatValue > view.getAlpha() ? 120L : 220L).start();
        } else {
            view.setAlpha(floatValue);
        }
    }

    public static void b(m mVar, boolean z) {
        ViewGroup viewGroup = (ViewGroup) mVar.a.get();
        if (viewGroup == null || g == 0) {
            return;
        }
        if (!mVar.n) {
            c(mVar);
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (z || uptimeMillis - mVar.l >= 60) {
            mVar.l = uptimeMillis;
            a(mVar);
            c(viewGroup, mVar);
            a(mVar, false);
            c(mVar);
        }
    }

    public static boolean a(android.app.Activity r9, Z.m r10) {

        throw new UnsupportedOperationException("Method not decompiled: Z.n.a(android.app.Activity, Z.m):boolean");
    }

    public static void b(View view, m mVar) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        int i2 = j;
        if (i2 != -1 && id == i2) {
            b(view);
            return;
        }
        if (!c(view)) {
            a(view, mVar);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                b(viewGroup.getChildAt(i3), mVar);
            }
        }
    }

    public static void b(m mVar) {
        a(mVar);
        ArrayList arrayList = mVar.b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            View view = (View) ((WeakReference) obj).get();
            if (view != null) {
                WeakHashMap weakHashMap = mVar.c;
                float alpha = view.getAlpha();
                if (alpha < 0.01f || alpha > 1.0f) {
                    alpha = 1.0f;
                }
                weakHashMap.put(view, Float.valueOf(alpha));
            }
        }
    }

    public static Bitmap a(Context context, boolean z) {
        if (context == null) {
            return null;
        }
        if (z) {
            if (k == null) {
                String decrypt = "ic_settings_burn-in-on";
                boolean z2 = sf.j;
                k = hi.a(context, decrypt);
            }
            return k;
        }
        if (l == null) {
            String decrypt2 = "ic_settings_burn-in-off";
            boolean z3 = sf.j;
            l = hi.a(context, decrypt2);
        }
        return l;
    }

    public static void a(View view) {
        ObjectAnimator objectAnimator = (ObjectAnimator) d.remove(view);
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    public static void a(m mVar) {
        Iterator it = mVar.b.iterator();
        while (it.hasNext()) {
            View view = (View) ((WeakReference) it.next()).get();
            if (view == null || (view.getParent() == null && !view.isAttachedToWindow())) {
                it.remove();
                if (view != null) {
                    mVar.c.remove(view);
                }
            }
        }
    }
}
