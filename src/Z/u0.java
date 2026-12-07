package Z;

import android.content.Context;
import com.windukk.mod.Main;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.collections.ArraysKt;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.collections.SetsKt;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.text.StringsKt;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.concurrent.TimeUnit;
import android.content.SharedPreferences;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;
import ni.shikatu.kotlin.Pair;
import ni.shikatu.kotlin.TuplesKt;
import ni.shikatu.kotlin.collections.MapsKt;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class u0 {
    public static final u0 a;
    public static final ExecutorService b;
    public static final Object c;
    public static boolean d;
    public static Object e;
    public static volatile Object f;
    public static volatile List g;

    static {
        a = new u0();
        b = Executors.newSingleThreadExecutor(new ThreadFactory() {
            @Override
            public final Thread newThread(Runnable runnable) {
                return u0.a(runnable);
            }
        });
        c = new Object();
    }

    public static final Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, "ttmod-streak-stickers");
        thread.setDaemon(true);
        return thread;
    }

    public static final void b(Function1 function1) {
        Object obj;
        u0 u0Var = a;
        try {
            Result.Companion companion = Result.Companion;
            u0Var.getClass();
            List c2 = c();
            g = c2;
            obj = ResultCompat.constructor(c2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Failed to load streak stickers", new Object[0]), th2);
        }
        List list = g;
        if (list == null) {
            a.getClass();
            list = CollectionsKt.listOf(new m0("spark_v1", null, null, "https://p16-tiktokcdn-com.akamaized.net/obj/im-resource-tiktok/fire.webp", true));
        }
        if (ResultCompat.isFailure(obj)) {
            obj = list;
        }
        function1.invoke((List) obj);
    }

    public static List c() {
        Object obj;
        List list;
        String str;
        m0 m0Var;
        m0 m0Var2 = new m0("spark_v1", null, null, "https://p16-tiktokcdn-com.akamaized.net/obj/im-resource-tiktok/fire.webp", true);
        LinkedHashSet linkedSetOf = SetsKt.linkedSetOf(new String[]{m0Var2.a});
        try {
            Result.Companion companion = Result.Companion;
            Object f2 = f();
            if (f2 != null) {
                d(f2);
            }
            List a2 = a();
            if (f2 == null) {
                list = CollectionsKt.emptyList();
            } else {
                List e2 = e(f2);
                if (e2.isEmpty() && a2.isEmpty()) {
                    for (int i = 0; i < 16; i++) {
                        Thread.sleep(250L);
                        e2 = e(f2);
                        e2.isEmpty();
                    }
                    list = e2;
                } else {
                    list = e2;
                }
            }
            List plus = CollectionsKt.plus(a2, list);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : plus) {
                String f3 = f(obj2);
                if (f3 == null) {
                    m0Var = null;
                } else {
                    Object h = h(obj2);
                    String c2 = c(se.b(h, "getSetId"));
                    if (c2 != null) {
                        str = c2;
                    } else {
                        String c3 = c(se.a(Object.class, h, "setId"));
                        if (c3 != null) {
                            str = c3;
                        } else {
                            str = c(se.a(Object.class, obj2, "setId"));
                        }
                    }
                    m0Var = new m0(f3, f3, str, g(obj2), false);
                }
                if (m0Var != null) {
                    arrayList.add(m0Var);
                }
            }
            obj = ResultCompat.constructor(arrayList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Favorite stickers lookup failed", new Object[0]), th2);
        }
        List emptyList = CollectionsKt.emptyList();
        if (ResultCompat.isFailure(obj)) {
            obj = emptyList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : (List) obj) {
            m0 m0Var3 = (m0) obj3;
            String str2 = m0Var3.d;
            if (str2 != null && !StringsKt.isBlank(str2) && linkedSetOf.add(m0Var3.a)) {
                arrayList2.add(obj3);
            }
        }
        return CollectionsKt.plus(CollectionsKt.listOf(m0Var2), arrayList2);
    }

    public static void d(Object obj) {
        Object obj2;
        try {
            Result.Companion companion = Result.Companion;
            Class<?> cls = obj.getClass();
            String decrypt = "refreshFavouriteStickers";
            Class cls2 = Boolean.TYPE;
            Method a2 = se.a(cls, decrypt, cls2, cls2, String.class);
            String decrypt2 = "favourite_tab";
            Boolean bool = Boolean.TRUE;
            obj2 = ResultCompat.constructor(a2.invoke(obj, bool, bool, decrypt2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj2);
        if (th2 != null) {
            g7.a(6, g7.a("Favorite refresh failed", new Object[0]), th2);
        }
    }

    public static List e(Object obj) {
        Object b2 = se.b(obj, "getFavouriteStickersFlow");
        List emptyList = b2 == null ? CollectionsKt.emptyList() : i(se.b(b2, "getValue"));
        Object b3 = se.b(obj, "getRecentStickersFlow");
        return CollectionsKt.plus(emptyList, b3 == null ? CollectionsKt.emptyList() : i(se.b(b3, "getValue")));
    }

    public static Object f() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Constructor<?> declaredConstructor = Class.forName("X.0DNP").getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            obj = ResultCompat.constructor(declaredConstructor.newInstance(null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Sticker store unavailable", new Object[0]), th2);
        }
        if (ResultCompat.isFailure(obj)) {
            return null;
        }
        return obj;
    }

    public static String g(Object obj) {
        Object obj2;
        Object firstOrNull;
        String obj3;
        Object h = h(obj);
        Object b2 = se.b(h, "getAnimateUrl");
        if (b2 == null) {
            b2 = se.b(h, "getStaticUrl");
        }
        Iterator it = CollectionsKt.listOf(new String[]{"getHighResolutionUrl", "getMidResolutionUrl", "getLowResolutionUrl"}).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = se.b(b2, (String) it.next());
            if (obj2 != null) {
                break;
            }
        }
        if (obj2 == null && (obj2 = se.a(Object.class, b2, "highResolutionUrl")) == null && (obj2 = se.a(Object.class, b2, "midResolutionUrl")) == null) {
            obj2 = se.a(Object.class, b2, "lowResolutionUrl");
        }
        String a2 = a(obj2);
        if (a2 != null) {
            return a2;
        }
        Object a3 = se.a(Object.class, obj, "stickerBase");
        Object a4 = se.a(Object.class, a3, "image");
        if (a4 == null) {
            a4 = se.a(Object.class, a3, "thumbnail");
        }
        String a5 = a(a4);
        if (a5 != null) {
            return a5;
        }
        List list = (List) se.a(List.class, a4, "urlList");
        if (list == null || (firstOrNull = CollectionsKt.firstOrNull(list)) == null || (obj3 = firstOrNull.toString()) == null || !StringsKt.startsWith$default(obj3, "http", false, 2, (Object) null)) {
            return null;
        }
        return obj3;
    }

    public static Object h(Object obj) {
        Object obj2;
        Method method;
        Object obj3;
        String name = obj.getClass().getName();
        if (StringsKt.endsWith$default(name, ".SetSticker", false, 2, (Object) null)) {
            return obj;
        }
        try {
            Result.Companion companion = Result.Companion;
            Method[] declaredMethods = Class.forName("X.0DqR").getDeclaredMethods();
            int length = declaredMethods.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    method = null;
                    break;
                }
                method = declaredMethods[i];
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    String name2 = parameterTypes[0].getName();
                    if (StringsKt.endsWith$default(name2, ".StickerItem", false, 2, (Object) null)) {
                        String name3 = method.getReturnType().getName();
                        if (StringsKt.endsWith$default(name3, ".SetSticker", false, 2, (Object) null)) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
                i++;
            }
            if (method != null) {
                method.setAccessible(true);
                obj3 = method.invoke(null, obj);
            } else {
                obj3 = null;
            }
            obj2 = ResultCompat.constructor(obj3);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(obj2)) {
            return null;
        }
        return obj2;
    }

    public static List i(Object obj) {
        Object obj2;
        if (obj == null) {
            return CollectionsKt.emptyList();
        }
        if (obj instanceof List) {
            return CollectionsKt.filterNotNull((Iterable) obj);
        }
        try {
            Result.Companion companion = Result.Companion;
            obj2 = ResultCompat.constructor(x8.a.a(obj.getClass(), new Class[0]).invoke(obj, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(obj2)) {
            obj2 = null;
        }
        List list = obj2 instanceof List ? (List) obj2 : null;
        List filterNotNull = list != null ? CollectionsKt.filterNotNull(list) : null;
        return filterNotNull == null ? CollectionsKt.emptyList() : filterNotNull;
    }

    public static void a(final Function1 function1) {
        b.execute(new Runnable() {
            @Override
            public final void run() {
                u0.b(function1);
            }
        });
    }

    public static boolean a(String targetUid, String conversationId) {
        if (StringsKt.isBlank(conversationId)) {
            return false;
        }
        ac acVar = ac.a;
        acVar.getClass();
        SharedPreferences prefs = ac.b;
        String mode = "";
        if (prefs != null) {
            String stored = prefs.getString("auto_streak_sticker", "");
            if (stored != null) {
                mode = stored;
            }
        }
        if (StringsKt.isBlank(mode) || Intrinsics.areEqual(mode, "spark_v1")) {
            try {
                Class<?> managerClass = Class.forName("com.ss.android.ugc.aweme.im.lightinteract.impl.serviceimpl.LightInteractionManager");
                Object manager = null;
                search:
                for (Class<?> cls = managerClass; cls != null; cls = cls.getSuperclass()) {
                    for (Field field : cls.getDeclaredFields()) {
                        if (Modifier.isStatic(field.getModifiers()) && managerClass.isAssignableFrom(field.getType())) {
                            field.setAccessible(true);
                            Object value = field.get(null);
                            if (managerClass.isInstance(value)) {
                                manager = value;
                                break search;
                            }
                        }
                    }
                }
                if (manager == null) {
                    Constructor<?> constructor = managerClass.getDeclaredConstructor();
                    constructor.setAccessible(true);
                    manager = constructor.newInstance();
                }
                if (manager == null) {
                    return false;
                }
                HashMap extras = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("enter_from", "streak_inbox"), TuplesKt.to("enter_method", "auto_streak")});
                Method send = se.b(managerClass, null, Void.TYPE, 11, new Class[]{String.class, String.class, String.class, Map.class, Map.class});
                send.invoke(manager, "spark_v1", conversationId, targetUid, extras, null, null, null, null, null, null, null);
                return true;
            } catch (Throwable th) {
                g7.a(6, g7.a("Fire send failed for uid=%s conv=%s", new Object[]{targetUid, conversationId}), th);
                return false;
            }
        }
        try {
            Object sticker = d();
            if (sticker == null) {
                g7.a(6, g7.a("Favorite send skipped for conv=%s: sticker not in flow/api", new Object[]{conversationId}), (Throwable) null);
                return false;
            }
            Object api = b();
            if (api == null) {
                g7.a(6, g7.a("Favorite send skipped for conv=%s: IMStickerApi is null", new Object[]{conversationId}), (Throwable) null);
                return false;
            }
            Object service = se.a(api.getClass(), "getImStickerMessageService", new Class[0]).invoke(api, new Object[0]);
            if (service == null) {
                g7.a(6, g7.a("Favorite send skipped for conv=%s: message service is null", new Object[]{conversationId}), (Throwable) null);
                return false;
            }
            Class<?> sourceClass = Class.forName("X.0YwO");
            Object source = null;
            Object[] constants = sourceClass.getEnumConstants();
            if (constants != null) {
                for (Object constant : constants) {
                    if (Intrinsics.areEqual(((Enum) constant).name(), "FAVOURITE_TAB")) {
                        source = constant;
                        break;
                    }
                }
            }
            if (source == null) {
                Object[] fallback = sourceClass.getEnumConstants();
                if (fallback != null) {
                    for (Object constant : fallback) {
                        if (Intrinsics.areEqual(((Enum) constant).name(), "DM_STICKER_PANEL")) {
                            source = constant;
                            break;
                        }
                    }
                }
            }
            if (source == null) {
                g7.a(6, g7.a("Favorite send skipped for conv=%s: send source enum missing", new Object[]{conversationId}), (Throwable) null);
                return false;
            }
            t0 context = e();
            if (context == null) {
                g7.a(6, g7.a("Favorite send skipped for conv=%s: context is null", new Object[]{conversationId}), (Throwable) null);
                return false;
            }
            Method send = se.b(service.getClass(), o9.a.c[0], null, 13, new Class[]{Context.class});
            send.invoke(service, context, null, null, source, sticker, null, null, null, conversationId, null, null, null, Boolean.TRUE);
            return true;
        } catch (Throwable th) {
            g7.a(6, g7.a("Favorite sticker send failed for conv=%s", new Object[]{conversationId}), th);
            return false;
        }
    }

    public static t0 e() {
        Object obj;
        Object obj2;
        try {
            Result.Companion companion = Result.Companion;
            e9 e9Var = n8.a;
            Class<?> cls = Class.forName("X.02q9");
            Object obj3 = n8.a.a(cls).get(null);
            Context context = obj3 instanceof Context ? (Context) obj3 : null;
            if (context == null) {
                Object invoke = n8.b.a(cls, new Class[0]).invoke(null, null);
                context = invoke instanceof Context ? (Context) invoke : null;
            }
            obj = ResultCompat.constructor(context);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Host application context lookup failed", new Object[0]), th2);
        }
        if (ResultCompat.isFailure(obj)) {
            obj = null;
        }
        Context context2 = (Context) obj;
        if (context2 == null && (context2 = Main.mainApplication) == null) {
            try {
                Result.Companion companion3 = Result.Companion;
                obj2 = ResultCompat.constructor(Main.getApplicationContext());
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.Companion;
                obj2 = ResultCompat.constructor(ResultKt.createFailure(th3));
            }
            boolean z = ResultCompat.isFailure(obj2);
            Object obj4 = obj2;
            if (z) {
                obj4 = null;
            }
            context2 = (Context) obj4;
        }
        if (context2 == null) {
            return null;
        }
        return new t0(context2);
    }

    public static String f(Object obj) {
        Object h = h(obj);
        String c2 = c(se.b(h, "getStickerId"));
        if (c2 == null) {
            c2 = c(se.a(Object.class, h, "stickerId"));
        }
        return c2 != null ? c2 : c(se.a(Object.class, se.a(Object.class, obj, "stickerBase"), "id"));
    }

    public static boolean b(Object obj) {
        if (obj == null) {
            return false;
        }
        String name = obj.getClass().getName();
        return StringsKt.endsWith$default(name, "GetStickerFavoritesResp", false, 2, (Object) null) || se.a(List.class, obj, "stickers") != null;
    }

    public static Object b() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            e9 e9Var = m9.a;
            Field a2 = m9.a.a(Class.forName("com.ss.android.ugc.aweme.im.sticker.api.IMStickerApi"));
            a2.setAccessible(true);
            Object obj2 = a2.get(null);
            obj = ResultCompat.constructor(obj2 == null ? null : n9.a.a(obj2.getClass(), new Class[0]).invoke(obj2, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("IMStickerApi unavailable", new Object[0]), th2);
        }
        if (ResultCompat.isFailure(obj)) {
            return null;
        }
        return obj;
    }

    public static Object d() throws InterruptedException {
        synchronized (c) {
            if (d) {
                return e;
            }
        }
        ac.a.getClass();
        SharedPreferences idPrefs = ac.b;
        String wantedId = idPrefs != null ? idPrefs.getString("auto_streak_sticker_id", "") : null;
        if (wantedId == null) {
            wantedId = "";
        }
        if (StringsKt.isBlank(wantedId)) {
            a.getClass();
            SharedPreferences fallbackPrefs = ac.b;
            wantedId = fallbackPrefs != null ? fallbackPrefs.getString("auto_streak_sticker", "") : null;
            if (wantedId == null) {
                wantedId = "";
            }
            if (StringsKt.isBlank(wantedId)) {
                wantedId = "spark_v1";
            }
        }
        SharedPreferences namePrefs = ac.b;
        String wantedName = namePrefs != null ? namePrefs.getString("auto_streak_sticker", "") : null;
        if (wantedName == null) {
            wantedName = "";
        }
        if (StringsKt.isBlank(wantedName)) {
            wantedName = "spark_v1";
        }
        Object repo = f();
        Object found = null;
        if (repo != null) {
            found = a(wantedId, wantedName, e(repo), "flow");
            if (found == null) {
                d(repo);
                found = a(wantedId, wantedName, e(repo), "flow-after-refresh");
            }
        }
        if (found == null) {
            List fromApi = a();
            found = a(wantedId, wantedName, fromApi, "api");
            if (found == null && repo != null) {
                for (int attempt = 0; attempt < 16; attempt++) {
                    Thread.sleep(250L);
                    a.getClass();
                    found = a(wantedId, wantedName, e(repo), "flow-wait");
                    if (found != null) {
                        break;
                    }
                }
            }
            if (found == null) {
                List all = CollectionsKt.createListBuilder();
                if (repo != null) {
                    a.getClass();
                    all.addAll(e(repo));
                }
                all.addAll(fromApi);
                ArrayList names = new ArrayList();
                for (Object sticker : CollectionsKt.build(all)) {
                    a.getClass();
                    String name = f(sticker);
                    if (name != null) {
                        names.add(name);
                    }
                }
                List available = CollectionsKt.distinct(names);
                g7.a(6, g7.a("Selected sticker not found: wantedId=%s wantedName=%s repo=%s available=%s", new Object[]{wantedId, wantedName, Boolean.valueOf(repo != null), CollectionsKt.take(available, 20)}), null);
            }
        }
        synchronized (c) {
            if (!d) {
                e = found;
                d = true;
            }
            return e;
        }
    }

    public static Object a(Class cls) {
        Object obj = f;
        if (obj != null) {
            return obj;
        }
        ClassLoader classLoader = cls.getClassLoader();
        e9 e9Var = w8.a;
        Class<?> cls2;
        try {
            cls2 = Class.forName("X.04Vx", false, classLoader);
        } catch (ClassNotFoundException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        Object obj2;
        try {
            obj2 = w8.a.a(cls2).get(null);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        if (obj2 != null) {
            f = obj2;
            return obj2;
        }
        throw new IllegalStateException(d3.a("eCsP8BWhuWs57Lj670n9jEulzYyZHUe4QjdbfolVvhOpKsI2YlIErDjoZb4Gn7fO", "yIIuv0Xpd5R3txmG", "aes", new StringBuilder().append(cls2.getName())));
    }

    public static List a() {
        Object obj;
        Throwable th;
        List listEmptyList;
        List listEmptyList2;
        List listFilterNotNull;
        try {
            Result.Companion companion = Result.Companion;
            v9 v9Var = hb.a;
            Object objInvoke = hb.a.a(Class.forName("X.0Cae"), new Class[0]).invoke(null, null);
            if (objInvoke == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            } else {
                Class<?> cls = Class.forName("X.02wj");
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                final Object[] objArr = new Object[1];
                final Object objA = a((Class) cls);
                Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() {
                    @Override
                    public final Object invoke(Object obj2, Method method, Object[] objArr2) {
                        return u0.a(objA, objArr, countDownLatch, obj2, method, objArr2);
                    }
                });
                Class<?> cls2 = objInvoke.getClass();
                String str = ib.a.c[0];
                Class cls3 = Long.TYPE;
                Object objInvoke2 = se.b(cls2, str, null, 5, cls3, cls3, Boolean.TYPE, String.class).invoke(objInvoke, 0L, 80L, Boolean.FALSE, "favourite_tab", objNewProxyInstance);
                if (!b(objInvoke2)) {
                    if (!countDownLatch.await(8L, TimeUnit.SECONDS)) {
                        g7.a(6, g7.a("Favorites API timed out", new Object[0]), null);
                        listEmptyList2 = CollectionsKt.emptyList();
                    } else {
                        objInvoke2 = objArr[0];
                    }
                }
                if (objInvoke2 == null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                } else {
                    if (!(objInvoke2 instanceof Throwable)) {
                        String name = objInvoke2.getClass().getName();
                        if (!StringsKt.endsWith$default(name, "Failure", false, 2, (Object) null) && !StringsKt.contains$default(name, "Result$Failure", false, 2, (Object) null)) {
                            List listA = (List) se.a(List.class, objInvoke2, "stickers");
                            if (listA == null) {
                                listA = se.a(objInvoke2, "getStickers");
                            }
                            listFilterNotNull = listA != null ? CollectionsKt.filterNotNull(listA) : null;
                            if (listFilterNotNull == null) {
                                listEmptyList2 = CollectionsKt.emptyList();
                            }
                            obj = ResultCompat.constructor(listFilterNotNull);
                            th = ResultCompat.exceptionOrNull(obj);
                            if (th != null) {
                                g7.a(6, g7.a("Favorites API lookup failed", new Object[0]), th);
                            }
                            listEmptyList = CollectionsKt.emptyList();
                            if (ResultCompat.isFailure(obj)) {
                                obj = listEmptyList;
                            }
                            return (List) obj;
                        }
                    }
                    g7.a(6, g7.a("Favorites API failed: %s", new Object[]{objInvoke2}), null);
                    listEmptyList2 = CollectionsKt.emptyList();
                }
            }
            listFilterNotNull = listEmptyList2;
            obj = ResultCompat.constructor(listFilterNotNull);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th2));
        }
        th = ResultCompat.exceptionOrNull(obj);
        if (th != null) {
            g7.a(6, g7.a("Favorites API lookup failed", new Object[0]), th);
        }
        listEmptyList = CollectionsKt.emptyList();
        if (ResultCompat.isFailure(obj)) {
            obj = listEmptyList;
        }
        return (List) obj;
    }

    public static final Object a(Object obj, Object[] objArr, CountDownLatch countDownLatch, Object obj2, Method method, Object[] objArr2) {
        String name = method.getName();
        if (Intrinsics.areEqual(name, "getContext")) {
            return obj;
        }
        if (Intrinsics.areEqual(name, "resumeWith")) {
            objArr[0] = objArr2 != null ? ArraysKt.firstOrNull(objArr2) : null;
            countDownLatch.countDown();
        }
        return null;
    }

    public static String a(Object obj) {
        Object firstOrNull;
        String obj2;
        if (obj == null) {
            return null;
        }
        List a2 = se.a(obj, "getUrlList");
        if (a2 == null) {
            a2 = (List) se.a(List.class, obj, "urlList");
        }
        if (a2 == null || (firstOrNull = CollectionsKt.firstOrNull(a2)) == null || (obj2 = firstOrNull.toString()) == null || !StringsKt.startsWith$default(obj2, "http", false, 2, (Object) null)) {
            return null;
        }
        return obj2;
    }

    public static final Object a(String str, String str2, List list, String str3) {
        Object obj;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            a.getClass();
            String f2 = f(obj);
            Object h = h(obj);
            String c2 = c(se.b(h, "getSetId"));
            if (c2 == null && (c2 = c(se.a(Object.class, h, "setId"))) == null) {
                c2 = c(se.a(Object.class, obj, "setId"));
            }
            List listOfNotNull = CollectionsKt.listOfNotNull(new String[]{f2, c2});
            if (listOfNotNull.contains(str) || listOfNotNull.contains(str2)) {
                break;
            }
        }
        if (obj != null) {
            g7.a(4, g7.a("Resolved favorite sticker from %s: %s", new Object[]{str3, str}), null);
        }
        return obj;
    }

    public static String c(Object obj) {
        if (obj instanceof Long) {
            if (((Number) obj).longValue() == 0) {
                obj = null;
            }
            Long l = (Long) obj;
            if (l != null) {
                return String.valueOf(l.longValue());
            }
            return null;
        }
        if (!(obj instanceof Number)) {
            if (!(obj instanceof String)) {
                return null;
            }
            if (StringsKt.isBlank((String) obj)) {
                obj = null;
            }
            return (String) obj;
        }
        long longValue = ((Number) obj).longValue();
        Long valueOf = Long.valueOf(longValue);
        if (longValue == 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            return String.valueOf(valueOf.longValue());
        }
        return null;
    }
}
