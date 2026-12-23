package Z;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.ImageView;
import com.ss.android.ugc.aweme.feed.ui.FeedFragment;
import com.windukk.hook.HookBridge;
import com.windukk.mod.Main;
import com.windukk.mod.hooks.l;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.function.BiConsumer;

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

    public static void a(View view) {
        ac.e().c(!y5.a().f);
        a(true);
    }

    public static void b(View view) {
        if (y5.a().g) {
            WeakHashMap weakHashMap = c;
            if (weakHashMap.containsKey(view)) {
                return;
            }
            l lVar = new l(view);
            weakHashMap.put(view, lVar);
            view.addOnAttachStateChangeListener(lVar);
            view.setVisibility(0);
            view.setContentDescription("Anti-burnout");
            view.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    n.a(view2);
                }
            });
            view.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public final boolean onLongClick(View view2) {
                    return n.c(view2);
                }
            });
            a(view, lVar);
        }
    }

    public static boolean c(View view) {
        ArrayList arrayList = new ArrayList(b.values());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            m mVar = (m) obj;
            ViewGroup viewGroup = (ViewGroup) mVar.a.get();
            if (mVar.c && viewGroup != null) {
                mVar.e = true;
                viewGroup.removeCallbacks(mVar.k);
                viewGroup.postDelayed(mVar.k, 2600L);
                mVar.a(1.0f, true);
            }
        }
        return true;
    }

    public static boolean d() {
        return ac.a() != null && ac.e().f;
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

    public static void c(m mVar) {
        ViewGroup viewGroup = (ViewGroup) mVar.a.get();
        if (viewGroup == null) {
            return;
        }
        boolean z = mVar.c && ac.a() != null && ac.e().i;
        if (z == mVar.j) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            WindowInsetsController windowInsetsController = viewGroup.getWindowInsetsController();
            if (windowInsetsController == null) {
                return;
            }
            mVar.j = z;
            if (z) {
                windowInsetsController.setSystemBarsBehavior(2);
                windowInsetsController.hide(WindowInsets.Type.systemBars());
                return;
            } else {
                windowInsetsController.show(WindowInsets.Type.systemBars());
                return;
            }
        }
        mVar.j = z;
        int systemUiVisibility = viewGroup.getSystemUiVisibility();
        viewGroup.setSystemUiVisibility(z ? systemUiVisibility | 4102 : systemUiVisibility & (-4103));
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

    public static void c() {
        c.forEach(new BiConsumer() {
            @Override
            public final void accept(Object obj, Object obj2) {
                n.a((View) obj, (l) obj2);
            }
        });
    }

    public static m a(View view, boolean z) {
        Activity activity;
        Context baseContext;
        Context context = view.getContext();
        int i2 = 0;
        while (i2 < 12 && context != null) {
            if (context instanceof Activity) {
                activity = (Activity) context;
                break;
            }
            if (!(context instanceof ContextWrapper) || (baseContext = ((ContextWrapper) context).getBaseContext()) == context) {
                break;
            }
            i2++;
            context = baseContext;
        }
        activity = null;
        ViewGroup a2 = a(view, activity, z);
        if (a2 == null) {
            return null;
        }
        WeakHashMap weakHashMap = b;
        m mVar = (m) weakHashMap.get(a2);
        if (mVar != null) {
            return mVar;
        }
        m mVar2 = new m(a2, activity);
        weakHashMap.put(a2, mVar2);
        a2.addOnAttachStateChangeListener(mVar2);
        a2.getViewTreeObserver().addOnWindowFocusChangeListener(mVar2);
        return mVar2;
    }

    public static ViewGroup a(View view, Activity activity, boolean z) {
        if (activity != null) {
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

    public static void a(boolean z) {
        ArrayList arrayList = new ArrayList(b.values());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((m) obj).a(z, false);
        }
        c();
    }

    public static void a(android.view.View r4, Z.m r5, java.util.HashSet r6, boolean r7) {

        throw new UnsupportedOperationException("Method not decompiled: Z.n.a(android.view.View, Z.m, java.util.HashSet, boolean):void");
    }

    public static boolean a(android.app.Activity r10) {

        throw new UnsupportedOperationException("Method not decompiled: Z.n.a(android.app.Activity):boolean");
    }

    public static void a(View view, l lVar) {
        boolean d2 = d();
        m mVar = (m) b.get(view.getRootView());
        boolean z = mVar != null && mVar.c;
        if (view.getVisibility() != 0) {
            view.setVisibility(0);
        }
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            Bitmap a2 = a(view.getContext(), d2);
            if (a2 != null) {
                Drawable drawable = imageView.getDrawable();
                if (!(drawable instanceof BitmapDrawable) || ((BitmapDrawable) drawable).getBitmap() != a2) {
                    n = true;
                    try {
                        imageView.clearColorFilter();
                        imageView.setImageBitmap(a2);
                    } finally {
                        n = false;
                    }
                }
                imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                int a3 = Main.dp(14.0f);
                imageView.setPadding(a3, a3, a3, a3);
            }
        }
        view.setAlpha(z ? Math.max(0.2f, (100 - Math.max(0, Math.min(100, y5.a().s))) / 100.0f) : 1.0f);
        view.setActivated(d2);
        view.setSelected(d2);
        boolean z2 = z && view.hasWindowFocus();
        if (lVar.c == z2) {
            return;
        }
        lVar.c = z2;
        if (z2) {
            view.postDelayed(lVar, 4000L);
            return;
        }
        view.removeCallbacks(lVar);
        view.setTranslationY(lVar.b);
        lVar.d = 0;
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
}
