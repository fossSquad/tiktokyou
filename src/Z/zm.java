package Z;

import android.content.SharedPreferences;
import com.windukk.mod.Main;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import ni.shikatu.kotlin.Pair;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.text.StringsKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class zm {
    public static final zm a;
    public static final List b;
    public static final HashMap c;
    public static volatile String d;

    static {
        a = new zm();
        b = CollectionsKt.listOf(new String[]{"https://api.ttyou.app/", "https://tiktokyou.yzewe.ru/", "https://tiktokyou-fb.yzewe.ru/"});
        c = new HashMap();
    }

    public static SharedPreferences b() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor(Main.getApplicationContext().getSharedPreferences("tty_api_hosts", 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(obj)) {
            obj = null;
        }
        return (SharedPreferences) obj;
    }

    public static String d() {
        String str;
        String str2 = d;
        if (str2 != null) {
            return str2;
        }
        SharedPreferences sharedPreferencesB = b();
        String string = sharedPreferencesB != null ? sharedPreferencesB.getString("preferred", null) : null;
        if (string == null) {
            str = (String) b.get(0);
        } else {
            str = b.contains(string) ? string : null;
            if (str == null) {
                str = (String) b.get(0);
            }
        }
        d = str;
        return str;
    }

    public final synchronized void a(String str) {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putString;
        c.remove(str);
        if (!Intrinsics.areEqual(d, str)) {
            d = str;
            SharedPreferences b2 = b();
            if (b2 != null && (edit = b2.edit()) != null && (putString = edit.putString("preferred", str)) != null) {
                putString.apply();
            }
        }
    }

    public final synchronized List c() {
        Pair pair;
        long currentTimeMillis = System.currentTimeMillis();
        String d2 = d();
        List list = b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual((String) obj, d2)) {
                arrayList.add(obj);
            }
        }
        List plus = CollectionsKt.plus(CollectionsKt.listOf(d2), arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : plus) {
            Long l = (Long) c.get((String) obj2);
            if ((l != null ? l.longValue() : 0L) > currentTimeMillis) {
                arrayList2.add(obj2);
            } else {
                arrayList3.add(obj2);
            }
        }
        pair = new Pair(arrayList2, arrayList3);
        return CollectionsKt.plus((List) pair.component2(), (List) pair.component1());
    }

    public final synchronized String a() {
        final long currentTimeMillis;
        currentTimeMillis = System.currentTimeMillis();
        return CollectionsKt.joinToString$default(c(), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() {
            public final Object invoke(Object obj) {
                return zm.a(currentTimeMillis, (String) obj);
            }
        }, 30, (Object) null);
    }

    public static final String b(String str) {
        return b.get(0) + StringsKt.removePrefix(str, "/");
    }

    public static final CharSequence a(long j, String str) {
        Long l = (Long) c.get(str);
        long longValue = (l != null ? l.longValue() : 0L) - j;
        a.getClass();
        return StringsKt.trimEnd(StringsKt.removePrefix(str, "https://"), new char[]{'/'}) + (longValue > 0 ? " (skip " + (longValue / 1000) + "s)" : "");
    }
}
