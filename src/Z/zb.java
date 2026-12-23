package Z;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.windukk.mod.Main;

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
            fc fcVar = new fc(activity);
            String str = this.a;
            if (fcVar.p == null) {
                ImageView imageView = new ImageView(fcVar.a);
                fcVar.p = imageView;
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(Main.dp(86.0f), Main.dp(86.0f));
                layoutParams.topMargin = Main.dp(24.0f);
                fcVar.o.addView(fcVar.p, 0, layoutParams);
            }
            fcVar.p.setImageDrawable(fcVar.a(str));
            fcVar.o.setVisibility(0);
            fcVar.d();
            fc a = fcVar.b(this.b).a((CharSequence) this.c);
            a.b(this.d, this.e);
            String str2 = this.f;
            if (str2 != null && !str2.isEmpty()) {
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
