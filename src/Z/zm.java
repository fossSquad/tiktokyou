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

    public static java.lang.String d() {
        /*
            java.lang.String r0 = Z.zm.d
            if (r0 == 0) goto L5
            return r0
        L5:
            android.content.SharedPreferences r0 = b()
            r1 = 0
            if (r0 == 0) goto L1b
            java.lang.String r2 = "e6PShQxLpJkshuMd"
            java.lang.String r3 = "aes"
            java.lang.String r4 = "NzYI4IoYFRQNyIYiEA/KxcQMvX3rUV2MITV3uD82QhE="
            java.lang.String r2 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r4, r2, r3)
            java.lang.String r0 = r0.getString(r2, r1)
            goto L1c
        L1b:
            r0 = r1
        L1c:
            if (r0 == 0) goto L29
            java.util.List r2 = Z.zm.b
            boolean r2 = r2.contains(r0)
            if (r2 == 0) goto L27
            r1 = r0
        L27:
            if (r1 != 0) goto L33
        L29:
            java.util.List r0 = Z.zm.b
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
        L33:
            Z.zm.d = r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.zm.d():java.lang.String");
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
