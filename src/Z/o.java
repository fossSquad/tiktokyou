package Z;

import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class o extends LinearLayout {
    public final hi a;
    public final LinearLayout b;
    public final ImageView c;
    public final LinearLayout d;
    public final ImageView e;
    public boolean f;

    public o(t5 t5Var, hi hiVar) {
        super(t5Var);
        this.a = hiVar;
        setOrientation(1);
        float a = hiVar.a(12.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-16777216);
        gradientDrawable.setCornerRadius(a);
        setBackground(gradientDrawable);
        setClipToOutline(true);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(hiVar.a(24.0f), 0, hiVar.a(24.0f), 0);
        TextView textView = new TextView(getContext());
        textView.setText(new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date()));
        textView.setTextSize(2, 14.0f);
        textView.setTextColor(-1);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setLetterSpacing(-0.02f);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        a(linearLayout, "ic_preview_signal", 18, 0);
        a(linearLayout, "ic_preview_wifi", 17, 4);
        a(linearLayout, "ic_preview_battery", 27, 4);
        this.b = linearLayout;
        addView(linearLayout, new LinearLayout.LayoutParams(-1, hiVar.a(56.0f)));
        FrameLayout frameLayout = new FrameLayout(t5Var);
        frameLayout.setPadding(hiVar.a(16.0f), hiVar.a(16.0f), hiVar.a(16.0f), hiVar.a(16.0f));
        addView(frameLayout, new LinearLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(t5Var);
        this.c = imageView;
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                o.this.a(view);
            }
        });
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(hiVar.a(24.0f), hiVar.a(24.0f), 8388659));
        LinearLayout linearLayout2 = new LinearLayout(t5Var);
        this.d = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(49);
        linearLayout2.addView(a(k7.a("antiburnout_preview_following"), false));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = hiVar.a(10.0f);
        linearLayout2.addView(a(k7.a("antiburnout_preview_for_you"), true), layoutParams);
        frameLayout.addView(linearLayout2, new FrameLayout.LayoutParams(-2, -2, 49));
        ImageView imageView2 = new ImageView(t5Var);
        this.e = imageView2;
        imageView2.setImageBitmap(hi.a(hiVar.a, "ic_search"));
        imageView2.setColorFilter(-1, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView2, new FrameLayout.LayoutParams(hiVar.a(24.0f), hiVar.a(24.0f), 8388661));
        a();
    }

    public final void a(View view) {
        if (y5.a().g) {
            this.f = !this.f;
            a();
        }
    }

    public void setActive(boolean z) {
        this.f = z;
        a();
    }

    public final void a() {
        /*
            r5 = this;
            Z.bc r0 = Z.y5.a()
            boolean r0 = r0.g
            r1 = 0
            if (r0 == 0) goto Lf
            boolean r2 = r5.f
            if (r2 == 0) goto Lf
            r2 = 1
            goto L10
        Lf:
            r2 = r1
        L10:
            android.widget.LinearLayout r3 = r5.b
            if (r2 == 0) goto L1e
            Z.bc r4 = Z.ac.e()
            boolean r4 = r4.i
            if (r4 == 0) goto L1e
            r1 = 4
            goto L1f
        L1e:
        L1f:
            r3.setVisibility(r1)
            java.lang.String r1 = "aes"
            if (r0 != 0) goto L2f
            java.lang.String r0 = "5YzpLecrWRjt6CXv8KVhZ6ZMCd4a+64N2Pxu5RBFR4A="
            java.lang.String r3 = "IZtcD1DPVIkgFmwV"
            java.lang.String r0 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r0, r3, r1)
            goto L3e
        L2f:
            if (r2 == 0) goto L36
            java.lang.String r0 = "+bqZ0jp5ZjG2P7izku6/bS5Qlc5bPFQZ2g8muwVKApP0judwRyuibM4Kysp5OHnj"
            java.lang.String r3 = "uhpTYLvAUJaLdbzQ"
            goto L3a
        L36:
            java.lang.String r0 = "mjTfSTBtAxe3F/O9XaYzw+A80JQFs5I6AEcOoivsK7uVGBTXVN4ZLwNlkT3pQ2jR"
            java.lang.String r3 = "pyCXpSKb74QSgZyI"
        L3a:
            java.lang.String r0 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r0, r3, r1)
        L3e:
            android.widget.ImageView r1 = r5.c
            Z.hi r3 = r5.a
            android.content.Context r3 = r3.a
            android.graphics.Bitmap r0 = Z.hi.a(r3, r0)
            r1.setImageBitmap(r0)
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r2 == 0) goto L64
            Z.bc r1 = Z.ac.e()
            int r1 = r1.s
            r3 = 100
            if (r1 < r3) goto L5b
            r1 = 0
            goto L65
        L5b:
            if (r1 > 0) goto L5e
            goto L64
        L5e:
            int r3 = r3 - r1
            float r1 = (float) r3
            r3 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 / r3
            goto L65
        L64:
            r1 = r0
        L65:
            android.widget.LinearLayout r3 = r5.d
            r3.setAlpha(r1)
            android.widget.ImageView r3 = r5.e
            r3.setAlpha(r1)
            android.widget.ImageView r3 = r5.c
            if (r2 == 0) goto L7a
            r0 = 1053609165(0x3ecccccd, float:0.4)
            float r0 = java.lang.Math.max(r1, r0)
        L7a:
            r3.setAlpha(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.o.a():void");
    }

    public final void a(LinearLayout linearLayout, String str, int i, int i2) {
        ImageView imageView = new ImageView(getContext());
        imageView.setImageBitmap(hi.a(this.a.a, str));
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.a.a(i), this.a.a(14.0f));
        layoutParams.leftMargin = this.a.a(i2);
        linearLayout.addView(imageView, layoutParams);
    }

    public final LinearLayout a(String str, boolean z) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, 0, 0, this.a.a(10.0f));
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setTextSize(2, 16.0f);
        textView.setTypeface(hi.f());
        textView.setLetterSpacing(-0.07f);
        textView.setTextColor(z ? -1 : -2130706433);
        textView.setSingleLine(true);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        if (z) {
            View view = new View(getContext());
            float a = this.a.a(1.0f);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(a);
            view.setBackground(gradientDrawable);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.a.a(22.0f), this.a.a(2.0f));
            layoutParams.topMargin = this.a.a(7.0f);
            linearLayout.addView(view, layoutParams);
        }
        return linearLayout;
    }
}
