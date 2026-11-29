package com.windukk.mod.hooks;
import Z.*;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.windukk.hook.HookBridge;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class FontHooks {
    public static final Map a;
    public static Field b;
    public static Field c;

    static {
        a = Collections.synchronizedMap(new WeakHashMap());
    }

    public static void a() {
        try {
            w7 w7Var = y8.a;
            Class<?> cls = Class.forName("X.06w5");
            b = y8.c.a(cls);
            c = y8.d.a(cls);
        } catch (Throwable th) {
            String decrypt = "FeedPagerHooks field lookup failed";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
        a(y8.a);
        a(z8.a);
        a(y8.b, true);
        a(c9.a, false);
        a(d9.a, false);
        a(c9.b);
        a(d9.b);
        a(c9.c);
        a(d9.c);
        b(b9.a);
        b(b9.b);
        v9 v9Var = z8.b;
        try {
            Class cls2 = Integer.TYPE;
            HookBridge.hookMethod(v9Var.a(Class.forName(v9Var.a.b), cls2, cls2, List.class), new q5());
            String str = "FeedPagerHooks hooked " + v9Var;
            Object obj2 = g7.a;
            g7.a(4, String.valueOf(str), null);
        } catch (Throwable th2) {
            String str2 = "FeedPagerHooks bulk hook failed for " + v9Var;
            Object obj3 = g7.a;
            g7.a(6, String.valueOf(str2), th2);
        }
    }

    public static void b(v9 v9Var) {
        try {
            HookBridge.hookMethod(v9Var.a(Class.forName(v9Var.a.b), List.class), new p5());
            String str = "FeedPagerHooks hooked " + v9Var;
            Object obj = g7.a;
            g7.a(4, String.valueOf(str), null);
        } catch (Throwable th) {
            String str2 = "FeedPagerHooks bulk hook failed for " + v9Var;
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(str2), th);
        }
    }

    public static void b(Object obj) {
        Field field;
        if (obj == null || (field = c) == null) {
            return;
        }
        try {
            Object obj2 = field.get(obj);
            if (obj2 == null) {
                return;
            }
            a.put(obj2, Boolean.valueOf(a(obj)));
        } catch (Throwable th) {
            String decrypt = "FeedPagerHooks remember adapter failed";
            Object obj3 = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    public static void a(v9 v9Var, boolean z) {
        try {
            HookBridge.hookMethod(v9Var.a(Class.forName(v9Var.a.b), List.class), new o5(z));
            String str = "FeedPagerHooks hooked " + v9Var;
            Object obj = g7.a;
            g7.a(4, String.valueOf(str), null);
        } catch (Throwable th) {
            String str2 = "FeedPagerHooks bulk hook failed for " + v9Var;
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(str2), th);
        }
    }

    public static void a(v9 v9Var) {
        try {
            HookBridge.hookMethod(v9Var.a(Class.forName(v9Var.a.b), Integer.TYPE, Aweme.class), new r5());
            String str = "FeedPagerHooks hooked " + v9Var;
            Object obj = g7.a;
            g7.a(4, String.valueOf(str), null);
        } catch (Throwable th) {
            String str2 = "FeedPagerHooks item hook failed for " + v9Var;
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(str2), th);
        }
    }

    public static boolean a(Object obj) {
        if (obj == null) {
            return false;
        }
        w7 w7Var = z8.a;
        if ("X.077s".equals(obj.getClass().getName())) {
            return true;
        }
        Field field = b;
        if (field == null) {
            return false;
        }
        try {
            Object obj2 = field.get(obj);
            String str = null;
            if (obj2 != null) {
                if (obj2 instanceof BaseFeedPageParams) {
                    str = ((BaseFeedPageParams) obj2).getEventType();
                } else {
                    try {
                        Object invoke = obj2.getClass().getMethod("getEventType", null).invoke(obj2, null);
                        if (invoke instanceof String) {
                            str = (String) invoke;
                        }
                    } catch (Throwable th) {
                    }
                }
            }
            if (!"homepage_hot".equals(str) && !"homepage_follow".equals(str)) {
                if (!"homepage_friends".equals(str)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th2) {
            return false;
        }
    }

    public static void a(w7 w7Var) {
        try {
            HookBridge.hookAllConstructors(Class.forName(w7Var.b), new n5());
            String str = "FeedPagerHooks hooked constructors " + w7Var;
            Object obj = g7.a;
            g7.a(4, String.valueOf(str), null);
        } catch (Throwable th) {
            String str2 = "FeedPagerHooks constructor hook failed for " + w7Var;
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(str2), th);
        }
    }
}
