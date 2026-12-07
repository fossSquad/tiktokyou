package Z;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import com.windukk.mod.Main;
import com.windukk.stable.DynamicUpdates;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Triple;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.ArraysKt;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.collections.SetsKt;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.ranges.RangesKt;
import ni.shikatu.kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class ao {
    public static final ao a;
    public static final Set b;
    public static final ScheduledExecutorService c;
    public static final LinkedHashMap d;
    public static final LinkedHashMap e;
    public static final LinkedHashSet f;
    public static ScheduledFuture g;

    static {
        a = new ao();
        b = SetsKt.setOf(new String[]{"startup_consent_accepted", "mod_performance_enabled", "statistics_enable"});
        c = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() {
            @Override
            public final Thread newThread(Runnable runnable) {
                return ao.a(runnable);
            }
        });
        d = new LinkedHashMap();
        e = new LinkedHashMap();
        f = new LinkedHashSet();
    }

    public static final Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, "TTModPerformance");
        thread.setDaemon(true);
        return thread;
    }

    public static final void b(String str) {
        try {
            ao aoVar = a;
            aoVar.getClass();
            if (b()) {
                synchronized (aoVar) {
                    LinkedHashSet linkedHashSet = f;
                    if (linkedHashSet.size() < 24) {
                        linkedHashSet.add(c(StringsKt.takeLast(StringsKt.removePrefix(str, "TTU_"), 48)));
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        } catch (Throwable th) {
        }
    }

    public static SharedPreferences e() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor(Main.getApplicationContext().getSharedPreferences("tty_performance", 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(obj)) {
            obj = null;
        }
        return (SharedPreferences) obj;
    }

    public final synchronized void c() {
        ScheduledFuture scheduledFuture = g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        g = null;
    }

    public final synchronized void d() {
        ScheduledFuture scheduledFuture = g;
        if ((scheduledFuture == null || scheduledFuture.isDone()) && b() && wn.a("ping")) {
            g = c.schedule(new Runnable() {
                @Override
                public final void run() {
                    ao.a(ao.this);
                }
            }, ThreadLocalRandom.current().nextLong(105L, 151L), TimeUnit.SECONDS);
        }
    }

    public static final void a(String str) {
        a.a(d, dm.a("x3Rv2FfPcWOKjaonjG5i1Tb3uOUcRqnS+v8vEkvNhDw=", "t8MEw7JG7qthI4WX", "aes", new StringBuilder(), str), 32);
    }

    public static String c(String str) {
        ArrayList arrayList = new ArrayList(str.length());
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if ((!Character.isLetterOrDigit(charAt) || charAt >= 128) && charAt != '.' && charAt != '_' && charAt != '-') {
                charAt = '_';
            }
            arrayList.add(Character.valueOf(charAt));
        }
        String take = StringsKt.take(CollectionsKt.joinToString$default(arrayList, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), 48);
        return take.length() == 0 ? "unknown" : take;
    }

    public static boolean b() {
        ac.a.getClass();
        return ac.e().H && ac.e().E;
    }

    public static final void a() {
        SharedPreferences e2;
        try {
            a.getClass();
            if (b() && (e2 = e()) != null) {
                e2.edit().putInt("crashes", RangesKt.coerceAtMost(e2.getInt("crashes", 0) + 1, 10000)).commit();
            }
        } catch (Throwable th) {
        }
    }

    public static final void a(ao aoVar) {
        Triple triple;
        Object obj;
        Object obj2;
        Object obj3;
        SharedPreferences.Editor edit;
        SharedPreferences.Editor remove;
        SharedPreferences.Editor putString;
        SharedPreferences.Editor edit2;
        SharedPreferences.Editor putLong;
        aoVar.getClass();
        if (b() && wn.a("ping")) {
            Context a2 = Main.getApplicationContext();
            String string = Settings.Secure.getString(a2.getContentResolver(), "android_id");
            if (string == null || StringsKt.isBlank(string)) {
                return;
            }
            synchronized (aoVar) {
                triple = new Triple(new LinkedHashMap(d), new LinkedHashMap(e), new ArrayList(f));
            }
            Map map = (Map) triple.getFirst();
            Map map2 = (Map) triple.getSecond();
            List list = (List) triple.getThird();
            try {
                Result.Companion companion = Result.Companion;
                Map<String, ?> all = a2.getSharedPreferences("ttmod_settings", 0).getAll();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    String key = entry.getKey();
                    if (Intrinsics.areEqual(entry.getValue(), Boolean.TRUE) && !b.contains(key)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Set keySet = linkedHashMap.keySet();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(keySet, 10));
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(c((String) it.next()));
                }
                obj = ResultCompat.constructor(CollectionsKt.take(CollectionsKt.sorted(arrayList), 64));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            List emptyList = CollectionsKt.emptyList();
            if (ResultCompat.isFailure(obj)) {
                obj = emptyList;
            }
            List list2 = (List) obj;
            String str = "";
            try {
                do {
                    if (str.length() > 0) {
                        list = CollectionsKt.dropLast(list, 1);
                    }
                    JSONObject put = new JSONObject().put("v", 1).put("mod", c(Main.MOD_VERSION));
                    String decrypt = "dyn";
                    try {
                        Result.Companion companion3 = Result.Companion;
                        obj2 = ResultCompat.constructor(Long.valueOf(DynamicUpdates.workingDynamicVersion(a2)));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.Companion;
                        obj2 = ResultCompat.constructor(ResultKt.createFailure(th2));
                    }
                    if (ResultCompat.isFailure(obj2)) {
                        obj2 = 0L;
                    }
                    JSONObject put2 = put.put(decrypt, ((Number) obj2).longValue());
                    try {
                        Result.Companion companion5 = Result.Companion;
                        obj3 = ResultCompat.constructor(a2.getPackageManager().getPackageInfo(a2.getPackageName(), 0).versionName);
                    } catch (Throwable th3) {
                        Result.Companion companion6 = Result.Companion;
                        obj3 = ResultCompat.constructor(ResultKt.createFailure(th3));
                    }
                    if (ResultCompat.isFailure(obj3)) {
                        obj3 = null;
                    }
                    String str2 = (String) obj3;
                    if (str2 == null) {
                        str2 = "unknown";
                    }
                    JSONObject put3 = put2.put("tt", c(str2)).put("sdk", Build.VERSION.SDK_INT);
                    String decrypt2 = "abi";
                    String[] strArr = Build.SUPPORTED_ABIS;
                    String str3 = (String) ArraysKt.firstOrNull(strArr);
                    if (str3 == null) {
                        str3 = "unknown";
                    }
                    JSONObject put4 = put3.put(decrypt2, c(str3));
                    String decrypt3 = "lang";
                    String language = Locale.getDefault().getLanguage();
                    JSONObject put5 = put4.put(decrypt3, c(language));
                    String decrypt4 = "host";
                    zm.a.getClass();
                    String d2 = zm.d();
                    JSONObject put6 = put5.put(decrypt4, c(StringsKt.trimEnd(StringsKt.removePrefix(d2, "https://"), new char[]{'/'}))).put("on", new JSONArray((Collection) list2)).put("hf", new JSONArray((Collection) list));
                    SharedPreferences e2 = e();
                    JSONObject put7 = put6.put("cr", e2 != null ? e2.getInt("crashes", 0) : 0);
                    JSONObject put8 = put7.put("c", new JSONObject(map));
                    String decrypt5 = "net";
                    str = put8.put(decrypt5, new JSONObject(map2)).toString();
                    if (str.length() <= 3800) {
                        break;
                    }
                } while (!list.isEmpty());
            } catch (JSONException e) {
                throw SneakyThrow.sneakyThrow(e);
            }
            try {
                t.a(str, string);
            } catch (Throwable th4) {
                g7.a(4, g7.a("Statistics ping failed: %s", new Object[]{th4}), null);
                return;
            }
            {
                String decrypt6 = "ping";
                wn.a.getClass();
                SharedPreferences b2 = wn.b();
                if (b2 != null && (edit2 = b2.edit()) != null && (putLong = edit2.putLong(dm.a("Tw2PCJF1peRaFK4NJzpgv/VIKvTMEdMZ0HaiAjEBeYc=", "JLN3S6aRSlz3BNJM", "aes", new StringBuilder(), decrypt6), wn.c())) != null) {
                    putLong.apply();
                }
                synchronized (aoVar) {
                    ao aoVar2 = a;
                    LinkedHashMap linkedHashMap2 = d;
                    Map map3 = (Map) triple.getFirst();
                    aoVar2.getClass();
                    for (Map.Entry entry2 : (Iterable<Map.Entry>) map3.entrySet()) {
                        String str4 = (String) entry2.getKey();
                        int intValue = ((Number) entry2.getValue()).intValue();
                        Integer num = (Integer) linkedHashMap2.get(str4);
                        if (num != null) {
                            int intValue2 = num.intValue();
                            if (intValue2 <= intValue) {
                                linkedHashMap2.remove(str4);
                            } else {
                                linkedHashMap2.put(str4, Integer.valueOf(intValue2 - intValue));
                            }
                        }
                    }
                    LinkedHashMap linkedHashMap3 = e;
                    for (Map.Entry entry3 : (Iterable<Map.Entry>) ((Map) triple.getSecond()).entrySet()) {
                        String str5 = (String) entry3.getKey();
                        int intValue3 = ((Number) entry3.getValue()).intValue();
                        Integer num2 = (Integer) linkedHashMap3.get(str5);
                        if (num2 != null) {
                            int intValue4 = num2.intValue();
                            if (intValue4 <= intValue3) {
                                linkedHashMap3.remove(str5);
                            } else {
                                linkedHashMap3.put(str5, Integer.valueOf(intValue4 - intValue3));
                            }
                        }
                    }
                    f.removeAll(CollectionsKt.toSet((Iterable) triple.getThird()));
                }
                SharedPreferences e3 = e();
                if (e3 == null || (edit = e3.edit()) == null || (remove = edit.remove("crashes")) == null || (putString = remove.putString("last_payload", str)) == null) {
                    return;
                }
                putString.apply();
            }
        }
    }

    public final void a(LinkedHashMap linkedHashMap, String str, int i) {
        try {
            if (b()) {
                synchronized (this) {
                    a.getClass();
                    String c2 = c(str);
                    if (linkedHashMap.size() < 64 || linkedHashMap.containsKey(c2)) {
                        Integer num = (Integer) linkedHashMap.get(c2);
                        linkedHashMap.put(c2, Integer.valueOf(RangesKt.coerceAtMost((num != null ? num.intValue() : 0) + 1, i)));
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
        } catch (Throwable th) {
        }
    }
}
