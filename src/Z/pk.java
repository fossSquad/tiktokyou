package Z;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Toast;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.windukk.hook.HookBridge;
import com.windukk.mod.Main;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.function.Supplier;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class pk {
    public static String i;
    public static long j;
    public static Method l;
    public static Method m;
    public static Method n;
    public static Field o;
    public static volatile int q;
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
        /*
            if (r10 == 0) goto Lb4
            boolean r0 = r10.isEmpty()
            if (r0 == 0) goto La
            goto Lb4
        La:
            java.util.Map r0 = Z.pk.c
            java.lang.Object r0 = r0.get(r10)
            Z.ok r0 = (Z.ok) r0
            if (r0 != 0) goto L1a
            d(r10)
            java.util.List r10 = java.util.Collections.EMPTY_LIST
            return r10
        L1a:
            r1 = 0
            r3 = 0
            java.lang.reflect.Method r4 = Z.pk.m     // Catch: java.lang.Throwable -> L4c
            r5 = 0
            java.lang.Object r4 = r4.invoke(r5, r5)     // Catch: java.lang.Throwable -> L4c
            if (r4 == 0) goto L4d
            Z.v9 r6 = com.windukk.mod.t.e     // Catch: java.lang.Throwable -> L4c
            java.lang.Class r7 = r4.getClass()     // Catch: java.lang.Throwable -> L4c
            java.lang.Class[] r8 = new java.lang.Class[r3]     // Catch: java.lang.Throwable -> L4c
            java.lang.reflect.Method r6 = r6.a(r7, r8)     // Catch: java.lang.Throwable -> L4c
            java.lang.Object r4 = r6.invoke(r4, r5)     // Catch: java.lang.Throwable -> L4c
            boolean r5 = r4 instanceof java.lang.Number     // Catch: java.lang.Throwable -> L4c
            if (r5 == 0) goto L4d
            r5 = r4
            java.lang.Number r5 = (java.lang.Number) r5     // Catch: java.lang.Throwable -> L4c
            long r5 = r5.longValue()     // Catch: java.lang.Throwable -> L4c
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 < 0) goto L4d
            java.lang.Number r4 = (java.lang.Number) r4     // Catch: java.lang.Throwable -> L4c
            long r4 = r4.longValue()     // Catch: java.lang.Throwable -> L4c
            goto L5f
        L4c:
            r4 = move-exception
        L4d:
            java.lang.Class<Z.pk> r4 = Z.pk.class
            monitor-enter(r4)
            java.lang.String r5 = Z.pk.i     // Catch: java.lang.Throwable -> Lb1
            boolean r10 = r10.equals(r5)     // Catch: java.lang.Throwable -> Lb1
            if (r10 == 0) goto L5b
            long r5 = Z.pk.j     // Catch: java.lang.Throwable -> Lb1
            goto L5d
        L5b:
            r5 = -1
        L5d:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lb1
            r4 = r5
        L5f:
            int r10 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r10 >= 0) goto L66
            java.util.List r10 = java.util.Collections.EMPTY_LIST
            return r10
        L66:
            Z.wk r10 = r0.a
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 5000(0x1388, double:2.4703E-320)
            long r6 = r4 - r1
            long r4 = r4 + r1
            java.util.ArrayList r10 = r10.c
            int r1 = r10.size()
        L78:
            if (r3 >= r1) goto Lb0
            java.lang.Object r2 = r10.get(r3)
            int r3 = r3 + 1
            Z.vk r2 = (Z.vk) r2
            long r8 = r2.b
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r8 < 0) goto L78
            long r8 = r2.a
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r8 <= 0) goto L8f
            goto L78
        L8f:
            boolean r8 = r0.isEmpty()
            if (r8 != 0) goto Laa
            int r8 = r0.size()
            int r8 = r8 + (-1)
            java.lang.Object r8 = r0.get(r8)
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r9 = r2.c
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto Laa
            goto L78
        Laa:
            java.lang.String r2 = r2.c
            r0.add(r2)
            goto L78
        Lb0:
            return r0
        Lb1:
            r10 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lb1
            throw r10
        Lb4:
            java.util.List r10 = java.util.Collections.EMPTY_LIST
            return r10
        */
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
            a();
        } catch (Throwable th) {
            String decrypt = "Caption ad skip hook error";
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

    public static void c(java.lang.String r11) {

        throw new UnsupportedOperationException("Method not decompiled: Z.pk.c(java.lang.String):void");
    }

    public static void a(final Object obj, String str) {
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

    public static void a(Video video) {
        if (video == null) {
            return;
        }
        try {
            String aid = video.getAid();
            if (aid != null && !aid.isEmpty()) {
                d.put(aid, video);
                if (ac.a() == null || !ac.e().d || c.containsKey(aid)) {
                    return;
                }
                d(aid);
            }
        } catch (Throwable th) {
        }
    }

    public static synchronized void a(long j2, final long j3, String str) {
        synchronized (pk.class) {
            if (!str.isEmpty() && j3 > 0) {
                if (!str.equals(i)) {
                    i = str;
                    k.clear();
                } else {
                    long j4 = j2 + 1500;
                    long j5 = j;
                    if (j4 < j5 && j5 > j3 - 1500) {
                        k.clear();
                    }
                }
                j = j2;
                ok okVar = (ok) c.get(str);
                if (okVar == null) {
                    d(str);
                    return;
                }
                if (okVar.c != q) {
                    b(str, okVar);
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
                                pk.a(j6, j3);
                            }
                        });
                        break;
                    }
                    i2++;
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
        int i2 = q;
        ArrayList a2 = n7.a(wkVar, p);
        int size = a2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = a2.get(i3);
            i3++;
            long[] jArr = (long[]) obj;
            long j2 = jArr[0];
            long j3 = jArr[1];
        }
        return new ok(wkVar, a2, i2);
    }

    public static void a(long j2, long j3) {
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
            Toast.makeText(Main.getApplicationContext(), k7.a("caption_ad_skipped"), 0).show();
        } catch (Throwable th) {
            String decrypt = "Caption ad skip seek error";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }
}
