package Z;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashSet;
import java.util.Set;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.collections.SetsKt;
import ni.shikatu.kotlin.jvm.JvmStatic;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class ac {
    public static final ac a;
    public static SharedPreferences b;
    public static bc c;

    static {
        a = new ac();
    }

    public static final void a(Context context) {
        if (c == null) {
            int i = bc.I;
            SharedPreferences sharedPreferences = context.getSharedPreferences("ttmod_settings", 0);
            b = sharedPreferences;
            c = new bc(sharedPreferences);
        }
    }

    public static void b(boolean z) {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putBoolean;
        SharedPreferences sharedPreferences = b;
        if (sharedPreferences == null || (edit = sharedPreferences.edit()) == null || (putBoolean = edit.putBoolean("auto_streak_recipients_all", z)) == null) {
            return;
        }
        putBoolean.apply();
    }

    public static boolean c() {
        SharedPreferences sharedPreferences = b;
        if (sharedPreferences != null) {
            return sharedPreferences.getBoolean("auto_streak_recipients_all", true);
        }
        return true;
    }

    public static te d() {
        te teVar;
        int i = e().b;
        if (i >= 0) {
            te[] teVarArr = ue.a;
            if (i < 191) {
                teVar = teVarArr[i];
                return teVar;
            }
        }
        teVar = ue.a[bc.I];
        return teVar;
    }

    public static bc e() {
        bc bcVar = c;
        if (bcVar != null) {
            return bcVar;
        }
        throw new IllegalStateException("ModSettings.init() has not been called".toString());
    }

    public final void f(boolean z) {
        bc e = e();
        e.e = z;
        cm.a("1B3AROARY56oLZhi61pK31Fc7jNQ0Hymos1X+wO+So8=", "NFqnVAb8086WcMvh", "aes", e.a.edit(), z);
    }

    public final void g(boolean z) {
        bc e = e();
        e.j = z;
        cm.a("opU5Qpoq0yIblZzdB1N5Yk/9tdW5O5HAX6I84wXEguM=", "4DPaWcB3l3HLqB4x", "aes", e.a.edit(), z);
    }

    public final void h(boolean z) {
        bc e = e();
        e.z = z;
        cm.a("TM/xgO9Exonx7S0JbMJXBw0qSSoqG2M1EVTKVP0lhq8W7s/+nrMcXbwxqsXoIswu", "bQkySpaWKxh9MQbn", "aes", e.a.edit(), z);
    }

    public final void i(boolean z) {
        e().m(z);
    }

    public final void j(boolean z) {
        bc e = e();
        e.O = z;
        cm.a("lidqW0Sl8WjecqrKN/Wcvo8aCa41/1RMPWhCVAn73nhHb4uJUgIv9OM7Y9KC6mFM", "zuJFvqZj141YzfMb", "aes", e.a.edit(), z);
    }

    public final void k(boolean z) {
        bc e = e();
        e.N = z;
        cm.a("ERimBBgcROIJLDqWuoUQ8h+JbZ/Q4iL0p4Ws2oVwuXo=", "pYxBmzKr9e0uxLit", "aes", e.a.edit(), z);
    }

    public final void l(boolean z) {
        bc e = e();
        e.P = z;
        cm.a("gtkEKcBOnQHcxOp1v7mRCvuCHlWv4XJ1dIpOGJlL0C8m0VP5SOtKJk1AkSfIA22D", "9JcLgWUeHvVV9KFW", "aes", e.a.edit(), z);
    }

    public final void m(boolean z) {
        bc e = e();
        e.M = z;
        cm.a("JXfuMLdl/uzOXgA5sjYr7C9hI55rcYKoRm0uZAd8Ew6psC7ClIl+w3pIBgyb798t", "5UY6GX4xqgGB0pKF", "aes", e.a.edit(), z);
    }

    public static Set b() {
        HashSet hashSet;
        Set<String> set = null;
        try {
            SharedPreferences sharedPreferences = b;
            if (sharedPreferences != null) {
                set = sharedPreferences.getStringSet("auto_streak_recipients_excluded", null);
            }
        } catch (Exception e) {
        }
        return (set == null || (hashSet = CollectionsKt.toHashSet(set)) == null) ? SetsKt.emptySet() : hashSet;
    }

    public static void c(String str) {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putString;
        SharedPreferences sharedPreferences = b;
        if (sharedPreferences == null || (edit = sharedPreferences.edit()) == null || (putString = edit.putString("auto_streak_sticker_url", str)) == null) {
            return;
        }
        putString.apply();
    }

    public final void e(boolean z) {
        bc e = e();
        e.c = z;
        cm.a("nCECUIGwsysj9qvzA91rp6IeZfg/Z/SG1+pTgHtur1k=", "gGJvKNG2wvUfIBvl", "aes", e.a.edit(), z);
    }

    public final void c(boolean z) {
        e().e(z);
    }

    public final void d(boolean z) {
        bc e = e();
        e.L = z;
        cm.a("O4CPmmlf/+2CcrASQNdDRj2FA6u8X0FV3lFoz3iiCfw54YiXfVk0kCCv/VU8i0nO", "CT13CfAbW38D3gRk", "aes", e.a.edit(), z);
    }

    public static void b(String str) {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putString;
        SharedPreferences sharedPreferences = b;
        if (sharedPreferences == null || (edit = sharedPreferences.edit()) == null || (putString = edit.putString("auto_streak_sticker", str)) == null) {
            return;
        }
        putString.apply();
    }

    @JvmStatic
    public static final ac a() {
        return a;
    }

    public final void a(boolean z) {
        bc e = e();
        e.p = z;
        cm.a("iIIakPZ4yZqbzFz97bqU8sc8VbZOU8muN/8fXSaBDO200p0FAxz6PQnGzLxCNHxs", "b7e5EMPbfYtrHwyP", "aes", e.a.edit(), z);
    }

    public static String f() {
        String str = e().o;
        return str;
    }

    public final boolean g() {
        return e().q;
    }

    public static void a(Set set) {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putStringSet;
        SharedPreferences sharedPreferences = b;
        if (sharedPreferences == null || (edit = sharedPreferences.edit()) == null || (putStringSet = edit.putStringSet("auto_streak_recipients_excluded", CollectionsKt.toHashSet(set))) == null) {
            return;
        }
        putStringSet.apply();
    }

    public static void a(String str) {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putString;
        SharedPreferences sharedPreferences = b;
        if (sharedPreferences == null || (edit = sharedPreferences.edit()) == null || (putString = edit.putString("auto_streak_sticker_id", str)) == null) {
            return;
        }
        putString.apply();
    }

    public static boolean h() {
        bc bcVar = c;
        return bcVar != null && bcVar.K && bcVar.P;
    }
}
