package Z;

import android.content.SharedPreferences;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public final class bc {
    public static final int I;
    public boolean A;
    public long B;
    public long C;
    public long D;
    public volatile boolean E;
    public boolean F;
    public long G;
    public boolean H;
    public int J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public int S;
    public LinkedHashSet T;
    public LinkedHashSet U;
    public final SharedPreferences a;
    public int b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public String n;
    public String o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;
    public boolean t;
    public int u;
    public int v;
    public String w;
    public boolean x;
    public String y;
    public boolean z;

    static {
        int i = 0;
        while (true) {
            te[] teVarArr = ue.a;
            if (i >= teVarArr.length) {
                i = -1;
                break;
            } else if (teVarArr[i].d.equalsIgnoreCase("kz")) {
                break;
            } else {
                i++;
            }
        }
        I = i >= 0 ? i : 0;
    }

    public bc(SharedPreferences sharedPreferences) {
        this.a = sharedPreferences;
        a();
    }

    public final void a() {
        te teVar;
        boolean z;
        this.a.getBoolean("region_spoof_enabled", true);
        String string = this.a.getString("selected_region_iso", null);
        int i = -1;
        if (string != null) {
            int i2 = 0;
            while (true) {
                te[] teVarArr = ue.a;
                if (i2 >= teVarArr.length) {
                    break;
                }
                if (teVarArr[i2].d.equalsIgnoreCase(string)) {
                    i = i2;
                    break;
                }
                i2++;
            }
            if (i < 0) {
                i = I;
            }
        } else if (!this.a.contains("selected_region")) {
            i = I;
        } else {
            int i3 = this.a.getInt("selected_region", I);
            if (i3 >= 138) {
                i3++;
            }
            te[] teVarArr2 = ue.a;
            int length = teVarArr2.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    teVar = null;
                    break;
                }
                teVar = teVarArr2[i4];
                if (teVar.a == i3) {
                    break;
                } else {
                    i4++;
                }
            }
            if (teVar != null) {
                String str = teVar.d;
                int i5 = 0;
                while (true) {
                    te[] teVarArr3 = ue.a;
                    if (i5 >= teVarArr3.length) {
                        break;
                    }
                    if (teVarArr3[i5].d.equalsIgnoreCase(str)) {
                        i = i5;
                        break;
                    }
                    i5++;
                }
            }
            if (i < 0) {
                i = I;
            }
            this.a.edit().putInt("selected_region", i).putString("selected_region_iso", ue.a[i].d).apply();
        }
        this.b = i;
        this.c = this.a.getBoolean("hide_lives", false);
        this.a.getBoolean("hide_ads", true);
        this.e = this.a.getBoolean("hide_photos", false);
        this.f = this.a.getBoolean("anti_burnout", false);
        this.g = this.a.getBoolean("anti_burnout_show_on_main", true);
        this.h = this.a.getBoolean("anti_burnout_enable_on_start", false);
        this.i = this.a.getBoolean("anti_burnout_hide_system_bars", false);
        this.j = this.a.getBoolean("hide_stories", false);
        this.R = this.a.getBoolean("hide_series", false);
        this.a.getBoolean("hide_paid", false);
        this.k = this.a.getBoolean("simple_mode", false);
        this.l = this.a.getBoolean("ui_hide_enabled", false);
        this.m = this.a.getBoolean("ui_hide_edit_mode", false);
        this.n = this.a.getString("ui_hide_rules", "[]");
        this.o = this.a.getString("selected_font", "default");
        this.p = this.a.getBoolean("always_show_progress_bar", false);
        this.d = this.a.getBoolean("caption_ad_skip", false);
        this.q = this.a.getBoolean("custom_colors_enabled", false);
        this.r = this.a.getInt("accent_color", 0);
        int i6 = 100;
        int i7 = this.a.getInt("feed_overlay_transparency", 100);
        if (i7 < 0) {
            i7 = 0;
        } else if (i7 > 100) {
            i7 = 100;
        }
        this.s = i7;
        this.a.getBoolean("comment_translation_enabled", false);
        this.t = this.a.getBoolean("auto_streak_nudge_enabled", true);
        int i8 = 12;
        int i9 = this.a.getInt("auto_streak_nudge_hour", 12);
        if (i9 >= 0 && i9 <= 23) {
            i8 = i9;
        }
        this.u = i8;
        int i10 = this.a.getInt("auto_streak_nudge_minute", 0);
        if (i10 < 0 || i10 > 59) {
            i10 = 0;
        }
        this.v = i10;
        this.w = this.a.getString("auto_streak_nudge_last_run_date", "");
        this.x = this.a.getBoolean("rainbow_mode_enabled", false);
        this.y = this.a.getString("launcher_icon", "default");
        this.z = this.a.getBoolean("skip_quality_picker", false);
        this.A = this.a.getBoolean("keep_unsent_messages", true);
        int i11 = this.a.getInt("unsent_message_transparency", 50);
        if (i11 < 0) {
            i6 = 0;
        } else if (i11 <= 100) {
            i6 = i11;
        }
        this.J = i6;
        this.K = this.a.getBoolean("ghost_mode", false);
        this.L = this.a.getBoolean("ghost_hide_online", true);
        this.M = this.a.getBoolean("ghost_hide_typing", true);
        this.N = this.a.getBoolean("ghost_hide_read", true);
        this.O = this.a.getBoolean("ghost_hide_profile_views", true);
        this.P = this.a.getBoolean("ghost_hide_story_views", true);
        this.Q = this.a.getBoolean("profile_block_bypass", true);
        int i12 = this.a.getInt("dm_feed_mode", 1);
        if (i12 < 0 || i12 > 3) {
            i12 = 1;
        }
        this.S = i12;
        this.a.getString("spoofed_device_id", null);
        this.a.getString("random_android_id", null);
        SharedPreferences sharedPreferences = this.a;
        String decrypt = "hide_by_words_filter";
        Set<String> set = Collections.EMPTY_SET;
        this.T = new LinkedHashSet(sharedPreferences.getStringSet(decrypt, set));
        this.U = new LinkedHashSet(this.a.getStringSet("caption_ad_phrases", set));
        Map<String, ?> all = this.a.getAll();
        this.B = a(all, "hide_by_likes");
        this.C = a(all, "hide_by_views");
        this.D = a(all, "hide_by_publish_date");
        Object obj = all.get("mod_performance_enabled");
        if (obj instanceof Boolean) {
            z = ((Boolean) obj).booleanValue();
        } else if (obj instanceof Number) {
            z = ((Number) obj).intValue() != 0;
        } else if (!(obj instanceof String)) {
            z = false;
        } else {
            z = Boolean.parseBoolean(((String) obj).trim());
        }
        this.E = z;
        this.F = this.a.getBoolean("auto_updates_enable", true);
        this.G = a(all, "update_notice_snooze_until");
        this.H = this.a.getBoolean("startup_consent_accepted", false);
    }

    public final void b(int i) {
        if (i < 0) {
            i = 0;
        } else if (i > 100) {
            i = 100;
        }
        this.s = i;
        this.a.edit().putInt("feed_overlay_transparency", this.s).apply();
    }

    public final void c(int i) {
        if (i < 0 || i >= ue.a.length) {
            i = I;
        }
        this.b = i;
        this.a.edit().putInt("selected_region", i).putString("selected_region_iso", ue.a[i].d).apply();
    }

    public final void d(String str) {
        if (str == null) {
            str = "[]";
        }
        this.n = str;
        this.a.edit().putString("ui_hide_rules", this.n).apply();
    }

    public final void e(String str) {
        if (this.U == null) {
            this.U = new LinkedHashSet();
        }
        this.U.add(str);
        this.a.edit().putStringSet("caption_ad_phrases", new HashSet(this.U)).apply();
    }

    public final void f(boolean z) {
        this.q = z;
        cm.a("t6LXauf6lxXgsyW2CKibwigs8OaW1ez5BXb9zCMSVb24vhVrs8yujSRoh5VUYETD", "FTKPfzt9Q0RDsNSc", "aes", this.a.edit(), z);
    }

    public final void m(boolean z) {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor remove;
        SharedPreferences.Editor remove2;
        this.E = z;
        if (!z) {
            synchronized (ao.class) {
                ao.d.clear();
                ao.e.clear();
                ao.f.clear();
                ao.a.getClass();
                SharedPreferences e = ao.e();
                if (e != null && (edit = e.edit()) != null && (remove = edit.remove("crashes")) != null && (remove2 = remove.remove("last_payload")) != null) {
                    remove2.apply();
                }
            }
        }
        this.a.edit().putBoolean("mod_performance_enabled", this.E).apply();
    }

    public final void n(boolean z) {
        this.m = z;
        cm.a("5irWKooEim4x56/1AUu9wlz14+nBGxKPdX+71dnNDq1z/cn+QxpuRCUmA7dk+1O6", "xdxxeTWGqM4nCW8X", "aes", this.a.edit(), z);
    }

    public final void b(String str) {
        if (str.isEmpty()) {
            str = "default";
        }
        this.y = str;
        this.a.edit().putString("launcher_icon", this.y).apply();
    }

    public final void d(long j) {
        this.G = j;
        this.a.edit().putLong("update_notice_snooze_until", this.G).apply();
    }

    public final void b(long j) {
        this.D = j;
        this.a.edit().putLong("hide_by_publish_date", this.D).apply();
    }

    public final void d(int i) {
        if (i < 0 || i > 3) {
            i = 1;
        }
        this.S = i;
        this.a.edit().putInt("dm_feed_mode", this.S).apply();
    }

    public final void b() {
        this.H = true;
        this.a.edit().putBoolean("startup_consent_accepted", this.H).apply();
    }

    public final void e(boolean z) {
        this.F = z;
        this.a.edit().putBoolean("auto_updates_enable", this.F).apply();
    }

    public final void c(boolean z) {
        this.f = z;
        cm.a("QN0HbuiBTu9PFJh5caXlK+K0qHn3H05T7q8b9Tl9Bl8=", "9eDkZcgjIbFd92Vp", "aes", this.a.edit(), z);
    }

    public static long a(Map map, String str) {
        Object obj = map.get(str);
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        if (!(obj instanceof String)) {
            return 0L;
        }
        try {
            return Long.parseLong(((String) obj).trim());
        } catch (NumberFormatException e) {
            return 0L;
        }
    }

    public final void a(boolean z) {
        this.d = z;
        cm.a("kMIQ8GPkiZGqXrulQoc9ktwWDuXHdXYzae0ZYh2q1Vw=", "xqTFHDkKj6QquxCg", "aes", this.a.edit(), z);
    }

    public final void c(String str) {
        this.o = str;
        this.a.edit().putString("selected_font", str).apply();
    }

    public final void c(long j) {
        this.C = j;
        this.a.edit().putLong("hide_by_views", this.C).apply();
    }

    public final void a(LinkedHashSet linkedHashSet) {
        this.U = new LinkedHashSet(linkedHashSet);
        this.a.edit().putStringSet("caption_ad_phrases", new HashSet(this.U)).apply();
    }

    public final void a(int i) {
        this.r = i;
        this.a.edit().putInt("accent_color", i).apply();
    }

    public final void a(int i, int i2) {
        if (i < 0 || i > 23) {
            i = 12;
        }
        this.u = i;
        if (i2 < 0 || i2 > 59) {
            i2 = 0;
        }
        this.v = i2;
        this.a.edit().putInt("auto_streak_nudge_hour", this.u).putInt("auto_streak_nudge_minute", this.v).apply();
    }

    public final void a(String str) {
        if (str == null) {
            str = "";
        }
        this.w = str;
        this.a.edit().putString("auto_streak_nudge_last_run_date", this.w).apply();
    }

    public final void a(Set set) {
        this.T = new LinkedHashSet(set);
        this.a.edit().putStringSet("hide_by_words_filter", new HashSet(this.T)).apply();
    }

    public final void a(long j) {
        this.B = j;
        this.a.edit().putLong("hide_by_likes", this.B).apply();
    }
}
