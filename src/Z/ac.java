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
        cm.a("w+RFVGCBo5S6oLGchfluSRLlDj4e3UQp4Ca1ftZ0+bk=", "DleVn4vSpZ452z8A", "aes", e.a.edit(), z);
    }

    public final void g(boolean z) {
        bc e = e();
        e.j = z;
        cm.a("8nvdXLidsH00nHo9YjEm4Y9KvkZ025vWEpbUrxbL0ss=", "KTYmyR91ECNtBLKv", "aes", e.a.edit(), z);
    }

    public final void h(boolean z) {
        bc e = e();
        e.z = z;
        cm.a("93a6qYwfint1g3ildcg1xelqU5AmcMDJoqll0JggyT6wfwUxOTM54xObQe/GOCfC", "aioTGUetTQDbxDDo", "aes", e.a.edit(), z);
    }

    public final void j(boolean z) {
        bc e = e();
        e.O = z;
        cm.a("hKi/D0t2lx2xFsfwql6HGh5ytcONFPEjhgYmDtZLlH0hG4yZF/JX27nzGETwFTQc", "R7uKvWH2thVV8zjx", "aes", e.a.edit(), z);
    }

    public final void k(boolean z) {
        bc e = e();
        e.N = z;
        cm.a("4sRaQwDzRI5xhhb+zb78bgsewcxvXz+sdb9yHu2+0u0=", "AzABVRgvXbFHKmqC", "aes", e.a.edit(), z);
    }

    public final void l(boolean z) {
        bc e = e();
        e.P = z;
        cm.a("CNkzBF2Qer6TEWXxa05hl5HWJ2Tu4D4OGt+GkdUEUH4nkmZ8WzL/qmvRWHxtU5JR", "HMslR7TwB9YxLCXu", "aes", e.a.edit(), z);
    }

    public final void m(boolean z) {
        bc e = e();
        e.M = z;
        cm.a("norp0fV4XlWqmQ6w4iig4RD+/qgAqnT+1sHkcUEAzLPKRwzT/sFBECDd6meOFHO1", "6k76vDtOiMqc4oJS", "aes", e.a.edit(), z);
    }

    public final void n(boolean z) {
        bc e = e();
        e.R = z;
        cm.a("FwIWR00w84tbTWUI88JAxrs3BWqHj2p0sMtN9id+2eA=", "9Y4MQhUJtuaNDOz5", "aes", e.a.edit(), z);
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
        cm.a("sjGowbV6x8vL41eP+nCkXXxix/qANiPnJepHrOTBCCY=", "Mt2OGEGp8vRSPwPN", "aes", e.a.edit(), z);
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
        cm.a("Hm4XSGc5xKJOuaa66nPhSYFn0nKjN8XzYL41ns0VyFV8a/NzSLXMlkq6gvMksPVj", "pEYenneXc5CMHMKa", "aes", e.a.edit(), z);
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
        cm.a("74rtDk6+zUDbp4YwWtQA9+s1ZxI5cu5jYvBMjirb+HouM6AiFgK6sIARjkfQUYrt", "zEnU8i8jmpfmCORc", "aes", e.a.edit(), z);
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
