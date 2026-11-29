package Z;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import ni.shikatu.kotlin.ranges.RangesKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class jl {
    public final t5 a;
    public final hi b;
    public final zf c;
    public LinearLayout d;
    public TextView e;

    public jl(t5 t5Var, hi hiVar) {
        this.a = t5Var;
        this.b = hiVar;
        this.c = new zf(t5Var, hiVar);
    }

    public final void a(LinearLayout linearLayout) {
        final ac a = ac.a();
        zf zfVar = this.c;
        String decrypt = "ic_trash";
        String a2 = k7.a("keep_unsent_messages");
        a.getClass();
        linearLayout.addView(zfVar.a(decrypt, a2, ac.e().A, new gi() {
            @Override
            public final void a(boolean z) {
                jl.this.a(a, z);
            }
        }));
        LinearLayout c = this.b.c();
        c.setPadding(this.b.a(4.0f), this.b.a(4.0f), this.b.a(4.0f), this.b.a(4.0f));
        LinearLayout linearLayout2 = new LinearLayout(this.a);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(80);
        linearLayout2.setPadding(this.b.a(12.0f), this.b.a(12.0f), this.b.a(12.0f), this.b.a(12.0f));
        hi hiVar = this.b;
        int i = hiVar.b ? -16777216 : hi.d;
        float a3 = hiVar.a(12.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(a3);
        linearLayout2.setBackground(gradientDrawable);
        ImageView imageView = new ImageView(this.a);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setImageBitmap(hi.a(this.b.a, "ic_avatar_default"));
        imageView.setClipToOutline(true);
        float a4 = this.b.a(12.0f);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(0);
        gradientDrawable2.setCornerRadius(a4);
        imageView.setBackground(gradientDrawable2);
        linearLayout2.addView(imageView, new LinearLayout.LayoutParams(this.b.a(24.0f), this.b.a(24.0f)));
        LinearLayout linearLayout3 = new LinearLayout(this.a);
        linearLayout3.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = this.b.a(10.0f);
        linearLayout2.addView(linearLayout3, layoutParams);
        LinearLayout linearLayout4 = new LinearLayout(this.a);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        TextView a5 = a(k7.a("unsent_preview_deleted"));
        this.e = a5;
        a5.setAlpha(RangesKt.coerceAtLeast(1.0f - (y5.a().J / 100.0f), 0.1f));
        linearLayout4.addView(this.e);
        ImageView imageView2 = new ImageView(this.a);
        imageView2.setImageBitmap(hi.a(this.b.a, "ic_trash"));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.b.a(20.0f), this.b.a(20.0f));
        layoutParams2.leftMargin = this.b.a(8.0f);
        linearLayout4.addView(imageView2, layoutParams2);
        linearLayout3.addView(linearLayout4, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = this.b.a(8.0f);
        linearLayout3.addView(a(k7.a("unsent_preview_sent")), layoutParams3);
        c.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        View a6 = this.c.a("ic_transparency", k7.a("unsent_message_transparency"), (String) null, ac.e().J, new fi() {
            @Override
            public final void a(int i2) {
                jl.this.a(a, i2);
            }
        });
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = this.b.a(4.0f);
        c.addView(a6, layoutParams4);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams5.topMargin = this.b.a(8.0f);
        linearLayout.addView(c, layoutParams5);
        this.d = c;
        boolean z = y5.a().A;
        this.d.setAlpha(z ? 1.0f : 0.3f);
        zf.a(this.d, z);
    }

    public final void a(ac acVar, boolean z) {
        acVar.getClass();
        bc e = ac.e();
        e.A = z;
        cm.a("Htbu0mNKU5iLNMjpv8AgqdadMsHosLkyiu0Vujb5xmJbHU3qPh4RcGNXdum8GX8h", "vW2f6bWbFvG0cRtb", "aes", e.a.edit(), z);
        ac.a().getClass();
        boolean z2 = ac.e().A;
        this.d.setAlpha(z2 ? 1.0f : 0.3f);
        zf.a(this.d, z2);
    }

    public final void a(ac acVar, int i) {
        acVar.getClass();
        bc e = ac.e();
        if (i < 0) {
            i = 0;
        } else if (i > 100) {
            i = 100;
        }
        e.J = i;
        e.a.edit().putInt("unsent_message_transparency", e.J).apply();
        this.e.setAlpha(RangesKt.coerceAtLeast(1.0f - (ac.e().J / 100.0f), 0.1f));
    }

    public final TextView a(String str) {
        TextView textView = new TextView(this.a);
        textView.setText(str);
        textView.setTextSize(2, 16.0f);
        textView.setTypeface(hi.f());
        textView.setTextColor(this.b.e());
        textView.setPadding(this.b.a(16.0f), this.b.a(12.0f), this.b.a(16.0f), this.b.a(12.0f));
        hi hiVar = this.b;
        int i = hiVar.b ? hi.e : -1;
        float a = hiVar.a(150.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(a);
        textView.setBackground(gradientDrawable);
        return textView;
    }
}
