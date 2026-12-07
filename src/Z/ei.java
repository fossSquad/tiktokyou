package Z;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.windukk.mod.Main;
import java.util.Objects;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class ei extends Activity {
    public static final Pattern m = Pattern.compile("Dynamic version (\\d+) is not newer than the accepted version (\\d+)");
    public com.windukk.mod.p0 a;
    public fc b;
    public TextView c;
    public TextView d;

    public final void a(TextView textView, int i, int i2) {
        try {
            textView.setTypeface(new Typeface.Builder(getAssets(), "aweme_info/Inter.ttf").setFontVariationSettings("'wght' " + i).build());
        } catch (Throwable th) {
            textView.setTypeface(i == 600 ? fc.f() : fc.b());
        }
        if (i2 > 0) {
            Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
            Rect rect = new Rect();
            textView.getPaint().getTextBounds("H", 0, 1, rect);
            int max = Math.max(0, Math.round(-fontMetrics.ascent) - rect.height());
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
            this.b.getClass();
            layoutParams.topMargin = Math.max(0, Main.dp(i2) - max);
            textView.setLayoutParams(layoutParams);
        }
    }

    public final void b() {
        if (this.a.l) {
            this.b.c(new Runnable() {
                @Override
                public final void run() {
                    ei.this.a();
                }
            });
        } else {
            this.b.c((Runnable) null);
        }
    }

    public final void c() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        if (this.b == null) {
            fc a = new fc(this).b("ic_dynamic_update").b((CharSequence) "").a((CharSequence) " ");
            a.x = new Runnable() {
                @Override
                public final void run() {
                    ei.this.finish();
                }
            };
            this.b = a;
            a.b.setOwnerActivity(this);
            fc fcVar = this.b;
            String a2 = k7.a("update_available_button");
            final com.windukk.mod.p0 p0Var = this.a;
            Objects.requireNonNull(p0Var);
            this.c = fcVar.a(a2, new Runnable() {
                @Override
                public final void run() {
                    com.windukk.mod.p0Var.a();
                }
            });
            this.d = this.b.c(k7.a("ota_ready_button"), new Runnable() {
                @Override
                public final void run() {
                    ei.this.b();
                }
            });
        }
        fc b = this.b.b(this.a.i).b((CharSequence) k7.a(this.a.g));
        String str = this.a.h;
        fc a3 = b.a((CharSequence) (str == null ? null : k7.a(str)));
        boolean z = !this.a.k;
        a3.v = z;
        a3.b.setCancelable(z);
        this.c.setVisibility(this.a.f == 1 ? 0 : 8);
        this.d.setVisibility(this.a.k ? 8 : 0);
        if (!this.b.b.isShowing()) {
            LinearLayout linearLayout = this.b.c;
            int a4 = Main.dp(8.0f);
            this.b.getClass();
            int a5 = Main.dp(12.0f);
            this.b.getClass();
            int a6 = Main.dp(8.0f);
            this.b.getClass();
            linearLayout.setPadding(a4, a5, a6, Main.dp(24.0f));
        }
        View childAt = this.b.c.getChildAt(0);
        fc fcVar2 = this.b;
        int i = fcVar2.d ? -11053225 : fcVar2.l;
        float a7 = Main.dp(50.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(a7);
        childAt.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.b.p.getLayoutParams();
        this.b.getClass();
        layoutParams.width = Main.dp(80.0f);
        this.b.getClass();
        layoutParams.height = Main.dp(80.0f);
        this.b.getClass();
        layoutParams.topMargin = Main.dp(16.0f);
        this.b.p.setLayoutParams(layoutParams);
        a(this.b.q, 600, 16);
        a(this.b.r, 500, 16);
        this.b.r.setLineSpacing(0.0f, 1.0f);
        a(this.c, 600, 0);
        a(this.d, 600, 0);
        View view = (View) this.c.getParent();
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view.getLayoutParams();
        this.b.getClass();
        layoutParams2.topMargin = Main.dp(16.0f);
        view.setLayoutParams(layoutParams2);
        this.b.c.requestLayout();
        if (this.b.b.isShowing() || this.b.g()) {
            return;
        }
        finish();
    }

    @Override
    public void onCreate(Bundle bundle) {
        com.windukk.mod.p0 p0Var;
        setTheme(R.style.Theme_Translucent_NoTitleBar);
        super.onCreate(bundle);
        try {
            ac.a(this);
        } catch (Throwable th) {
        }
        hi.a(this, hi.a(this));
        boolean z = false;
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        setContentView(new FrameLayout(this));
        Object lastNonConfigurationInstance = getLastNonConfigurationInstance();
        if (lastNonConfigurationInstance instanceof com.windukk.mod.p0) {
            p0Var = (com.windukk.mod.p0) lastNonConfigurationInstance;
        } else {
            Context applicationContext = getApplicationContext();
            Uri data = getIntent() == null ? null : getIntent().getData();
            if (getIntent() != null && getIntent().getBooleanExtra("fromSettings", false)) {
                z = true;
            }
            p0Var = new com.windukk.mod.p0(applicationContext, data, z);
        }
        this.a = p0Var;
        p0Var.e = this;
        c();
        this.a.d();
    }

    @Override
    public final void onDestroy() {
        com.windukk.mod.p0 p0Var = this.a;
        if (p0Var != null && p0Var.e == this) {
            p0Var.e = null;
        }
        fc fcVar = this.b;
        if (fcVar != null) {
            fcVar.b.setOnDismissListener(null);
            this.b.b.dismiss();
        }
        super.onDestroy();
    }

    @Override
    public final Object onRetainNonConfigurationInstance() {
        return this.a;
    }

    public final void a() {
        finishAffinity();
        Process.killProcess(Process.myPid());
    }
}
