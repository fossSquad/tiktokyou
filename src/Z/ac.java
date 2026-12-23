package Z;

import android.content.Context;
import android.content.SharedPreferences;
import com.windukk.stable.RemoteConfig;
import java.util.HashSet;
import java.util.Set;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.collections.SetsKt;
import ni.shikatu.kotlin.jvm.JvmStatic;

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
            if (i < teVarArr.length) {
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

    public static boolean i() {
        e();
        return RemoteConfig.isFeatureEnabled("hide_ads");
    }

    public final void f(boolean z) {
        bc e = e();
        e.e = z;
        e.a.edit().putBoolean("hide_photos", z).apply();
    }

    public final void g(boolean z) {
        bc e = e();
        e.j = z;
        e.a.edit().putBoolean("hide_stories", z).apply();
    }

    public final void h(boolean z) {
        bc e = e();
        e.z = z;
        e.a.edit().putBoolean("skip_quality_picker", z).apply();
    }

    public final void j(boolean z) {
        bc e = e();
        e.O = z;
        e.a.edit().putBoolean("ghost_hide_profile_views", z).apply();
    }

    public final void k(boolean z) {
        bc e = e();
        e.N = z;
        e.a.edit().putBoolean("ghost_hide_read", z).apply();
    }

    public final void l(boolean z) {
        bc e = e();
        e.P = z;
        e.a.edit().putBoolean("ghost_hide_story_views", z).apply();
    }

    public final void m(boolean z) {
        bc e = e();
        e.M = z;
        e.a.edit().putBoolean("ghost_hide_typing", z).apply();
    }

    public final void n(boolean z) {
        bc e = e();
        e.R = z;
        e.a.edit().putBoolean("hide_series", z).apply();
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
        e.a.edit().putBoolean("hide_lives", z).apply();
    }

    public final void c(boolean z) {
        e().e(z);
    }

    public final void i(boolean z) {
        e().m(z);
    }

    public final void d(boolean z) {
        bc e = e();
        e.L = z;
        e.a.edit().putBoolean("ghost_hide_online", z).apply();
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
        e.a.edit().putBoolean("always_show_progress_bar", z).apply();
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
