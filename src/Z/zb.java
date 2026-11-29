package Z;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class zb {
    public String b;
    public String c;
    public String d;
    public Runnable e;
    public String f;
    public Runnable g;
    public String a = "ic_mod_update";
    public long h = 0;

    public final void a(int i) {
        Activity activity = (Activity) f3.f.get();
        if (activity == null || activity.isFinishing()) {
            if (i < 20) {
                b(i + 1);
                return;
            }
            return;
        }
        try {
            fc a = new fc(activity).b(this.a).b((CharSequence) this.b).a((CharSequence) this.c);
            a.b(this.d, this.e);
            String str = this.f;
            if (str != null && !str.isEmpty()) {
                a.d(this.f, this.g);
            }
            if (a.g()) {
                String decrypt = "Shown";
                Object obj = g7.a;
                g7.a(4, String.valueOf(decrypt), null);
            }
        } catch (Throwable th) {
            String decrypt2 = "Show failed";
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(decrypt2), th);
        }
    }

    public final void b(final int i) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public final void run() {
                zb.this.a(i);
            }
        }, i == 0 ? this.h : 1000L);
    }
}
