package Z;

import android.content.Context;
import android.content.SharedPreferences;
import com.windukk.mod.Main;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import ni.shikatu.kotlin.NoWhenBranchMatchedException;
import ni.shikatu.kotlin.Pair;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.TuplesKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.collections.MapsKt;
import ni.shikatu.kotlin.collections.SetsKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.ranges.RangesKt;
import ni.shikatu.kotlin.sequences.SequencesKt;
import ni.shikatu.kotlin.text.StringsKt;

public final class g0 {
    public static final g0 a;
    public static volatile LinkedHashMap b;
    public static final ExecutorService c;
    public static volatile Set d;

    static {
        a = new g0();
        d = SetsKt.emptySet();
        c = Executors.newSingleThreadExecutor(new ThreadFactory() {
            @Override
            public final Thread newThread(Runnable runnable) {
                return g0.a(runnable);
            }
        });
    }

    public static void a(d0 d0Var, boolean z) {
        if (StringsKt.isBlank(d0Var.a)) {
            return;
        }
        Object result;
        try {
            Result.Companion companion = Result.Companion;
            SharedPreferences prefs = b();
            if (prefs == null) {
                return;
            }
            String saved = prefs.getString(d0Var.a, null);
            if (!z && saved != null) {
                return;
            }
            String name = null;
            String avatar;
            if (d0Var.d) {
                Object group = c(d0Var.b);
                String groupName = c(group);
                if (groupName != null) {
                    name = b(groupName);
                }
                if (name == null) {
                    String savedName = a(saved, 0);
                    name = savedName != null ? b(savedName) : null;
                }
                if (name == null) {
                    name = k7.a("dm_feed_group");
                }
                avatar = a(group);
            } else {
                Object user = z ? a(d0Var.a) : null;
                String userName = b(user);
                if (userName == null) {
                    userName = a(d0Var.c, d0Var.a);
                }
                if (userName != null) {
                    name = b(userName);
                }
                if (name == null) {
                    String savedName = a(saved, 0);
                    name = savedName != null ? b(savedName) : null;
                }
                avatar = tp.a(user);
            }
            if (avatar == null) {
                avatar = a(saved, 1);
                if (avatar != null && StringsKt.isBlank(avatar)) {
                    avatar = null;
                }
            }
            String value = (name != null ? name : "") + "\u0001" + (avatar != null ? avatar : "");
            if (!Intrinsics.areEqual(saved, value)) {
                prefs.edit().putString(d0Var.a, value).apply();
            }
            result = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            result = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable failure = ResultCompat.exceptionOrNull(result);
        if (failure != null) {
            g7.a(6, g7.a("Failed to remember recipient", new Object[0]), failure);
        }
    }

    // Field of a saved name/avatar entry (separated by U+0001); inlined at every use in the bytecode.
    private static String a(String saved, int index) {
        if (saved == null || StringsKt.isBlank(saved)) {
            return null;
        }
        return (String) CollectionsKt.getOrNull(StringsKt.split$default(saved, new char[]{1}, false, 2, 2, (Object) null), index);
    }

    public static final String b(d0 d0Var) {
        return d0Var.a;
    }

    public static void c() {
        l0 c2 = z.c();
        if (c2 instanceof k0) {
            g7.a(4, g7.a(new StringBuilder().append("Recipient refresh skipped: ").append(((k0) c2).a).toString(), new Object[0]), null);
            return;
        }
        if (c2 instanceof j0) {
            j0 j0Var = (j0) c2;
            ArrayList arrayList = j0Var.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a.getClass();
                a((d0) obj, true);
            }
            a((List) j0Var.a);
            g7.a(4, g7.a(new StringBuilder().append("Recipient refresh: ").append(j0Var.a.size()).append(" streak partner(s)").toString(), new Object[0]), null);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static SharedPreferences b() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor(Main.getApplicationContext());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(obj)) {
            obj = null;
        }
        Context context = (Context) obj;
        if (context != null) {
            return context.getSharedPreferences("ttmod_streak_recipients", 0);
        }
        return null;
    }

    public static void b(final Function0 function0) {
        c.execute(new Runnable() {
            @Override
            public final void run() {
                g0.a(function0);
            }
        });
    }

