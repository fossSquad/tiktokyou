package Z;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.chatroom.api.model.EnterChatParams;
import com.windukk.mod.Main;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.functions.Function2;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.ranges.RangesKt;
import ni.shikatu.kotlin.sequences.SequencesKt;

public final class vp {
    public final xs A;
    public final Runnable B;
    public final ViewGroup a;
    public final ur b;
    public final Object c;
    public final boolean d;
    public final fq e;
    public final gq f;
    public final vq g;
    public final FrameLayout h;
    public final Rect i;
    public final WeakHashMap j;
    public Aweme k;
    public wq l;
    public final ViewTreeObserver.OnPreDrawListener m;
    public final hq n;
    public final View o;
    public boolean p;
    public final TextView q;
    public final Runnable r;
    public final i8 s;
    public final j8 t;
    public final ImageView u;
    public final TextView v;
    public volatile long w;
    public boolean x;
    public final TextView y;
    public final LinearLayout z;

    public vp(ViewGroup viewGroup, ur urVar, Object obj, boolean z, fq fqVar, gq gqVar, hq hqVar, i8 i8Var, j8 j8Var) {
        Object obj2;
        this.a = viewGroup;
        this.b = urVar;
        this.c = obj;
        this.d = z;
        this.e = fqVar;
        this.f = gqVar;
        this.n = hqVar;
        this.s = i8Var;
        this.t = j8Var;
        this.g = new vq();
        this.h = new FrameLayout(viewGroup.getContext());
        this.i = new Rect();
        this.j = new WeakHashMap();
        this.m = new ViewTreeObserver.OnPreDrawListener() {
            @Override
            public final boolean onPreDraw() {
                return vp.d(vp.this);
            }
        };
        ImageView imageView = new ImageView(viewGroup.getContext());
        this.u = imageView;
        TextView textView = new TextView(viewGroup.getContext());
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setTypeface(fc.f());
        textView.setIncludeFontPadding(false);
        textView.setTextSize(16.0f);
        this.v = textView;
        TextView textView2 = new TextView(viewGroup.getContext());
        textView2.setGravity(17);
        textView2.setTextColor(-1711276033);
        textView2.setTypeface(fc.b());
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(14.0f);
        this.y = textView2;
        LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setPadding(Main.dp(24.0f), 0, Main.dp(24.0f), 0);
        linearLayout.setBackgroundColor(-16777216);
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(Main.dp(64.0f), Main.dp(64.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = Main.dp(12.0f);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(textView, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = Main.dp(8.0f);
        linearLayout.addView(textView2, layoutParams2);
        linearLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                vp.a(vp.this, view);
            }
        });
        this.z = linearLayout;
        xs xsVar = null;
        try {
            Result.Companion companion = Result.Companion;
            Object newInstance = Class.forName(com.windukk.mod.v0.T.b).getConstructor(Context.class, AttributeSet.class).newInstance(viewGroup.getContext(), null);
            obj2 = ResultCompat.constructor((View) newInstance);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj2);
        if (th2 != null) {
            g7.a(6, g7.a("DM loading indicator unavailable", new Object[0]), th2);
            obj2 = new ProgressBar(this.a.getContext());
        }
        View view = (View) obj2;
        view.setVisibility(8);
        view.setContentDescription(k7.a("dm_feed_loading"));
        this.o = view;
        TextView textView3 = new TextView(this.a.getContext());
        textView3.setVisibility(8);
        textView3.setTextSize(14.0f);
        textView3.setTextColor(-1);
        textView3.setPadding(Main.dp(18.0f), Main.dp(10.0f), Main.dp(18.0f), Main.dp(10.0f));
        float a = Main.dp(24.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-433575893);
        gradientDrawable.setCornerRadius(a);
        textView3.setBackground(gradientDrawable);
        textView3.setAccessibilityLiveRegion(1);
        this.q = textView3;
        this.r = new Runnable() {
            @Override
            public final void run() {
                vp.a(vp.this);
            }
        };
        if (this.d) {
            Context context = this.a.getContext();
            xsVar = new xs(context, new c3(this), new d3(this));
        }
        this.A = xsVar;
        this.h.addView(this.z, -1, -1);
        this.h.addView(view, new FrameLayout.LayoutParams(Main.dp(36.0f), Main.dp(36.0f), 17));
        FrameLayout frameLayout = this.h;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2, 81);
        layoutParams3.bottomMargin = Main.dp(150.0f);
        Unit unit2 = Unit.INSTANCE;
        frameLayout.addView(textView3, layoutParams3);
        if (xsVar != null) {
            this.h.addView(xsVar, new FrameLayout.LayoutParams(-1, Main.dp(56.0f), 48));
            this.h.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
                @Override
                public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    vp.a(vp.this, view2, i, i2, i3, i4, i5, i6, i7, i8);
                }
            });
        }
        this.a.addView(this.h, -1, -1);
        this.B = new Runnable() {
            @Override
            public final void run() {
                vp.f(vp.this);
            }
        };
    }

    public static final Unit a(Activity activity, Aweme aweme, wq wqVar) {
        vr vrVar = wqVar.a;
        SmartRouter.buildRoute(activity, "aweme://im/chat/room").withParam("key_enter_chat_params", new EnterChatParams(activity, vrVar.c() ? 3 : 1, vrVar.a)).open();
        return Unit.INSTANCE;
    }

    public static final boolean d(final vp vpVar) {
        final Aweme aweme = vpVar.k;
        if (aweme == null || !vpVar.a(aweme)) {
            return true;
        }
        if (vpVar.k != null) {
            vpVar.k = null;
            vpVar.h.getViewTreeObserver().removeOnPreDrawListener(vpVar.m);
        }
        vpVar.a(new Function2() {
            public final Object invoke(Object obj, Object obj2) {
                return vp.a(aweme, vpVar, (Aweme) obj, (wq) obj2);
            }
        });
        return true;
    }

    public static final void f(vp vpVar) {
        Object obj;
        if (!vpVar.x && vpVar.b.a && vpVar.b.c) {
            try {
                Result.Companion companion = Result.Companion;
                vpVar.n.invoke();
                obj = ResultCompat.constructor(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            Throwable th2 = ResultCompat.exceptionOrNull(obj);
            if (th2 != null) {
                g7.a(6, g7.a("DM append request failed", new Object[0]), th2);
            }
        }
    }

    public final void b() {
        final Activity activity = (Activity) f3.f.get();
        if (activity == null) {
            return;
        }
        a(new Function2() {
            public final Object invoke(Object obj, Object obj2) {
                return vp.a(activity, (Aweme) obj, (wq) obj2);
            }
        });
    }

    public final void c() {
        this.h.post(new Runnable() {
            @Override
            public final void run() {
                vp.e(vp.this);
            }
        });
    }

    public final void e() {
        int i = 8;
        if (!this.b.a || this.p || this.x) {
            this.g.a = null;
            if (this.k != null) {
                this.k = null;
                this.h.getViewTreeObserver().removeOnPreDrawListener(this.m);
            }
            this.l = null;
            this.q.removeCallbacks(this.r);
            this.q.animate().cancel();
            this.q.setVisibility(8);
        }
        if (this.p && this.b.a && !this.x) {
            i = 0;
        }
        if (this.o.getVisibility() != i) {
            this.o.setVisibility(i);
        }
    }

    public final void g() {
        this.h.removeCallbacks(this.B);
        this.h.postOnAnimation(this.B);
    }

    public static final void c(vp vpVar) {
        if (vpVar.x || !vpVar.b.a || vpVar.b.i == null) {
            return;
        }
        vpVar.a(true);
    }

    public static final void b(vp vpVar) {
        vpVar.q.setVisibility(8);
    }

    public static final View b(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    public final void b(final String str) {
        this.h.post(new Runnable() {
            @Override
            public final void run() {
                vp.a(vp.this, str);
            }
        });
    }

    public static final View c(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    public final void d() {
        Activity activity;
        if (this.p || this.x || !this.b.a || (activity = (Activity) f3.f.get()) == null) {
            return;
        }
        new ct(activity, this.b, new Function1() {
            public final Object invoke(Object obj) {
                return vp.a(vp.this, (Set) obj);
            }
        }).a();
    }

    public final void f() {
        a(new Function2() {
            public final Object invoke(Object obj, Object obj2) {
                return vp.a(vp.this, (Aweme) obj, (wq) obj2);
            }
        });
    }

    public static final Unit a(Aweme aweme, vp vpVar, Aweme aweme2, wq wqVar) {
        if (aweme2 == aweme && wqVar.b && vpVar.a(aweme)) {
            vpVar.l = wqVar;
            vpVar.b.a(aweme, wqVar.a.d);
        }
        return Unit.INSTANCE;
    }

    public static final void a(final vp vpVar) {
        vpVar.q.animate().alpha(0.0f).translationY(Main.dp(6.0f)).setDuration(160L).withEndAction(new Runnable() {
            @Override
            public final void run() {
                vp.b(vp.this);
            }
        }).start();
    }

    public static final void e(vp vpVar) {
        if (vpVar.x || !vpVar.b.a) {
            return;
        }
        vpVar.a(false);
    }

    public static final void a(vp vpVar, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        vpVar.h.getLocationInWindow(new int[2]);
        vpVar.A.setTranslationY(RangesKt.coerceAtLeast((vpVar.a.getRootWindowInsets() != null ? r2.getSystemWindowInsetTop() : 0) - r1[1], 0));
    }

    public final boolean a(View view) {
        if (!this.x && this.b.a && !this.b.c && this.z.getVisibility() == 8 && this.h.isShown() && this.h.hasWindowFocus()) {
            Iterator it = SequencesKt.generateSequence(view, new Function1() {
                public final Object invoke(Object obj) {
                    return vp.b((View) obj);
                }
            }).iterator();
            while (it.hasNext()) {
                if (((View) it.next()) == this.a) {
                    Aweme aweme = (Aweme) this.s.invoke();
                    if (aweme == null || !this.b.a(aweme)) {
                        return false;
                    }
                    this.q.removeCallbacks(this.r);
                    this.q.animate().cancel();
                    if (this.q.getVisibility() != 0) {
                        this.q.setAlpha(0.0f);
                        this.q.setTranslationY(Main.dp(10.0f));
                        this.q.setVisibility(0);
                        this.q.setText(k7.a("dm_feed_end"));
                    }
                    this.q.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).start();
                    this.q.postDelayed(this.r, 1500L);
                    return true;
                }
            }
        }
        return false;
    }

    public static final void a(vp vpVar, String str) {
        String str2;
        String str3;
        if (vpVar.x) {
            return;
        }
        vpVar.p = Intrinsics.areEqual(str, "dm_feed_loading");
        vpVar.e();
        int i = 8;
        vpVar.z.setVisibility(str == null ? 8 : 0);
        vpVar.z.setEnabled(!vpVar.p);
        if (str == null) {
            vpVar.f();
        } else {
            xs xsVar = vpVar.A;
            if (xsVar != null) {
                xsVar.a(null);
            }
            int i2 = vpVar.p ? 8 : 0;
            vpVar.u.setVisibility(i2);
            vpVar.v.setVisibility(i2);
            TextView textView = vpVar.y;
            if (!vpVar.p && !Intrinsics.areEqual(str, "dm_feed_login")) {
                i = 0;
            }
            textView.setVisibility(i);
            if (!vpVar.p) {
                vpVar.u.setImageBitmap(hi.a(vpVar.a.getContext(), (Intrinsics.areEqual(str, "dm_feed_error") ? "dm_feed/error" : "dm_feed/empty")));
                vpVar.v.setText(k7.a(str));
                if (vpVar.y.getVisibility() == 0) {
                    vpVar.y.setText(k7.a(str + "_hint"));
                }
            }
        }
        xs xsVar2 = vpVar.A;
        if (xsVar2 != null) {
            ur urVar = vpVar.b;
            boolean z = vpVar.p;
            TextView textView2 = xsVar2.b;
            textView2.setText(ys.a(urVar, textView2, true));
            xsVar2.b.setEnabled(!z);
        }
        if (vpVar.d || !vpVar.b.a) {
            return;
        }
        vpVar.e.invoke();
    }

    public static final Unit a(vp vpVar, Set set) {
        if (!vpVar.x && vpVar.b.a && !Intrinsics.areEqual(set, vpVar.b.d)) {
            ur urVar = vpVar.b;
            urVar.getClass();
            urVar.d = set;
            vpVar.a(true);
        }
        return Unit.INSTANCE;
    }

    public final void a() {
        this.h.post(new Runnable() {
            @Override
            public final void run() {
                vp.c(vp.this);
            }
        });
    }

    public static final void a(vp vpVar, View view) {
        vpVar.a(true);
    }

    public final void a(boolean z) {
        Object obj;
        this.h.removeCallbacks(this.B);
        ur urVar = this.b;
        urVar.p = null;
        urVar.c = false;
        urVar.i = null;
        if (z) {
            b("dm_feed_loading");
        }
        try {
            Result.Companion companion = Result.Companion;
            this.f.invoke();
            obj = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("DM feed refresh failed", new Object[0]), th2);
            ur urVar2 = this.b;
            urVar2.i = null;
            urVar2.a("dm_feed_error");
        }
    }

    public final void a(Aweme aweme, View view, mq mqVar) {
        if (this.x || !this.b.a(aweme)) {
            return;
        }
        this.j.put(view, new up(aweme, mqVar));
        f();
    }

    public final boolean a(com.ss.android.ugc.aweme.feed.model.Aweme r7) {

        throw new UnsupportedOperationException("Method not decompiled: Z.vp.a(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public static final Unit a(vp vpVar, Aweme aweme, wq wqVar) {
        xs xsVar = vpVar.A;
        if (xsVar != null) {
            xsVar.a((pr) vpVar.b.e.get(wqVar.a.b()));
        }
        return Unit.INSTANCE;
    }

    public final void a(final String str) {
        a(new Function2() {
            public final Object invoke(Object obj, Object obj2) {
                return vp.a(str, this, (Aweme) obj, (wq) obj2);
            }
        });
    }

    public static final Unit a(String str, vp vpVar, Aweme aweme, wq wqVar) {
        wqVar.getClass();
        if (!wqVar.b && Intrinsics.areEqual(str, wqVar.a.d)) {
            xs xsVar = vpVar.A;
            if (xsVar != null) {
                xsVar.a((pr) vpVar.b.e.get(wqVar.a.b()));
            }
            vpVar.b.a(aweme, str);
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public final void a(final long j, final String str) {
        long uptimeMillis = SystemClock.uptimeMillis();
        if (uptimeMillis - this.w < 300) {
            return;
        }
        this.w = uptimeMillis;
        a(new Function2() {
            public final Object invoke(Object obj, Object obj2) {
                return vp.a(str, this, j, (Aweme) obj, (wq) obj2);
            }
        });
    }

    public static final Unit a(String str, vp vpVar, long j, Aweme aweme, wq wqVar) {
        wqVar.getClass();
        if (!wqVar.b && Intrinsics.areEqual(str, wqVar.a.d)) {
            vq vqVar = vpVar.g;
            vr vrVar = wqVar.a;
            vqVar.getClass();
            boolean z = false;
            if (Intrinsics.areEqual(str, vrVar.d) && j >= 0) {
                if (vqVar.a == vrVar && j > vqVar.b) {
                    z = true;
                }
                vqVar.a = vrVar;
                vqVar.b = j;
            }
            if (z) {
                xs xsVar = vpVar.A;
                if (xsVar != null) {
                    xsVar.a((pr) vpVar.b.e.get(wqVar.a.b()));
                }
                vpVar.b.a(aweme, str);
            }
        }
        return Unit.INSTANCE;
    }

    public final void a(final Function2 function2) {
        this.h.postOnAnimation(new Runnable() {
            @Override
            public final void run() {
                vp.a(vp.this, function2);
            }
        });
    }

    public static final void a(vp vpVar, Function2 function2) {
        Object obj;
        Aweme aweme;
        wq wqVar;
        if (!vpVar.x && vpVar.b.a && vpVar.h.isShown() && vpVar.h.hasWindowFocus() && vpVar.h.getWindowVisibility() == 0 && vpVar.z.getVisibility() != 0 && vpVar.h.getGlobalVisibleRect(vpVar.i) && vpVar.i.width() >= vpVar.h.getWidth() * 0.9f && vpVar.i.height() >= vpVar.h.getHeight() / 2) {
            try {
                Result.Companion companion = Result.Companion;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            if (((Boolean) vpVar.t.invoke()).booleanValue() && (aweme = (Aweme) vpVar.s.invoke()) != null) {
                ur urVar = vpVar.b;
                urVar.getClass();
                synchronized (urVar.k) {
                    wqVar = (wq) urVar.k.get(aweme);
                }
                if (wqVar == null) {
                    return;
                }
                Aweme aweme2 = vpVar.k;
                if (aweme2 != aweme && aweme2 != null) {
                    vpVar.k = null;
                    vpVar.h.getViewTreeObserver().removeOnPreDrawListener(vpVar.m);
                }
                function2.invoke(aweme, wqVar);
                if (wqVar.b && vpVar.l != wqVar && vpVar.k == null) {
                    vpVar.k = aweme;
                    vpVar.h.getViewTreeObserver().addOnPreDrawListener(vpVar.m);
                    vpVar.h.invalidate();
                }
                obj = ResultCompat.constructor(Unit.INSTANCE);
                Throwable th2 = ResultCompat.exceptionOrNull(obj);
                if (th2 != null) {
                    g7.a(6, g7.a("DM visible page check failed", new Object[0]), th2);
                }
            }
        }
    }
}
