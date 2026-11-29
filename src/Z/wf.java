package Z;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import android.widget.Toast;
import com.bytedance.ies.foundation.activity.BaseActivity;
import com.windukk.mod.Main;
import com.windukk.mod.hooks.SettingsHooks;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class wf {
    public ImageView A;
    public LinearLayout B;
    public int C;
    public long D;
    public final sf a;
    public final hi b;
    public final int c;
    public final int d;
    public final int e;
    public final Consumer f;
    public final SettingsHooks h;
    public LinearLayout i;
    public LinearLayout j;
    public LinearLayout k;
    public vf l;
    public TextView m;
    public ImageView n;
    public ImageView o;
    public GradientDrawable p;
    public GradientDrawable q;
    public GradientDrawable r;
    public View s;
    public int t;
    public final int u;
    public ImageView w;
    public ObjectAnimator x;
    public TextView y;
    public LinearLayout z;
    public final AtomicBoolean g = new AtomicBoolean(false);
    public int v = -1;

    static {
    }

    public wf(sf sfVar, hi hiVar, int i, int i2, int i3, Consumer consumer) {
        this.a = sfVar;
        this.b = hiVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.u = hiVar.a(56.0f) + i;
        this.f = consumer;
        this.h = new SettingsHooks(sfVar);
    }

    public final FrameLayout a() {
        String str;
        String str2;
        FrameLayout frameLayout = new FrameLayout(this.a);
        frameLayout.setTag("ModSettingsView");
        frameLayout.setClickable(true);
        frameLayout.setFocusableInTouchMode(true);
        frameLayout.setBackgroundColor(this.b.b ? -16777216 : hi.d);
        this.f.accept(frameLayout);
        sf sfVar = this.a;
        this.b.getClass();
        frameLayout.addView(new z6(sfVar, hi.a()), new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(this.a);
        this.k = linearLayout;
        vf vfVar = new vf(this, this.a);
        this.l = vfVar;
        vfVar.setVerticalScrollBarEnabled(false);
        this.l.setOverScrollMode(2);
        this.l.setFillViewport(true);
        frameLayout.addView(this.l, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout2 = new LinearLayout(this.a);
        this.i = linearLayout2;
        linearLayout2.setOrientation(1);
        this.l.addView(linearLayout2, new FrameLayout.LayoutParams(-1, -2));
        FrameLayout frameLayout2 = new FrameLayout(this.a);
        frameLayout2.addView(new Space(this.a), new FrameLayout.LayoutParams(-1, this.e));
        LinearLayout e = e();
        this.j = e;
        frameLayout2.addView(e);
        linearLayout2.addView(frameLayout2, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        linearLayout2.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        this.s = new View(this.a);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.b.b ? -12961220 : -2763302);
        gradientDrawable.setCornerRadius(this.b.a(2.0f));
        this.s.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.b.a(48.0f), this.b.a(4.0f));
        layoutParams.gravity = 1;
        layoutParams.topMargin = this.b.a(8.0f);
        layoutParams.bottomMargin = this.b.a(8.0f);
        linearLayout.addView(this.s, layoutParams);
        LinearLayout linearLayout3 = new LinearLayout(this.a);
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(this.b.a(8.0f), 0, this.b.a(8.0f), this.b.a(20.0f) + this.d);
        linearLayout.addView(linearLayout3, new LinearLayout.LayoutParams(-1, -2));
        linearLayout3.addView(c());
        linearLayout3.addView(m());
        linearLayout3.addView(r());
        hi hiVar = this.b;
        String a = k7.a("settings_community");
        hiVar.getClass();
        TextView textView = new TextView(hiVar.a);
        textView.setText(a);
        textView.setTextSize(2, 14.0f);
        int i = hi.g;
        textView.setTextColor(i);
        textView.setTypeface(hi.f());
        textView.setPadding(hiVar.a(8.0f), hiVar.a(16.0f), hiVar.a(8.0f), hiVar.a(8.0f));
        linearLayout3.addView(textView);
        uf ufVar = new uf(this, this.a);
        ufVar.setOrientation(1);
        hi hiVar2 = this.b;
        int i2 = hiVar2.b ? hi.e : -1;
        float a2 = hiVar2.a(16.0f);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(i2);
        gradientDrawable2.setCornerRadius(a2);
        ufVar.setBackground(gradientDrawable2);
        ufVar.setClipToOutline(true);
        hi hiVar3 = this.b;
        ufVar.addView(hiVar3.a(hiVar3.b("ic_telegram"), k7.a("settings_telegram"), "https://t.me/tikyoutok", 0, null));
        hi hiVar4 = this.b;
        ufVar.addView(hiVar4.a(hiVar4.b("ic_startup_faq"), k7.a("settings_faq"), "https://ttyou.app/kb", 1, null));
        linearLayout3.addView(ufVar);
        hi hiVar5 = this.b;
        String a3 = k7.a("settings_more");
        hiVar5.getClass();
        TextView textView2 = new TextView(hiVar5.a);
        textView2.setText(a3);
        textView2.setTextSize(2, 14.0f);
        textView2.setTextColor(i);
        textView2.setTypeface(hi.f());
        textView2.setPadding(hiVar5.a(8.0f), hiVar5.a(16.0f), hiVar5.a(8.0f), hiVar5.a(8.0f));
        linearLayout3.addView(textView2);
        linearLayout3.addView(o());
        String a4 = k7.a("settings_legal_prefix");
        SpannableString spannableString = new SpannableString(a4 + k7.a("settings_legal_link"));
        int parseColor = this.b.b ? -1 : Color.parseColor("#161823");
        spannableString.setSpan(new com.windukk.mod.ui.b(this, parseColor), a4.length(), spannableString.length(), 33);
        spannableString.setSpan(new ForegroundColorSpan(parseColor), a4.length(), spannableString.length(), 33);
        TextView textView3 = new TextView(this.a);
        textView3.setText(spannableString);
        textView3.setMovementMethod(LinkMovementMethod.getInstance());
        textView3.setHighlightColor(0);
        textView3.setTextSize(2, 13.0f);
        textView3.setTextColor(hi.f);
        textView3.setGravity(17);
        textView3.setPadding(this.b.a(12.0f), this.b.a(18.0f), this.b.a(12.0f), this.b.a(8.0f));
        linearLayout3.addView(textView3);
        a(frameLayout);
        ImageView a5 = this.b.a("ic_back");
        this.n = a5;
        a5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                wf.this.a(view);
            }
        });
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(this.b.a(36.0f), this.b.a(36.0f));
        layoutParams2.leftMargin = this.b.a(8.0f);
        layoutParams2.topMargin = this.b.a(8.0f) + this.c;
        layoutParams2.gravity = 51;
        frameLayout.addView(this.n, layoutParams2);
        ImageView a6 = this.b.a("ic_more");
        this.o = a6;
        a6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                wf.this.b(view);
            }
        });
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(this.b.a(36.0f), this.b.a(36.0f));
        layoutParams3.rightMargin = this.b.a(8.0f);
        layoutParams3.topMargin = this.b.a(8.0f) + this.c;
        layoutParams3.gravity = 53;
        frameLayout.addView(this.o, layoutParams3);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setShape(1);
        gradientDrawable3.setColor(872415231);
        this.p = gradientDrawable3;
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setShape(1);
        gradientDrawable4.setColor(872415231);
        this.q = gradientDrawable4;
        this.n.setBackground(this.p);
        this.o.setBackground(this.q);
        ImageView imageView = this.n;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(-1, mode);
        this.o.setColorFilter(-1, mode);
        this.l.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() {
            @Override
            public final void onScrollChanged() {
                wf.this.h();
            }
        });
        this.t = Color.parseColor((this.b.b ? "#141414" : "#F3F3F5"));
        GradientDrawable gradientDrawable5 = new GradientDrawable();
        this.r = gradientDrawable5;
        gradientDrawable5.setColor(this.t);
        float a7 = this.b.a(28.0f);
        this.r.setCornerRadii(new float[]{a7, a7, a7, a7, 0.0f, 0.0f, 0.0f, 0.0f});
        linearLayout.setBackground(this.r);
        linearLayout.setPadding(0, this.b.a(4.0f), 0, 0);
        frameLayout.setBackgroundColor(this.t);
        a(0);
        return frameLayout;
    }

    public final  void b(View view) {
        a(this.o);
    }

    public final LinearLayout c() {
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(1);
        linearLayout.addView(a(a(null, k7.a("section_region"), false, new Runnable() {
            @Override
            public final void run() {
                wf.this.i();
            }
        }, true), a(this.b.b("ic_live"), k7.a("settings_feed"), true, new Runnable() {
            @Override
            public final void run() {
                wf.this.j();
            }
        }, false)));
        linearLayout.addView(a(a(this.b.b("ic_risovalca"), k7.a("section_appearance"), true, new Runnable() {
            @Override
            public final void run() {
                wf.this.k();
            }
        }, false), a(this.b.b("ic_autotease"), k7.a("settings_streak"), true, new Runnable() {
            @Override
            public final void run() {
                wf.this.l();
            }
        }, false)));
        return linearLayout;
    }

    public final  boolean d(View view) {
        this.h.g();
        return true;
    }

    public final LinearLayout e() {
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 49;
        layoutParams.topMargin = this.b.a(8.0f) + this.c;
        linearLayout.setLayoutParams(layoutParams);
        FrameLayout frameLayout = new FrameLayout(this.a);
        ImageView imageView = new ImageView(this.a);
        imageView.setImageBitmap(hi.a(this.b.a, "ic_hub_logo_bg"));
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
        ImageView imageView2 = new ImageView(this.a);
        imageView2.setImageBitmap(hi.a(this.b.a, "ic_hub_logo_fg"));
        frameLayout.addView(imageView2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                wf.this.c(view);
            }
        });
        frameLayout.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                return wf.this.d(view);
            }
        });
        linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(this.b.a(96.0f), this.b.a(96.0f)));
        TextView textView = new TextView(this.a);
        textView.setText("TikTok You");
        textView.setTextColor(-1);
        textView.setTextSize(2, 22.0f);
        x5.a("B/JKQ8wb3CEBsC0AUwS6ypOFCqsnWpLaWF/riKnF/7DuoXDjl/b3VQaEUKXPchMw", "RyB43GHdxlyNOJaS", "aes", 1, textView);
        textView.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = this.b.a(12.0f);
        linearLayout.addView(textView, layoutParams2);
        TextView textView2 = new TextView(this.a);
        textView2.setText(String.format(Locale.getDefault(), k7.a("settings_version_line"), Main.MOD_VERSION, String.valueOf(Main.versionCode)));
        textView2.setTextColor(-419430401);
        textView2.setTextSize(2, 14.0f);
        textView2.setGravity(17);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = this.b.a(4.0f);
        linearLayout.addView(textView2, layoutParams3);
        LinearLayout linearLayout2 = new LinearLayout(this.a);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setPadding(this.b.a(14.0f), this.b.a(10.0f), this.b.a(16.0f), this.b.a(10.0f));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(this.b.a(20.0f));
        linearLayout2.setBackground(gradientDrawable);
        linearLayout2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                wf.this.f(view);
            }
        });
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = this.b.a(16.0f);
        linearLayout.addView(linearLayout2, layoutParams4);
        ImageView imageView3 = new ImageView(this.a);
        imageView3.setImageBitmap(hi.a(this.b.a, "ic_refresh"));
        imageView3.setColorFilter(-1, PorterDuff.Mode.SRC_IN);
        imageView3.setPivotX(this.b.a(8.0f));
        imageView3.setPivotY(this.b.a(8.0f));
        linearLayout2.addView(imageView3, new LinearLayout.LayoutParams(this.b.a(16.0f), this.b.a(16.0f)));
        this.w = imageView3;
        TextView textView3 = new TextView(this.a);
        this.y = textView3;
        textView3.setText(k7.a("settings_check_updates"));
        this.y.setTextColor(-1);
        this.y.setTextSize(2, 14.0f);
        x5.a("sJqcoTfB0aRAbKZLvL2EzecPFbeO32+KVCySIFmp7alEHcERwktuYVSf8YMRoBNy", "Oj9oy58Nm6Ak4hff", "aes", 0, this.y);
        this.y.setGravity(17);
        this.y.setMinWidth(Math.max((int) Math.ceil(r2.getPaint().measureText(k7.a("settings_check_updates"))), (int) Math.ceil(this.y.getPaint().measureText(k7.a("settings_check_updates_progress")))));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.leftMargin = this.b.a(8.0f);
        linearLayout2.addView(this.y, layoutParams5);
        this.B = linearLayout2;
        return linearLayout;
    }

    public final  void f(View view) {
        b();
    }

    public final void g(View view) {
        this.a.startActivity(new Intent((Context) this.a, (Class<?>) t5.class).putExtra("ttmod_section", "deleted_messages"));
    }

    public final  void h() {
        a(this.l.getScrollY());
    }

    public final  void i() {
        this.a.startActivityForResult(new Intent((Context) this.a, (Class<?>) af.class), 1002);
    }

    public final  void j() {
        this.a.startActivity(new Intent((Context) this.a, (Class<?>) t5.class));
    }

    public final  void k() {
        this.a.startActivity(new Intent((Context) this.a, (Class<?>) u.class));
    }

    public final  void l() {
        this.a.startActivity(new Intent((Context) this.a, (Class<?>) i0.class));
    }

    public final uf m() {
        uf ufVar = new uf(this, this.a);
        ufVar.setOrientation(1);
        hi hiVar = this.b;
        int i = hiVar.b ? hi.e : -1;
        float a = hiVar.a(16.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(a);
        ufVar.setBackground(gradientDrawable);
        ufVar.setClipToOutline(true);
        hi hiVar2 = this.b;
        ufVar.addView(hiVar2.a(hiVar2.b("ic_ghost"), k7.a("ghost_mode"), null, 0, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                wf.this.e(view);
            }
        }));
        hi hiVar3 = this.b;
        ufVar.addView(hiVar3.a(hiVar3.b("ic_trash"), k7.a("deleted_messages"), null, 1, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                wf.this.g(view);
            }
        }));
        return ufVar;
    }

    public final void n() {
        this.h.g();
    }

    public final LinearLayout o() {
        LinearLayout c = this.b.c();
        c.setPadding(0, this.b.a(4.0f), 0, this.b.a(4.0f));
        hi hiVar = this.b;
        String a = k7.a("startup_auto_updates");
        String decrypt = "ic_download";
        boolean z = y5.a().F;
        final ac a2 = ac.a();
        Objects.requireNonNull(a2);
        c.addView(hiVar.a(a, decrypt, z, new gi() {
            @Override
            public final void a(boolean z2) {
                a2.c(z2);
            }
        }));
        hi hiVar2 = this.b;
        String a3 = k7.a("startup_statistics");
        String decrypt2 = "ic_startup_stats";
        boolean z2 = y5.a().E;
        final ac a4 = ac.a();
        Objects.requireNonNull(a4);
        c.addView(hiVar2.a(a3, decrypt2, z2, new gi() {
            @Override
            public final void a(boolean z3) {
                a4.i(z3);
            }
        }));
        return c;
    }

    public final void p() {
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("application/octet-stream");
        this.a.startActivityForResult(intent, 1005);
    }

    public final void q() {
        ObjectAnimator objectAnimator = this.x;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.x = null;
        }
        ImageView imageView = this.w;
        if (imageView == null) {
            return;
        }
        imageView.animate().cancel();
        float rotation = this.w.getRotation() % 360.0f;
        if (rotation < 0.0f) {
            rotation += 360.0f;
        }
        this.w.setRotation(rotation);
        if (rotation <= 1.0f) {
            this.w.setRotation(0.0f);
        } else {
            this.w.animate().rotation(360.0f).setDuration(Math.max(60L, ((360.0f - rotation) * 800.0f) / 360.0f)).setInterpolator(new LinearInterpolator()).withEndAction(new Runnable() {
                @Override
                public final void run() {
                    wf.this.g();
                }
            }).start();
        }
    }

    public final FrameLayout r() {
        BitmapDrawable bitmapDrawable;
        FrameLayout frameLayout = new FrameLayout(this.a);
        hi hiVar = this.b;
        int i = hiVar.b ? hi.e : -1;
        float a = hiVar.a(16.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(a);
        frameLayout.setBackground(gradientDrawable);
        frameLayout.setClipToOutline(true);
        sf sfVar = this.a;
        this.b.getClass();
        final ln lnVar = new ln(sfVar, hi.a());
        frameLayout.addView(lnVar, new FrameLayout.LayoutParams(-1, -1));
        hi hiVar2 = this.b;
        Bitmap b = hi.b(hiVar2.a, "developer.png");
        if (b == null) {
            bitmapDrawable = null;
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(b.getWidth(), b.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint(3);
            ac a2 = ac.a();
            paint.setColorFilter(new PorterDuffColorFilter((a2 == null || !a2.g()) ? -185258 : zh.a(), PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(b, 0.0f, 0.0f, paint);
            bitmapDrawable = new BitmapDrawable(hiVar2.a.getResources(), createBitmap);
        }
        FrameLayout a3 = hiVar2.a(bitmapDrawable, k7.a("settings_support"), null, 2, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                wf.this.h(view);
            }
        });
        this.b.a(a3);
        a3.setMinimumHeight(this.b.a(52.0f));
        a3.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return wf.a(lnVar, view, motionEvent);
            }
        });
        frameLayout.addView(a3, new FrameLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = this.b.a(8.0f);
        frameLayout.setLayoutParams(layoutParams);
        return frameLayout;
    }

    public final void b() {
        if (this.g.compareAndSet(false, true)) {
            a(true);
            dd.a(new bd() {
                @Override
                public final void a(cd cdVar) {
                    wf.this.a(cdVar);
                }
            });
        }
    }

    public final void d() {
        /*
            r7 = this;
            java.lang.String r0 = "aes"
            r1 = 0
            r2 = 0
            Z.e9 r3 = Z.l9.a     // Catch: java.lang.Throwable -> L88
            java.lang.String r3 = "X.03sH"
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.Throwable -> L88
            Z.v9 r4 = Z.l9.b     // Catch: java.lang.Throwable -> L88
            java.lang.Class[] r5 = new java.lang.Class[r1]     // Catch: java.lang.Throwable -> L88
            java.lang.reflect.Method r5 = r4.a(r3, r5)     // Catch: java.lang.Throwable -> L88
            int r6 = r5.getModifiers()     // Catch: java.lang.Throwable -> L88
            boolean r6 = java.lang.reflect.Modifier.isStatic(r6)     // Catch: java.lang.Throwable -> L88
            if (r6 == 0) goto L23
            java.lang.Object r3 = r5.invoke(r2, r2)     // Catch: java.lang.Throwable -> L88
            goto L3e
        L23:
            Z.e9 r5 = Z.l9.a     // Catch: java.lang.Throwable -> L88
            java.lang.reflect.Field r3 = r5.a(r3)     // Catch: java.lang.Throwable -> L88
            java.lang.Object r3 = r3.get(r2)     // Catch: java.lang.Throwable -> L88
            if (r3 != 0) goto L30
            goto L9b
        L30:
            java.lang.Class r5 = r3.getClass()     // Catch: java.lang.Throwable -> L88
            java.lang.Class[] r6 = new java.lang.Class[r1]     // Catch: java.lang.Throwable -> L88
            java.lang.reflect.Method r4 = r4.a(r5, r6)     // Catch: java.lang.Throwable -> L88
            java.lang.Object r3 = r4.invoke(r3, r2)     // Catch: java.lang.Throwable -> L88
        L3e:
            if (r3 != 0) goto L42
            goto L9b
        L42:
            java.lang.Class r4 = r3.getClass()     // Catch: java.lang.Throwable -> L88
            java.lang.String r5 = "r5gldNY5BCrqir75Kgg2QQFPz1Ieudj+GYE+4gr4jCY="
            java.lang.String r6 = "tUiZAYKzmIsNoN5k"
            java.lang.String r5 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r5, r6, r0)     // Catch: java.lang.Throwable -> L88
            java.lang.Class[] r6 = new java.lang.Class[r1]     // Catch: java.lang.Throwable -> L88
            java.lang.reflect.Method r4 = Z.se.a(r4, r5, r6)     // Catch: java.lang.Throwable -> L88
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L88
            java.lang.Object r4 = r4.invoke(r3, r2)     // Catch: java.lang.Throwable -> L88
            boolean r4 = r5.equals(r4)     // Catch: java.lang.Throwable -> L88
            if (r4 != 0) goto L61
            goto L9b
        L61:
            java.lang.Class r4 = r3.getClass()     // Catch: java.lang.Throwable -> L88
            java.lang.String r5 = "7MsIPg67rGI3eeFqK5N80NrI2aszJ+ETqr1gLwOwu4M="
            java.lang.String r6 = "Wcfx2pJkbVfiKhUu"
            java.lang.String r5 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r5, r6, r0)     // Catch: java.lang.Throwable -> L88
            java.lang.Class[] r6 = new java.lang.Class[r1]     // Catch: java.lang.Throwable -> L88
            java.lang.reflect.Method r4 = Z.se.a(r4, r5, r6)     // Catch: java.lang.Throwable -> L88
            java.lang.Object r3 = r4.invoke(r3, r2)     // Catch: java.lang.Throwable -> L88
            boolean r4 = r3 instanceof java.lang.String     // Catch: java.lang.Throwable -> L88
            if (r4 == 0) goto L9b
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L88
            boolean r4 = Z.af$$ExternalSyntheticBackport0.m(r3)     // Catch: java.lang.Throwable -> L88
            if (r4 != 0) goto L9b
            java.lang.String r2 = r3.trim()     // Catch: java.lang.Throwable -> L88
            goto L9c
        L88:
            r3 = move-exception
            java.lang.String r4 = "8eEOXgbazSB2ZWvQpSNKn/GYBTkT7BpxiQ2SkVm651g+eum2jaSGuSRXNNl2oeOvXLjCrVPgiM6L0uyLbzHZpQ=="
            java.lang.String r5 = "WNksIfpAGYnQDkki"
            java.lang.String r4 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r4, r5, r0)
            java.lang.Object r5 = Z.g7.a
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r5 = 6
            Z.g7.a(r5, r4, r3)
        L9b:
        L9c:
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 == 0) goto Lb8
            Z.sf r2 = r7.a
            java.lang.String r3 = "O4j2ePyk+t1hp4pgbPWeiOewyZnZfhWsBGJZ5MlWJ2VMtVMd7aEWVtt9OL0HRu7O"
            java.lang.String r4 = "GLgA5H2XahWvjMwE"
            java.lang.String r0 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r3, r4, r0)
            java.lang.String r0 = Z.k7.a(r0)
            android.widget.Toast r0 = android.widget.Toast.makeText(r2, r0, r1)
            r0.show()
            return
        Lb8:
            Z.sf r3 = r7.a
            java.lang.Class<android.content.ClipboardManager> r4 = android.content.ClipboardManager.class
            java.lang.Object r3 = r3.getSystemService(r4)
            android.content.ClipboardManager r3 = (android.content.ClipboardManager) r3
            if (r3 != 0) goto Lda
            Z.sf r2 = r7.a
            java.lang.String r3 = "Ies5uupTaQNQ8hkNT39yLk58SGueyfQKWLMvQG/OQuw="
            java.lang.String r4 = "q8j0r36kcSsYQguz"
            java.lang.String r0 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r3, r4, r0)
            java.lang.String r0 = Z.k7.a(r0)
            android.widget.Toast r0 = android.widget.Toast.makeText(r2, r0, r1)
            r0.show()
            return
        Lda:
            java.lang.String r4 = "fG6r3BTjQnfNhQAh3uhVur4aD2hEv79GGx1JJJCWc2M="
            java.lang.String r5 = "j6nSknUX4VxY0hR4"
            java.lang.String r4 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r4, r5, r0)
            android.content.ClipData r2 = android.content.ClipData.newPlainText(r4, r2)
            r3.setPrimaryClip(r2)
            Z.sf r2 = r7.a
            java.lang.String r3 = "SJ6gxf9v3JvtHyXcHrBEf6kpMY9PYfbGU2xO93DDYdo="
            java.lang.String r4 = "cu7jc7IKmiseo4AT"
            java.lang.String r0 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r3, r4, r0)
            java.lang.String r0 = Z.k7.a(r0)
            android.widget.Toast r0 = android.widget.Toast.makeText(r2, r0, r1)
            r0.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.wf.d():void");
    }

    public final void f() {
        LinearLayout linearLayout = this.i;
        if (linearLayout != null) {
            linearLayout.animate().translationY(0.0f).setDuration(180L).start();
        }
        ObjectAnimator objectAnimator = this.x;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.x = null;
        }
        ImageView imageView = this.w;
        if (imageView == null) {
            return;
        }
        imageView.animate().cancel();
        this.w.animate().rotation(0.0f).setDuration(180L).start();
    }

    public final  void h(View view) {
        v1.b((Activity) this.a);
    }

    public final  void g() {
        ImageView imageView = this.w;
        if (imageView != null) {
            imageView.setRotation(0.0f);
        }
    }

    public final void c(View view) {
        String str;
        String str2;
        long uptimeMillis = SystemClock.uptimeMillis();
        if (uptimeMillis - this.D > 1500) {
            this.C = 0;
        }
        this.D = uptimeMillis;
        int i = this.C + 1;
        this.C = i;
        if (i < 7) {
            return;
        }
        this.C = 0;
        boolean z = y5.a().x;
        boolean z2 = !z;
        ac.a().getClass();
        bc e = ac.e();
        e.x = z2;
        cm.a("dX2bLWTrJCL9MvBcBakUmnp0fG242YhromWcOsPcWZOqTAw6F4iKkZ2cuwPbN5AI", "vvZrbba0xC1vreir", "aes", e.a.edit(), z2);
        if (!z) {
            re.b();
        }
        BaseActivity baseActivity = this.a;
        Toast.makeText((Context) baseActivity, (CharSequence) k7.a((z ? "rainbow_mode_disabled" : "rainbow_mode_enabled")), 0).show();
        Runnable runnable = this.b.c;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void e(View view) {
        this.a.startActivity(new Intent((Context) this.a, (Class<?>) t5.class).putExtra("ttmod_section", "ghost_mode"));
    }

    public final  void a(View view) {
        this.a.finish();
    }

    public final LinearLayout a(LinearLayout linearLayout, LinearLayout linearLayout2) {
        LinearLayout linearLayout3 = new LinearLayout(this.a);
        linearLayout3.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = this.b.a(8.0f);
        linearLayout3.setLayoutParams(layoutParams);
        linearLayout3.addView(linearLayout, new LinearLayout.LayoutParams(0, this.b.a(91.0f), 1.0f));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, this.b.a(91.0f), 1.0f);
        layoutParams2.leftMargin = this.b.a(8.0f);
        linearLayout3.addView(linearLayout2, layoutParams2);
        return linearLayout3;
    }

    public final LinearLayout a(BitmapDrawable bitmapDrawable, String str, boolean z, final Runnable runnable, boolean z2) {
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(this.b.a(16.0f), this.b.a(16.0f), this.b.a(16.0f), this.b.a(14.0f));
        this.b.a(linearLayout, 16.0f);
        ImageView imageView = new ImageView(this.a);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        if (z2) {
            this.A = imageView;
            ac.a().getClass();
            this.A.setImageDrawable(we.a(this.a, ac.d(), this.b.a(20.0f)));
        } else if (bitmapDrawable != null) {
            imageView.setImageDrawable(bitmapDrawable);
            if (z) {
                imageView.setColorFilter(this.b.b ? -1 : Color.parseColor("#2A2A2A"), PorterDuff.Mode.SRC_IN);
            }
        }
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(this.b.a(20.0f), this.b.a(20.0f)));
        TextView textView = new TextView(this.a);
        textView.setText(str);
        textView.setTextSize(2, 16.0f);
        x5.a("CeFYmfkmdcBrdAYK4MHF9cALQJ/kU6g+w1p9M7U3mxEd/6Oenku0ScrwCMdLTgCM", "lzfqVJe5Vv4Zuv6s", "aes", 1, textView);
        textView.setTextColor(this.b.e());
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = this.b.a(16.0f);
        linearLayout.addView(textView, layoutParams);
        linearLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                runnable.run();
            }
        });
        return linearLayout;
    }

    public static boolean a(ln lnVar, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        float x = (motionEvent.getX() + view.getLeft()) - lnVar.getLeft();
        float y = (motionEvent.getY() + view.getTop()) - lnVar.getTop();
        if (!lnVar.j) {
            return false;
        }
        int i = lnVar.r;
        lnVar.r = (i + 1) % 3;
        float[] fArr = lnVar.m;
        float f = lnVar.c;
        fArr[i] = x / f;
        lnVar.n[i] = y / f;
        lnVar.o[i] = AnimationUtils.currentAnimationTimeMillis();
        lnVar.invalidate();
        return false;
    }

    public final void a(int i, int i2, Intent intent) {
        if (i == 1002) {
            if (i2 == -1) {
                if (this.A != null) {
                    ac.a().getClass();
                    this.A.setImageDrawable(we.a(this.a, ac.d(), this.b.a(20.0f)));
                }
                Runnable runnable = this.b.c;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            }
            return;
        }
        if (i != 1005 || i2 != -1 || intent == null || intent.getData() == null) {
            return;
        }
        Uri data = intent.getData();
        try {
            this.a.getContentResolver().takePersistableUriPermission(data, 1);
        } catch (Throwable th) {
        }
        Intent intent2 = new Intent((Context) this.a, (Class<?>) ei.class);
        intent2.setData(data);
        intent2.setClipData(ClipData.newRawUri("", data));
        intent2.addFlags(1);
        intent2.putExtra("fromSettings", true);
        this.a.startActivity(intent2);
    }

    public final void a(FrameLayout frameLayout) {
        LinearLayout linearLayout = new LinearLayout(this.a);
        this.z = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClickable(false);
        linearLayout.setFocusable(false);
        linearLayout.setVisibility(8);
        linearLayout.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return wf.this.a(view, motionEvent);
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 48;
        frameLayout.addView(linearLayout, layoutParams);
        FrameLayout frameLayout2 = new FrameLayout(this.a);
        frameLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, this.u));
        TextView textView = new TextView(this.a);
        this.m = textView;
        textView.setText("TikTok You");
        textView.setTextSize(2, 16.0f);
        x5.a("WoehOiuI+UeZCPQTHSYlBkOHRsfp3l/XAAccKl+1Y/8=", "WL0sMN3vfiUy1vgr", "aes", 1, textView);
        textView.setTextColor(this.b.e());
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        textView.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, this.b.a(36.0f));
        layoutParams2.gravity = 49;
        layoutParams2.topMargin = this.b.a(8.0f) + this.c;
        frameLayout2.addView(textView, layoutParams2);
        linearLayout.addView(frameLayout2);
    }

    public final  boolean a(View view, MotionEvent motionEvent) {
        vf vfVar = this.l;
        return vfVar != null && vfVar.dispatchTouchEvent(motionEvent);
    }

    public final void a(int i) {
        float max = Math.max(0.0f, Math.min(1.0f, i / Math.max(1, this.k.getTop() - this.u)));
        LinearLayout linearLayout = this.j;
        if (linearLayout != null) {
            linearLayout.setAlpha(1.0f - max);
            this.j.setVisibility(max >= 1.0f ? 4 : 0);
        }
        LinearLayout linearLayout2 = this.z;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(max > 0.01f ? 0 : 8);
            this.z.setBackgroundColor((Math.round(255.0f * max) << 24) | (this.t & 16777215));
        }
        if (this.m != null) {
            this.m.setAlpha(Math.max(0.0f, (max - 0.5f) * 2.0f));
        }
        if (this.r != null) {
            float a = (1.0f - max) * this.b.a(28.0f);
            this.r.setCornerRadii(new float[]{a, a, a, a, 0.0f, 0.0f, 0.0f, 0.0f});
        }
        View view = this.s;
        if (view != null) {
            view.setAlpha(1.0f - max);
        }
        if (this.n != null && this.o != null) {
            int argb = Color.argb(Math.round((1.0f - max) * 51.0f), 255, 255, 255);
            GradientDrawable gradientDrawable = this.p;
            if (gradientDrawable != null) {
                gradientDrawable.setColor(argb);
            }
            GradientDrawable gradientDrawable2 = this.q;
            if (gradientDrawable2 != null) {
                gradientDrawable2.setColor(argb);
            }
            int e = this.b.e();
            float alpha = Color.alpha(-1);
            float red = Color.red(-1);
            float green = Color.green(-1);
            float blue = Color.blue(-1);
            int argb2 = Color.argb(Math.round(((Color.alpha(e) - alpha) * max) + alpha), Math.round(((Color.red(e) - red) * max) + red), Math.round(((Color.green(e) - green) * max) + green), Math.round(((Color.blue(e) - blue) * max) + blue));
            ImageView imageView = this.n;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            imageView.setColorFilter(argb2, mode);
            this.o.setColorFilter(argb2, mode);
        }
        Window window = this.a.getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        int i2 = !this.b.b ? 1808 : 1792;
        if (!this.b.b && max >= 0.45f) {
            i2 |= 8192;
        }
        if (i2 == this.v) {
            return;
        }
        this.v = i2;
        window.getDecorView().setSystemUiVisibility(i2);
    }

    public final void a(ImageView imageView) {
        new a7(this.a, this.b, new Runnable() {
            @Override
            public final void run() {
                wf.this.d();
            }
        }, new Runnable() {
            @Override
            public final void run() {
                wf.this.p();
            }
        }, new Runnable() {
            @Override
            public final void run() {
                wf.this.n();
            }
        }).a(imageView);
    }

    public final void a(boolean z) {
        String str;
        String str2;
        LinearLayout linearLayout = this.i;
        if (linearLayout != null) {
            linearLayout.animate().translationY(0.0f).setDuration(180L).start();
        }
        if (z) {
            if (this.w != null) {
                ObjectAnimator objectAnimator = this.x;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                    this.x = null;
                }
                this.w.animate().cancel();
                float rotation = this.w.getRotation();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.w, (Property<ImageView, Float>) View.ROTATION, rotation, 360.0f + rotation);
                ofFloat.setDuration(800L);
                ofFloat.setRepeatCount(-1);
                ofFloat.setRepeatMode(1);
                ofFloat.setInterpolator(new LinearInterpolator());
                ofFloat.start();
                this.x = ofFloat;
            }
        } else {
            q();
        }
        TextView textView = this.y;
        if (textView == null) {
            return;
        }
        textView.setText(k7.a((z ? "settings_check_updates_progress" : "settings_check_updates")));
        LinearLayout linearLayout2 = this.B;
        if (linearLayout2 != null) {
            linearLayout2.setEnabled(!z);
            this.B.setAlpha(z ? 0.72f : 1.0f);
        }
    }

    public final void a(float f) {
        if (this.g.get()) {
            return;
        }
        LinearLayout linearLayout = this.i;
        if (linearLayout != null) {
            linearLayout.animate().cancel();
            this.i.setTranslationY(f);
        }
        ImageView imageView = this.w;
        if (imageView != null) {
            imageView.animate().cancel();
            float a = this.b.a(72.0f);
            this.w.setRotation(a > 0.0f ? (f / a) * 360.0f : 0.0f);
        }
    }

    public final void a(cd cdVar) {
        this.g.set(false);
        a(false);
        if (this.a.isFinishing() || this.a.isDestroyed()) {
            return;
        }
        if (cdVar == cd.a) {
            Toast.makeText((Context) this.a, (CharSequence) k7.a("check_updates_up_to_date"), 0).show();
        } else if (cdVar == cd.d) {
            sf sfVar = this.a;
            dd ddVar = dd.a;
            Toast.makeText((Context) this.a, (CharSequence) (k7.a("check_updates_failed") + ": " + yn.a(dd.f) + (yn.a(sfVar, yn.a("update check", dd.f)) ? "\n" + k7.a("err_report_copied") : "")), 1).show();
        }
    }
}