    public static String b(Object obj) {
        if (obj == null) {
            return null;
        }
        Iterator it = CollectionsKt.listOf(new String[]{"getDisplayName", "getNickName", "getRawNickNameForDisplay"}).iterator();
        while (it.hasNext()) {
            Object b2 = se.b(obj, (String) it.next());
            String str = b2 instanceof String ? (String) b2 : null;
            if (str == null || StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        return null;
    }

    public static String b(String str) {
        String obj;
        CharSequence b2 = v1.b((CharSequence) str);
        String obj2 = b2 != null ? b2.toString() : null;
        if (obj2 == null || (obj = StringsKt.trim(obj2).toString()) == null || StringsKt.isBlank(obj)) {
            return null;
        }
        return obj;
    }

    public static final boolean a(d0 d0Var) {
        return d0Var.d;
    }

    public static final Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, "ttmod-recipients-refresh");
        thread.setDaemon(true);
        return thread;
    }

    public static final List a() {
        Object obj;
        List sortedWith;
        Integer num;
        g0 g0Var = a;
        try {
            Result.Companion companion = Result.Companion;
            g0Var.getClass();
            SharedPreferences b2 = b();
            if (b2 == null) {
                sortedWith = CollectionsKt.emptyList();
            } else {
                LinkedHashMap linkedHashMap = b;
                Set set = d;
                Map<String, ?> all = b2.getAll();
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    e0 e0Var = null;
                    if (linkedHashMap == null || linkedHashMap.containsKey(key)) {
                        String str = value instanceof String ? (String) value : null;
                        List split$default = str != null ? StringsKt.split$default(str, new char[]{1}, false, 2, 2, (Object) null) : null;
                        if (split$default == null) {
                            split$default = CollectionsKt.emptyList();
                        }
                        String str2 = (String) CollectionsKt.getOrNull(split$default, 0);
                        String b3 = str2 != null ? b(str2) : null;
                        String str3 = (String) CollectionsKt.getOrNull(split$default, 1);
                        e0Var = new e0((linkedHashMap == null || (num = (Integer) linkedHashMap.get(key)) == null) ? 0 : num.intValue(), key, b3, (str3 == null || StringsKt.isBlank(str3)) ? null : str3, set.contains(key));
                    }
                    if (e0Var != null) {
                        arrayList.add(e0Var);
                    }
                }
                sortedWith = CollectionsKt.sortedWith(arrayList, new f0());
            }
            obj = ResultCompat.constructor(sortedWith);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Failed to read recipients", new Object[0]), th2);
        }
        List emptyList = CollectionsKt.emptyList();
        if (ResultCompat.isFailure(obj)) {
            obj = emptyList;
        }
        return (List) obj;
    }

    public static Object c(String str) {
        Object obj;
        Object invoke;
        try {
            Result.Companion companion = Result.Companion;
            e9 e9Var = com.windukk.mod.w0.a;
            Object obj2 = e9Var.a(Class.forName(e9Var.a.b)).get(null);
            v9 v9Var = com.windukk.mod.w0.b;
            Object invoke2 = v9Var.a(Class.forName(v9Var.a.b), Class.forName("X.0FAb")).invoke(null, obj2);
            if (invoke2 == null) {
                invoke = null;
            } else {
                v9 v9Var2 = com.windukk.mod.w0.d;
                invoke = v9Var2.a(Class.forName(v9Var2.a.b), String.class).invoke(invoke2, str);
            }
            obj = ResultCompat.constructor(invoke);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Conversation lookup failed for conv=%s", new Object[]{str}), th2);
        }
        if (ResultCompat.isFailure(obj)) {
            return null;
        }
        return obj;
    }

    public static String c(Object obj) {
        if (obj == null) {
            return null;
        }
        Object b2 = se.b(obj, "getName");
        String str = b2 instanceof String ? (String) b2 : null;
        if (str == null || StringsKt.isBlank(str)) {
            str = null;
        }
        if (str != null) {
            return str;
        }
        Object b3 = se.b(obj, "getCoreInfo");
        if (b3 == null) {
            return null;
        }
        Object b4 = se.b(b3, "getName");
        String str2 = b4 instanceof String ? (String) b4 : null;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return null;
        }
        return str2;
    }

    public static final void a(Function0 function0) {
        Object obj;
        g0 g0Var = a;
        try {
            Result.Companion companion = Result.Companion;
            g0Var.getClass();
            c();
            obj = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Recipient refresh failed", new Object[0]), th2);
        }
        function0.invoke();
    }

    public static String a(Object obj) {
        if (obj == null) {
            return null;
        }
        Object b2 = se.b(obj, "getIcon");
        String str = b2 instanceof String ? (String) b2 : null;
        if (str == null || StringsKt.isBlank(str)) {
            str = null;
        }
        if (str != null) {
            return str;
        }
        Object b3 = se.b(obj, "getCoreInfo");
        if (b3 == null) {
            return null;
        }
        Object b4 = se.b(b3, "getIcon");
        String str2 = b4 instanceof String ? (String) b4 : null;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return null;
        }
        return str2;
    }

    public static Object a(String str) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor(m8.b.a(m8.a.a(), String.class).invoke(null, str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("IMUser lookup failed for uid=%s", new Object[]{str}), th2);
        }
        if (ResultCompat.isFailure(obj)) {
            return null;
        }
        return obj;
    }

    public static String a(Object obj, String str) {
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        try {
            Result.Companion companion = Result.Companion;
            Object obj6 = se.a((Class) obj.getClass(), "userStreak").get(obj);
            obj2 = ResultCompat.constructor(obj6 instanceof List ? (List) obj6 : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(obj2)) {
            obj2 = null;
        }
        List list = (List) obj2;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj3 = null;
                break;
            }
            obj3 = it.next();
            if (obj3 != null) {
                try {
                    Result.Companion companion3 = Result.Companion;
                    obj5 = ResultCompat.constructor(Boolean.valueOf(Intrinsics.areEqual(String.valueOf(se.a((Class) obj3.getClass(), "uid").getLong(obj3)), str)));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    obj5 = ResultCompat.constructor(ResultKt.createFailure(th2));
                }
                Boolean bool = Boolean.FALSE;
                if (ResultCompat.isFailure(obj5)) {
                    obj5 = bool;
                }
                if (((Boolean) obj5).booleanValue()) {
                    break;
                }
            }
        }
        if (obj3 == null) {
            return null;
        }
        for (String str2 : CollectionsKt.listOf(new String[]{"nickname", "nickName", "userName", "name"})) {
            try {
                Result.Companion companion5 = Result.Companion;
                Object obj7 = se.a((Class) obj3.getClass(), str2).get(obj3);
                obj4 = ResultCompat.constructor(obj7 instanceof String ? (String) obj7 : null);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.Companion;
                obj4 = ResultCompat.constructor(ResultKt.createFailure(th3));
            }
            if (ResultCompat.isFailure(obj4)) {
                obj4 = null;
            }
            String str3 = (String) obj4;
            if (str3 == null || StringsKt.isBlank(str3)) {
                str3 = null;
            }
            if (str3 != null) {
                return str3;
            }
        }
        return null;
    }

    public static void a(List list) {
        Object obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d0 d0Var = (d0) it.next();
            String str = d0Var.a;
            g0 g0Var = a;
            Object obj2 = d0Var.c;
            g0Var.getClass();
            try {
                Result.Companion companion = Result.Companion;
                Object obj3 = se.a((Class) obj2.getClass(), "streak").get(obj2);
                obj = ResultCompat.constructor(obj3 instanceof Integer ? (Integer) obj3 : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            Integer num = (Integer) (ResultCompat.isFailure(obj) ? null : obj);
            Pair pair = TuplesKt.to(str, Integer.valueOf(num != null ? num.intValue() : 0));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        b = linkedHashMap;
        d = SequencesKt.toSet(SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(list), new Function1() {
            public final Object invoke(Object obj4) {
                return Boolean.valueOf(g0.a((d0) obj4));
            }
        }), new Function1() {
            public final Object invoke(Object obj4) {
                return g0.b((d0) obj4);
            }
        }));
    }
}
