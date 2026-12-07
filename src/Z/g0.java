package Z;

import android.content.Context;
import android.content.SharedPreferences;
import com.windukk.mod.Main;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.ranges.RangesKt;
import ni.shikatu.kotlin.text.StringsKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class g0 {
    public static final g0 a;
    public static volatile LinkedHashMap b;
    public static final ExecutorService c;

    static {
        a = new g0();
        c = Executors.newSingleThreadExecutor(new ThreadFactory() {
            @Override
            public final Thread newThread(Runnable runnable) {
                return g0.a(runnable);
            }
        });
    }

    public static final Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, "ttmod-recipients-refresh");
        thread.setDaemon(true);
        return thread;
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

    public static void c() {
        l0 c2 = z.c();
        if (c2 instanceof k0) {
            g7.a(4, g7.a(dm.a("RbgiHSJp89KL2IAYDXj9OrcjyLaHIAFnKzg/WdEt1x2pGXaK1NIORos5n3Cj8H2M", "c3TQWjzSG4SbfUAI", "aes", new StringBuilder(), ((k0) c2).a), new Object[0]), null);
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
                d0 d0Var = (d0) obj;
                a.getClass();
                a(d0Var.c, d0Var.a, true);
            }
            a((List) j0Var.a);
            g7.a(4, g7.a(d3.a("ykW3hydXbhYCC//1tCJIgMRfKMUY3GSYE2fDU5y2PLX60QPLDGZKskstUTCZhpfr", "auJct1gycf1f7nOg", "aes", new StringBuilder().append("Recipient refresh: ").append(j0Var.a.size())), new Object[0]), null);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static void a(Object obj, String str, boolean z) {
        Object obj2;
        String str2;
        String str3;
        String string;
        String str4;
        String string2;
        if (StringsKt.isBlank(str)) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            SharedPreferences sharedPreferencesB = b();
            if (sharedPreferencesB == null) {
                return;
            }
            String str5 = null;
            String string3 = sharedPreferencesB.getString(str, null);
            if (!z && string3 != null) {
                return;
            }
            Object objA = z ? a(str) : null;
            String strB = b(objA);
            if (strB == null) {
                strB = a(obj, str);
            }
            if (strB != null) {
                CharSequence charSequenceB = v1.b((CharSequence) strB);
                String string4 = charSequenceB != null ? charSequenceB.toString() : null;
                if (string4 == null || (string2 = StringsKt.trim(string4).toString()) == null || StringsKt.isBlank(string2)) {
                    string2 = null;
                }
                if (string2 != null) {
                    str2 = string2;
                } else if (string3 != null) {
                    str2 = null;
                } else {
                    str2 = null;
                }
            } else if (string3 != null || StringsKt.isBlank(string3) || (str3 = (String) CollectionsKt.getOrNull(StringsKt.split$default(string3, new char[]{1}, false, 2, 2, (Object) null), 0)) == null) {
                str2 = null;
            } else {
                CharSequence charSequenceB2 = v1.b((CharSequence) str3);
                String string5 = charSequenceB2 != null ? charSequenceB2.toString() : null;
                if (string5 == null || (string = StringsKt.trim(string5).toString()) == null || StringsKt.isBlank(string)) {
                    str2 = null;
                } else {
                    str2 = string;
                }
            }
            String strA = a(objA);
            if (strA != null) {
                str5 = strA;
            } else if (string3 != null && !StringsKt.isBlank(string3) && (str4 = (String) CollectionsKt.getOrNull(StringsKt.split$default(string3, new char[]{1}, false, 2, 2, (Object) null), 1)) != null && !StringsKt.isBlank(str4)) {
                str5 = str4;
            }
            if (str2 == null) {
                str2 = "";
            }
            if (str5 == null) {
                str5 = "";
            }
            String str6 = str2 + "\u0001" + str5;
            if (!Intrinsics.areEqual(string3, str6)) {
                sharedPreferencesB.edit().putString(str, str6).apply();
            }
            obj2 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj2);
        if (th2 != null) {
            g7.a(6, g7.a("Failed to remember recipient", new Object[0]), th2);
        }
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

    public static final List a() {
        Object obj;
        List sortedWith;
        String str;
        String str2;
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
                Map<String, ?> all = b2.getAll();
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    String str3 = null;
                    if (linkedHashMap == null || linkedHashMap.containsKey(key)) {
                        String str4 = value instanceof String ? (String) value : null;
                        List split$default = str4 != null ? StringsKt.split$default(str4, new char[]{1}, false, 2, 2, (Object) null) : null;
                        if (split$default == null) {
                            split$default = CollectionsKt.emptyList();
                        }
                        String str5 = (String) CollectionsKt.getOrNull(split$default, 0);
                        if (str5 != null) {
                            CharSequence b3 = v1.b((CharSequence) str5);
                            String obj2 = b3 != null ? b3.toString() : null;
                            if (obj2 != null && (str = StringsKt.trim(obj2).toString()) != null && !StringsKt.isBlank(str)) {
                                str2 = (String) CollectionsKt.getOrNull(split$default, 1);
                                if (str2 != null && !StringsKt.isBlank(str2)) {
                                    str3 = str2;
                                }
                                str3 = new e0(key, str, str3, (linkedHashMap != null || (num = (Integer) linkedHashMap.get(key)) == null) ? 0 : num.intValue());
                            }
                        }
                        str = null;
                        str2 = (String) CollectionsKt.getOrNull(split$default, 1);
                        if (str2 != null) {
                            str3 = str2;
                        }
                        str3 = new e0(key, str, str3, (linkedHashMap != null || (num = (Integer) linkedHashMap.get(key)) == null) ? 0 : num.intValue());
                    }
                    if (str3 != null) {
                        arrayList.add(str3);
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

    public static String a(Object obj) {
        String str;
        List a2;
        Object firstOrNull;
        if (obj == null) {
            return null;
        }
        Iterator it = CollectionsKt.listOf(new String[]{"getDisplayAvatar", "getAvatarMedium", "getAvatarThumb"}).iterator();
        while (it.hasNext()) {
            Object b2 = se.b(obj, (String) it.next());
            if (b2 == null || (a2 = se.a(b2, "getUrlList")) == null || (firstOrNull = CollectionsKt.firstOrNull(a2)) == null || (str = firstOrNull.toString()) == null || StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        return null;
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
    }
}
