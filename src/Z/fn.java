package Z;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ProgressBar;
import android.widget.Space;
import android.widget.TextView;
import android.widget.Toast;
import com.windukk.mod.Main;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import ni.shikatu.kotlin.Lazy;
import ni.shikatu.kotlin.LazyKt;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.functions.Function3;
import ni.shikatu.kotlin.jvm.internal.Ref;
import ni.shikatu.kotlin.ranges.RangesKt;
import ni.shikatu.kotlin.sequences.SequencesKt;
import ni.shikatu.kotlin.text.StringsKt;

import android.view.WindowInsets;
import ni.shikatu.kotlin.math.MathKt;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class fn {
    public final bn A;
    public final HashSet B;
    public boolean C;
    public boolean D;
    public boolean E;
    public String F;
    public boolean G;
    public final Drawable.ConstantState H;
    public final Drawable.ConstantState I;
    public final di J;
    public final tn K;
    public int L;
    public int M;
    public boolean N;
    public boolean O;
    public ValueAnimator P;
    public final float Q;
    public final Lazy R;
    public final Runnable S;
    public final Activity a;
    public final ym b;
    public final Function1 c;
    public final Function0 d;
    public final Function3 e;
    public final Function1 f;
    public final fc g;
    public final DateFormat h;
    public final String i;
    public final int j;
    public final Configuration k;
    public final int l;
    public final int m;
    public final TextView n;
    public final ProgressBar o;
    public final LinearLayout p;
    public final int q;
    public final int r;
    public final TextView s;
    public final LinearLayout t;
    public final Typeface u;
    public final Drawable.ConstantState v;
    public final TextView w;
    public final View x;
    public final ArrayList y;
    public final HashMap z;

    public fn(Activity activity, ym ymVar, final Function0 function0, Function1 function1, Function0 function02, Function3 function3, Function1 function12) {
        Object obj;
        this.a = activity;
        this.b = ymVar;
        this.c = function1;
        this.d = function02;
        this.e = function3;
        this.f = function12;
        fc fcVar = new fc(activity);
        fcVar.x = new Runnable() {
            @Override
            public final void run() {
                fn.a(function0);
            }
        };
        this.g = fcVar;
        this.h = DateFormat.getDateInstance(2);
        this.i = a(ymVar.c, new Object[0]);
        this.j = -185258;
        boolean z = fcVar.d;
        this.q = z ? -13224394 : -1381654;
        this.r = z ? -1973791 : -13487566;
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor(new Typeface.Builder(activity.getAssets(), "aweme_info/Inter.ttf").setFontVariationSettings("'wght' 600").build());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Typeface typeface = (Typeface) (ResultCompat.isFailure(obj) ? null : obj);
        typeface = typeface == null ? fc.f() : typeface;
        this.u = typeface;
        Configuration configuration = this.a.getResources().getConfiguration();
        this.k = configuration;
        int coerceIn = RangesKt.coerceIn(configuration.screenWidthDp / 124, 3, 6);
        this.l = coerceIn;
        this.g.getClass();
        int a = Main.dp(2.0f);
        this.m = a;
        BitmapDrawable a2 = this.g.a("profile_cleanup/circle");
        this.v = a2 != null ? a2.getConstantState() : null;
        BitmapDrawable a3 = this.g.a("profile_cleanup/checked");
        this.H = a3 != null ? a3.getConstantState() : null;
        BitmapDrawable a4 = this.g.a("profile_cleanup/play");
        this.I = a4 != null ? a4.getConstantState() : null;
        fc fcVar2 = this.g;
        TextView a5 = fcVar2.a(14.0f, false, fcVar2.h);
        a5.setText(a("profile_cleanup_loading", new Object[0]));
        a5.setAccessibilityLiveRegion(1);
        this.n = a5;
        ProgressBar progressBar = new ProgressBar(this.a);
        progressBar.setIndeterminateTintList(ColorStateList.valueOf(this.j));
        this.o = progressBar;
        LinearLayout e = this.g.e();
        this.g.getClass();
        e.setMinimumHeight(Main.dp(68.0f));
        this.g.getClass();
        int a6 = Main.dp(20.0f);
        this.g.getClass();
        e.addView(progressBar, new LinearLayout.LayoutParams(a6, Main.dp(20.0f)));
        this.g.getClass();
        e.addView(a5, fc.h());
        this.p = e;
        TextView a7 = a("trash");
        a7.setText(a("profile_cleanup_delete", new Object[0]));
        TextView a8 = a("select_all");
        a8.setFocusable(true);
        a8.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                fn.c(fn.this, view);
            }
        });
        this.s = a8;
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setGravity(16);
        linearLayout.addView(a7);
        Space space = new Space(this.a);
        this.g.getClass();
        linearLayout.addView(space, fc.h());
        linearLayout.addView(a8);
        this.t = linearLayout;
        di diVar = new di(this.a);
        diVar.setNumColumns(coerceIn);
        diVar.setHorizontalSpacing(a);
        diVar.setVerticalSpacing(a);
        diVar.setPadding(0, 0, 0, 0);
        diVar.setStretchMode(2);
        diVar.setGravity(8388611);
        diVar.setVerticalScrollBarEnabled(false);
        diVar.setNestedScrollingEnabled(true);
        diVar.setOverScrollMode(2);
        diVar.setSelector(new ColorDrawable(0));
        diVar.setVisibility(8);
        this.J = diVar;
        tn tnVar = new tn(this, this.a);
        this.g.getClass();
        float a9 = Main.dp(12.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        gradientDrawable.setCornerRadius(a9);
        tnVar.setBackground(gradientDrawable);
        tnVar.setClipToOutline(true);
        tnVar.addView(diVar, new FrameLayout.LayoutParams(-1, -1));
        tnVar.addView(e, new FrameLayout.LayoutParams(-1, -2, 17));
        this.K = tnVar;
        this.y = new ArrayList();
        this.z = new HashMap();
        bn bnVar = new bn(this);
        this.A = bnVar;
        this.B = new HashSet();
        this.D = true;
        this.Q = ViewConfiguration.get(this.a).getScaledMinimumFlingVelocity() * 4.0f;
        this.R = LazyKt.lazy(new Function0() {
            public final Object invoke() {
                return fn.c(fn.this);
            }
        });
        this.S = new Runnable() {
            @Override
            public final void run() {
                fn.b(fn.this);
            }
        };
        fc fcVar3 = this.g;
        fcVar3.A = new l1(this);
        LinearLayout linearLayout2 = fcVar3.c;
        int a10 = Main.dp(8.0f);
        this.g.getClass();
        int a11 = Main.dp(12.0f);
        this.g.getClass();
        int a12 = Main.dp(8.0f);
        this.g.getClass();
        linearLayout2.setPadding(a10, a11, a12, Main.dp(24.0f));
        View childAt = this.g.c.getChildAt(0);
        fc fcVar4 = this.g;
        int i = fcVar4.d ? -11053225 : fcVar4.l;
        float a13 = Main.dp(2.0f);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(i);
        gradientDrawable2.setCornerRadius(a13);
        childAt.setBackground(gradientDrawable2);
        this.g.b((CharSequence) a(this.b.b, new Object[0]));
        LinearLayout a14 = this.g.a();
        a14.setShowDividers(0);
        this.g.getClass();
        a14.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        this.g.getClass();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        this.g.getClass();
        layoutParams.topMargin = Main.dp(10.0f);
        Unit unit = Unit.INSTANCE;
        a14.addView(tnVar, layoutParams);
        TextView a15 = this.g.a(this.i, new Runnable() {
            @Override
            public final void run() {
                fn.a(fn.this);
            }
        });
        this.w = a15;
        a15.setTypeface(typeface);
        int i2 = this.j;
        ColorStateList valueOf = ColorStateList.valueOf(872415231);
        this.g.getClass();
        float a16 = Main.dp(68.0f);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(i2);
        gradientDrawable3.setCornerRadius(a16);
        a15.setBackground(new RippleDrawable(valueOf, gradientDrawable3, null));
        a15.setAccessibilityLiveRegion(1);
        TextView textView = this.g.q;
        textView.setTypeface(typeface);
        this.g.getClass();
        textView.setMinHeight(Main.dp(20.0f));
        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
        this.g.getClass();
        ((LinearLayout.LayoutParams) layoutParams2).topMargin = Main.dp(12.0f);
        ViewGroup.LayoutParams layoutParams3 = this.g.a().getLayoutParams();
        this.g.getClass();
        ((LinearLayout.LayoutParams) layoutParams3).topMargin = Main.dp(6.0f);
        Object parent = a15.getParent();
        View view = (View) parent;
        this.x = view;
        ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
        LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) layoutParams4;
        this.g.getClass();
        layoutParams5.topMargin = Main.dp(16.0f);
        if (!this.g.d) {
            layoutParams5.setMarginStart(Main.dp(8.0f));
            this.g.getClass();
            layoutParams5.setMarginEnd(Main.dp(8.0f));
        }
        view.setVisibility(8);
        this.g.c.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public final void onLayoutChange(View view2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                fn.a(fn.this, view2, i3, i4, i5, i6, i7, i8, i9, i10);
            }
        });
        this.g.c.setAccessibilityDelegate(new a9(this));
        diVar.setAdapter((ListAdapter) bnVar);
        diVar.setOnScrollListener(new rg(this));
    }

    public static final boolean a(fn fnVar, tm tmVar) {
        String str = tmVar.a;
        return fnVar.B.contains(str) ^ fnVar.C;
    }

    public static final void b(fn fnVar) {
        if (fnVar.J.getChildCount() <= 0 || fnVar.J.getLastVisiblePosition() + 1 < fnVar.y.size() - (fnVar.l * 2)) {
            return;
        }
        fnVar.a(false);
    }

    public static final TextView c(fn fnVar) {
        TextView e = fnVar.e();
        e.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return e;
    }

    public final void d() {
        String a;
        String str;
        String str2;
        String a2;
        int size = this.C ? this.y.size() - this.B.size() : this.B.size();
        boolean z = false;
        if (this.D && this.C && !this.B.isEmpty()) {
            a = a("profile_cleanup_all_except", Integer.valueOf(this.B.size()));
        } else {
            boolean z2 = this.D;
            if (z2 && this.C) {
                a = a("profile_cleanup_all_selected", new Object[0]);
            } else if (z2) {
                a = a("profile_cleanup_selection_loaded", Integer.valueOf(size), Integer.valueOf(this.y.size()));
            } else {
                a = a("profile_cleanup_selection", Integer.valueOf(size), Integer.valueOf(this.y.size()));
            }
        }
        boolean z3 = this.C || (!this.D && size == this.y.size());
        TextView textView = this.s;
        textView.setText(a((z3 ? "profile_cleanup_clear_selection" : "profile_cleanup_select_all"), new Object[0]));
        this.s.setEnabled((this.y.isEmpty() || this.G) ? false : true);
        TextView textView2 = this.w;
        if (this.D && this.C) {
            a2 = a("profile_cleanup_action_selection", this.i, a);
        } else if (size == 0) {
            a2 = this.i;
        } else {
            ym ymVar = this.b;
            ym ymVar2 = ym.d;
            if (ymVar == ymVar2 && size == 1) {
                a2 = a("profile_cleanup_delete_one", new Object[0]);
            } else if (ymVar == ymVar2) {
                a2 = a("profile_cleanup_delete_count", Integer.valueOf(size));
            } else {
                a2 = a("profile_cleanup_action_count", this.i, Integer.valueOf(size));
            }
        }
        textView2.setText(a2);
        TextView textView3 = this.w;
        textView3.setContentDescription((this.D && this.C) ? textView3.getText() : ((Object) textView3.getText()) + ". " + a);
        TextView textView4 = this.w;
        if (!this.E && !this.G && (size > 0 || (this.C && this.D))) {
            z = true;
        }
        fc.a(textView4, z);
    }

    public final TextView e() {
        fc fcVar = this.g;
        TextView a = fcVar.a(13.0f, true, fcVar.h);
        a.setGravity(17);
        this.g.getClass();
        a.setMinHeight(Main.dp(32.0f));
        a.setMaxLines(2);
        this.g.getClass();
        int a2 = Main.dp(8.0f);
        this.g.getClass();
        int a3 = Main.dp(6.0f);
        this.g.getClass();
        int a4 = Main.dp(8.0f);
        this.g.getClass();
        a.setPadding(a2, a3, a4, Main.dp(6.0f));
        a.setEllipsize(TextUtils.TruncateAt.END);
        a.setAccessibilityLiveRegion(1);
        return a;
    }

    public final String f() {
        String str = this.F;
        if (str != null) {
            String str2 = a("profile_cleanup_retry", new Object[0]) + "\n" + str;
            if (str2 != null) {
                return str2;
            }
        }
        return a("profile_cleanup_load_more", new Object[0]);
    }

    public final void g() {
        int iA;
        int iA2;
        int paddingBottom;
        if (this.y.isEmpty()) {
            return;
        }
        LinearLayout linearLayout = this.g.c;
        int width = linearLayout.getWidth();
        Integer numValueOf = Integer.valueOf(width);
        if (width <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iA = numValueOf.intValue();
        } else {
            fc fcVar = this.g;
            float f = this.k.screenWidthDp;
            fcVar.getClass();
            iA = Main.dp(f);
        }
        int paddingLeft = (iA - linearLayout.getPaddingLeft()) - linearLayout.getPaddingRight();
        int i = this.l;
        int i2 = (i - 1) * this.m;
        int i3 = (paddingLeft - i2) / i;
        int i4 = paddingLeft - ((i * i3) + i2);
        ViewGroup.LayoutParams layoutParams = this.K.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        if (layoutParams2.getMarginEnd() != i4) {
            layoutParams2.setMarginEnd(i4);
            this.K.setLayoutParams(layoutParams2);
        }
        Object parent = linearLayout.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            int height = view.getHeight();
            Integer numValueOf2 = height > 0 ? Integer.valueOf(height) : null;
            if (numValueOf2 != null) {
                iA2 = numValueOf2.intValue();
            } else {
                fc fcVar2 = this.g;
                float f2 = this.k.screenHeightDp;
                fcVar2.getClass();
                iA2 = Main.dp(f2);
            }
        } else {
            fc fcVar3 = this.g;
            float f3 = this.k.screenHeightDp;
            fcVar3.getClass();
            iA2 = Main.dp(f3);
        }
        WindowInsets rootWindowInsets = linearLayout.getRootWindowInsets();
        int systemWindowInsetTop = rootWindowInsets != null ? rootWindowInsets.getSystemWindowInsetTop() : 0;
        if (this.x.getHeight() <= 0 || this.K.getHeight() <= 0) {
            this.g.getClass();
            paddingBottom = linearLayout.getPaddingBottom() + Main.dp(172.0f);
        } else {
            paddingBottom = linearLayout.getHeight() - this.K.getHeight();
        }
        this.g.getClass();
        int iMax = (iA2 - Math.max(Main.dp(64.0f), systemWindowInsetTop)) - paddingBottom;
        this.g.getClass();
        int iCoerceAtLeast = RangesKt.coerceAtLeast(iMax, Main.dp(48.0f));
        int size = this.y.size();
        int i5 = this.l;
        int i6 = ((size + i5) - 1) / i5;
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(MathKt.roundToInt((i3 * 4.0f) / 3.0f), 1);
        int i7 = this.m;
        int measuredHeight = ((iCoerceAtLeast2 + i7) * i6) - i7;
        if (!this.y.isEmpty() && (this.E || this.F != null)) {
            int i8 = measuredHeight + this.m;
            TextView textView = (TextView) this.R.getValue();
            String strF = f();
            if (!TextUtils.equals(textView.getText(), strF)) {
                textView.setText(strF);
            }
            textView.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), 0);
            measuredHeight = i8 + textView.getMeasuredHeight();
        }
        int iMin = Math.min(measuredHeight, iCoerceAtLeast);
        this.g.getClass();
        int iMin2 = Math.min(iMin, Main.dp(204.0f));
        if (iMin == this.M && iMin2 == this.L) {
            return;
        }
        this.L = iMin2;
        this.M = iMin;
        int i9 = this.N ? iMin : iMin2;
        if (this.O) {
            a(RangesKt.coerceIn(this.K.getLayoutParams().height, iMin2, iMin), false);
        } else if (this.P != null) {
            a(i9);
        } else {
            a(i9, false);
        }
    }

    public final void b() {
        ValueAnimator valueAnimator = this.P;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.P = null;
    }

    public static String a(tm tmVar) {
        String str = tmVar.c;
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                return "@" + str;
            }
        }
        return null;
    }

    public final void c() {
        String str = this.F;
        String str2 = str != null ? str + "\n" + a("profile_cleanup_retry", new Object[0]) : null;
        boolean isEmpty = this.y.isEmpty();
        this.A.notifyDataSetChanged();
        this.p.setVisibility(!isEmpty ? 8 : 0);
        this.J.setVisibility(!isEmpty ? 0 : 8);
        this.t.setVisibility(!isEmpty ? 0 : 8);
        this.x.setVisibility(!isEmpty ? 0 : 8);
        this.o.setVisibility(this.E ? 0 : 8);
        TextView textView = this.n;
        if (str2 == null) {
            str2 = this.E ? a("profile_cleanup_loading", new Object[0]) : a("profile_cleanup_empty", new Object[0]);
        }
        textView.setText(str2);
        View.OnClickListener onClickListener = str != null ? new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                fn.b(fnVar, view);
            }
        } : null;
        this.p.setOnClickListener(onClickListener);
        this.p.setClickable(onClickListener != null);
        g();
    }

    public static final void b(fn fnVar, View view) {
        fnVar.a(true);
    }

    public static final void a(Function0 function0) {
        function0.invoke();
    }

    public static final void b(fn fnVar, List list) {
        fnVar.f.invoke(list);
    }

    public static final void a(fn fnVar) {
        fnVar.a();
    }

    public static final void a(fn fnVar, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        fnVar.g();
    }

    public final void a(boolean z) {
        if (!this.g.j() || !this.D || this.E || this.G) {
            return;
        }
        if (z || this.F == null) {
            this.E = true;
            this.F = null;
            c();
            d();
            this.d.invoke();
        }
    }

    public final void a(List list, boolean z) {
        this.D = z;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            tm tmVar = (tm) it.next();
            Integer num = (Integer) this.z.putIfAbsent(tmVar.a, Integer.valueOf(this.y.size()));
            if (num == null) {
                this.y.add(tmVar);
            } else if (tmVar.e && !((tm) this.y.get(num.intValue())).e) {
                this.y.set(num.intValue(), tmVar);
            }
        }
        this.E = false;
        c();
        d();
    }

    public static final void c(fn fnVar, View view) {
        fnVar.C = !fnVar.C && (fnVar.D || fnVar.B.size() != fnVar.y.size());
        fnVar.B.clear();
        int childCount = fnVar.J.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = fnVar.J.getChildAt(i);
            an anVar = childAt instanceof an ? (an) childAt : null;
            if (anVar != null) {
                anVar.a(fnVar.C);
            }
        }
        fnVar.d();
    }

    public static final int a(fn fnVar, int i) {
        if (i == 0 || !fnVar.O || !fnVar.g.j() || fnVar.M == fnVar.L) {
            return 0;
        }
        int i2 = fnVar.K.getLayoutParams().height;
        int coerceIn = RangesKt.coerceIn(i + i2, fnVar.L, fnVar.M);
        fnVar.a(coerceIn, true);
        return coerceIn - i2;
    }

    public static final void a(fn fnVar, float f) {
        if (fnVar.O) {
            boolean z = false;
            fnVar.O = false;
            if (!fnVar.g.j() || fnVar.M == fnVar.L) {
                return;
            }
            int i = fnVar.K.getLayoutParams().height;
            if (i > fnVar.L && (i >= fnVar.M || (Math.abs(f) < fnVar.Q ? i - fnVar.L >= fnVar.M - i : f > 0.0f))) {
                z = true;
            }
            fnVar.N = z;
            fnVar.a(z ? fnVar.M : fnVar.L);
        }
    }

    public final void a(int i) {
        b();
        int i2 = this.K.getLayoutParams().height;
        if (i2 == i) {
            return;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(i2, i);
        ofInt.setDuration(RangesKt.coerceIn((Math.abs(i - i2) * 260) / RangesKt.coerceAtLeast(this.M - this.L, 1), 120L, 260L));
        ofInt.setInterpolator(new DecelerateInterpolator());
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                fn.a(fnVar, valueAnimator);
            }
        });
        ofInt.addListener(new tg(this));
        this.P = ofInt;
        ofInt.start();
    }

    public static final void a(fn fnVar, ValueAnimator valueAnimator) {
        Object animatedValue = valueAnimator.getAnimatedValue();
        fnVar.a(((Integer) animatedValue).intValue(), false);
    }

    public final void a(int i, boolean z) {
        ViewGroup.LayoutParams layoutParams = this.K.getLayoutParams();
        int i2 = layoutParams.height;
        if (i2 == i) {
            return;
        }
        layoutParams.height = i;
        this.K.setLayoutParams(layoutParams);
        if (z) {
            this.g.c.offsetTopAndBottom(i2 - i);
        }
    }

    public final void a() {
        if (this.w.isEnabled()) {
            this.G = true;
            d();
            List list = SequencesKt.toList(SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(this.y), new Function1() {
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(fn.a(fnVar, (tm) obj));
                }
            }), en.a));
            if (this.C && this.D) {
                this.e.invoke(list, CollectionsKt.toSet(this.B), new dn(this));
            } else {
                a(list);
            }
        }
    }

    public final void a(final List list) {
        String decrypt;
        if (list != null && !list.isEmpty() && this.g.j()) {
            int ordinal = this.b.ordinal();
            if (ordinal == 0) {
                decrypt = "profile_cleanup_confirm_delete";
            } else if (ordinal != 3) {
                decrypt = "profile_cleanup_confirm";
            } else {
                decrypt = "profile_cleanup_confirm_unfavorite";
            }
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            long size = ((list.size() - 1) * 1000) / 1000;
            StringBuilder sb = new StringBuilder();
            sb.append(a(decrypt, Integer.valueOf(list.size())));
            if (size >= 60) {
                sb.append('\n');
                String decrypt2 = "profile_cleanup_min_duration";
                String formatElapsedTime = DateUtils.formatElapsedTime(size);
                sb.append(a(decrypt2, formatElapsedTime));
            }
            final fc a = new fc(this.a).b((CharSequence) this.i).a((CharSequence) sb.toString());
            a.x = new Runnable() {
                @Override
                public final void run() {
                    fn.a(booleanRef, this);
                }
            };
            a.a(this.i, new Runnable() {
                @Override
                public final void run() {
                    fn.a(booleanRef, a, this, list);
                }
            });
            a.d(a("filter_cancel", new Object[0]), null);
            if (a.g()) {
                return;
            }
            this.G = false;
            d();
            return;
        }
        this.G = false;
        d();
        if (list == null || !list.isEmpty()) {
            return;
        }
        Toast.makeText(this.a, a("profile_cleanup_nothing_selected", new Object[0]), 0).show();
    }

    public static final void a(Ref.BooleanRef booleanRef, fn fnVar) {
        if (booleanRef.element) {
            return;
        }
        fnVar.G = false;
        fnVar.d();
    }

    public static final void a(Ref.BooleanRef booleanRef, fc fcVar, final fn fnVar, final List list) {
        if (booleanRef.element) {
            return;
        }
        booleanRef.element = true;
        fcVar.c(new Runnable() {
            @Override
            public final void run() {
                fn.a(fnVar, list);
            }
        });
    }

    public static final void a(final fn fnVar, final List list) {
        fnVar.g.c(new Runnable() {
            @Override
            public final void run() {
                fn.b(fnVar, list);
            }
        });
    }

    public final TextView a(String str) {
        TextView a = this.g.a(12.0f, true, this.r);
        a.setTypeface(this.u);
        a.setGravity(17);
        a.setMaxLines(1);
        a.setEllipsize(TextUtils.TruncateAt.END);
        this.g.getClass();
        a.setMinHeight(Main.dp(44.0f));
        this.g.getClass();
        a.setMaxWidth(Main.dp((this.k.screenWidthDp - 24) * 0.5f));
        int i = this.q;
        ColorStateList valueOf = ColorStateList.valueOf(this.g.m);
        this.g.getClass();
        float a2 = Main.dp(12.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(a2);
        RippleDrawable rippleDrawable = new RippleDrawable(valueOf, gradientDrawable, null);
        this.g.getClass();
        int a3 = Main.dp(6.0f);
        this.g.getClass();
        a.setBackground(new InsetDrawable((Drawable) rippleDrawable, 0, a3, 0, Main.dp(6.0f)));
        this.g.getClass();
        int a4 = Main.dp(8.0f);
        this.g.getClass();
        int a5 = Main.dp(6.0f);
        this.g.getClass();
        int a6 = Main.dp(8.0f);
        this.g.getClass();
        a.setPaddingRelative(a4, a5, a6, Main.dp(6.0f));
        this.g.getClass();
        a.setCompoundDrawablePadding(Main.dp(4.0f));
        this.g.getClass();
        int a7 = Main.dp(16.0f);
        BitmapDrawable a8 = this.g.a(dm.a("pOpqr8+ewWAdcB5JdHdCOZrFZKO0xtCBprs+o2ysaXvlw9cJH0yRVs633zCeOHML", "QwAc0IcUxK5DQAmf", "aes", new StringBuilder(), str));
        if (a8 == null) {
            a8 = null;
        } else {
            a8.setTint(this.r);
            a8.setBounds(0, 0, a7, a7);
        }
        a.setCompoundDrawablesRelative(a8, null, null, null);
        return a;
    }

    public static String a(String str, Object... objArr) {
        String a = k7.a(str);
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        String format = String.format(a, Arrays.copyOf(copyOf, copyOf.length));
        return format;
    }
}
