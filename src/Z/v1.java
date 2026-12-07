package Z;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ss.android.ugc.aweme.base.vm.MentionContainerViewModel;
import com.ss.android.ugc.aweme.feed.assem.videoauthorinfo.VideoAuthorInfoVM;
import com.ss.android.ugc.aweme.im.common.model.BaseContact;
import com.ss.android.ugc.aweme.im.contacts.api.model.IMConversation;
import com.ss.android.ugc.aweme.im.contacts.api.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.profile.business.ur.ProfileNavbarNickNameProtocol;
import com.ss.android.ugc.profile.business.ur.ProfileNavbarOtherNicknameProtocol;
import com.ss.android.ugc.profile.business.ur.nickname.ProfileInfoNicknameProtocol;
import com.ss.android.ugc.profile.business.ur.nickname.ProfileInfoOtherNicknameProtocol;
import com.ss.android.ugc.profile.platform.base.data.Describe;
import com.ss.android.ugc.profile.platform.base.data.UserProfileInfo;
import com.windukk.hook.HookBridge;
import com.windukk.hook.HookMethod;
import com.windukk.mod.Main;
import com.windukk.mod.hooks.BadgeHooks;
import com.windukk.stable.ResourceOverlay;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntUnaryOperator;
import java.util.function.Supplier;
import ni.shikatu.kotlin.collections.MapsKt;
import androidx.fragment.app.Fragment;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class v1 {
    public static final AtomicInteger A;
    public static volatile String B;
    public static volatile Throwable C;
    public static final String[] a;
    public static final String b;
    public static final ConcurrentHashMap c;
    public static final d2 d;
    public static final ConcurrentHashMap e;
    public static final ConcurrentHashMap f;
    public static final ConcurrentHashMap g;
    public static final ConcurrentHashMap h;
    public static final ConcurrentHashMap i;
    public static final ConcurrentHashMap j;
    public static final Map k;
    public static final Map l;
    public static final Map m;
    public static final AtomicInteger n;
    public static final ConcurrentHashMap o;
    public static final AtomicBoolean p;
    public static final AtomicBoolean q;
    public static final AtomicBoolean r;
    public static final AtomicBoolean s;
    public static volatile ScheduledExecutorService t;
    public static final ThreadLocal u;
    public static final ThreadLocal v;
    public static volatile String w;
    public static volatile String x;
    public static volatile Method y;
    public static final AtomicInteger z;

    static {
        b = zm.b("api/v1/badges");
        a = new String[0];
        c = new ConcurrentHashMap();
        e = new ConcurrentHashMap();
        d = new d2(4194304);
        f = new ConcurrentHashMap();
        g = new ConcurrentHashMap();
        h = new ConcurrentHashMap();
        i = new ConcurrentHashMap();
        j = new ConcurrentHashMap();
        o = new ConcurrentHashMap();
        k = Collections.synchronizedMap(new WeakHashMap());
        l = Collections.synchronizedMap(new WeakHashMap());
        m = Collections.synchronizedMap(new WeakHashMap());
        Collections.synchronizedMap(new WeakHashMap());
        n = new AtomicInteger(1);
        p = new AtomicBoolean(false);
        q = new AtomicBoolean(false);
        r = new AtomicBoolean(false);
        s = new AtomicBoolean(false);
        u = new ThreadLocal();
        v = ThreadLocal.withInitial(new Supplier() {
            @Override
            public final Object get() {
                return v1.j();
            }
        });
        z = new AtomicInteger(0);
        A = new AtomicInteger(0);
    }

    public static  int a(int i2) {
        if (i2 > 0) {
            return i2 - 1;
        }
        return 0;
    }

    public static void b(Context context) {
        String b2 = x0.b(context, "tty_badges/supporters_fallback.json");
        if (TextUtils.isEmpty(b2)) {
            return;
        }
        LinkedHashMap b3 = y0.b(b2);
        if (b3.isEmpty()) {
            return;
        }
        a(b3);
        try {
            x0.a(x0.b(context), b2);
            x0.b(new File(x0.a(context), "supporters_fetch.stamp"));
        } catch (IOException e2) {
            g7.a(6, g7.a("Failed to persist build fallback: %s", new Object[]{e2.getMessage()}), null);
        }
        d(context);
        g7.a(4, g7.a("Loaded %d supporter uid(s) from build fallback", new Object[]{Integer.valueOf(b3.size())}), null);
    }

    public static void c() {
        b1 b1Var = new b1();
        HookBridge.hookAllMethods(IMConversation.class, "getConversationName", b1Var);
        HookBridge.hookAllMethods(IMConversation.class, "getDisplayName", b1Var);
        HookBridge.hookAllMethods(IMConversation.class, "getNickName", b1Var);
    }

    public static void d(Context context) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (x1 x1Var : (Iterable<x1>) c.values()) {
            if (x1Var != null && a2.a(x1Var.b)) {
                linkedHashSet.add(b(context, x1Var.b));
            }
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (a2.a(str)) {
                c(context, str);
            }
        }
    }

    public static void e() {
        a1 a1Var = new a1();
        HookBridge.hookAllMethods(IMUser.class, "getDisplayName", a1Var);
        HookBridge.hookAllMethods(IMUser.class, "getDisplayUserName", a1Var);
        HookBridge.hookAllMethods(IMUser.class, "getRawNickNameForDisplay", a1Var);
        HookBridge.hookAllMethods(IMUser.class, "getRemarkName", a1Var);
        HookBridge.hookAllMethods(IMUser.class, "getContactName", a1Var);
    }

    public static void f() {
        HookBridge.hookAllMethods(UserProfileInfo.class, "getNickname", new m1());
        a(ProfileNavbarNickNameProtocol.class, na.a);
        a(ProfileNavbarOtherNicknameProtocol.class, oa.a);
        a(ProfileInfoNicknameProtocol.class, ka.a);
        a(ProfileInfoOtherNicknameProtocol.class, la.a);
        a(ProfileNavbarNickNameProtocol.class, na.c, na.d, 2);
        a(ProfileNavbarOtherNicknameProtocol.class, oa.c, oa.d, 1);
        a(ProfileNavbarOtherNicknameProtocol.class, oa.e, 0);
        a(ProfileInfoNicknameProtocol.class, ka.c, 0);
        a(ProfileInfoNicknameProtocol.class, ka.d, 2);
        a(ProfileInfoNicknameProtocol.class, ka.e, 2);
        a(ProfileInfoNicknameProtocol.class, ka.f, 0);
        try {
            a(ProfileInfoNicknameProtocol.class, ka.g, new t1(0));
        } catch (Throwable th) {
            String decrypt = "%s: failed to hook nickname charsequence argument";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
        a(ProfileInfoOtherNicknameProtocol.class, la.c, 1);
        try {
            HookBridge.hookAllMethods(Describe.class, "getText", new o1());
        } catch (Throwable th2) {
            String decrypt2 = "Failed to hook profile describe text: %s";
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(decrypt2), th2);
        }
        try {
            HookBridge.hookAllMethods(Class.forName("com.ss.android.ugc.profile.business.profile.ui.v2.I18nUserProfileFragment"), "getUser", new p1());
        } catch (Throwable th3) {
            String decrypt3 = "Failed to hook profile user capture: %s";
            Object obj3 = g7.a;
            g7.a(6, String.valueOf(decrypt3), th3);
        }
    }

    public static void g(Context context) {
        if (context != null && s.compareAndSet(false, true)) {
            t = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() {
                @Override
                public final Thread newThread(Runnable runnable) {
                    return v1.a(runnable);
                }
            });
            t.scheduleWithFixedDelay(new Runnable() {
                @Override
                public final void run() {
                    v1.i();
                }
            }, q.a() + 3600000, 3600000L, TimeUnit.MILLISECONDS);
        }
    }

    public static void h() {
        try {
            Context a2 = Main.getApplicationContext();
            a(a2);
            g(a2);
            pc.a();
            HookMethod hookMethod = yb.a;
            try {
                HookBridge.hookAllMethods(MentionContainerViewModel.class, u9.a.c[0], yb.a);
            } catch (Throwable th) {
                String decrypt = "Exception during mention hooks";
                Object obj = g7.a;
                g7.a(6, String.valueOf(decrypt), th);
            }
            g();
            f();
            z0 z0Var = new z0();
            HookBridge.hookAllMethods(BaseContact.class, "getNickName", z0Var);
            HookBridge.hookAllMethods(BaseContact.class, "getDisplayName", z0Var);
            e();
            c();
            HookBridge.hookAllMethods(VideoAuthorInfoVM.class, rb.a.c[0], new c1());
            ol.a();
            bm.a();
            w7 w7Var = u7.a;
            v9 v9Var = u7.b;
            i2 i2Var = i2.a;
            a(w7Var, v9Var, i2Var);
            a(v7.a, v7.b, i2Var);
            d();
            b();
            HookBridge.hookAllMethods(TextView.class, "setText", new g1());
            HookBridge.hookAllMethods(TextView.class, "setHint", new h1());
            HookBridge.hookAllMethods(TextView.class, "onTouchEvent", new i1());
            String decrypt2 = "Initialized";
            Object obj2 = g7.a;
            g7.a(4, String.valueOf(decrypt2), null);
        } catch (Throwable th2) {
            String decrypt3 = "Init failed";
            Object obj3 = g7.a;
            g7.a(6, String.valueOf(decrypt3), th2);
        }
    }

    public static void i() {
        try {
            Context a2 = Main.getApplicationContext();
            if (a2 != null) {
                a(a2, false, (u1) null);
            }
        } catch (Throwable th) {
            String decrypt = "Periodic supporter refresh failed";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    public static  Integer j() {
        return 0;
    }

    public static String k() {
        Object invoke;
        try {
            e9 e9Var = l9.a;
            Class<?> cls = Class.forName("X.03sH");
            v9 v9Var = l9.b;
            Method a2 = v9Var.a(cls, new Class[0]);
            if (Modifier.isStatic(a2.getModifiers())) {
                invoke = a2.invoke(null, null);
            } else {
                Object obj = l9.a.a(cls).get(null);
                if (obj == null) {
                    B = null;
                    return null;
                }
                invoke = v9Var.a(obj.getClass(), new Class[0]).invoke(obj, null);
            }
        } catch (Throwable th) {
            String decrypt = "Failed to resolve current user uid";
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
        if (invoke != null) {
            try {
                if (Boolean.TRUE.equals(se.a(invoke.getClass(), "isLogin", new Class[0]).invoke(invoke, null))) {
                    Object invoke2;
                    try {
                        invoke2 = se.a(invoke.getClass(), "getCurUserId", new Class[0]).invoke(invoke, null);
                    } catch (InvocationTargetException e) {
                        throw SneakyThrow.sneakyThrow(e);
                    }
                    if (invoke2 instanceof String) {
                        String str = (String) invoke2;
                        if (!af$$ExternalSyntheticBackport0.m(str)) {
                            B = str.trim();
                            return B;
                        }
                    }
                    B = null;
                    return null;
                }
            } catch (ReflectiveOperationException e) {
                throw SneakyThrow.sneakyThrow(e);
            }
            B = null;
            return null;
        }
        B = null;
        return null;
    }

    public static Bitmap a(Context context, x1 x1Var, int i2) {
        x1 x1Var2;
        String str;
        int i3;
        x1 x1Var3;
        String str2;
        x1 x1Var4;
        int i4;
        v0 v0Var;
        Object r3;
        int max;
        Bitmap bitmap;
        Bitmap bitmap2;
        String str3;
        if (x1Var != null) {
            x1Var2 = new x1(x1Var.a, x1Var.b, x1Var.c, x1Var.d, x1Var.e, x1Var.f);
        } else {
            x1Var2 = new x1("", "asset:supporter.png", true, false, null, null);
        }
        if (a2.a(x1Var2.b)) {
            str = b(context, x1Var2.b);
        } else {
            str = x1Var2.b;
        }
        int max2 = Math.max(1, i2);
        if (x1Var2.c) {
            ac a2 = ac.a();
            i3 = (a2 == null || !a2.g()) ? -185258 : zh.a();
        } else {
            i3 = 0;
        }
        String str4 = "::" + max2 + "::" + i3;
        StringBuilder sb = new StringBuilder();
        boolean z2 = x1Var2.c;
        boolean z3 = x1Var2.d;
        String str5 = x1Var2.e;
        String str6 = x1Var2.f;
        String b2 = a2.b(str);
        if (str5 != null) {
            str5.isEmpty();
        }
        if (str6 != null) {
            str6.isEmpty();
        }
        String sb2 = sb.append(b2 + "|" + z2 + "|" + z3).append(str4).toString();
        d2 d2Var = d;
        Bitmap bitmap3 = (Bitmap) d2Var.get(sb2);
        if (a(bitmap3)) {
            return bitmap3;
        }
        if (x1Var != null) {
            x1Var3 = new x1(x1Var.a, x1Var.b, x1Var.c, x1Var.d, x1Var.e, x1Var.f);
        } else {
            x1Var3 = new x1("", "asset:supporter.png", true, false, null, null);
        }
        if (a2.a(x1Var3.b)) {
            str2 = b(context, x1Var3.b);
        } else {
            str2 = x1Var3.b;
        }
        if (a2.a(str2)) {
            String b3 = b(context, str2);
            char[] cArr = x0.a;
            File a3 = x0.a(context);
            char[] cArr2 = x0.c;
            File file = new File(a3, new String(cArr2));
            char[] cArr3 = x0.a;
            String str7 = "";
            if (b3 != null) {
                str3 = "";
                str7 = b3;
            } else {
                str3 = "";
            }
            i4 = i3;
            Charset charset = StandardCharsets.UTF_8;
            x1Var4 = x1Var2;
            File file2 = new File(file, r6.a(str7.getBytes(charset)) + new String(cArr3));
            File file3 = new File(new File(x0.a(context), new String(cArr2)), r6.a((b3 != null ? b3 : str3).getBytes(charset)) + new String(x0.b));
            Bitmap a4 = w4.a(file2, 512);
            if (a4 != null) {
                if (x0.a(file2, file3, 21600000L, 1200000L)) {
                    c(context, b3);
                }
            } else {
                if (file2.exists()) {
                    if (file2.exists()) {
                        file2.setLastModified(0L);
                    }
                    if (file3.exists()) {
                        file3.setLastModified(0L);
                    }
                    String decrypt = "Ignored invalid badge image cache %s";
                    String a5 = r6.a(b3.getBytes(charset));
                    if (a5.length() > 8) {
                        a5 = a5.substring(0, 8);
                    }
                    g7.a(6, g7.a(decrypt, new Object[]{a5}), null);
                }
                c(context, b3);
                a4 = null;
            }
            if (a4 != null) {
                boolean z4 = x1Var3.c;
                boolean z5 = x1Var3.d;
                String str8 = x1Var3.e;
                String str9 = x1Var3.f;
                String b4 = a2.b(str2);
                if (str8 != null) {
                    str8.isEmpty();
                }
                if (str9 != null) {
                    str9.isEmpty();
                }
                v0Var = new v0(b4 + "|" + z4 + "|" + z5, a4);
            } else {
                Bitmap a6 = a(context, "asset:supporter.png");
                String decrypt2 = "asset:supporter.png";
                boolean z6 = x1Var3.c;
                boolean z7 = x1Var3.d;
                String str10 = x1Var3.e;
                String str11 = x1Var3.f;
                String b5 = a2.b(decrypt2);
                if (str10 != null) {
                    str10.isEmpty();
                }
                if (str11 != null) {
                    str11.isEmpty();
                }
                if (a6 != null) {
                    v0Var = new v0(b5 + "|" + z6 + "|" + z7, a6);
                }
                v0Var = null;
            }
        } else {
            x1Var4 = x1Var2;
            i4 = i3;
            Bitmap a7 = a(context, str2);
            if (a7 != null) {
                v0Var = new v0(x1Var3.b + "|" + x1Var3.c + "|" + x1Var3.d, a7);
            }
            v0Var = null;
        }
        if (v0Var == null) {
            return null;
        }
        String str12 = v0Var.a + str4;
        Bitmap bitmap4 = (Bitmap) d2Var.get(str12);
        if (a(bitmap4)) {
            return bitmap4;
        }
        Bitmap bitmap5 = v0Var.b;
        if (!a(bitmap5)) {
            return null;
        }
        if (a(bitmap5)) {
            r3 = 1;
            max = Math.max(1, Math.round(Math.max(1, max2) * Math.min(4.0f, Math.max(0.25f, bitmap5.getWidth() / bitmap5.getHeight()))));
        } else {
            max = 1;
            r3 = 1;
        }
        if (a(bitmap5)) {
            try {
                bitmap = Bitmap.createScaledBitmap(bitmap5, Math.max((int) r3, max), Math.max((int) r3, max2), r3);
            } catch (Throwable th) {
                String decrypt3 = "Failed to scale badge bitmap: %s";
                Object obj = g7.a;
                g7.a(6, String.valueOf(decrypt3), th);
                bitmap = null;
            }
        } else {
            bitmap = null;
        }
        if (!a(bitmap)) {
            return null;
        }
        if (!x1Var4.c) {
            bitmap2 = bitmap;
        } else if (a(bitmap)) {
            try {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                try {
                    paint.setColorFilter(new PorterDuffColorFilter(i4, PorterDuff.Mode.SRC_IN));
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    bitmap2 = createBitmap;
                } catch (Throwable th2) {
                    String decrypt4 = "Failed to tint badge bitmap";
                    Object obj2 = g7.a;
                    g7.a(6, String.valueOf(decrypt4), th2);
                    bitmap2 = null;
                }
            } catch (Throwable th3) {
                String decrypt5 = "Failed to allocate tinted badge bitmap";
                Object obj3 = g7.a;
                g7.a(6, String.valueOf(decrypt5), th3);
                bitmap2 = null;
            }
        } else {
            bitmap2 = null;
        }
        if (!a(bitmap2)) {
            return bitmap;
        }
        d.put(str12, bitmap2);
        return bitmap2;
    }

    public static String d(String str) {
        try {
            Method method = y;
            if (method == null) {
                v9 v9Var = p7.a;
                v9 v9Var2 = p7.a;
                method = v9Var.a(Class.forName("X.08P2"), String.class);
                y = method;
            }
            Object invoke = method.invoke(null, str);
            if (invoke instanceof String) {
                return a((CharSequence) invoke);
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    public static void c(final Activity activity, final x1 x1Var, final String str) {
        if (c2.b(activity)) {
            activity.runOnUiThread(new Runnable() {
                @Override
                public final void run() {
                    v1.b(activity, x1Var, str);
                }
            });
        }
    }

    public static x1 c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String trim = str.trim();
        if (trim.isEmpty()) {
            return null;
        }
        return (x1) c.get(trim);
    }

    public static void g() {
        j1 j1Var = new j1();
        HookBridge.hookAllMethods(User.class, "getNickname", j1Var);
        HookBridge.hookAllMethods(User.class, "getRemarkName", j1Var);
        HookBridge.hookAllMethods(User.class, "getContactName", j1Var);
        HookBridge.hookAllMethods(User.class, "getUserDisplayName", j1Var);
        HookBridge.hookAllMethods(User.class, "getSearchUserName", j1Var);
    }

    public static void d() {
        try {
            v9 v9Var = k9.a;
            HookBridge.hookAllMethods(Class.forName("com.ss.android.ugc.aweme.im.saas.host.impl.feature.friends.FriendsFeatureImpl"), k9.a.c[0], new e1());
        } catch (Throwable th) {
            String decrypt = "Failed to hook FriendsFeatureImpl";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    public static void b(final u1 u1Var, final boolean z2, final int i2, final String str) {
        if (u1Var == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public final void run() {
                u1Var.a(z2, i2, str);
            }
        });
    }

    public static Object b(Object obj) {
        v9 v9Var;
        Object invoke;
        Class<?> cls = obj.getClass();
        if (ProfileNavbarNickNameProtocol.class.isAssignableFrom(cls)) {
            v9Var = na.b;
        } else if (ProfileNavbarOtherNicknameProtocol.class.isAssignableFrom(cls)) {
            v9Var = oa.b;
        } else if (ProfileInfoNicknameProtocol.class.isAssignableFrom(cls)) {
            v9Var = ka.b;
        } else {
            v9Var = ProfileInfoOtherNicknameProtocol.class.isAssignableFrom(cls) ? la.b : null;
        }
        if (v9Var == null) {
            return null;
        }
        for (String str : (String[]) v9Var.c.clone()) {
            try {
                invoke = se.a(obj.getClass(), str, new Class[0]).invoke(obj, null);
            } catch (Throwable th) {
            }
            if (invoke != null) {
                return invoke;
            }
        }
        return null;
    }

    public static void c(final Context context, String str) {
        final String b2 = b(context, str);
        if (a2.a(b2)) {
            char[] cArr = x0.a;
            File a2 = x0.a(context);
            char[] cArr2 = x0.c;
            File file = new File(a2, new String(cArr2));
            char[] cArr3 = x0.a;
            String str2 = b2 != null ? b2 : "";
            Charset charset = StandardCharsets.UTF_8;
            File file2 = new File(file, r6.a(str2.getBytes(charset)) + new String(cArr3));
            File file3 = new File(new File(x0.a(context), new String(cArr2)), r6.a((b2 != null ? b2 : "").getBytes(charset)) + new String(x0.b));
            if (x0.a(file2, file3, 21600000L, 1200000L) && i.putIfAbsent(b2, Boolean.TRUE) == null) {
                x0.b(file3);
                Runnable runnable = new Runnable() {
                    @Override
                    public final void run() {
                        v1.a(b2, context);
                    }
                };
                StringBuilder append = new StringBuilder().append("badge-img-");
                String a3 = r6.a(b2.getBytes(charset));
                if (a3.length() > 8) {
                    a3 = a3.substring(0, 8);
                }
                new Thread(runnable, append.append(a3).toString()).start();
            }
        }
    }

    public static void b() {
        try {
            v9 v9Var = p7.a;
            Class<?> cls = Class.forName("X.08P2");
            f1 f1Var = new f1();
            for (String str : (String[]) p7.a.c.clone()) {
                HookBridge.hookAllMethods(cls, str, f1Var);
            }
        } catch (Throwable th) {
            String decrypt = "Failed to hook alias display names";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    public static void b(final Activity activity, x1 x1Var, String str) {
        if (c2.b(activity)) {
            try {
                WindowManager windowManager = activity.getWindowManager();
                View decorView = activity.getWindow() != null ? activity.getWindow().getDecorView() : null;
                if (windowManager != null && decorView != null && decorView.getWindowToken() != null) {
                    Map map = l;
                    FrameLayout frameLayout = (FrameLayout) map.remove(activity);
                    if (frameLayout != null) {
                        b(activity, frameLayout);
                    }
                    final FrameLayout frameLayout2 = new FrameLayout(activity);
                    frameLayout2.setTag("ttmod_badge_bulletin_overlay");
                    frameLayout2.setClipChildren(false);
                    frameLayout2.setClipToPadding(false);
                    frameLayout2.setClickable(false);
                    frameLayout2.setFocusable(false);
                    final FrameLayout a2 = a(activity, x1Var, str);
                    a2.setTag("ttmod_badge_bulletin");
                    a2.setTranslationY((int) TypedValue.applyDimension(1, 100.0f, activity.getResources().getDisplayMetrics()));
                    a2.setAlpha(0.0f);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                    layoutParams.gravity = 80;
                    layoutParams.setMargins((int) TypedValue.applyDimension(1, 8.0f, activity.getResources().getDisplayMetrics()), 0, (int) TypedValue.applyDimension(1, 8.0f, activity.getResources().getDisplayMetrics()), 0);
                    frameLayout2.addView(a2, layoutParams);
                    WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(-1, -2, 1003, 40, -3);
                    layoutParams2.gravity = 8388691;
                    layoutParams2.token = decorView.getWindowToken();
                    layoutParams2.y = c2.a(activity) + ((int) TypedValue.applyDimension(1, 36.0f, activity.getResources().getDisplayMetrics()));
                    windowManager.addView(frameLayout2, layoutParams2);
                    map.put(activity, frameLayout2);
                    a2.animate().translationY(0.0f).alpha(1.0f).setDuration(300L).start();
                    a(a2, new BadgeHooks((int) TypedValue.applyDimension(1, 6.0f, a2.getContext().getResources().getDisplayMetrics()), a2, (int) TypedValue.applyDimension(1, 28.0f, a2.getContext().getResources().getDisplayMetrics()), activity, frameLayout2));
                    a2.postDelayed(new Runnable() {
                        @Override
                        public final void run() {
                            v1.a(activity, frameLayout2, a2);
                        }
                    }, 2500L);
                }
            } catch (Throwable th) {
                String decrypt = "Badge bulletin failed: %s";
                Object obj = g7.a;
                g7.a(6, String.valueOf(decrypt), th);
            }
        }
    }

    public static String a(x1 x1Var) {
        String str = x1Var.e;
        if (str == null) {
            str = "";
        }
        String str2 = x1Var.a + "|" + x1Var.b + "|" + x1Var.c + "|" + x1Var.d + "|" + str;
        ConcurrentHashMap concurrentHashMap = o;
        String str3 = (String) concurrentHashMap.get(str2);
        if (str3 != null) {
            return str3;
        }
        synchronized (v1.class) {
            String str4 = (String) concurrentHashMap.get(str2);
            if (str4 != null) {
                return str4;
            }
            int andIncrement = n.getAndIncrement();
            StringBuilder sb = new StringBuilder(16);
            for (int i2 = 15; i2 >= 0; i2--) {
                sb.append(((andIncrement >> i2) & 1) == 0 ? (char) 8203 : (char) 8204);
            }
            String sb2 = sb.toString();
            o.put(str2, sb2);
            j.put(sb2, x1Var);
            return sb2;
        }
    }

    public static  Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, "badge-supporters-refresh");
        thread.setDaemon(true);
        return thread;
    }

    public static CharSequence a(TextView textView, CharSequence charSequence) {
        float f2;
        Object r1;
        int length;
        int indexOf;
        x1 x1Var;
        Bitmap a2;
        CharSequence charSequence2 = charSequence;
        if (charSequence2 == null) {
            return null;
        }
        if (z.get() > 0 || A.get() > 0) {
            return b(charSequence2);
        }
        int i2 = 0;
        if (!(charSequence2 instanceof Spanned)) {
            f2 = 1.0f;
        } else {
            Spanned spanned = (Spanned) charSequence2;
            w1[] w1VarArr = (w1[]) spanned.getSpans(0, spanned.length(), w1.class);
            if (w1VarArr == null) {
                f2 = 1.0f;
            } else if (w1VarArr.length == 0) {
                f2 = 1.0f;
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spanned);
                boolean z2 = false;
                for (w1 w1Var : w1VarArr) {
                    if (w1Var != null) {
                        int spanStart = spannableStringBuilder.getSpanStart(w1Var);
                        int spanEnd = spannableStringBuilder.getSpanEnd(w1Var);
                        int spanFlags = spannableStringBuilder.getSpanFlags(w1Var);
                        if (spanStart >= 0 && spanEnd > spanStart && (a2 = a(textView.getContext(), w1Var.b, Math.round(textView.getLineHeight() * 1.0f))) != null) {
                            BitmapDrawable bitmapDrawable = new BitmapDrawable(textView.getResources(), a2);
                            bitmapDrawable.setBounds(0, 0, a2.getWidth(), a2.getHeight());
                            spannableStringBuilder.removeSpan(w1Var);
                            spannableStringBuilder.setSpan(new w1(bitmapDrawable, w1Var.b), spanStart, spanEnd, spanFlags);
                            z2 = true;
                        }
                    }
                }
                f2 = 1.0f;
                if (z2) {
                    spanned = spannableStringBuilder;
                }
            }
            if (spanned != charSequence2) {
                charSequence2 = spanned;
            }
        }
        String obj = charSequence2.toString();
        if (!obj.contains("\ufdd0") || obj.contains("⁣⁣⁤")) {
            r1 = charSequence2;
        } else {
            r1 = new SpannableStringBuilder(charSequence2);
            int i3 = 0;
            while (true) {
                i3 = r1.toString().indexOf("\ufdd0", i3);
                if (i3 < 0) {
                    break;
                }
                r1.replace(i3, i3 + 1, "");
            }
            if (charSequence2.toString().contains("\ufdd0")) {
                String a3 = a(charSequence2);
                if (!a3.isEmpty()) {
                    x1Var = (x1) g.get(a3);
                    if (x1Var != null && !r1.toString().contains("⁣⁣⁤")) {
                        r1.append("⁣⁣⁤" + a(x1Var) + "⁤⁣⁣");
                    }
                }
            }
            x1Var = null;
            if (x1Var != null) {
                r1.append("⁣⁣⁤" + a(x1Var) + "⁤⁣⁣");
            }
        }
        String obj2 = r1.toString();
        if (!obj2.contains("⁣⁣⁤") && !obj2.contains("\ufdd0")) {
            return r1;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(r1);
        int i4 = 0;
        boolean z3 = false;
        while (true) {
            String spannableStringBuilder3 = spannableStringBuilder2.toString();
            int indexOf2 = spannableStringBuilder3.indexOf("⁣⁣⁤", i4);
            if (indexOf2 >= 0 && (indexOf = spannableStringBuilder3.indexOf("⁤⁣⁣", (length = "⁣⁣⁤".length() + indexOf2))) >= 0) {
                String substring = spannableStringBuilder3.substring(length, indexOf);
                x1 x1Var2 = TextUtils.isEmpty(substring) ? null : (x1) j.get(substring);
                if (x1Var2 == null) {
                    x1Var2 = new x1("", "asset:supporter.png", true, false, null, null);
                }
                int length2 = "⁤⁣⁣".length() + indexOf;
                Bitmap a4 = a(textView.getContext(), x1Var2, Math.round(textView.getLineHeight() * f2));
                String str = a4 != null ? " ￼" : "";
                spannableStringBuilder2.replace(indexOf2, length2, (CharSequence) str);
                if (a4 != null) {
                    BitmapDrawable bitmapDrawable2 = new BitmapDrawable(textView.getResources(), a4);
                    bitmapDrawable2.setBounds(0, 0, a4.getWidth(), a4.getHeight());
                    spannableStringBuilder2.setSpan(new w1(bitmapDrawable2, x1Var2), indexOf2 + 1, indexOf2 + 2, 33);
                }
                i4 = indexOf2 + str.length();
                z3 = true;
            }
        }
        boolean z4 = false;
        while (true) {
            i2 = spannableStringBuilder2.toString().indexOf("\ufdd0", i2);
            if (i2 < 0) {
                break;
            }
            spannableStringBuilder2.replace(i2, i2 + 1, (CharSequence) "");
            z4 = true;
        }
        return (z3 || z4 || r1 != charSequence2) ? spannableStringBuilder2 : charSequence2;
    }

    public static void b(final Activity activity) {
        if (c2.b(activity)) {
            cn cnVar = cn.a;
            cn.g = SystemClock.elapsedRealtime();
            activity.runOnUiThread(new Runnable() {
                @Override
                public final void run() {
                    v1.a(activity);
                }
            });
        }
    }

    public static void b(Activity activity, FrameLayout frameLayout) {
        WindowManager windowManager;
        l.remove(activity);
        if (frameLayout == null) {
            return;
        }
        if (activity != null) {
            try {
                windowManager = activity.getWindowManager();
            } catch (Throwable th) {
            }
        } else {
            windowManager = null;
        }
        if (windowManager != null) {
            windowManager.removeViewImmediate(frameLayout);
            return;
        }
        try {
            ViewParent parent = frameLayout.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(frameLayout);
            }
        } catch (Throwable th2) {
        }
    }

    public static CharSequence b(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String obj = charSequence.toString();
        if (TextUtils.isEmpty(obj) || !(a(obj) || obj.contains(" ￼"))) {
            return charSequence;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        a(spannableStringBuilder, "⁣⁤⁣⁤⁣");
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i3 = spannableStringBuilder.toString().indexOf("\ufdd0", i3);
            if (i3 < 0) {
                break;
            }
            spannableStringBuilder.replace(i3, i3 + 1, (CharSequence) "");
        }
        while (true) {
            String spannableStringBuilder2 = spannableStringBuilder.toString();
            i2 = spannableStringBuilder2.indexOf("⁣⁣⁤", i2);
            if (i2 < 0) {
                a(spannableStringBuilder, " ￼");
                a(spannableStringBuilder, String.valueOf((char) 65532));
                return spannableStringBuilder;
            }
            int indexOf = spannableStringBuilder2.indexOf("⁤⁣⁣", "⁣⁣⁤".length() + i2);
            if (indexOf < 0) {
                spannableStringBuilder.replace(i2, "⁣⁣⁤".length() + i2, (CharSequence) "");
            } else {
                spannableStringBuilder.replace(i2, "⁤⁣⁣".length() + indexOf, (CharSequence) "");
            }
        }
    }

    public static String b(Context context, String str) {
        String b2 = a2.b(str);
        if (a2.a(b2)) {
            if (context != null && r.compareAndSet(false, true)) {
                try {
                    for (Map.Entry entry : (Iterable<Map.Entry>) x0.c(context).entrySet()) {
                        String b3 = a2.b((String) entry.getKey());
                        String b4 = a2.b((String) entry.getValue());
                        if (a2.a(b3) && a2.a(b4)) {
                            f.put(b3, b4);
                        }
                    }
                } catch (Throwable th) {
                    String decrypt = "Failed to read badge image redirects: %s";
                    Object obj = g7.a;
                    g7.a(6, String.valueOf(decrypt), th);
                }
            }
            String str2 = (String) f.get(b2);
            if (!TextUtils.isEmpty(str2)) {
                String b5 = a2.b(str2);
                return a2.a(b5) ? b5 : b2;
            }
        }
        return b2;
    }

    public static String a(String str, String str2) {
        x1 c2;
        if (z.get() > 0 || A.get() > 0) {
            CharSequence b2 = b((CharSequence) str2);
            if (b2 != null) {
                return b2.toString();
            }
            return null;
        }
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || (c2 = c(str)) == null || a(str2)) {
            return str2;
        }
        a(str2, c2);
        return str2 + "\ufdd0" + ("⁣⁣⁤" + a(c2) + "⁤⁣⁣");
    }

    public static void a() {
        if (A.updateAndGet(new IntUnaryOperator() {
            @Override
            public final int applyAsInt(int i2) {
                return v1.a(i2);
            }
        }) == 0) {
        }
    }

    public static void a(Context context) {
        String decrypt;
        String[] strArr;
        if (c.isEmpty() && (strArr = a) != null && strArr.length != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    String trim = str.trim();
                    if (!trim.isEmpty()) {
                        linkedHashMap.put(trim, new x1(trim, "asset:supporter.png", true, false, null, null));
                    }
                }
            }
            if (!linkedHashMap.isEmpty()) {
                a(linkedHashMap);
            }
        }
        if (context == null) {
            return;
        }
        if (p.compareAndSet(false, true)) {
            File b2 = x0.b(context);
            String a2 = x0.a(b2);
            if (!TextUtils.isEmpty(a2)) {
                LinkedHashMap b3 = y0.b(a2);
                if (b3.isEmpty()) {
                    if (b2.exists()) {
                        b2.setLastModified(0L);
                    }
                    File file = new File(x0.a(context), "supporters_fetch.stamp");
                    if (file.exists()) {
                        file.setLastModified(0L);
                    }
                    String decrypt2 = "Ignored invalid supporters cache";
                    Object obj = g7.a;
                    g7.a(4, String.valueOf(decrypt2), null);
                } else {
                    a(b3);
                    if (!x0.a(x0.b(context), new File(x0.a(context), "supporters_fetch.stamp"), wn.a(), 3600000L)) {
                        d(context);
                    }
                    long elapsedRealtime = SystemClock.elapsedRealtime() - Process.getStartElapsedRealtime();
                    ao aoVar = ao.a;
                    if (elapsedRealtime < 50) {
                        decrypt = "lt50";
                    } else if (elapsedRealtime < 200) {
                        decrypt = "lt200";
                    } else if (elapsedRealtime < 1000) {
                        decrypt = "lt1000";
                    } else {
                        decrypt = "gte1000";
                    }
                    ao.a.a(ao.d, dm.a("CcEH5a4gazgvpXcNTEo0evCs4nK5zLTepLf/ZtXWhfQ=", "OV8mj8k0XqMdxQMq", "aes", new StringBuilder(), decrypt), 32);
                    g7.a(4, g7.a("Loaded %d supporter uid(s) from cache", new Object[]{Integer.valueOf(b3.size())}), null);
                }
            }
            b(context);
        }
        a(context, false, (u1) null);
    }

    public static boolean a(final Context context, final boolean z2, final u1 u1Var) {
        if (context == null) {
            return false;
        }
        final File b2 = x0.b(context);
        File file = new File(x0.a(context), "supporters_fetch.stamp");
        if ((!z2 && !x0.a(x0.b(context), new File(x0.a(context), "supporters_fetch.stamp"), wn.a(), 3600000L)) || !q.compareAndSet(false, true)) {
            return false;
        }
        x0.b(file);
        new Thread(new Runnable() {
            @Override
            public final void run() {
                v1.a(context, b2, z2, u1Var);
            }
        }, "badge-supporters-fetch").start();
        return true;
    }

    // Restored by hand from the Dalvik bytecode: jadx mis-structured the try/catch/finally here.
    public static void a(Context context, File file, boolean z2, u1 u1Var) {
        boolean ok = false;
        int count = 0;
        String message = null;
        try {
            char[] cArr = x0.a;
            File etagFile = new File(x0.a(context), "supporters_cache.etag");
            String etag = file.exists() ? x0.a(etagFile) : null;
            w0 w0VarA = a(etag, z2);
            C = null;
            if (w0VarA.a == 304) {
                x0.b(file);
                ok = true;
                count = c.size();
                message = "Supporters list not modified";
                ao.a("not_modified");
                return;
            }
            boolean isDelta = w0VarA.d;
            String body = w0VarA.b;
            if (isDelta && (body = y0.a(x0.a(file), body, etag)) == null) {
                Object obj = g7.a;
                g7.a(4, String.valueOf("Supporters delta did not apply, fetching the full list"), null);
                w0VarA = a((String) null, z2);
                body = w0VarA.b;
            }
            if (TextUtils.isEmpty(body)) {
                throw new IOException("Empty supporters list");
            }
            LinkedHashMap linkedHashMapB = y0.b(body);
            if (linkedHashMapB.isEmpty()) {
                throw new IOException("Invalid supporters list");
            }
            x0.a(file, body);
            if (!TextUtils.isEmpty(w0VarA.c)) {
                x0.a(etagFile, w0VarA.c);
            } else if (etagFile.exists()) {
                etagFile.delete();
            }
            a(linkedHashMapB);
            d(context);
            ok = true;
            count = linkedHashMapB.size();
            String loaded = "Loaded " + count + " supporter uid(s)";
            message = loaded;
            ao.a((isDelta && w0VarA.d) ? "delta" : "full");
            g7.a(4, g7.a("Loaded %d supporter uid(s) from the API", new Object[]{Integer.valueOf(linkedHashMapB.size())}), null);
        } catch (Throwable th) {
            C = th;
            message = yn.a(th);
            ao.a("failed");
            Object obj2 = g7.a;
            g7.a(6, String.valueOf("Failed to load supporters list: %s"), th);
            if (c.isEmpty()) {
                b(context);
            }
        } finally {
            q.set(false);
            b(u1Var, ok, count, message);
        }
    }

    public static w0 a(final String str, boolean z2) {
        if (z2) {
            return (w0) t.a(new Callable() {
                @Override
                public final Object call() {
                    w0 a2;
                    a2 = x0.a(v1.b, str);
                    return a2;
                }
            });
        }
        return x0.a(b, str);
    }

    public static void a(LinkedHashMap linkedHashMap) {
        if (linkedHashMap.isEmpty()) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = c;
        concurrentHashMap.clear();
        concurrentHashMap.putAll(linkedHashMap);
        g.clear();
        h.clear();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (x1 x1Var : (Iterable<x1>) linkedHashMap.values()) {
            if (x1Var != null && !TextUtils.isEmpty(x1Var.a) && !TextUtils.isEmpty(x1Var.f)) {
                linkedHashMap2.put(x1Var.a, x1Var.f);
            }
        }
    }

    public static void a(Class cls, v9 v9Var) {
        try {
            a(cls, v9Var, new n1());
        } catch (Throwable th) {
            String decrypt = "Failed to hook nickname context";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    public static void a(Class cls, v9 v9Var, v9 v9Var2, int i2) {
        try {
            a(cls, v9Var, new q1());
            a(cls, v9Var2, new r1(i2));
        } catch (Throwable th) {
            String decrypt = "Failed to hook nickname builders";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    public static void a(Class cls, v9 v9Var, int i2) {
        try {
            a(cls, v9Var, new s1(i2));
        } catch (Throwable th) {
            String decrypt = "Failed to hook nickname text argument";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    public static void a(HookMethod.HookMethodParam hookMethodParam, int i2) {
        Object objAppend;
        ae aeVarA;
        Object[] objArr = hookMethodParam.args;
        if (objArr.length > i2) {
            Object obj = objArr[i2];
            if (obj instanceof String) {
                String str = (String) obj;
                Object obj2 = hookMethodParam.thisObject;
                if (TextUtils.isEmpty(str) || (aeVarA = a(obj2)) == null) {
                    objAppend = str;
                } else {
                    String string = str.toString();
                    String strA = a(aeVarA.a, string);
                    if (TextUtils.equals(strA, string)) {
                        objAppend = str;
                    } else {
                        objAppend = new SpannableStringBuilder(str).append((CharSequence) strA.substring(string.length()));
                    }
                }
                if (objAppend instanceof String) {
                    String str2 = (String) objAppend;
                    if (!TextUtils.equals(str2, str)) {
                        hookMethodParam.args[i2] = str2;
                        return;
                    }
                }
                if (objAppend != str) {
                    hookMethodParam.args[i2] = objAppend.toString();
                }
            }
        }
    }

    public static ae a(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            Object b2 = b(obj);
            if (b2 != null) {
                Object invoke = se.a(b2.getClass(), "getUserProfileInfo", new Class[0]).invoke(b2, null);
                if (invoke instanceof UserProfileInfo) {
                    UserProfileInfo userProfileInfo = (UserProfileInfo) invoke;
                    String uid = userProfileInfo.getUid();
                    if (!TextUtils.isEmpty(uid) && c(uid) != null) {
                        return new ae(uid, a((CharSequence) userProfileInfo.getNickname()), d(uid));
                    }
                }
            }
        } catch (Throwable th) {
        }
        String str = w;
        if (TextUtils.isEmpty(str) || c(str) == null) {
            return null;
        }
        return new ae(str, x, d(str));
    }

    public static boolean a(TextView textView, MotionEvent event) {
        CharSequence text = textView.getText();
        Spanned spanned = null;
        if (text instanceof Spanned) {
            Spanned candidate = (Spanned) text;
            w1[] spans = (w1[]) candidate.getSpans(0, candidate.length(), w1.class);
            if (spans != null && spans.length != 0) {
                spanned = candidate;
            }
        }
        Map active = k;
        b2 state = (b2) active.get(textView);
        int action = event.getActionMasked();
        if (spanned == null) {
            if (state != null) {
                active.remove(textView);
                ViewParent parent = textView.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
            }
            return false;
        }
        switch (action) {
            case 0: {
                w1 hit = a(textView, spanned, event);
                if (hit == null) {
                    active.remove(textView);
                    ViewParent parent = textView.getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(false);
                    }
                    return false;
                }
                active.put(textView, new b2(hit));
                ViewParent parent = textView.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                return true;
            }
            case 1: {
                if (state == null) {
                    return false;
                }
                w1 hit = a(textView, spanned, event);
                if (!state.b && hit == state.a) {
                    x1 badge = state.a.b;
                    Context context = textView.getContext();
                    Activity activity;
                    while (true) {
                        if (context instanceof ContextWrapper) {
                            if (context instanceof Activity) {
                                activity = (Activity) context;
                                break;
                            }
                            context = ((ContextWrapper) context).getBaseContext();
                        } else {
                            activity = context instanceof Activity ? (Activity) context : null;
                            break;
                        }
                    }
                    Fragment fragment = null;
                    try {
                        Class<?> fragmentManager = Class.forName("androidx.fragment.app.FragmentManager", false, textView.getClass().getClassLoader());
                        for (String finder : (String[]) g9.a.c.clone()) {
                            try {
                                Object found = se.a(fragmentManager, finder, new Class[]{View.class}).invoke(null, textView);
                                if (found instanceof Fragment) {
                                    fragment = (Fragment) found;
                                }
                                break;
                            } catch (Throwable th) {
                            }
                        }
                    } catch (Throwable th) {
                    }
                    String name = null;
                    CharSequence current = textView.getText();
                    if (current != null) {
                        String plain = current.toString();
                        int marker = plain.indexOf("\u00a0\ufffc");
                        if (marker < 0) {
                            marker = plain.indexOf(65532);
                        }
                        if (marker < 0) {
                            marker = plain.indexOf("\u2063\u2064\u2063\u2064\u2063");
                        }
                        if (marker < 0) {
                            marker = plain.indexOf("\u2063\u2063\u2064");
                        }
                        if (marker > 0) {
                            plain = plain.substring(0, marker);
                        }
                        String cleaned = a((CharSequence) plain);
                        if (!TextUtils.isEmpty(cleaned)) {
                            name = cleaned;
                        }
                    }
                    if (name == null && badge != null && !TextUtils.isEmpty(badge.a)) {
                        String cached = (String) h.get(badge.a);
                        if (!TextUtils.isEmpty(cached)) {
                            name = cached;
                        }
                    }
                    // Original debug log (stripped): "Badge clicked uid=%s name=%s activity=%s fragment=%s".
                    if (activity != null) {
                        c(activity, badge, name);
                    }
                }
                k.remove(textView);
                ViewParent parent = textView.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
                return true;
            }
            case 2:
                if (state == null) {
                    return false;
                }
                state.b = a(textView, spanned, event) != state.a;
                return true;
            case 3: {
                if (state == null) {
                    return false;
                }
                active.remove(textView);
                ViewParent parent = textView.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
                return true;
            }
            default:
                return state != null;
        }
    }

    public static w1 a(TextView textView, Spanned spanned, MotionEvent motionEvent) {
        int width;
        Layout layout = textView.getLayout();
        if (layout == null) {
            return null;
        }
        float x2 = (motionEvent.getX() - textView.getTotalPaddingLeft()) + textView.getScrollX();
        float y2 = (motionEvent.getY() - textView.getTotalPaddingTop()) + textView.getScrollY();
        if (x2 >= 0.0f && y2 >= 0.0f) {
            w1[] w1VarArr = (w1[]) spanned.getSpans(0, spanned.length(), w1.class);
            if (w1VarArr != null && w1VarArr.length != 0) {
                int scaledTouchSlop = ViewConfiguration.get(textView.getContext()).getScaledTouchSlop();
                for (w1 w1Var : w1VarArr) {
                    if (w1Var != null) {
                        int spanStart = spanned.getSpanStart(w1Var);
                        int spanEnd = spanned.getSpanEnd(w1Var);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            int lineForOffset = layout.getLineForOffset(spanStart);
                            float lineTop = layout.getLineTop(lineForOffset) - scaledTouchSlop;
                            float lineBottom = layout.getLineBottom(lineForOffset) + scaledTouchSlop;
                            if (y2 >= lineTop && y2 <= lineBottom) {
                                float min = Math.min(layout.getPrimaryHorizontal(spanStart), layout.getPrimaryHorizontal(spanEnd));
                                float max = Math.max(layout.getPrimaryHorizontal(spanStart), layout.getPrimaryHorizontal(spanEnd));
                                BitmapDrawable bitmapDrawable = w1Var.a;
                                if (bitmapDrawable != null && (width = bitmapDrawable.getBounds().width()) > 0) {
                                    float f2 = width;
                                    if (max - min < f2) {
                                        max = min + f2;
                                    }
                                }
                                float f3 = scaledTouchSlop;
                                if (x2 >= min - f3 && x2 <= max + f3) {
                                    return w1Var;
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static void a(View view) {
        Activity activity;
        Context context = view.getContext();
        while (true) {
            if (context instanceof ContextWrapper) {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            } else {
                activity = context instanceof Activity ? (Activity) context : null;
            }
        }
        if (activity == null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) l.get(activity);
        if (frameLayout != null) {
            b(activity, frameLayout);
        }
        b(activity);
    }

    public static void a(View view, BadgeHooks k1Var) {
        view.setOnTouchListener(k1Var);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                a(viewGroup.getChildAt(i2), k1Var);
            }
        }
    }

    public static void a(final Activity activity, final FrameLayout frameLayout, View view) {
        if (frameLayout == null) {
            l.remove(activity);
        } else if (frameLayout.getParent() != null && view != null && view.getParent() != null) {
            view.animate().translationY((int) TypedValue.applyDimension(1, 100.0f, view.getContext().getResources().getDisplayMetrics())).alpha(0.0f).setDuration(220L).withEndAction(new Runnable() {
                @Override
                public final void run() {
                    v1.b(activity, frameLayout);
                }
            }).start();
        } else {
            b(activity, frameLayout);
        }
    }

    public static void a(final Activity activity) {
        if (c2.b(activity)) {
            try {
                Dialog dialog = (Dialog) m.remove(activity);
                if (dialog != null) {
                    try {
                        dialog.dismiss();
                    } catch (Throwable th) {
                    }
                }
                final fc a2 = on.a(activity);
                a2.x = new Runnable() {
                    @Override
                    public final void run() {
                        v1.m.remove(activity, a2.b);
                    }
                };
                Map map = m;
                map.put(activity, a2.b);
                if (a2.g()) {
                    return;
                }
                map.remove(activity, a2.b);
            } catch (Throwable th2) {
                String decrypt = "Supporter details sheet failed";
                Object obj = g7.a;
                g7.a(6, String.valueOf(decrypt), th2);
            }
        }
    }

    public static FrameLayout a(Activity activity, x1 x1Var, String str) {
        int i2;
        int parseColor;
        int parseColor2;
        String format;
        boolean z2 = activity != null && (activity.getResources().getConfiguration().uiMode & 48) == 32;
        if (!z2) {
            i2 = -1;
        } else {
            i2 = Color.parseColor("#1E1E1E");
        }
        if (z2) {
            parseColor = -1;
        } else {
            parseColor = Color.parseColor("#161823");
        }
        ac a2 = ac.a();
        if (a2 != null && a2.g()) {
            parseColor2 = zh.a();
        } else {
            parseColor2 = Color.parseColor("#FE2B54");
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        int a3 = (int) c3.a(activity, 1, 14.0f);
        int a4 = (int) c3.a(activity, 1, 12.0f);
        frameLayout.setPadding(a3, a4, a3, a4);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i2);
        gradientDrawable.setCornerRadius((int) TypedValue.applyDimension(1, 8.0f, activity.getResources().getDisplayMetrics()));
        frameLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(activity);
        Bitmap a5 = a(activity, x1Var, (int) c3.a(activity, 1, 26.0f));
        if (a5 != null) {
            imageView.setImageBitmap(a5);
        }
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.leftMargin = (int) c3.a(activity, 1, 10.0f);
        layoutParams.rightMargin = (int) c3.a(activity, 1, 6.0f);
        linearLayout.addView(linearLayout2, layoutParams);
        TextView textView = new TextView(activity);
        String a6 = !TextUtils.isEmpty(str) ? str : k7.a("badge_bulletin_unknown_name", "Этот человек");
        if (x1Var != null && !TextUtils.isEmpty(x1Var.e)) {
            format = x1Var.e.replace("${1}", a6);
        } else if (x1Var != null && x1Var.d) {
            format = String.format(k7.a("badge_bulletin_developer_format", "%s член команды разработки TikTok You"), a6);
        } else {
            format = String.format(k7.a("badge_bulletin_supporter_format", "%s поддержал разработку TikTok You"), a6);
        }
        textView.setText(format);
        textView.setTextSize(2, 14.0f);
        textView.setLineSpacing(0.0f, 1.0f);
        textView.setTextColor(parseColor);
        x5.a("O84QU+Ms7Ag1/NMr2nMrn+SlkqX8qcC7AsPWqhP31Yi1vcIHPBiRi2S9m6ujX0nO", "Lb20v53Y3wgcLgkP", "aes", 0, textView);
        linearLayout2.addView(textView);
        TextView textView2 = new TextView(activity);
        textView2.setText(k7.a("badge_bulletin_button", "Подробнее"));
        textView2.setTextColor(-1);
        textView2.setTextSize(2, 13.0f);
        x5.a("RZUaNqu5Uom28P705KOkuEYohFlYrOypyuqVRt8x5avN56t9glV4j1KBJwUWnaVH", "lwduroeCqgqb3ldK", "aes", 0, textView2);
        textView2.setGravity(17);
        textView2.setPadding((int) TypedValue.applyDimension(1, 16.0f, activity.getResources().getDisplayMetrics()), 0, (int) c3.a(activity, 1, 16.0f), 0);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(parseColor2);
        gradientDrawable2.setCornerRadius((int) TypedValue.applyDimension(1, 68.0f, activity.getResources().getDisplayMetrics()));
        textView2.setBackground(gradientDrawable2);
        textView2.setMinHeight((int) TypedValue.applyDimension(1, 32.0f, activity.getResources().getDisplayMetrics()));
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                v1.a(view);
            }
        });
        linearLayout.addView(textView2, new LinearLayout.LayoutParams(-2, (int) c3.a(activity, 1, 32.0f)));
        return frameLayout;
    }

    public static boolean a(ae aeVar, String str) {
        if (!TextUtils.isEmpty(str) && str.charAt(0) != '@') {
            String a2 = a((CharSequence) str);
            if (!a2.isEmpty() && a2.indexOf(10) < 0) {
                if (TextUtils.isEmpty(aeVar.b)) {
                    return true;
                }
                String str2 = aeVar.b;
                if (TextUtils.isEmpty(str2) || (!TextUtils.equals(a2, str2) && !a2.startsWith(str2) && !str2.startsWith(a2))) {
                    String str3 = aeVar.c;
                    if (TextUtils.isEmpty(str3) || (!TextUtils.equals(a2, str3) && !a2.startsWith(str3) && !str3.startsWith(a2))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static void a(w7 w7Var, v9 v9Var, i2 i2Var) {
        try {
            HookBridge.hookAllMethods(Class.forName(w7Var.b), v9Var.c[0], new d1(i2Var));
        } catch (Throwable th) {
            String decrypt = "Failed to hook ChatListNameModel#getName";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    public static void a(Class cls, v9 v9Var, HookMethod hookMethod) {
        for (String str : (String[]) v9Var.c.clone()) {
            try {
                HookBridge.hookAllMethods(cls, str, hookMethod);
            } catch (Throwable th) {
            }
        }
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int i2 = 0;
        while (true) {
            i2 = spannableStringBuilder.toString().indexOf(str, i2);
            if (i2 < 0) {
                return;
            } else {
                spannableStringBuilder.replace(i2, str.length() + i2, "");
            }
        }
    }

    public static void a(String str, x1 x1Var) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String a2 = a((CharSequence) str);
        if (a2.isEmpty()) {
            return;
        }
        g.put(a2, x1Var);
        if (!TextUtils.isEmpty(x1Var.a)) {
            h.put(x1Var.a, a2);
        }
        a(x1Var);
    }

    public static String a(CharSequence charSequence) {
        return charSequence == null ? "" : charSequence.toString().replace("⁣⁤⁣⁤⁣", "").replace("\ufdd0", "").replace("⁣⁣⁤", "").replace("⁤⁣⁣", "").replace(String.valueOf((char) 8203), "").replace(String.valueOf((char) 8204), "").replace(" ￼", "").replace("￼", "").replace((char) 160, ' ').trim();
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("⁣⁤⁣⁤⁣") || str.contains("\ufdd0") || str.contains("⁣⁣⁤");
    }

    public static boolean a(Bitmap bitmap) {
        if (bitmap == null) {
            return false;
        }
        try {
            if (!bitmap.isRecycled() && bitmap.getWidth() > 0) {
                if (bitmap.getHeight() > 0) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            return false;
        }
    }

    public static Bitmap a(Context context, String str) {
        String decrypt;
        String b2 = a2.b(str);
        ConcurrentHashMap concurrentHashMap = e;
        Bitmap bitmap = (Bitmap) concurrentHashMap.get(b2);
        if (a(bitmap)) {
            return bitmap;
        }
        synchronized (v1.class) {
            Bitmap bitmap2 = (Bitmap) concurrentHashMap.get(b2);
            if (a(bitmap2)) {
                return bitmap2;
            }
            if (b2.startsWith("asset:")) {
                decrypt = b2.substring("asset:".length());
            } else {
                decrypt = "supporter.png";
            }
            try {
                InputStream open = ResourceOverlay.open(context, decrypt);
                try {
                    Bitmap decodeStream = BitmapFactory.decodeStream(open);
                    if (decodeStream != null) {
                        concurrentHashMap.put(b2, decodeStream);
                    }
                    if (open != null) {
                        open.close();
                    }
                    return decodeStream;
                } catch (Throwable th) {
                    if (open != null) {
                        try {
                            open.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (IOException e2) {
                g7.a(6, g7.a("Failed to load asset badge %s: %s", new Object[]{decrypt, e2}), null);
                return null;
            }
        }
    }

    public static void a(String str, Context context, String str2) {
        if (context == null) {
            return;
        }
        String b2 = a2.b(str);
        String b3 = a2.b(str2);
        if (a2.a(b2) && a2.a(b3) && !TextUtils.equals(b2, b3)) {
            ConcurrentHashMap concurrentHashMap = f;
            concurrentHashMap.put(b2, b3);
            char[] cArr = x0.a;
            if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (Map.Entry entry : (Iterable<Map.Entry>) concurrentHashMap.entrySet()) {
                if (!TextUtils.isEmpty((CharSequence) entry.getKey()) && !TextUtils.isEmpty((CharSequence) entry.getValue())) {
                    sb.append((String) entry.getKey()).append('\t').append((String) entry.getValue()).append('\n');
                }
            }
            try {
                x0.a(new File(x0.a(context), "image_redirects.txt"), sb.toString());
            } catch (IOException e2) {
                g7.a(6, g7.a("Failed to write badge image redirects: %s", new Object[]{e2.getMessage()}), null);
            }
        }
    }

    public static void a(String str, Context context) {
        Bitmap bitmap = null;
        try {
            char[] cArr = x0.a;
            String a2 = Main.userAgent("BadgeHooks");
            AtomicBoolean atomicBoolean = t.a;
            s a3 = t.a(str, a2, null, 16777216, MapsKt.emptyMap());
            byte[] bArr = a3.b;
            String str2 = a3.d;
            if (bArr != null && bArr.length != 0) {
                Bitmap a4 = w4.a(bArr, 512);
                if (a4 != null) {
                    String b2 = a2.b(str2);
                    w4.a(x0.a(context, b2), a4);
                    if (!TextUtils.equals(b2, str)) {
                        a(str, context, b2);
                    }
                    d2 d2Var = d;
                    d2Var.a(str + "|");
                    d2Var.a(b2 + "|");
                    if (a(a4)) {
                        a4.recycle();
                    }
                    i.remove(str);
                    return;
                }
                throw new IOException("Invalid badge image");
            }
            throw new IOException("Empty badge data");
        } catch (Throwable th) {
            try {
                g7.a(6, g7.a("Failed to download custom badge: %s", new Object[]{str}), th);
            } finally {
                if (a((Bitmap) null)) {
                    bitmap.recycle();
                }
                i.remove(str);
            }
        }
    }

    public static String a(IMConversation iMConversation) {
        List<String> memberIdList;
        if (iMConversation == null || (memberIdList = iMConversation.getMemberIdList()) == null || memberIdList.isEmpty()) {
            return null;
        }
        String k2 = k();
        String str = null;
        for (String str2 : memberIdList) {
            if (!TextUtils.isEmpty(str2)) {
                String trim = str2.trim();
                if (!trim.isEmpty() && (TextUtils.isEmpty(k2) || !TextUtils.equals(k2, trim))) {
                    if (str == null) {
                        str = trim;
                    } else if (!TextUtils.equals(str, trim)) {
                        return null;
                    }
                }
            }
        }
        return str;
    }
}
