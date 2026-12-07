package Z;

import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class rk {
    public final t5 a;
    public final hi b;
    public final zf c;
    public final LinkedHashSet d = new LinkedHashSet();
    public LinearLayout e;
    public EditText f;
    public TextView g;
    public LinearLayout h;
    public TextView i;
    public LinearLayout j;
    public String k;

    public rk(t5 t5Var, hi hiVar) {
        this.a = t5Var;
        this.b = hiVar;
        this.c = new zf(t5Var, hiVar);
    }

    public final void a(LinearLayout linearLayout) {
        final ac a = ac.a();
        LinkedHashSet linkedHashSet = this.d;
        a.getClass();
        bc e = ac.e();
        if (e.S == null) {
            e.S = new LinkedHashSet();
        }
        LinkedHashSet linkedHashSet2 = e.S;
        linkedHashSet.addAll(linkedHashSet2);
        linearLayout.addView(this.c.a("ic_musordrop", k7.a("caption_ad_skip_toggle"), ac.e().d, new gi() {
            @Override
            public final void a(boolean z) {
                rk.this.a(a, z);
            }
        }));
        LinearLayout linearLayout2 = new LinearLayout(this.a);
        linearLayout2.setOrientation(1);
        this.e = linearLayout2;
        linearLayout.addView(linearLayout2, a(0));
        LinearLayout linearLayout3 = new LinearLayout(this.a);
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(this.b.a(16.0f), this.b.a(12.0f), this.b.a(16.0f), this.b.a(20.0f));
        String a2 = k7.a("caption_ad_phrases_desc");
        TextView textView = new TextView(this.a);
        textView.setText(a2);
        textView.setTextSize(2, 12.0f);
        textView.setTextColor(-8158333);
        textView.setTypeface(hi.f());
        textView.setLineSpacing(this.b.a(2.0f), 1.0f);
        linearLayout3.addView(textView, a(8));
        String a3 = k7.a("caption_ad_phrases_long_press");
        TextView textView2 = new TextView(this.a);
        textView2.setText(a3);
        textView2.setTextSize(2, 12.0f);
        textView2.setTextColor(-8158333);
        textView2.setTypeface(hi.f());
        textView2.setLineSpacing(this.b.a(2.0f), 1.0f);
        linearLayout3.addView(textView2, a(0));
        linearLayout2.addView(linearLayout3, a(0));
        linearLayout2.addView(a(), a(0));
        LinearLayout linearLayout4 = new LinearLayout(this.a);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        linearLayout4.setPadding(this.b.a(16.0f), this.b.a(20.0f), this.b.a(16.0f), this.b.a(12.0f));
        this.j = linearLayout4;
        String a4 = k7.a("caption_ad_phrases_added");
        TextView textView3 = new TextView(this.a);
        textView3.setText(a4);
        textView3.setTextSize(2, 12.0f);
        textView3.setTextColor(-8158333);
        textView3.setTypeface(hi.f());
        linearLayout4.addView(textView3, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView4 = new TextView(this.a);
        textView4.setText("");
        textView4.setTextSize(2, 12.0f);
        textView4.setTextColor(-8158333);
        textView4.setTypeface(hi.f());
        this.i = textView4;
        linearLayout4.addView(textView4);
        linearLayout2.addView(linearLayout4, a(0));
        LinearLayout linearLayout5 = new LinearLayout(this.a);
        this.h = linearLayout5;
        linearLayout5.setOrientation(1);
        linearLayout2.addView(this.h, a(0));
        b();
        ac.a().getClass();
        boolean z = ac.e().d;
        this.e.setAlpha(z ? 1.0f : 0.3f);
        zf.a(this.e, z);
    }

    public final void b(String str) {
        this.d.remove(str);
        if (str.equals(this.k)) {
            this.k = null;
            this.f.setText("");
            c();
        }
        ac a = ac.a();
        LinkedHashSet linkedHashSet = this.d;
        a.getClass();
        ac.e().a(linkedHashSet);
        Runnable runnable = this.b.c;
        if (runnable != null) {
            runnable.run();
        }
        b();
    }

    public final void c() {
        String decrypt;
        TextView textView = this.g;
        if (this.k != null) {
            decrypt = "caption_ad_phrases_update";
        } else {
            decrypt = "caption_ad_phrases_add";
        }
        textView.setText(k7.a(decrypt));
    }

    public final void a(ac acVar, boolean z) {
        acVar.getClass();
        bc e = ac.e();
        e.d = z;
        cm.a("nknvbD7Luwxn6ZXP5PC+8AcL+08ndx55HLk/gFXIshA=", "gVwLjvKH5BUtx4xS", "aes", e.a.edit(), z);
        ac.a().getClass();
        boolean z2 = ac.e().d;
        this.e.setAlpha(z2 ? 1.0f : 0.3f);
        zf.a(this.e, z2);
    }

    public final LinearLayout a() {
        LinearLayout c = this.b.c();
        c.setOrientation(0);
        c.setGravity(16);
        c.setPadding(this.b.a(16.0f), 0, this.b.a(16.0f), 0);
        c.setMinimumHeight(this.b.a(48.0f));
        EditText editText = new EditText(this.a);
        this.f = editText;
        editText.setBackground(null);
        this.f.setPadding(0, this.b.a(14.0f), 0, this.b.a(14.0f));
        this.f.setHint(k7.a("caption_ad_phrases_input_hint"));
        this.f.setHintTextColor(-7171947);
        this.f.setTextSize(2, 16.0f);
        this.f.setTextColor(this.b.e());
        this.f.setTypeface(hi.f());
        this.f.setInputType(147457);
        this.f.setMaxLines(6);
        c.addView(this.f, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView = new TextView(this.a);
        this.g = textView;
        textView.setText(k7.a("caption_ad_phrases_add"));
        this.g.setTextSize(2, 14.0f);
        TextView textView2 = this.g;
        this.b.getClass();
        textView2.setTextColor(hi.a());
        x5.a("CFdp/9FbLCOKWQQsyz0GbJV5fKHpR3UJtfuPKE+nZ3etKb5uTJmqfBR/kVCurv4t", "uTRLac1LPzvaM36S", "aes", 0, this.g);
        this.g.setPadding(this.b.a(12.0f), this.b.a(14.0f), 0, this.b.a(14.0f));
        this.g.setVisibility(8);
        this.g.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                rk.this.a(view);
            }
        });
        c.addView(this.g);
        this.f.addTextChangedListener(new qk(this));
        return c;
    }

    public final void a(View view) {
        String trim = this.f.getText().toString().replaceAll("\\s+", " ").trim();
        if (trim.isEmpty()) {
            return;
        }
        if (this.k != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (String str : (Iterable<String>) this.d) {
                if (str.equals(this.k)) {
                    str = trim;
                }
                linkedHashSet.add(str);
            }
            this.d.clear();
            this.d.addAll(linkedHashSet);
        } else {
            this.d.add(trim);
        }
        this.k = null;
        this.f.setText("");
        c();
        ac a = ac.a();
        LinkedHashSet linkedHashSet2 = this.d;
        a.getClass();
        ac.e().a(linkedHashSet2);
        Runnable runnable = this.b.c;
        if (runnable != null) {
            runnable.run();
        }
        b();
    }

    public final void b() {
        this.j.setVisibility(this.d.isEmpty() ? 8 : 0);
        this.i.setText(String.valueOf(this.d.size()));
        this.h.removeAllViews();
        ArrayList arrayList = new ArrayList(this.d);
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            String str = (String) arrayList.get(size);
            this.h.addView(a(str, str.equals(this.k)), a(4));
        }
    }

    public final void a(String str) {
        this.k = str;
        this.f.setText(str);
        EditText editText = this.f;
        editText.setSelection(editText.getText().length());
        c();
        b();
        this.f.requestFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) this.a.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(this.f, 1);
        }
    }

    public final LinearLayout a(final String str, boolean z) {
        int i;
        LinearLayout c = this.b.c();
        c.setOrientation(0);
        c.setGravity(16);
        c.setPadding(this.b.a(16.0f), this.b.a(12.0f), this.b.a(12.0f), this.b.a(12.0f));
        if (z && (c.getBackground() instanceof GradientDrawable)) {
            GradientDrawable gradientDrawable = (GradientDrawable) c.getBackground();
            int a = this.b.a(1.5f);
            this.b.getClass();
            gradientDrawable.setStroke(a, hi.a());
        }
        TextView textView = new TextView(this.a);
        textView.setText(str);
        textView.setTextSize(2, 14.0f);
        textView.setTextColor(this.b.e());
        textView.setTypeface(hi.f());
        textView.setLineSpacing(this.b.a(2.0f), 1.0f);
        c.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        String decrypt = "ic_pencil";
        if (z) {
            this.b.getClass();
            i = hi.a();
        } else {
            i = -7171947;
        }
        ImageView a2 = a(decrypt, i, new Runnable() {
            @Override
            public final void run() {
                rk.this.a(str);
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.b.a(28.0f), this.b.a(28.0f));
        layoutParams.leftMargin = this.b.a(8.0f);
        c.addView(a2, layoutParams);
        ImageView a3 = a("ic_close", -7171947, new Runnable() {
            @Override
            public final void run() {
                rk.this.b(str);
            }
        });
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.b.a(28.0f), this.b.a(28.0f));
        layoutParams2.leftMargin = this.b.a(4.0f);
        c.addView(a3, layoutParams2);
        return c;
    }

    public final ImageView a(String str, int i, final Runnable runnable) {
        ImageView imageView = new ImageView(this.a);
        imageView.setImageBitmap(hi.a(this.b.a, str));
        imageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
        imageView.setPadding(this.b.a(4.0f), this.b.a(4.0f), this.b.a(4.0f), this.b.a(4.0f));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                runnable.run();
            }
        });
        return imageView;
    }

    public final LinearLayout.LayoutParams a(int i) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = this.b.a((float) i);
        return layoutParams;
    }
}
