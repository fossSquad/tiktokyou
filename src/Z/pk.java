package Z;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.windukk.hook.HookBridge;
import com.windukk.stable.RemoteConfig;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.function.Supplier;

public abstract class pk {
    public static volatile String i;
    public static long j;
    public static Method l;
    public static Method m;
    public static Method n;
    public static Field o;
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static final ExecutorService b = Executors.newSingleThreadExecutor(new ThreadFactory() {
        @Override
        public final Thread newThread(Runnable runnable) {
            return pk.a(runnable);
        }
    });
    public static final Map c = Collections.synchronizedMap(new nk());
    public static final Map d = Collections.synchronizedMap(new nk());
    public static final Map e = Collections.synchronizedMap(new LinkedHashMap());
    public static final Set f = Collections.synchronizedSet(new HashSet());
    public static final Map g = Collections.synchronizedMap(new WeakHashMap());
    public static final Map h = Collections.synchronizedMap(new WeakHashMap());
    public static final HashSet k = new HashSet();
    public static volatile String[] p = new String[0];

    public static  Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, "ttmod-caption-skip");
        thread.setDaemon(true);
        return thread;
    }

    public static java.util.List b(java.lang.String r10) {

        throw new UnsupportedOperationException("Method not decompiled: Z.pk.b(java.lang.String):java.util.List");
    }

    public static void c() {
        try {
            l = com.windukk.mod.e.b.a(com.windukk.mod.e.a.a(), new Class[0]);
            m = com.windukk.mod.t.b.a(com.windukk.mod.t.a.a(), new Class[0]);
            v9 v9Var = com.windukk.mod.g0.b;
            Class a2 = com.windukk.mod.g0.a.a();
            Class cls = Long.TYPE;
            HookBridge.hookMethod(v9Var.a(a2, String.class, cls, cls), new kk());
            b();
            if (RemoteConfig.isFeatureEnabled("caption_ad_skip")) {
                a();
            }
        } catch (Throwable th) {
            String decrypt = "Caption ad skip hook error";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    public static synchronized void d() {
        synchronized (pk.class) {
            ac a2 = ac.a();
            List asList = Arrays.asList(o7.a);
            pp ppVar = qs.a;
            List list = qs.a.a().e;
            if (list != null) {
                asList = list;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(asList);
            if (a2 != null) {
                bc e2 = ac.e();
                if (e2.U == null) {
                    e2.U = new LinkedHashSet();
                }
                LinkedHashSet linkedHashSet2 = e2.U;
                linkedHashSet.addAll(linkedHashSet2);
            }
            if (p.length == linkedHashSet.size() && linkedHashSet.containsAll(Arrays.asList(p))) {
                return;
            }
            p = (String[]) linkedHashSet.toArray(new String[0]);
        }
    }

    public static void a() {
        try {
            Class a2 = com.windukk.mod.h.a.a();
            n = com.windukk.mod.h.c.a(a2, new Class[0]);
            o = com.windukk.mod.h.d.a(a2);
            String str = com.windukk.mod.h.b.c[0];
            for (Method method : a2.getDeclaredMethods()) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (str.equals(method.getName()) && parameterTypes.length == 4 && parameterTypes[0] == String.class && parameterTypes[2] == String.class) {
                    HookBridge.hookMethod(method, new mk());
                }
            }
        } catch (Throwable th) {
            String decrypt = "Caption overlay hook error";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    public static void d(final String str) {
        long currentTimeMillis = System.currentTimeMillis();
        Map map = e;
        long[] jArr = (long[]) map.get(str);
        if ((jArr == null || (jArr[0] < 3 && currentTimeMillis - jArr[1] >= 3000)) && f.add(str)) {
            map.put(str, new long[]{jArr != null ? 1 + jArr[0] : 1L, currentTimeMillis});
            if (map.size() > 256) {
                map.clear();
            }
            b.execute(new Runnable() {
                @Override
                public final void run() {
                    pk.a(str);
                }
            });
        }
    }

    public static void a(final Object obj, String str) {
        if (RemoteConfig.isFeatureEnabled("caption_ad_skip")) {
            if (str != null) {
                try {
                    if (!str.isEmpty()) {
                        g.put(obj, str);
                    }
                } catch (Throwable th) {
                    String decrypt = "Caption overlay render hook error";
                    Object obj2 = g7.a;
                    g7.a(6, String.valueOf(decrypt), th);
                    return;
                }
            }
            if (o.getBoolean(obj)) {
                Object invoke = n.invoke(obj, null);
                if ((invoke instanceof View) && h.put((View) invoke, Boolean.TRUE) == null) {
                    View view = (View) invoke;
                    view.setOnTouchListener(new sk(view, new Supplier() {
                        @Override
                        public final Object get() {
                            return pk.a(obj);
                        }
                    }));
                }
            }
        }
    }

    public static void c(java.lang.String r11) {

        throw new UnsupportedOperationException("Method not decompiled: Z.pk.c(java.lang.String):void");
    }

    public static void b() {
        lk lkVar = new lk();
        for (Method method : com.windukk.mod.t.a.a().getDeclaredMethods()) {
            if (!Modifier.isAbstract(method.getModifiers())) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                int length = parameterTypes.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    Class<?> cls = parameterTypes[i2];
                    if (cls == Video.class || cls == Aweme.class) {
                        try {
                            HookBridge.hookMethod(method, lkVar);
                            break;
                        } catch (Throwable th) {
                            g7.a(6, g7.a("Caption ad skip intake hook error %s", new Object[]{method.getName()}), th);
                        }
                    } else {
                        i2++;
                    }
                }
            }
        }
    }

    public static  String a(Object obj) {
        return (String) g.get(obj);
    }

    public static void a(com.ss.android.ugc.aweme.feed.model.Video r4, java.lang.String r5) {

        throw new UnsupportedOperationException("Method not decompiled: Z.pk.a(com.ss.android.ugc.aweme.feed.model.Video, java.lang.String):void");
    }

    public static synchronized void a(long j2, final long j3, String str) {
        final String str2 = str;
        synchronized (pk.class) {
            if (!str2.isEmpty() && j3 > 0) {
                if (!str2.equals(i)) {
                    i = str2;
                    k.clear();
                } else {
                    long j4 = j2 + 1500;
                    long j5 = j;
                    if (j4 < j5 && j5 > j3 - 1500) {
                        k.clear();
                    }
                }
                j = j2;
                final ok okVar = (ok) c.get(str2);
                if (okVar == null) {
                    d(str2);
                    return;
                }
                if (okVar.c != p) {
                    k.clear();
                    b(str2, okVar);
                    return;
                }
                ArrayList arrayList = okVar.b;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    long[] jArr = (long[]) arrayList.get(i2);
                    HashSet hashSet = k;
                    if (!hashSet.contains(Integer.valueOf(i2)) && j2 >= jArr[0] - 250 && j2 < jArr[1] - 400) {
                        hashSet.add(Integer.valueOf(i2));
                        final long j6 = jArr[1];
                        a.post(new Runnable() {
                            @Override
                            public final void run() {
                                pk.a(str2, okVar, j6, j3);
                            }
                        });
                        break;
                    }
                    i2++;
                    str2 = str;
                }
            }
        }
    }

    public static void b(final String str, final ok okVar) {
        if (f.add(str)) {
            b.execute(new Runnable() {
                @Override
                public final void run() {
                    pk.a(str, okVar);
                }
            });
        }
    }

    public static void a(String str, ok okVar, long j2, long j3) {
        if (RemoteConfig.isFeatureEnabled("caption_ad_skip") && ac.a() != null && ac.e().d) {
            d();
            if (p.length > 0 && str.equals(i) && okVar.c == p) {
                try {
                    Object invoke = m.invoke(null, null);
                    if (invoke == null) {
                        return;
                    }
                    Object invoke2 = com.windukk.mod.t.d.a(invoke.getClass(), new Class[0]).invoke(invoke, null);
                    if (Math.abs((invoke2 instanceof Number ? ((Number) invoke2).longValue() : 0L) - j3) > 1000) {
                        return;
                    }
                    com.windukk.mod.t.c.a(invoke.getClass(), Float.TYPE).invoke(invoke, Float.valueOf(Math.min(100.0f, (((float) j2) * 100.0f) / ((float) j3))));
                    kt ktVar = kt.l;
                    jt.b(str);
                } catch (Throwable th) {
                    String decrypt = "Caption ad skip seek error";
                    Object obj = g7.a;
                    g7.a(6, String.valueOf(decrypt), th);
                }
            }
        }
    }

    public static void a(String str) {
        try {
            c(str);
        } catch (Throwable th) {
            try {
                g7.a(6, g7.a("Caption ad skip load error aid=%s", new Object[]{str}), th);
            } finally {
                f.remove(str);
            }
        }
    }

    public static  void a(String str, ok okVar) {
        try {
            c.put(str, a(okVar.a));
        } finally {
            f.remove(str);
        }
    }

    public static ok a(wk wkVar) {
        String[] strArr = p;
        ArrayList a2 = n7.a(wkVar, strArr);
        int size = a2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = a2.get(i2);
            i2++;
            long[] jArr = (long[]) obj;
            long j2 = jArr[0];
            long j3 = jArr[1];
        }
        return new ok(wkVar, a2, strArr);
    }
}
