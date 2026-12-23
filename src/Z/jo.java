package Z;

import android.R;
import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.windukk.mod.Main;
import java.util.Locale;
import java.util.concurrent.Future;
import java.util.function.BooleanSupplier;

public final class jo {
    public short[] A;
    public int B;
    public int C;
    public int D;
    public float E;
    public int F;
    public int G;
    public float H;
    public boolean I;
    public boolean J;
    public volatile boolean K;
    public Future L;
    public AudioTrack M;
    public int N;
    public AudioManager O;
    public final AudioManager.OnAudioFocusChangeListener P;
    public final Runnable Q;
    public final Runnable R;
    public final Activity a;
    public final Aweme b;
    public final String c;
    public final fc d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final FrameLayout k;
    public final TextView l;
    public final TextView m;
    public final TextView n;
    public FrameLayout o;
    public final TextView[] p = new TextView[5];
    public lo q;
    public FrameLayout r;
    public ImageView s;
    public TextView t;
    public TextView u;
    public ImageView v;
    public ImageView w;
    public TextView x;
    public LinearLayout y;
    public ImageView z;

    public jo(Activity activity, Aweme aweme) {
        int rgb;
        this.a = activity;
        this.b = aweme;
        this.c = aweme.getAid();
        fc fcVar = new fc(activity);
        this.d = fcVar;
        int i = fcVar.e;
        this.e = i;
        if (fcVar.d) {
            rgb = (i & 16777215) | 687865856;
        } else {
            int i2 = i & 16777215;
            rgb = (i2 == 16657236 || i2 == 16657493) ? -3853 : Color.rgb(Math.round((Color.red(i) * 0.08f) + 234.6f), Math.round((Color.green(i) * 0.08f) + 234.6f), Math.round((Color.blue(i) * 0.08f) + 234.6f));
        }
        this.f = rgb;
        boolean z = fcVar.d;
        this.g = z ? -12961220 : -723722;
        int i3 = z ? -5329230 : -9539981;
        this.h = i3;
        this.i = z ? -7434605 : -6776673;
        this.j = z ? -1 : -15329245;
        this.Q = new Runnable() {
            @Override
            public final void run() {
                jo.this.s();
            }
        };
        this.P = new AudioManager.OnAudioFocusChangeListener() {
            @Override
            public final void onAudioFocusChange(int i4) {
                jo.this.b(i4);
            }
        };
        this.R = new Runnable() {
            @Override
            public final void run() {
                jo.this.t();
            }
        };
        LinearLayout a = fcVar.a();
        a.setGravity(1);
        mo.a(a, 16);
        ((LinearLayout.LayoutParams) a.getLayoutParams()).topMargin = Main.dp(16.0f);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        TextView a2 = fcVar.a(16.0f, true, fcVar.h);
        a2.setText(mo.a("sheet_title"));
        a2.setGravity(17);
        linearLayout.addView(a2, new LinearLayout.LayoutParams(-1, -2));
        TextView a3 = fcVar.a(14.0f, false, fcVar.d ? fcVar.i : -8750462);
        a3.setText(mo.a("select_help"));
        a3.setGravity(17);
        a3.setLineSpacing(Main.dp(3.0f), 1.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = Main.dp(10.0f);
        linearLayout.addView(a3, layoutParams);
        a.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        this.k = frameLayout;
        int i4 = fcVar.g;
        float a4 = Main.dp(16.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i4);
        gradientDrawable.setCornerRadius(a4);
        frameLayout.setBackground(gradientDrawable);
        frameLayout.setMinimumHeight(Main.dp(144.0f));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(17);
        linearLayout2.setPadding(Main.dp(16.0f), Main.dp(24.0f), Main.dp(16.0f), Main.dp(24.0f));
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleSmall);
        progressBar.setIndeterminateTintList(ColorStateList.valueOf(i));
        linearLayout2.addView(progressBar, new LinearLayout.LayoutParams(Main.dp(24.0f), Main.dp(24.0f)));
        TextView a5 = fcVar.a(13.0f, false, i3);
        this.n = a5;
        a5.setText(mo.a("loading"));
        this.n.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = Main.dp(10.0f);
        linearLayout2.addView(this.n, layoutParams2);
        frameLayout.addView(linearLayout2, new FrameLayout.LayoutParams(-1, -2, 17));
        a.addView(frameLayout, new LinearLayout.LayoutParams(-1, -2));
        TextView a6 = fcVar.a(14.0f, false, fcVar.e);
        a6.setGravity(17);
        a6.setText("");
        this.l = a6;
        a6.setVisibility(8);
        a.addView(a6, new LinearLayout.LayoutParams(-1, -2));
        TextView a7 = fcVar.a(mo.a("save"), new Runnable() {
            @Override
            public final void run() {
                jo.this.q();
            }
        });
        this.m = a7;
        a7.setEnabled(false);
        a7.setAlpha(0.5f);
        View view = (View) a7.getParent();
        if (view != null) {
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            if (layoutParams3 instanceof LinearLayout.LayoutParams) {
                ((LinearLayout.LayoutParams) layoutParams3).topMargin = Main.dp(16.0f);
            }
        }
        fcVar.x = new Runnable() {
            @Override
            public final void run() {
                jo.this.e();
            }
        };
    }

