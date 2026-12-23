package Z;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.vapro.vae.stringfog.StringFogRuntime;
import com.windukk.mod.Main;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;

public final class rk {
    public static final Handler q = new Handler(Looper.getMainLooper());
    public static final ExecutorService r = Executors.newSingleThreadExecutor(new ThreadFactory() {
        @Override
        public final Thread newThread(Runnable runnable) {
            return rk.a(runnable);
        }
    });
    public final t5 a;
    public final hi b;
    public final zf c;
    public final int d;
    public LinearLayout g;
    public TextView i;
    public LinearLayout j;
    public LinearLayout k;
    public LinearLayout l;
    public TextView m;
    public ScrollView n;
    public boolean p;
    public final LinkedHashSet e = new LinkedHashSet();
    public int f = 0;
    public final TextView[] h = new TextView[2];
    public List o = Collections.EMPTY_LIST;

    public rk(t5 t5Var, hi hiVar, int i) {
        this.a = t5Var;
        this.b = hiVar;
        this.c = new zf(t5Var, hiVar);
        this.d = i;
    }

    public static  Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, "ttmod-adskip-settings");
        thread.setDaemon(true);
        return thread;
    }

    public final LinearLayout b() {
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(this.b.b ? -16777216 : hi.d);
        View view = new View(this.a);
        view.setBackgroundColor(this.b.b ? -14935010 : -986896);
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, Math.max(1, hi.a(this.b.a, 1.0f))));
        FrameLayout frameLayout = new FrameLayout(this.a);
        frameLayout.setPadding(hi.a(this.b.a, 16.0f), hi.a(this.b.a, 16.0f), hi.a(this.b.a, 16.0f), hi.a(this.b.a, 16.0f) + this.d);
        TextView textView = new TextView(this.a);
        textView.setText(k7.a("caption_ad_add_phrase_button"));
        textView.setTextSize(2, 16.0f);
        textView.setTypeface(hi.f());
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setIncludeFontPadding(false);
        textView.setMinHeight(hi.a(this.b.a, 48.0f));
        textView.setPadding(hi.a(this.b.a, 16.0f), hi.a(this.b.a, 10.0f), hi.a(this.b.a, 16.0f), hi.a(this.b.a, 10.0f));
        textView.setClickable(true);
        textView.setFocusable(true);
        float a = hi.a(this.b.a, 68.0f);
        ColorStateList valueOf = ColorStateList.valueOf(872415231);
        this.b.getClass();
        int a2 = hi.a();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(a2);
        gradientDrawable.setCornerRadius(a);
        this.b.getClass();
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1);
        gradientDrawable2.setCornerRadius(a);
        textView.setBackground(new RippleDrawable(valueOf, gradientDrawable, gradientDrawable2));
        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                rk.this.a(view2);
            }
        });
        this.m = textView;
        frameLayout.addView(textView, new FrameLayout.LayoutParams(-1, -2));
        linearLayout.addView(frameLayout, a(0));
        return linearLayout;
    }

    public final LinearLayout c() {
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, hi.a(this.b.a, 8.0f), 0, hi.a(this.b.a, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(this.a);
        linearLayout2.setOrientation(0);
        linearLayout2.setPadding(hi.a(this.b.a, 4.0f), hi.a(this.b.a, 4.0f), hi.a(this.b.a, 4.0f), hi.a(this.b.a, 4.0f));
        hi hiVar = this.b;
        int i = hiVar.b ? hi.e : -1;
        float a = hi.a(hiVar.a, 99.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(a);
        linearLayout2.setBackground(gradientDrawable);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(0);
        int a2 = hi.a(this.b.a, 4);
        gradientDrawable2.setSize(a2, a2);
        linearLayout2.setDividerDrawable(gradientDrawable2);
        linearLayout2.setShowDividers(2);
        String[] strArr = {k7.a("audio_banner_tab_phrases"), k7.a("audio_banner_tab_audio")};
        for (final int i2 = 0; i2 < 2; i2++) {
            TextView textView = new TextView(this.a);
            textView.setText(strArr[i2]);
            textView.setTextSize(2, 14.0f);
            textView.setGravity(17);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setIncludeFontPadding(false);
            textView.setPadding(hi.a(this.b.a, 12.0f), hi.a(this.b.a, 12.0f), hi.a(this.b.a, 12.0f), hi.a(this.b.a, 12.0f));
            textView.setClickable(true);
            textView.setFocusable(true);
            textView.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    rk.this.a(i2, view);
                }
            });
            this.h[i2] = textView;
            linearLayout2.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        }
        linearLayout.addView(linearLayout2, a(0));
        return linearLayout;
    }

    public final  void d() {
        if (this.a.isFinishing() || this.a.isDestroyed()) {
            return;
        }
        this.p = true;
        if (this.f == 1) {
            h();
            j();
        }
    }

    public final void e() {
        try {
            final List a = so.a();
            q.post(new Runnable() {
                @Override
                public final void run() {
                    rk.this.a(a);
                }
            });
        } catch (Exception e) {
            String decrypt = "Audio banner settings load failed";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), e);
            q.post(new Runnable() {
                @Override
                public final void run() {
                    rk.this.d();
                }
            });
        }
    }

    public final  void f() {
        Toast.makeText((Context) this.a, (CharSequence) k7.a("audio_banner_failed"), 0).show();
    }

    public final void g() {
        r.execute(new Runnable() {
            @Override
            public final void run() {
                rk.this.e();
            }
        });
    }

    public final void h() {
        LinearLayout linearLayout = this.k;
        if (linearLayout == null) {
            return;
        }
        linearLayout.removeAllViews();
        if (this.f == 0) {
            boolean isEmpty = this.e.isEmpty();
            this.j.setVisibility(isEmpty ? 8 : 0);
            this.i.setText(String.valueOf(this.e.size()));
            if (isEmpty) {
                this.k.addView(a(k7.a("caption_ad_phrases_desc"), k7.a("caption_ad_phrases_long_press")), a(0));
                return;
            }
            ArrayList arrayList = new ArrayList(this.e);
            int size = arrayList.size() - 1;
            while (size >= 0) {
                this.k.addView(c((String) arrayList.get(size)), a(size == 0 ? 0 : 4));
                size--;
            }
            return;
        }
        if (!this.p) {
            this.j.setVisibility(8);
            return;
        }
        boolean isEmpty2 = this.o.isEmpty();
        this.j.setVisibility(isEmpty2 ? 8 : 0);
        this.i.setText(String.valueOf(this.o.size()));
        if (isEmpty2) {
            this.k.addView(a(k7.a("audio_banner_empty"), k7.a("audio_banner_help")), a(0));
        } else {
            int size2 = this.o.size() - 1;
            while (size2 >= 0) {
                this.k.addView(a((ro) this.o.get(size2)), a(size2 == 0 ? 0 : 4));
                size2--;
            }
        }
        a();
    }

    public final void i() {
        boolean z = this.f == 0;
        LinearLayout linearLayout = this.l;
        if (linearLayout != null) {
            linearLayout.setVisibility(z ? 0 : 8);
        }
        if (this.n != null) {
            int a = z ? hi.a(this.b.a, 80.0f) + this.d : this.d;
            ScrollView scrollView = this.n;
            scrollView.setPadding(scrollView.getPaddingLeft(), this.n.getPaddingTop(), this.n.getPaddingRight(), a);
        }
    }

    public final void j() {

        throw new UnsupportedOperationException("Method not decompiled: Z.rk.j():void");
    }

    public final void a(LinearLayout linearLayout) {
        final ac a = ac.a();
        LinkedHashSet linkedHashSet = this.e;
        a.getClass();
        bc e = ac.e();
        if (e.U == null) {
            e.U = new LinkedHashSet();
        }
        LinkedHashSet linkedHashSet2 = e.U;
        linkedHashSet.addAll(linkedHashSet2);
        ac.a().getClass();
        linearLayout.addView(this.c.a("ic_musordrop", k7.a("caption_ad_skip_toggle"), ac.e().d || Main.getApplicationContext().getSharedPreferences("audio_banners", 0).getBoolean("enabled", false) || (ac.a() != null && ac.e().d), new gi() {
            @Override
            public final void a(boolean z) {
                rk.this.a(a, z);
            }
        }, ss.g, ss.h));
        LinearLayout linearLayout2 = new LinearLayout(this.a);
        linearLayout2.setOrientation(1);
        this.g = linearLayout2;
        linearLayout.addView(linearLayout2, a(0));
        linearLayout2.addView(c(), a(0));
        LinearLayout linearLayout3 = new LinearLayout(this.a);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        linearLayout3.setPadding(hi.a(this.b.a, 16.0f), hi.a(this.b.a, 20.0f), hi.a(this.b.a, 16.0f), hi.a(this.b.a, 12.0f));
        this.j = linearLayout3;
        String a2 = k7.a("caption_ad_phrases_added");
        TextView textView = new TextView(this.a);
        textView.setText(a2);
        textView.setTextSize(2, 12.0f);
        textView.setTextColor(-8158333);
        textView.setTypeface(hi.f());
        linearLayout3.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView2 = new TextView(this.a);
        textView2.setText("0");
        textView2.setTextSize(2, 12.0f);
        textView2.setTextColor(-8158333);
        textView2.setTypeface(hi.f());
        this.i = textView2;
        linearLayout3.addView(textView2);
        linearLayout2.addView(linearLayout3, a(0));
        LinearLayout linearLayout4 = new LinearLayout(this.a);
        this.k = linearLayout4;
        linearLayout4.setOrientation(1);
        linearLayout2.addView(this.k, a(0));
        c(0);
        g();
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void b(final String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        final boolean z = str != null;
        fc fcVar = new fc(this.a);
        final fc a = fcVar.b(k7.a((z ? "caption_ad_edit_phrase_title" : "caption_ad_add_phrase_button"))).a((CharSequence) k7.a("caption_ad_phrases_long_press"));
        a.w = true;
        final ec ecVar = new ec(a);
        ecVar.b.setHint(k7.a("caption_ad_phrases_input_hint"));
        ecVar.b.addTextChangedListener(new dc(ecVar));
        boolean z2 = ecVar.b.getText().length() == 0;
        ecVar.b.setTextSize(2, z2 ? 14.0f : 16.0f);
        ecVar.b.setTypeface(z2 ? fc.b() : fc.f());
        ecVar.b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(160)});
        if (z) {
            ecVar.b.setText(str);
            EditText editText = ecVar.b;
            editText.setSelection(editText.getText().length());
        }
        a.a().addView(ecVar.a);
        final TextView a2 = a.a(k7.a((z ? "caption_ad_phrases_update" : "caption_ad_phrases_add")), (Runnable) null);
        a.d(k7.a("filter_cancel"), null);
        Runnable runnable = new Runnable() {
            @Override
            public final void run() {
                ec ecVar2 = ec.this;
                fc.a(a2, !ecVar2.b.getText().toString().trim().isEmpty());
            }
        };
        ecVar.b.addTextChangedListener(new qk(runnable));
        runnable.run();
        a2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                rk.this.a(ecVar, z, str, a, view);
            }
        });
        a.B.add(new Runnable() { @Override public final void run() { ecVar.a(); } });
        a.g();
    }

    public final void c(int i) {
        GradientDrawable gradientDrawable;
        this.f = i;
        int i2 = this.b.b ? -16777216 : hi.d;
        int i3 = 0;
        while (true) {
            TextView[] textViewArr = this.h;
            if (i3 >= textViewArr.length) {
                break;
            }
            boolean z = i3 == this.f;
            TextView textView = textViewArr[i3];
            if (textView != null) {
                textView.setTextColor(z ? this.b.e() : -8158333);
                textView.setTypeface(z ? hi.f() : fc.b());
                if (z) {
                    hi hiVar = this.b;
                    float a = hi.a(hiVar.a, 99.0f);
                    hiVar.getClass();
                    gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(i2);
                    gradientDrawable.setCornerRadius(a);
                } else {
                    gradientDrawable = null;
                }
                textView.setBackground(gradientDrawable);
            }
            i3++;
        }
        i();
        h();
        j();
        if (this.f == 1) {
            g();
        }
    }

    public final void a(ac acVar, boolean z) {
        acVar.getClass();
        ac.e().a(z);
        synchronized (qo.class) {
            Handler handler = qo.a;
            so.a(z);
            Future future = qo.n;
            if (future != null) {
                future.cancel(true);
            }
            qo.a.removeCallbacks(qo.o);
            qo.l = "";
        }
        if (z && (ns.b().getBoolean("remote_enabled", true) || !ns.d().isEmpty())) {
            cn.b();
        }
        j();
    }

    public final void b(ro roVar, final View view) {
        try {
            so.a(roVar.a);
            g();
        } catch (Exception e) {
            String decrypt = "Audio banner remove failed";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), e);
            q.post(new Runnable() {
                @Override
                public final void run() {
                    rk.this.b(view);
                }
            });
        }
    }

    public final void a(FrameLayout frameLayout, ScrollView scrollView) {
        this.n = scrollView;
        this.l = b();
        frameLayout.addView(this.l, new FrameLayout.LayoutParams(-1, -2, 80));
        i();
        j();
    }

    public final  void b(View view) {
        view.setEnabled(true);
        Toast.makeText((Context) this.a, (CharSequence) k7.a("audio_banner_failed"), 0).show();
    }

    public final LinearLayout.LayoutParams b(int i) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(hi.a(this.b.a, 28.0f), hi.a(this.b.a, 28.0f));
        layoutParams.leftMargin = hi.a(this.b.a, i);
        return layoutParams;
    }

    public final LinearLayout c(final String str) {
        LinearLayout c = this.b.c();
        c.setOrientation(0);
        c.setGravity(16);
        c.setMinimumHeight(hi.a(this.b.a, 52.0f));
        c.setPadding(hi.a(this.b.a, 16.0f), hi.a(this.b.a, 14.0f), hi.a(this.b.a, 12.0f), hi.a(this.b.a, 14.0f));
        TextView textView = new TextView(this.a);
        textView.setText(str);
        textView.setTextSize(2, 14.0f);
        textView.setTextColor(this.b.e());
        textView.setTypeface(hi.f());
        textView.setIncludeFontPadding(false);
        textView.setLineSpacing(hi.a(this.b.a, 2.0f), 1.0f);
        c.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        c.addView(a("ic_pencil", new Runnable() {
            @Override
            public final void run() {
                rk.this.b(str);
            }
        }), b(8));
        c.addView(a("ic_close", new Runnable() {
            @Override
            public final void run() {
                rk.this.a(str);
            }
        }), b(4));
        return c;
    }

    public final  void a(int i, View view) {
        c(i);
    }

    public final  void a(View view) {
        b(null);
    }

    public final  void a(List list) {
        if (this.a.isFinishing() || this.a.isDestroyed()) {
            return;
        }
        this.o = list;
        this.p = true;
        if (this.f == 1) {
            h();
            j();
        }
    }

    public final void a() {
        LinearLayout.LayoutParams a = a(0);
        a.topMargin = hi.a(this.b.a, 16.0f);
        this.k.addView(this.c.a("ic_download", k7.a("audio_banner_remote"), ns.b().getBoolean("remote_enabled", true), new gi() {
            @Override
            public final void a(boolean z) {
                rk.r.execute(new Runnable() {
                    @Override
                    public final void run() {
                        rk.a(z);
                    }
                });
            }
        }, new ss[0]), a);
    }

    public static  void a(boolean z) {
        ns.a(z);
        if (z) {
            cn.b();
        }
    }

    public final LinearLayout a(final ro roVar) {
        ViewGroup.LayoutParams layoutParams;
        long j;
        String str;
        TextUtils.TruncateAt truncateAt;
        String str2;
        String format;
        String str3;
        String str4;
        LinearLayout c = this.b.c();
        c.setOrientation(0);
        c.setGravity(16);
        c.setPadding(hi.a(this.b.a, 4.0f), hi.a(this.b.a, 4.0f), hi.a(this.b.a, 4.0f), hi.a(this.b.a, 4.0f));
        ImageView imageView = new ImageView(this.a);
        hi hiVar = this.b;
        int i = hiVar.b ? -13882324 : -723722;
        float a = hi.a(hiVar.a, 12.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(a);
        imageView.setBackground(gradientDrawable);
        imageView.setImageBitmap(hi.a(this.b.a, "ic_musordrop"));
        imageView.setColorFilter(-7171947, PorterDuff.Mode.SRC_IN);
        int a2 = hi.a(this.b.a, 14.0f);
        imageView.setPadding(a2, a2, a2, a2);
        c.addView(imageView, new LinearLayout.LayoutParams(hi.a(this.b.a, 49.0f), hi.a(this.b.a, 49.0f)));
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(hi.a(this.b.a, 12.0f), hi.a(this.b.a, 8.0f), hi.a(this.b.a, 8.0f), hi.a(this.b.a, 8.0f));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.leftMargin = hi.a(this.b.a, 4.0f);
        LinearLayout linearLayout2 = new LinearLayout(this.a);
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(this.a);
        if (TextUtils.isEmpty(roVar.b)) {
            layoutParams = layoutParams2;
            long j2 = roVar.e;
            int[] iArr = mo.a;
            double d = j2 / 100.0d;
            long round = Math.round(d);
            if (round % 10 != 0) {
                long max = Math.max(0L, Math.round(d));
                j = 0;
                str = String.format(Locale.US, "%d%c%d %s", Long.valueOf(max / 10), Character.valueOf("с".equals(mo.a("unit_sec")) ? ',' : '.'), Long.valueOf(max % 10), mo.a("unit_sec"));
            } else {
                j = 0;
                str = (round / 10) + " " + mo.a("unit_sec");
            }
        } else {
            str = roVar.b;
            layoutParams = layoutParams2;
            j = 0;
        }
        textView.setText(str);
        textView.setTextSize(2, 14.0f);
        textView.setTextColor(this.b.e());
        textView.setTypeface(hi.f());
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt2);
        linearLayout2.addView(textView, a(0));
        TextView textView2 = new TextView(this.a);
        long j3 = roVar.f;
        if (j3 <= j) {
            format = k7.a("audio_banner_triggered_never");
            truncateAt = truncateAt2;
            str2 = "aes";
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            truncateAt = truncateAt2;
            long max2 = Math.max(j, currentTimeMillis - j3);
            long j4 = max2 / 60000;
            if (j4 < 1) {
                str2 = "aes";
                format = k7.a("audio_banner_triggered_just_now");
            } else {
                str2 = "aes";
                if (j4 < 60) {
                    format = String.format(Locale.getDefault(), k7.a("audio_banner_triggered_min"), Long.valueOf(j4));
                } else {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(j3);
                    calendar.set(11, 0);
                    calendar.set(12, 0);
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(currentTimeMillis);
                    calendar2.set(11, 0);
                    calendar2.set(12, 0);
                    calendar2.set(13, 0);
                    calendar2.set(14, 0);
                    int round2 = (int) Math.round((calendar2.getTimeInMillis() - calendar.getTimeInMillis()) / 8.64E7d);
                    long j5 = max2 / 3600000;
                    if (round2 <= 0 || j5 < 6) {
                        format = String.format(Locale.getDefault(), k7.a("audio_banner_triggered_hour"), Long.valueOf(Math.max(1L, j5)));
                    } else if (round2 == 1) {
                        format = k7.a("audio_banner_triggered_yesterday");
                    } else if (round2 <= 6) {
                        if (round2 <= 4) {
                            str3 = "sUEAlnUeuRTOLCTyg0oZFbdHal4GoG5OiW8tfrbxLLufANY6+ORgEPrufmWG1ldt";
                            str4 = "h3gL2V8ei6G0ykk0";
                        } else {
                            str3 = "CweS7dJS8P50JY/eRslBKKStQB1E+g7YjXjK/eKE6YYZpXcE9iXl6W1EOHyj71dk80HPzPCBDB1ZvzVFN9ZuQQ==";
                            str4 = "Yo06GdBMKhb1p8Zc";
                        }
                        format = String.format(Locale.getDefault(), k7.a(StringFogRuntime.decrypt(str3, str4, str2)), Integer.valueOf(round2));
                    } else {
                        Locale locale = Locale.getDefault();
                        String language = locale != null ? locale.getLanguage() : "";
                        if (!"ru".equalsIgnoreCase(language) && !"uk".equalsIgnoreCase(language)) {
                            locale = Locale.ENGLISH;
                        }
                        format = String.format(locale, k7.a("audio_banner_triggered_date"), new SimpleDateFormat("d MMMM", locale).format(new Date(j3)));
                    }
                }
            }
        }
        textView2.setText(format);
        textView2.setTextSize(2, 12.0f);
        textView2.setTextColor(-8158333);
        textView2.setTypeface(hi.f());
        textView2.setIncludeFontPadding(false);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        LinearLayout.LayoutParams a3 = a(0);
        a3.topMargin = hi.a(this.b.a, 5.0f);
        linearLayout2.addView(textView2, a3);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(a("ic_pencil", new Runnable() {
            @Override
            public final void run() {
                rk.this.b(roVar);
            }
        }), b(8));
        View a4 = a(StringFogRuntime.decrypt("C9ERQRtmOg7R0p6r1S94iB+2N3XZ2eaPwJQ9ruS9b2A=", "Vg2NQTjmIuZJga84", str2), (Runnable) null);
        a4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                rk.this.a(roVar, view);
            }
        });
        linearLayout.addView(a4, b(4));
        c.addView(linearLayout, layoutParams);
        return c;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void b(final ro roVar) {
        String str;
        final fc b = new fc(this.a).b(k7.a("audio_banner_rename_title"));
        b.w = true;
        final ec ecVar = new ec(b);
        long j = roVar.e;
        int[] iArr = mo.a;
        double d = j / 100.0d;
        long round = Math.round(d);
        if (round % 10 == 0) {
            str = (round / 10) + " " + mo.a("unit_sec");
        } else {
            long max = Math.max(0L, Math.round(d));
            str = String.format(Locale.US, "%d%c%d %s", Long.valueOf(max / 10), Character.valueOf("с".equals(mo.a("unit_sec")) ? ',' : '.'), Long.valueOf(max % 10), mo.a("unit_sec"));
        }
        ecVar.b.setHint(str);
        ecVar.b.addTextChangedListener(new dc(ecVar));
        boolean z = ecVar.b.getText().length() == 0;
        ecVar.b.setTextSize(2, z ? 14.0f : 16.0f);
        ecVar.b.setTypeface(z ? fc.b() : fc.f());
        ecVar.b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(80)});
        if (!TextUtils.isEmpty(roVar.b)) {
            ecVar.b.setText(roVar.b);
            EditText editText = ecVar.b;
            editText.setSelection(editText.getText().length());
        }
        b.a().addView(ecVar.a);
        b.a(k7.a("filter_save"), new Runnable() {
            @Override
            public final void run() {
                rk.this.a(ecVar, b, roVar);
            }
        });
        b.d(k7.a("filter_cancel"), null);
        b.B.add(new Runnable() { @Override public final void run() { ecVar.a(); } });
        b.g();
    }

    public final void c(final ro roVar, final View view) {
        r.execute(new Runnable() {
            @Override
            public final void run() {
                rk.this.b(roVar, view);
            }
        });
    }

    public final  void a(ro roVar, View view) {
        view.setEnabled(false);
        c(roVar, view);
    }

    public final void a(ec ecVar, boolean z, String str, fc fcVar, View view) {
        String trim = ecVar.b.getText().toString().replaceAll("\\s+", " ").trim();
        if (trim.isEmpty()) {
            return;
        }
        if (z) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (String str2 : this.e) {
                if (str2.equals(str)) {
                    str2 = trim;
                }
                linkedHashSet.add(str2);
            }
            this.e.clear();
            this.e.addAll(linkedHashSet);
        } else {
            this.e.add(trim);
        }
        ac a = ac.a();
        LinkedHashSet linkedHashSet2 = this.e;
        a.getClass();
        ac.e().a(linkedHashSet2);
        Runnable runnable = this.b.c;
        if (runnable != null) {
            runnable.run();
        }
        h();
        fcVar.c((Runnable) null);
    }

    public final void a(ec ecVar, fc fcVar, final ro roVar) {
        final String trim = ecVar.b.getText().toString().replaceAll("\\s+", " ").trim();
        fcVar.c((Runnable) null);
        r.execute(new Runnable() {
            @Override
            public final void run() {
                rk.this.a(roVar, trim);
            }
        });
    }

    public final void a(ro roVar, String str) {
        try {
            so.a(roVar.a, str);
            g();
        } catch (Exception e) {
            String decrypt = "Audio banner rename failed";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), e);
            q.post(new Runnable() {
                @Override
                public final void run() {
                    rk.this.f();
                }
            });
        }
    }

    public final void a(String str) {
        this.e.remove(str);
        ac a = ac.a();
        LinkedHashSet linkedHashSet = this.e;
        a.getClass();
        ac.e().a(linkedHashSet);
        Runnable runnable = this.b.c;
        if (runnable != null) {
            runnable.run();
        }
        h();
    }

    public final LinearLayout a(String str, String str2) {
        LinearLayout c = this.b.c();
        c.setOrientation(1);
        c.setGravity(1);
        c.setPadding(hi.a(this.b.a, 16.0f), hi.a(this.b.a, 20.0f), hi.a(this.b.a, 16.0f), hi.a(this.b.a, 20.0f));
        LinearLayout.LayoutParams a = a(0);
        a.topMargin = hi.a(this.b.a, 12.0f);
        c.setLayoutParams(a);
        TextView textView = new TextView(this.a);
        textView.setText(str);
        textView.setTextSize(2, 14.0f);
        textView.setTypeface(hi.f());
        textView.setTextColor(this.b.e());
        textView.setGravity(17);
        textView.setLineSpacing(hi.a(this.b.a, 2.0f), 1.0f);
        c.addView(textView, a(0));
        if (!TextUtils.isEmpty(str2)) {
            TextView textView2 = new TextView(this.a);
            textView2.setText(str2);
            textView2.setTextSize(2, 12.0f);
            textView2.setTextColor(-8158333);
            textView2.setTypeface(hi.f());
            textView2.setGravity(17);
            textView2.setLineSpacing(hi.a(this.b.a, 2.0f), 1.0f);
            LinearLayout.LayoutParams a2 = a(0);
            a2.topMargin = hi.a(this.b.a, 8.0f);
            c.addView(textView2, a2);
        }
        return c;
    }

    public final ImageView a(String str, final Runnable runnable) {
        ImageView imageView = new ImageView(this.a);
        imageView.setImageBitmap(hi.a(this.b.a, str));
        imageView.setColorFilter(-7171947, PorterDuff.Mode.SRC_IN);
        imageView.setPadding(hi.a(this.b.a, 4.0f), hi.a(this.b.a, 4.0f), hi.a(this.b.a, 4.0f), hi.a(this.b.a, 4.0f));
        imageView.setClickable(true);
        imageView.setFocusable(true);
        if (runnable != null) {
            imageView.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    runnable.run();
                }
            });
        }
        return imageView;
    }

    public final LinearLayout.LayoutParams a(int i) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = hi.a(this.b.a, i);
        return layoutParams;
    }
}
