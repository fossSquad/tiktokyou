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
import com.windukk.mod.ui.b;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

import android.content.ClipboardManager;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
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

    public wf(sf sfVar, hi hiVar, int i, int i2, int i3, Consumer consumer) {
        this.a = sfVar;
        this.b = hiVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.u = hi.a(hiVar.a, 56.0f) + i;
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
        gradientDrawable.setCornerRadius(hi.a(this.b.a, 2.0f));
        this.s.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(hi.a(this.b.a, 48.0f), hi.a(this.b.a, 4.0f));
        layoutParams.gravity = 1;
        layoutParams.topMargin = hi.a(this.b.a, 8.0f);
        layoutParams.bottomMargin = hi.a(this.b.a, 8.0f);
        linearLayout.addView(this.s, layoutParams);
        LinearLayout linearLayout3 = new LinearLayout(this.a);
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(hi.a(this.b.a, 8.0f), 0, hi.a(this.b.a, 8.0f), hi.a(this.b.a, 20.0f) + this.d);
        linearLayout.addView(linearLayout3, new LinearLayout.LayoutParams(-1, -2));
        linearLayout3.addView(g());
        linearLayout3.addView(r());
        linearLayout3.addView(s());
        hi hiVar = this.b;
        String a = k7.a("settings_community");
        hiVar.getClass();
        TextView textView = new TextView(hiVar.a);
        textView.setText(a);
        textView.setTextSize(2, 14.0f);
        int i = hi.g;
        textView.setTextColor(i);
        textView.setTypeface(hi.f());
        textView.setPadding(hi.a(hiVar.a, 8.0f), hi.a(hiVar.a, 16.0f), hi.a(hiVar.a, 8.0f), hi.a(hiVar.a, 8.0f));
        linearLayout3.addView(textView);
        linearLayout3.addView(c());
        hi hiVar2 = this.b;
        String a2 = k7.a("settings_more");
        hiVar2.getClass();
        TextView textView2 = new TextView(hiVar2.a);
        textView2.setText(a2);
        textView2.setTextSize(2, 14.0f);
        textView2.setTextColor(i);
        textView2.setTypeface(hi.f());
        textView2.setPadding(hi.a(hiVar2.a, 8.0f), hi.a(hiVar2.a, 16.0f), hi.a(hiVar2.a, 8.0f), hi.a(hiVar2.a, 8.0f));
        linearLayout3.addView(textView2);
        linearLayout3.addView(o());
        String a3 = k7.a("settings_legal_prefix");
        SpannableString spannableString = new SpannableString(a3 + k7.a("settings_legal_link"));
        int parseColor = this.b.b ? -1 : Color.parseColor("#161823");
        spannableString.setSpan(new b(this, parseColor), a3.length(), spannableString.length(), 33);
        spannableString.setSpan(new ForegroundColorSpan(parseColor), a3.length(), spannableString.length(), 33);
        TextView textView3 = new TextView(this.a);
        textView3.setText(spannableString);
        textView3.setMovementMethod(LinkMovementMethod.getInstance());
        textView3.setHighlightColor(0);
        textView3.setTextSize(2, 13.0f);
        textView3.setTextColor(hi.f);
        textView3.setGravity(17);
        textView3.setPadding(hi.a(this.b.a, 12.0f), hi.a(this.b.a, 18.0f), hi.a(this.b.a, 12.0f), hi.a(this.b.a, 8.0f));
        linearLayout3.addView(textView3);
        a(frameLayout);
        ImageView a4 = this.b.a("ic_back");
        this.n = a4;
        a4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                wf.this.a(view);
            }
        });
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(hi.a(this.b.a, 36.0f), hi.a(this.b.a, 36.0f));
        layoutParams2.leftMargin = hi.a(this.b.a, 8.0f);
        layoutParams2.topMargin = hi.a(this.b.a, 8.0f) + this.c;
        layoutParams2.gravity = 51;
        frameLayout.addView(this.n, layoutParams2);
        ImageView a5 = this.b.a("ic_more");
        this.o = a5;
        a5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                wf.this.b(view);
            }
        });
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(hi.a(this.b.a, 36.0f), hi.a(this.b.a, 36.0f));
        layoutParams3.rightMargin = hi.a(this.b.a, 8.0f);
        layoutParams3.topMargin = hi.a(this.b.a, 8.0f) + this.c;
        layoutParams3.gravity = 53;
        frameLayout.addView(this.o, layoutParams3);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(872415231);
        this.p = gradientDrawable2;
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setShape(1);
        gradientDrawable3.setColor(872415231);
        this.q = gradientDrawable3;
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
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        this.r = gradientDrawable4;
        gradientDrawable4.setColor(this.t);
        float a6 = hi.a(this.b.a, 28.0f);
        this.r.setCornerRadii(new float[]{a6, a6, a6, a6, 0.0f, 0.0f, 0.0f, 0.0f});
        linearLayout.setBackground(this.r);
        linearLayout.setPadding(0, hi.a(this.b.a, 4.0f), 0, 0);
        frameLayout.setBackgroundColor(this.t);
        a(0);
        return frameLayout;
    }

    public final  void b(View view) {
        a(this.o);
    }

    public final uf c() {
        uf ufVar = new uf(this, this.a);
        ufVar.setOrientation(1);
        hi hiVar = this.b;
        int i = hiVar.b ? hi.e : -1;
        float a = hi.a(hiVar.a, 16.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(a);
        ufVar.setBackground(gradientDrawable);
        ufVar.setClipToOutline(true);
        hi hiVar2 = this.b;
        ufVar.addView(hiVar2.a(hiVar2.b("ic_telegram"), k7.a("settings_telegram"), 0, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                wf.this.h(view);
            }
        }));
        hi hiVar3 = this.b;
        ufVar.addView(hiVar3.a(hiVar3.b("ic_startup_faq"), k7.a("settings_faq"), 1, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                wf.this.i(view);
            }
        }));
        return ufVar;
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
        layoutParams.topMargin = hi.a(this.b.a, 8.0f) + this.c;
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
        linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(hi.a(this.b.a, 96.0f), hi.a(this.b.a, 96.0f)));
        TextView textView = new TextView(this.a);
        textView.setText("TikTok You");
        textView.setTextColor(-1);
        textView.setTextSize(2, 22.0f);
        textView.setTypeface(android.graphics.Typeface.create("sans-serif-medium", 1));
        textView.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = hi.a(this.b.a, 12.0f);
        linearLayout.addView(textView, layoutParams2);
        TextView textView2 = new TextView(this.a);
        textView2.setText(String.format(Locale.getDefault(), k7.a("settings_version_line"), Main.MOD_VERSION, String.valueOf(Main.versionCode)));
        textView2.setTextColor(-419430401);
        textView2.setTextSize(2, 14.0f);
        textView2.setGravity(17);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = hi.a(this.b.a, 4.0f);
        linearLayout.addView(textView2, layoutParams3);
        LinearLayout linearLayout2 = new LinearLayout(this.a);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setPadding(hi.a(this.b.a, 14.0f), hi.a(this.b.a, 10.0f), hi.a(this.b.a, 16.0f), hi.a(this.b.a, 10.0f));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(872415231);
        gradientDrawable.setCornerRadius(hi.a(this.b.a, 20.0f));
        linearLayout2.setBackground(gradientDrawable);
        linearLayout2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                wf.this.f(view);
            }
        });
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = hi.a(this.b.a, 16.0f);
        linearLayout.addView(linearLayout2, layoutParams4);
        ImageView imageView3 = new ImageView(this.a);
        imageView3.setImageBitmap(hi.a(this.b.a, "ic_refresh"));
        imageView3.setColorFilter(-1, PorterDuff.Mode.SRC_IN);
        imageView3.setPivotX(hi.a(this.b.a, 8.0f));
        imageView3.setPivotY(hi.a(this.b.a, 8.0f));
        linearLayout2.addView(imageView3, new LinearLayout.LayoutParams(hi.a(this.b.a, 16.0f), hi.a(this.b.a, 16.0f)));
        this.w = imageView3;
        TextView textView3 = new TextView(this.a);
        this.y = textView3;
        textView3.setText(k7.a("settings_check_updates"));
        this.y.setTextColor(-1);
        this.y.setTextSize(2, 14.0f);
        this.y.setTypeface(android.graphics.Typeface.create("sans-serif-medium", 0));
        this.y.setGravity(17);
        this.y.setMinWidth(Math.max((int) Math.ceil(r2.getPaint().measureText(k7.a("settings_check_updates"))), (int) Math.ceil(this.y.getPaint().measureText(k7.a("settings_check_updates_progress")))));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.leftMargin = hi.a(this.b.a, 8.0f);
        linearLayout2.addView(this.y, layoutParams5);
        this.B = linearLayout2;
        return linearLayout;
    }

    public final  void f(View view) {
        b();
    }

    public final LinearLayout g() {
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

    public final void h(View view) {
        a(qs.a.a().a("telegram", "https://t.me/tikyoutok"));
    }

    public final void i(View view) {
        a(qs.a.a().a("faq", "https://ttyou.app/kb"));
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

    public final  void m() {
        ImageView imageView = this.w;
        if (imageView != null) {
            imageView.setRotation(0.0f);
        }
    }

    public final void n() {
        this.h.g();
    }

    public final LinearLayout o() {
        LinearLayout c = this.b.c();
        c.setPadding(0, hi.a(this.b.a, 4.0f), 0, hi.a(this.b.a, 4.0f));
        hi hiVar = this.b;
        String a = k7.a("startup_auto_updates");
        String decrypt = "ic_download";
        boolean z = y5.a().F;
        final ac a2 = ac.a();
        Objects.requireNonNull(a2);
        c.addView(hiVar.a(a, decrypt, z, new gi() {
            @Override
            public final void a(boolean z2) {
                ac.this.c(z2);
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
                ac.this.i(z3);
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
                    wf.this.m();
                }
            }).start();
        }
    }

    public final uf r() {
        uf ufVar = new uf(this, this.a);
        ufVar.setOrientation(1);
        hi hiVar = this.b;
        int i = hiVar.b ? hi.e : -1;
        float a = hi.a(hiVar.a, 16.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(a);
        ufVar.setBackground(gradientDrawable);
        ufVar.setClipToOutline(true);
        hi hiVar2 = this.b;
        ufVar.addView(hiVar2.a(hiVar2.b("ic_ghost"), k7.a("ghost_mode"), 0, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                wf.this.e(view);
            }
        }));
        hi hiVar3 = this.b;
        ufVar.addView(hiVar3.a(hiVar3.b("ic_trash"), k7.a("deleted_messages"), 1, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                wf.this.g(view);
            }
        }));
        return ufVar;
    }

    public final FrameLayout s() {
        BitmapDrawable bitmapDrawable;
        FrameLayout frameLayout = new FrameLayout(this.a);
        hi hiVar = this.b;
        int i = hiVar.b ? hi.e : -1;
        float a = hi.a(hiVar.a, 16.0f);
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
        FrameLayout a3 = hiVar2.a(bitmapDrawable, k7.a("settings_support"), 2, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                wf.this.j(view);
            }
        });
        this.b.a(a3);
        a3.setMinimumHeight(hi.a(this.b.a, 52.0f));
        a3.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return wf.a(ln.this, view, motionEvent);
            }
        });
        frameLayout.addView(a3, new FrameLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = hi.a(this.b.a, 8.0f);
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
        ClipboardManager clipboardManager;
        Object objInvoke;
        String strTrim = null;
        try {
            e9 e9Var = l9.a;
            Class<?> cls = Class.forName("X.09UP");
            v9 v9Var = l9.b;
            Method methodA = v9Var.a(cls, new Class[0]);
            if (!Modifier.isStatic(methodA.getModifiers())) {
                Object obj = l9.a.a(cls).get(null);
                if (obj != null) {
                    objInvoke = v9Var.a(obj.getClass(), new Class[0]).invoke(obj, null);
                }
                if (TextUtils.isEmpty(strTrim)) {
                    Toast.makeText((Context) this.a, (CharSequence) k7.a("copy_uid_unavailable"), 0).show();
                    return;
                }
                clipboardManager = (ClipboardManager) this.a.getSystemService(ClipboardManager.class);
                if (clipboardManager == null) {
                    Toast.makeText((Context) this.a, (CharSequence) k7.a("copy_uid_failed"), 0).show();
                } else {
                    clipboardManager.setPrimaryClip(ClipData.newPlainText("uid", strTrim));
                    Toast.makeText((Context) this.a, (CharSequence) k7.a("copy_uid_copied"), 0).show();
                }
            }
            objInvoke = methodA.invoke(null, null);
            if (objInvoke != null) {
                if (Boolean.TRUE.equals(se.a(objInvoke.getClass(), "isLogin", new Class[0]).invoke(objInvoke, null))) {
                    Object objInvoke2 = se.a(objInvoke.getClass(), "getCurUserId", new Class[0]).invoke(objInvoke, null);
                    if (objInvoke2 instanceof String) {
                        String str = (String) objInvoke2;
                        if (!StringUtils.isBlank(str)) {
                            strTrim = str.trim();
                        }
                    }
                }
            }
        } catch (Throwable th) {
            String strDecrypt = "Failed to resolve current uid: %s";
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(strDecrypt), th);
        }
        if (TextUtils.isEmpty(strTrim)) {
            Toast.makeText((Context) this.a, (CharSequence) k7.a("copy_uid_unavailable"), 0).show();
            return;
        }
        clipboardManager = (ClipboardManager) this.a.getSystemService(ClipboardManager.class);
        if (clipboardManager == null) {
            Toast.makeText((Context) this.a, (CharSequence) k7.a("copy_uid_failed"), 0).show();
        } else {
            clipboardManager.setPrimaryClip(ClipData.newPlainText("uid", strTrim));
            Toast.makeText((Context) this.a, (CharSequence) k7.a("copy_uid_copied"), 0).show();
        }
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

    public final  void j(View view) {
        v1.b((Activity) this.a);
    }

    public final  void h() {
        a(this.l.getScrollY());
    }

    public final  void i() {
        this.a.startActivityForResult(new Intent((Context) this.a, (Class<?>) af.class), 1002);
    }

    public final void g(View view) {
        this.a.startActivity(new Intent((Context) this.a, (Class<?>) t5.class).putExtra("ttmod_section", "deleted_messages"));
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
        e.a.edit().putBoolean("rainbow_mode_enabled", z2).apply();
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

    public final  void a(View view) {
        this.a.finish();
    }

    public final LinearLayout a(LinearLayout linearLayout, LinearLayout linearLayout2) {
        LinearLayout linearLayout3 = new LinearLayout(this.a);
        linearLayout3.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = hi.a(this.b.a, 8.0f);
        linearLayout3.setLayoutParams(layoutParams);
        linearLayout3.addView(linearLayout, new LinearLayout.LayoutParams(0, hi.a(this.b.a, 91.0f), 1.0f));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, hi.a(this.b.a, 91.0f), 1.0f);
        layoutParams2.leftMargin = hi.a(this.b.a, 8.0f);
        linearLayout3.addView(linearLayout2, layoutParams2);
        return linearLayout3;
    }

    public final void e(View view) {
        this.a.startActivity(new Intent((Context) this.a, (Class<?>) t5.class).putExtra("ttmod_section", "ghost_mode"));
    }

    public final LinearLayout a(BitmapDrawable bitmapDrawable, String str, boolean z, final Runnable runnable, boolean z2) {
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(hi.a(this.b.a, 16.0f), hi.a(this.b.a, 16.0f), hi.a(this.b.a, 16.0f), hi.a(this.b.a, 14.0f));
        this.b.a(linearLayout, 16.0f);
        ImageView imageView = new ImageView(this.a);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        if (z2) {
            this.A = imageView;
            ac.a().getClass();
            this.A.setImageDrawable(we.a(this.a, ac.d(), hi.a(this.b.a, 20.0f)));
        } else if (bitmapDrawable != null) {
            imageView.setImageDrawable(bitmapDrawable);
            if (z) {
                imageView.setColorFilter(this.b.b ? -1 : Color.parseColor("#2A2A2A"), PorterDuff.Mode.SRC_IN);
            }
        }
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(hi.a(this.b.a, 20.0f), hi.a(this.b.a, 20.0f)));
        TextView textView = new TextView(this.a);
        textView.setText(str);
        textView.setTextSize(2, 16.0f);
        textView.setTypeface(android.graphics.Typeface.create("sans-serif-medium", 1));
        textView.setTextColor(this.b.e());
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = hi.a(this.b.a, 16.0f);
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
                    this.A.setImageDrawable(we.a(this.a, ac.d(), hi.a(this.b.a, 20.0f)));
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
        textView.setTypeface(android.graphics.Typeface.create("sans-serif", 1));
        textView.setTextColor(this.b.e());
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        textView.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, hi.a(this.b.a, 36.0f));
        layoutParams2.gravity = 49;
        layoutParams2.topMargin = hi.a(this.b.a, 8.0f) + this.c;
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
            float a = (1.0f - max) * hi.a(this.b.a, 28.0f);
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

    public final void a(String str) {
        try {
            this.a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Throwable th) {
        }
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
            float a = hi.a(this.b.a, 72.0f);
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