    public final void a(final long j) throws Throwable {
        try {
            if (this.b.getVideo().getDuration() > 600000) {
                mo.b.post(new Runnable() {
                    @Override
                    public final void run() {
                        jo.this.m();
                    }
                });
            } else {
                final short[] a = wo.a(this.b.getVideo(), new BooleanSupplier() {
                    @Override
                    public final boolean getAsBoolean() {
                        return jo.this.n();
                    }
                });
                mo.b.post(new Runnable() {
                    @Override
                    public final void run() {
                        jo.this.a(a, j);
                    }
                });
            }
        } catch (Exception e) {
            if (this.K || Thread.currentThread().isInterrupted()) {
                return;
            }
            String decrypt = "Audio banner editor failed";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), e);
            mo.b.post(new Runnable() {
                @Override
                public final void run() {
                    jo.this.o();
                }
            });
        }
    }

    public final  void b(int i) {
        if (i < 0) {
            mo.b.post(this.Q);
        }
    }

    public final  void c() {
        d(1);
    }

    public final  void d() {
        d(-1);
    }

    public final  void e() {
        this.K = true;
        Future future = this.L;
        if (future != null) {
            future.cancel(true);
        }
        s();
        this.A = null;
        qo.a("");
    }

    public final void f() {
        int width;
        if (this.K || this.F == 0 || this.q.getWidth() == 0 || (width = this.o.getWidth()) == 0) {
            return;
        }
        this.y.measure(View.MeasureSpec.makeMeasureSpec(width, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = this.y.getMeasuredWidth();
        int measuredHeight = this.y.getMeasuredHeight();
        this.d.getClass();
        float a = Main.dp(12.0f);
        lo loVar = this.q;
        int i = this.F;
        float f = loVar.t * 14.0f;
        float a2 = a + (i == 1 ? loVar.a(loVar.w) - (f * 0.5f) : loVar.a(loVar.x) + (f * 0.5f));
        int round = Math.round(a2 - (measuredWidth * 0.5f));
        this.d.getClass();
        int a3 = Main.dp(6.0f);
        this.d.getClass();
        int a4 = Main.dp(6.0f);
        this.d.getClass();
        int max = Math.max(a3, Math.min(Math.max(a4, (width - measuredWidth) - Main.dp(6.0f)), round));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y.getLayoutParams();
        layoutParams.leftMargin = max;
        this.d.getClass();
        int a5 = Main.dp(2.0f);
        this.d.getClass();
        layoutParams.topMargin = Math.max(a5, Main.dp(40.0f) - measuredHeight);
        this.y.setLayoutParams(layoutParams);
        this.d.getClass();
        int a6 = Main.dp(12.0f);
        int round2 = Math.round((a2 - max) - (a6 * 0.5f));
        this.d.getClass();
        int a7 = Main.dp(10.0f);
        this.d.getClass();
        this.d.getClass();
        int max2 = Math.max(a7, Math.min(Math.max(Main.dp(10.0f), (measuredWidth - a6) - Main.dp(10.0f)), round2));
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.z.getLayoutParams();
        layoutParams2.leftMargin = max2;
        this.z.setLayoutParams(layoutParams2);
    }

    public final  void g() {
        a("unusable");
    }

    public final  void h() {
        a("limit");
    }

    public final void i() {
        Toast.makeText(this.a, mo.a("saved"), 1).show();
    }

    public final  void j() {
        if (this.K) {
            return;
        }
        this.d.c(new Runnable() {
            @Override
            public final void run() {
                jo.this.i();
            }
        });
    }

    public final  void k() {
        a("failed");
    }

    public final  void l() {
        if (this.K) {
            return;
        }
        qo.d(this.c);
    }

    public final  void m() {
        b("too_long");
    }

    public final  boolean n() {
        return this.K;
    }

    public final  void o() {
        b("failed");
    }

    public final void p() {
        LinearLayout linearLayout = this.y;
        if (linearLayout == null || this.q == null || this.o == null) {
            return;
        }
        if (this.F != 0 && !this.I && !this.J) {
            linearLayout.setVisibility(0);
            Runnable runnable = new Runnable() {
                @Override
                public final void run() {
                    jo.this.f();
                }
            };
            if (this.q.getWidth() > 0) {
                runnable.run();
                return;
            } else {
                this.q.post(runnable);
                return;
            }
        }
        linearLayout.setVisibility(8);
    }

    public final void q() {
        int i;
        if (this.J || this.A == null || (i = this.D - this.C) < 5) {
            return;
        }
        if (i <= 600) {
            s();
            if (this.l.getVisibility() == 0) {
                this.l.setVisibility(8);
                this.l.setText("");
            }
            this.J = true;
            this.F = 0;
            final short[] sArr = this.A;
            final int min = Math.min(sArr.length, (int) ((this.C * 11025) / 10));
            final int min2 = Math.min(this.A.length, (int) ((this.D * 11025) / 10));
            final long j = 100 * this.C;
            lo loVar = this.q;
            if (loVar != null) {
                loVar.setEnabled(false);
            }
            this.m.setText(mo.a("saving"));
            v();
            this.L = mo.c.submit(new Runnable() {
                @Override
                public final void run() {
                    jo.this.a(sArr, min, min2, j);
                }
            });
        }
    }

    public final void r() {
        if (this.d.g()) {
            qo.a(this.c);
            final long d = qo.d(this.c);
            this.d.c.post(new Runnable() {
                @Override
                public final void run() {
                    jo.this.l();
                }
            });
            this.L = mo.c.submit(new Runnable() {
                @Override
                public final void run() {
                    try {
                        jo.this.a(d);
                    } catch (Throwable sneaky) {
                        throw SneakyThrow.sneakyThrow(sneaky);
                    }
                }
            });
        }
    }

    public final void s() {
        Handler handler = mo.b;
        handler.removeCallbacks(this.Q);
        handler.removeCallbacks(this.R);
        boolean z = this.I || this.M != null;
        this.I = false;
        AudioTrack audioTrack = this.M;
        if (audioTrack != null) {
            try {
                audioTrack.stop();
            } catch (IllegalStateException e) {
            }
            this.M.release();
            this.M = null;
        }
        AudioManager audioManager = this.O;
        if (audioManager != null) {
            audioManager.abandonAudioFocus(this.P);
            this.O = null;
        }
        if (!this.K) {
            qo.d(this.c);
        }
        if (!z || this.K || this.q == null) {
            return;
        }
        this.E = this.F == 2 ? this.D : this.C;
        v();
    }

    public final void t() {
        if (!this.I || this.M == null || this.K) {
            return;
        }
        try {
            int max = Math.max(0, this.M.getPlaybackHeadPosition());
            if (max >= this.N) {
                s();
                return;
            }
            float min = Math.min(this.D, ((max * 10.0f) / 11025.0f) + this.C);
            this.E = min;
            lo loVar = this.q;
            if (loVar != null) {
                loVar.y = min;
                loVar.z = true;
                loVar.invalidate();
            }
            TextView textView = this.t;
            if (textView != null) {
                textView.setText(mo.a(Math.round(this.E)));
            }
            mo.b.postDelayed(this.R, 33L);
        } catch (Throwable th) {
            s();
        }
    }

    public final void u() {
        if (this.q == null) {
            return;
        }
        float w = w();
        for (int i = 0; i < 5; i++) {
            float f = ((i * w) / 4.0f) + this.H;
            TextView textView = this.p[i];
            long max = Math.max(0L, Math.round(Math.round(f * 100.0f) / 1000.0d));
            textView.setText(String.format(Locale.US, "%02d:%02d", Long.valueOf(max / 60), Long.valueOf(max % 60)));
        }
        p();
    }

    public final void v() {
        String str;
        String str2;
        String str3;
        String str4;
        if (this.q == null) {
            return;
        }
        float w = w();
        float max = Math.max(0.0f, Math.min(Math.max(0.0f, this.B - w), this.H));
        this.H = max;
        lo loVar = this.q;
        int i = this.C;
        int i2 = this.D;
        float f = this.E;
        boolean z = this.I;
        int i3 = this.F;
        loVar.w = i;
        loVar.x = i2;
        loVar.y = f;
        loVar.z = z;
        loVar.A = i3;
        loVar.B = max;
        loVar.C = Math.max(1.0f, w);
        loVar.setContentDescription(mo.a("start") + " " + mo.a(i) + ", " + mo.a("end") + " " + mo.a(i2));
        loVar.invalidate();
        int i4 = this.D - this.C;
        boolean z2 = false;
        boolean z3 = i4 >= 5 && i4 <= 600;
        fc fcVar = this.d;
        BitmapDrawable a = fcVar.a((this.I ? "audio_trimmer/pause" : "audio_trimmer/play"));
        if (a != null) {
            a.setColorFilter(this.I ? -1 : this.e, PorterDuff.Mode.SRC_IN);
            this.s.setImageDrawable(a);
        }
        FrameLayout frameLayout = this.r;
        int i5 = this.I ? this.e : this.f;
        this.d.getClass();
        frameLayout.setBackground(mo.a(Main.dp(16.0f), i5, this.I ? 872415231 : this.d.m));
        FrameLayout frameLayout2 = this.r;
        frameLayout2.setContentDescription(mo.a((this.I ? "stop" : "preview")));
        if (this.I) {
            this.t.setText(mo.a(Math.round(this.E)));
            this.t.setTextColor(this.e);
        } else {
            int i6 = this.F;
            if (i6 == 1) {
                this.t.setText(mo.a(this.C));
                this.t.setTextColor(this.e);
            } else if (i6 == 2) {
                this.t.setText(mo.a(this.D));
                this.t.setTextColor(this.e);
            } else {
                this.t.setText(mo.a(this.C) + " - " + mo.a(this.D));
                this.t.setTextColor(this.j);
            }
        }
        boolean z4 = this.I || !z3;
        TextView textView = this.u;
        long max2 = Math.max(0L, Math.round((i4 * 100) / 100.0d));
        textView.setText(String.format(Locale.US, "%d%c%d %s", Long.valueOf(max2 / 10), Character.valueOf("с".equals(mo.a("unit_sec")) ? ',' : '.'), Long.valueOf(max2 % 10), mo.a("unit_sec")));
        this.u.setTextColor(z4 ? this.e : this.h);
        TextView textView2 = this.u;
        int i7 = z4 ? this.f : this.g;
        this.d.getClass();
        float a2 = Main.dp(6.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i7);
        gradientDrawable.setCornerRadius(a2);
        textView2.setBackground(gradientDrawable);
        int[] iArr = mo.a;
        int i8 = this.G;
        int i9 = iArr[i8];
        boolean z5 = i8 > 0 && !this.J;
        boolean z6 = i8 < 2 && !this.J;
        this.v.setEnabled(z5);
        this.v.setAlpha(z5 ? 1.0f : 0.35f);
        this.w.setEnabled(z6);
        this.w.setAlpha(z6 ? 1.0f : 0.35f);
        this.x.setText("×" + i9);
        this.x.setEnabled(!this.J);
        boolean z7 = i9 > 1;
        this.x.setTextColor(z7 ? this.e : this.h);
        TextView textView3 = this.x;
        int i10 = z7 ? this.f : this.d.d ? -12961220 : -855307;
        this.d.getClass();
        textView3.setBackground(mo.a(Main.dp(8.0f), i10, this.d.m));
        TextView textView4 = this.m;
        if (z3 && !this.J) {
            z2 = true;
        }
        fc.a(textView4, z2);
        u();
    }

    public final float w() {
        int i = mo.a[this.G];
        if (i <= 1) {
            return Math.max(1.0f, this.B);
        }
        return Math.max(10.0f, this.B / i);
    }

    public final void b(String str) {
        if (this.K) {
            return;
        }
        this.k.removeAllViews();
        TextView a = this.d.a(13.0f, false, this.h);
        a.setText(mo.a(str));
        a.setGravity(17);
        this.d.getClass();
        int a2 = Main.dp(16.0f);
        this.d.getClass();
        int a3 = Main.dp(24.0f);
        this.d.getClass();
        int a4 = Main.dp(16.0f);
        this.d.getClass();
        a.setPadding(a2, a3, a4, Main.dp(24.0f));
        this.k.addView(a, new FrameLayout.LayoutParams(-1, -2, 17));
        fc.a((View) this.m, false);
    }

    public final void c(int i) {
        if (this.J || this.A == null || this.F == 0) {
            return;
        }
        s();
        if (this.l.getVisibility() == 0) {
            this.l.setVisibility(8);
            this.l.setText("");
        }
        if (this.F == 1) {
            int max = Math.max(0, Math.min(this.D - 5, this.C + i));
            if (max == this.C) {
                return;
            }
            this.C = max;
            this.E = max;
        } else {
            int max2 = Math.max(this.C + 5, Math.min(this.B, this.D + i));
            if (max2 == this.D) {
                return;
            }
            this.D = max2;
            this.E = max2;
        }
        float f = this.F == 1 ? this.C : this.D;
        float w = w();
        float f2 = 0.12f * w;
        float f3 = this.H;
        if (f < f3 + f2) {
            this.H = Math.max(0.0f, Math.min(Math.max(0.0f, this.B - w), f - f2));
        } else if (f > (f3 + w) - f2) {
            this.H = Math.max(0.0f, Math.min(Math.max(0.0f, this.B - w), (f - w) + f2));
        }
        v();
    }

    public final void d(int i) {
        int i2 = this.G + i;
        int[] iArr = mo.a;
        int max = Math.max(0, Math.min(2, i2));
        if (max == this.G) {
            return;
        }
        a(max);
    }

    public final void d(View view) {
        if (this.J || this.A == null || this.D <= this.C) {
            return;
        }
        if (!this.I && this.M == null) {
            try {
                AudioManager audioManager = (AudioManager) this.a.getSystemService("audio");
                this.O = audioManager;
                if (audioManager != null && audioManager.requestAudioFocus(this.P, 3, 2) == 1) {
                    int min = Math.min(this.A.length, (int) ((this.C * 11025) / 10));
                    int min2 = Math.min(this.A.length, (int) ((this.D * 11025) / 10)) - min;
                    if (min2 <= 0) {
                        return;
                    }
                    AudioTrack audioTrack = new AudioTrack(3, 11025, 4, 2, min2 * 2, 0);
                    this.M = audioTrack;
                    if (audioTrack.getState() != 0 && this.M.write(this.A, min, min2) == min2) {
                        this.N = min2;
                        this.F = 0;
                        this.I = true;
                        this.E = this.C;
                        this.M.play();
                        v();
                        Handler handler = mo.b;
                        handler.removeCallbacks(this.R);
                        handler.postDelayed(this.R, 30L);
                        handler.postDelayed(this.Q, ((this.D - this.C) * 100) + 160);
                        return;
                    }
                    throw new IllegalStateException("Preview audio unavailable");
                }
                return;
            } catch (Exception e) {
                s();
                String decrypt = "Audio banner preview failed";
                Object obj = g7.a;
                g7.a(6, String.valueOf(decrypt), e);
                Toast.makeText(this.a, mo.a("failed"), 1).show();
                return;
            }
        }
        s();
    }

    public final void a(short[] sArr, long j) {
        if (this.K) {
            return;
        }
        this.A = sArr;
        int length = sArr.length;
        int[] iArr = uo.a;
        int round = (int) (Math.round((length * 1000.0d) / 11025.0d) / 100);
        this.B = round;
        if (round < 5) {
            b("range");
            return;
        }
        int max = Math.max(0, Math.min(round - 5, (int) (j / 100)));
        this.C = max;
        this.D = Math.min(this.B, max + 100);
        this.E = this.C;
        this.F = 0;
        this.G = 0;
        this.H = 0.0f;
        this.k.removeAllViews();
        this.k.addView(b(), new FrameLayout.LayoutParams(-1, -2));
        v();
    }

    public final FrameLayout b() {
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.o = frameLayout;
        frameLayout.setClipChildren(false);
        this.o.setClipToPadding(false);
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(1);
        this.d.getClass();
        int a = Main.dp(12.0f);
        this.d.getClass();
        int a2 = Main.dp(12.0f);
        this.d.getClass();
        int a3 = Main.dp(12.0f);
        this.d.getClass();
        linearLayout.setPadding(a, a2, a3, Main.dp(12.0f));
        mo.a(linearLayout, 8);
        this.o.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(this.a);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        int i = 0;
        while (true) {
            int i2 = 17;
            if (i < 5) {
                TextView a4 = this.d.a(12.0f, false, this.i);
                a4.setSingleLine(true);
                if (i == 0) {
                    i2 = 8388611;
                } else if (i == 4) {
                    i2 = 8388613;
                }
                a4.setGravity(i2);
                this.p[i] = a4;
                this.d.getClass();
                linearLayout2.addView(a4, new LinearLayout.LayoutParams(0, Main.dp(16.0f), 1.0f));
                i++;
            } else {
                this.d.getClass();
                linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
                lo loVar = new lo(this.a, this.A, this.B, this.d.d, this.e, this.f, this.d.a("audio_trimmer/chevron_left"), this.d.a("audio_trimmer/chevron_right"), new pn(this));
                this.q = loVar;
                this.d.getClass();
                linearLayout.addView(loVar, new LinearLayout.LayoutParams(-1, Main.dp(56.0f)));
                LinearLayout linearLayout3 = new LinearLayout(this.a);
                linearLayout3.setOrientation(0);
                linearLayout3.setGravity(16);
                LinearLayout linearLayout4 = new LinearLayout(this.a);
                linearLayout4.setOrientation(0);
                linearLayout4.setGravity(16);
                mo.a(linearLayout4, 8);
                FrameLayout frameLayout2 = new FrameLayout(this.a);
                this.r = frameLayout2;
                frameLayout2.setClickable(true);
                this.r.setFocusable(true);
                this.r.setContentDescription(mo.a("preview"));
                this.r.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        jo.this.d(view);
                    }
                });
                ImageView imageView = new ImageView(this.a);
                this.s = imageView;
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                FrameLayout frameLayout3 = this.r;
                ImageView imageView2 = this.s;
                this.d.getClass();
                int a5 = Main.dp(20.0f);
                this.d.getClass();
                frameLayout3.addView(imageView2, new FrameLayout.LayoutParams(a5, Main.dp(20.0f), 17));
                FrameLayout frameLayout4 = this.r;
                this.d.getClass();
                int a6 = Main.dp(32.0f);
                this.d.getClass();
                linearLayout4.addView(frameLayout4, new LinearLayout.LayoutParams(a6, Main.dp(32.0f)));
                TextView a7 = this.d.a(12.0f, true, this.j);
                this.t = a7;
                a7.setSingleLine(true);
                linearLayout4.addView(this.t);
                TextView a8 = this.d.a(12.0f, false, this.h);
                this.u = a8;
                a8.setSingleLine(true);
                TextView textView = this.u;
                this.d.getClass();
                int a9 = Main.dp(6.0f);
                this.d.getClass();
                int a10 = Main.dp(2.0f);
                this.d.getClass();
                int a11 = Main.dp(6.0f);
                this.d.getClass();
                textView.setPadding(a9, a10, a11, Main.dp(2.0f));
                this.u.setGravity(17);
                linearLayout4.addView(this.u);
                linearLayout3.addView(linearLayout4, new LinearLayout.LayoutParams(0, -2, 1.0f));
                LinearLayout linearLayout5 = new LinearLayout(this.a);
                linearLayout5.setOrientation(0);
                linearLayout5.setGravity(16);
                mo.a(linearLayout5, 4);
                this.v = a("audio_trimmer/unzoom", mo.a("zoom_out"), new Runnable() {
                    @Override
                    public final void run() {
                        jo.this.d();
                    }
                });
                this.w = a("audio_trimmer/zoom", mo.a("zoom_in"), new Runnable() {
                    @Override
                    public final void run() {
                        jo.this.c();
                    }
                });
                ImageView imageView3 = this.v;
                this.d.getClass();
                int a12 = Main.dp(28.0f);
                this.d.getClass();
                linearLayout5.addView(imageView3, new LinearLayout.LayoutParams(a12, Main.dp(28.0f)));
                ImageView imageView4 = this.w;
                this.d.getClass();
                int a13 = Main.dp(28.0f);
                this.d.getClass();
                linearLayout5.addView(imageView4, new LinearLayout.LayoutParams(a13, Main.dp(28.0f)));
                TextView a14 = this.d.a(12.0f, true, this.h);
                this.x = a14;
                a14.setSingleLine(true);
                this.x.setGravity(17);
                TextView textView2 = this.x;
                this.d.getClass();
                int a15 = Main.dp(8.0f);
                this.d.getClass();
                int a16 = Main.dp(4.0f);
                this.d.getClass();
                int a17 = Main.dp(8.0f);
                this.d.getClass();
                textView2.setPadding(a15, a16, a17, Main.dp(4.0f));
                this.x.setContentDescription(mo.a("zoom_reset"));
                this.x.setClickable(true);
                this.x.setFocusable(true);
                this.x.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        jo.this.c(view);
                    }
                });
                linearLayout5.addView(this.x);
                linearLayout3.addView(linearLayout5, new LinearLayout.LayoutParams(-2, -2));
                this.d.getClass();
                linearLayout.addView(linearLayout3, new LinearLayout.LayoutParams(-1, -2));
                a();
                this.o.addView(this.y, new FrameLayout.LayoutParams(-2, -2, 8388659));
                return this.o;
            }
        }
    }

    public final ImageView a(String str, String str2, final Runnable runnable) {
        ImageView imageView = new ImageView(this.a);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.d.getClass();
        int a = Main.dp(4.0f);
        this.d.getClass();
        int a2 = Main.dp(4.0f);
        this.d.getClass();
        int a3 = Main.dp(4.0f);
        this.d.getClass();
        imageView.setPadding(a, a2, a3, Main.dp(4.0f));
        imageView.setContentDescription(str2);
        BitmapDrawable a4 = this.d.a(str);
        if (a4 != null) {
            a4.setColorFilter(this.h, PorterDuff.Mode.SRC_IN);
            imageView.setImageDrawable(a4);
        }
        imageView.setClickable(true);
        imageView.setFocusable(true);
        this.d.getClass();
        imageView.setBackground(mo.a(Main.dp(8.0f), 0, this.d.m));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                runnable.run();
            }
        });
        return imageView;
    }

    public final void c(View view) {
        int i = this.G + 1;
        int[] iArr = mo.a;
        a(i % 3);
    }

    public final void a() {
        int i = this.d.d ? -12961220 : -15329245;
        LinearLayout linearLayout = new LinearLayout(this.a);
        this.y = linearLayout;
        linearLayout.setOrientation(1);
        this.y.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(this.a);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        this.d.getClass();
        float a = Main.dp(10.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(a);
        linearLayout2.setBackground(gradientDrawable);
        this.d.getClass();
        int a2 = Main.dp(2.0f);
        this.d.getClass();
        linearLayout2.setPadding(a2, 0, Main.dp(2.0f), 0);
        TextView a3 = this.d.a(12.0f, true, -1);
        a3.setText(mo.a("nudge_minus"));
        this.d.getClass();
        int a4 = Main.dp(8.0f);
        this.d.getClass();
        int a5 = Main.dp(6.0f);
        this.d.getClass();
        int a6 = Main.dp(8.0f);
        this.d.getClass();
        a3.setPadding(a4, a5, a6, Main.dp(6.0f));
        a3.setGravity(17);
        a3.setClickable(true);
        a3.setFocusable(true);
        this.d.getClass();
        a3.setBackground(mo.a(Main.dp(8.0f), 0, 872415231));
        a3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                jo.this.a(view);
            }
        });
        linearLayout2.addView(a3);
        View view = new View(this.a);
        this.d.getClass();
        float a7 = Main.dp(1.0f);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(872415231);
        gradientDrawable2.setCornerRadius(a7);
        view.setBackground(gradientDrawable2);
        this.d.getClass();
        int a8 = Main.dp(2.0f);
        this.d.getClass();
        linearLayout2.addView(view, new LinearLayout.LayoutParams(a8, Main.dp(12.0f)));
        TextView a9 = this.d.a(12.0f, true, -1);
        a9.setText(mo.a("nudge_plus"));
        this.d.getClass();
        int a10 = Main.dp(8.0f);
        this.d.getClass();
        int a11 = Main.dp(6.0f);
        this.d.getClass();
        int a12 = Main.dp(8.0f);
        this.d.getClass();
        a9.setPadding(a10, a11, a12, Main.dp(6.0f));
        a9.setGravity(17);
        a9.setClickable(true);
        a9.setFocusable(true);
        this.d.getClass();
        a9.setBackground(mo.a(Main.dp(8.0f), 0, 872415231));
        a9.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                jo.this.b(view2);
            }
        });
        linearLayout2.addView(a9);
        this.y.addView(linearLayout2, new LinearLayout.LayoutParams(-2, -2));
        ImageView imageView = new ImageView(this.a);
        this.z = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        BitmapDrawable a13 = this.d.a("audio_trimmer/pointer");
        if (a13 != null) {
            a13.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            this.z.setImageDrawable(a13);
        }
        LinearLayout linearLayout3 = this.y;
        ImageView imageView2 = this.z;
        this.d.getClass();
        int a14 = Main.dp(12.0f);
        this.d.getClass();
        linearLayout3.addView(imageView2, new LinearLayout.LayoutParams(a14, Main.dp(6.0f)));
    }

    public final  void a(View view) {
        c(-1);
    }

    public final void a(int i) {
        float f;
        int i2 = this.F;
        if (i2 == 1) {
            f = this.C;
        } else {
            f = i2 == 2 ? this.D : (this.C + this.D) * 0.5f;
        }
        this.G = i;
        float w = w();
        this.H = Math.max(0.0f, Math.min(Math.max(0.0f, this.B - w), f - (0.5f * w)));
        v();
    }

    public final void a(short[] sArr, int i, int i2, long j) {
        try {
            to a = uo.a(sArr, i, i2);
            if (!uo.a(a)) {
                mo.b.post(new Runnable() {
                    @Override
                    public final void run() {
                        jo.this.g();
                    }
                });
                return;
            }
            if (!this.K && !Thread.currentThread().isInterrupted()) {
                if (so.a().size() >= 32) {
                    mo.b.post(new Runnable() {
                        @Override
                        public final void run() {
                            jo.this.h();
                        }
                    });
                    return;
                }
                so.a(this.c, j, a);
                synchronized (qo.class) {
                    Handler handler = qo.a;
                    so.a(true);
                    Future future = qo.n;
                    if (future != null) {
                        future.cancel(true);
                    }
                    qo.a.removeCallbacks(qo.o);
                    qo.l = "";
                }
                if (ac.a() != null && !ac.e().d) {
                    ac.e().a(true);
                }
                if (ns.b().getBoolean("remote_enabled", true) || !ns.d().isEmpty()) {
                    cn.b();
                }
                mo.b.post(new Runnable() {
                    @Override
                    public final void run() {
                        jo.this.j();
                    }
                });
            }
        } catch (Exception e) {
            if (this.K) {
                return;
            }
            String decrypt = "Audio banner save failed";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), e);
            mo.b.post(new Runnable() {
                @Override
                public final void run() {
                    jo.this.k();
                }
            });
        }
    }

    public final void a(String str) {
        if (this.K) {
            return;
        }
        this.J = false;
        lo loVar = this.q;
        if (loVar != null) {
            loVar.setEnabled(true);
        }
        this.m.setText(mo.a("save"));
        this.l.setText(mo.a(str));
        this.l.setVisibility(0);
        v();
    }

    public final  void b(View view) {
        c(1);
    }
}
