package Z;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import com.windukk.mod.Main;

public abstract class ck {
    public static volatile boolean a = false;
    public static volatile boolean b = false;

    public static void a(boolean z) {
        if (z || !b) {
            if (z || y5.a().H) {
                if (!z) {
                    b = true;
                }
                zb zbVar = new zb();
                zbVar.a = "ic_mod_update_bottomsheet";
                zbVar.b = k7.a("ota_ready_title");
                zbVar.c = k7.a("ota_ready_subtitle");
                String a2 = k7.a("ota_ready_button");
                Runnable runnable = new Runnable() {
                    @Override
                    public final void run() {
                        ck.a();
                    }
                };
                zbVar.d = a2;
                zbVar.e = runnable;
                zbVar.h = z ? 0L : 1500L;
                zbVar.b(0);
            }
        }
    }

    public static void b(boolean z) {
        String str;
        String str2;
        if (z || !(a || b)) {
            if (z || y5.a().H) {
                if (z || System.currentTimeMillis() >= y5.a().G) {
                    if (!z) {
                        a = true;
                    }
                    zb zbVar = new zb();
                    zbVar.a = "ic_mod_update_bottomsheet";
                    zbVar.b = k7.a("update_available_title");
                    zbVar.c = k7.a("update_available_subtitle");
                    String a2 = k7.a("update_available_button");
                    Runnable runnable = new Runnable() {
                        @Override
                        public final void run() {
                            ck.b();
                        }
                    };
                    zbVar.d = a2;
                    zbVar.e = runnable;
                    String a3 = k7.a((qs.a.a().c == 3 ? "update_remind_in_three_days" : "update_remind_later"));
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            ck.c();
                        }
                    };
                    zbVar.f = a3;
                    zbVar.g = runnable2;
                    zbVar.h = z ? 0L : 4000L;
                    zbVar.b(0);
                }
            }
        }
    }

    public static void c() {
        long j = qs.a.a().c * 86400000;
        ac a2 = ac.a();
        long currentTimeMillis = System.currentTimeMillis() + j;
        a2.getClass();
        ac.e().d(currentTimeMillis);
    }

    public static  void d() {
    }

    public static void a(Runnable runnable) {
        zb zbVar = new zb();
        zbVar.a = "ic_mod_update_bottomsheet";
        zbVar.b = k7.a("update_available_title");
        zbVar.c = k7.a("ota_available_subtitle");
        zbVar.d = k7.a("ota_install_button");
        zbVar.e = runnable;
        String a2 = k7.a("ota_skip_button");
        Runnable runnable2 = new Runnable() {
            @Override
            public final void run() {
                ck.d();
            }
        };
        zbVar.f = a2;
        zbVar.g = runnable2;
        zbVar.h = 0L;
        zbVar.b(0);
    }

    public static void b() {
        try {
            Context a2 = Main.getApplicationContext();
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(qs.a.a().a("telegram", "https://t.me/tikyoutok")));
            intent.addFlags(268435456);
            a2.startActivity(intent);
        } catch (Throwable th) {
            String decrypt = "openTelegram failed";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    public static void a() {
        try {
            Activity activity = (Activity) f3.f.get();
            if (activity != null) {
                activity.finishAffinity();
            }
        } catch (Throwable th) {
            String decrypt = "OTA close failed";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
        Process.killProcess(Process.myPid());
    }
}
