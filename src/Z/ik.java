package Z;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RecReasonEntry;
import com.windukk.mod.Main;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import ni.shikatu.kotlin.Pair;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.TuplesKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.jvm.internal.StringCompanionObject;
import ni.shikatu.kotlin.ranges.RangesKt;
import ni.shikatu.kotlin.text.StringsKt;
import org.json.JSONException;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class ik {
    public final Activity a;
    public final Aweme b;
    public final fk c;
    public final Locale d;
    public final NumberFormat e;
    public final fc f;
    public final gk g;
    public final LinearLayout h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public int m;
    public int n;
    public boolean o;
    public boolean p;
    public ValueAnimator q;
    public final float r;
    public final eo s;
    public final ho t;

    public ik(Activity activity, Aweme aweme) {
        gk gkVar;
        this.a = activity;
        this.b = aweme;
        this.c = new fk(aweme);
        Locale locale = Locale.getDefault();
        this.d = locale;
        this.e = NumberFormat.getIntegerInstance(locale);
        this.f = new fc(activity).b((CharSequence) a("title", new Object[0]));
        gk gkVar2 = jk.a;
        if (gkVar2 == null) {
            Typeface b = fc.b();
            Typeface f = fc.f();
            Typeface typeface = Typeface.DEFAULT_BOLD;
            gk gkVar3 = new gk(b, f, typeface);
            try {
                Result.Companion companion = Result.Companion;
                gkVar = ResultCompat.constructor(new gk(jk.a(activity, gkVar3, 500), jk.a(activity, gkVar3, 600), jk.a(activity, gkVar3, 700)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                gkVar = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            gkVar2 = ResultCompat.isFailure(gkVar) ? gkVar3 : gkVar;
            jk.a = gkVar2;
        }
        this.g = gkVar2;
        LinearLayout a = this.f.a(12);
        this.h = a;
        fc fcVar = this.f;
        boolean z = fcVar.d;
        this.i = z ? fcVar.i : -8158333;
        this.j = z ? fcVar.i : -7171947;
        this.k = z ? -12434878 : -855310;
        this.l = -185258;
        this.r = ViewConfiguration.get(this.a).getScaledMinimumFlingVelocity() * 4.0f;
        eo eoVar = new eo(this.a);
        eoVar.setVerticalScrollBarEnabled(false);
        eoVar.setNestedScrollingEnabled(true);
        eoVar.setClipToPadding(false);
        eoVar.setOverScrollMode(2);
        this.f.getClass();
        eoVar.setPadding(0, 0, 0, Main.dp(16));
        eoVar.addView(a, new FrameLayout.LayoutParams(-1, -2));
        this.s = eoVar;
        ho hoVar = new ho(this, this.a);
        hoVar.addView(eoVar, new FrameLayout.LayoutParams(-1, -1));
        this.t = hoVar;
    }

    public static final int a(ik ikVar, int i) {
        if (i == 0 || !ikVar.p || !ikVar.f.j() || ikVar.n == ikVar.m) {
            return 0;
        }
        int i2 = ikVar.f.c.getLayoutParams().height;
        int coerceIn = RangesKt.coerceIn(i + i2, ikVar.m, ikVar.n);
        ikVar.a(coerceIn, true);
        return coerceIn - i2;
    }

    public static final Unit b(ik ikVar, String str) {
        ikVar.a(ikVar.a("id", new Object[0]), str);
        return Unit.INSTANCE;
    }

    public static String c(String str) {
        te teVar;
        String a;
        if (str != null) {
            te[] teVarArr = ue.a;
            for (int i = 0; i < 191; i++) {
                teVar = teVarArr[i];
                if (teVar.d.equalsIgnoreCase(str)) {
                    break;
                }
            }
        }
        teVar = null;
        return (teVar == null || (a = k7.a(teVar.b, teVar.c)) == null) ? str : a;
    }

    public final void d() {

        throw new UnsupportedOperationException("Method not decompiled: Z.ik.d():void");
    }

    public final void e() {
        int i;
        String str;
        int i2;
        int a;
        String a2;
        Pair pair;
        int i3;
        int i4;
        int i5;
        float f;
        ViewGroup viewGroup;
        int i6;
        String decrypt;
        String a3;
        final ik ikVar = this;
        LinearLayout linearLayout = ikVar.f.c;
        float f2 = 8;
        int a4 = Main.dp(f2);
        float f3 = 12;
        ikVar.f.getClass();
        int a5 = Main.dp(f3);
        ikVar.f.getClass();
        linearLayout.setPadding(a4, a5, Main.dp(f2), 0);
        ikVar.f.q.setTypeface(ikVar.g.b);
        Long l = ikVar.c.b;
        if (l == null) {
            i = 2;
            str = "t0Ji3Nldb2UW1aSu";
            i2 = -2;
        } else {
            long longValue = l.longValue();
            ViewGroup a6 = ikVar.a(16, 16);
            LinearLayout linearLayout2 = new LinearLayout(ikVar.a);
            linearLayout2.setGravity(80);
            LinearLayout a7 = ikVar.f.a(2);
            String format = ikVar.e.format(longValue);
            fc fcVar = ikVar.f;
            int i7 = fcVar.h;
            Typeface typeface = ikVar.g.c;
            TextView a8 = fcVar.a(27.0f, true, i7);
            a8.setText(format);
            a8.setTypeface(typeface);
            a7.addView(a8);
            a7.addView(a(ikVar, ikVar.a("views", new Object[0]), 12.0f, ikVar.i));
            ikVar.f.getClass();
            linearLayout2.addView(a7, fc.h());
            fk fkVar = ikVar.c;
            Long l2 = fkVar.a;
            Double d = fkVar.c;
            if (l2 == null || d == null) {
                str = "t0Ji3Nldb2UW1aSu";
                f = 12.0f;
            } else {
                LinearLayout a9 = ikVar.f.a(4);
                a9.setGravity(8388613);
                String decrypt2 = "views_per_hour";
                str = "t0Ji3Nldb2UW1aSu";
                String format2 = ikVar.e.format(d.doubleValue());
                a9.addView(a(ikVar, ikVar.a(decrypt2, format2), 16.0f, ikVar.f.h));
                long longValue2 = l2.longValue();
                long j = longValue2 / 86400;
                if (j == 0) {
                    String decrypt3 = "age_hours";
                    String format3 = ikVar.e.format(RangesKt.coerceAtLeast(longValue2 / 3600, 1L));
                    a3 = ikVar.a(decrypt3, format3);
                } else {
                    long j2 = j % 100;
                    if (11 > j2 || j2 >= 15) {
                        long j3 = j % 10;
                        if (j3 == 1) {
                            decrypt = "age_days_one";
                        } else if (2 <= j3 && j3 < 5) {
                            decrypt = "age_days_few";
                        } else {
                            decrypt = "age_days_many";
                        }
                    } else {
                        decrypt = "age_days_many";
                    }
                    String format4 = ikVar.e.format(j);
                    a3 = ikVar.a(decrypt, format4);
                }
                f = 12.0f;
                a9.addView(a(ikVar, a3, 12.0f, ikVar.i));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                ikVar.f.getClass();
                layoutParams.setMarginStart(Main.dp(f2));
                Unit unit = Unit.INSTANCE;
                linearLayout2.addView(a9, layoutParams);
            }
            ikVar.f.getClass();
            i2 = -2;
            a6.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
            Double d2 = ikVar.c.d;
            if (d2 == null) {
                viewGroup = a6;
                i6 = -1;
                i = 2;
            } else {
                double doubleValue = d2.doubleValue();
                LinearLayout a10 = ikVar.f.a(6);
                float f4 = f;
                ViewGroup viewGroup2 = a6;
                i6 = -1;
                View hkVar = new hk(this, doubleValue / 0.1d, ikVar.l, ikVar.a);
                ikVar = this;
                ikVar.f.getClass();
                a10.addView(hkVar, new LinearLayout.LayoutParams(-1, Main.dp(6)));
                LinearLayout linearLayout3 = new LinearLayout(ikVar.a);
                i = 2;
                TextView a11 = a(ikVar, ikVar.a("engagement", ikVar.a(doubleValue, 2, 2)), f4, ikVar.f.h);
                ikVar.f.getClass();
                linearLayout3.addView(a11, fc.h());
                TextView a12 = a(ikVar, ikVar.a("engagement_hint", new Object[0]), f4, ikVar.f.i);
                a12.setGravity(8388613);
                linearLayout3.addView(a12);
                ikVar.f.getClass();
                i2 = -2;
                a10.addView(linearLayout3, new LinearLayout.LayoutParams(-1, -2));
                ikVar.f.getClass();
                viewGroup2.addView(a10, new LinearLayout.LayoutParams(-1, -2));
                viewGroup = viewGroup2;
            }
            LinearLayout linearLayout4 = ikVar.h;
            ikVar.f.getClass();
            linearLayout4.addView(viewGroup, new LinearLayout.LayoutParams(i6, i2));
        }
        ikVar.d();
        LinearLayout a13 = ikVar.a(4, 4);
        List list = ikVar.c.h;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            RecReasonEntry recReasonEntry = (RecReasonEntry) obj;
            if (hashSet.add(TuplesKt.to(Integer.valueOf(recReasonEntry.type), recReasonEntry.desc))) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            int i9 = i8 + 1;
            RecReasonEntry recReasonEntry2 = (RecReasonEntry) arrayList.get(i8);
            int i10 = recReasonEntry2.type;
            if (i10 == 3) {
                pair = TuplesKt.to("activity", ikVar.a("your_activity", new Object[0]));
            } else if (i10 != 5) {
                pair = TuplesKt.to("activity", recReasonEntry2.desc);
            } else {
                pair = TuplesKt.to("globe", ikVar.a("popular_region", new Object[0]));
            }
            String str2 = (String) pair.component1();
            String str3 = (String) pair.component2();
            if (str3 == null) {
                i3 = size;
                i4 = i;
                i5 = i2;
            } else if (StringsKt.isBlank(str3)) {
                i3 = size;
                i4 = i;
                i5 = i2;
            } else {
                i4 = i;
                i3 = size;
                i5 = i2;
                a13.addView(a(ikVar, ikVar.a(str2), str3, null, null, false, null, 60));
            }
            i2 = i5;
            i8 = i9;
            i = i4;
            size = i3;
        }
        int i11 = i;
        int i12 = i2;
        int i13 = 16;
        Long l3 = ikVar.c.i;
        if (l3 != null) {
            long longValue3 = l3.longValue();
            ImageView a14 = ikVar.a("bar_chart");
            String a15 = ikVar.a("position", new Object[0]);
            String decrypt4 = "batch";
            String format5 = ikVar.e.format(longValue3);
            a13.addView(a(ikVar, a14, a15, ikVar.a(decrypt4, format5), null, false, null, 56));
        }
        ikVar.a("why", a13);
        LinearLayout a16 = ikVar.a(16, 14);
        for (dj djVar : ikVar.c.k) {
            LinearLayout linearLayout5 = new LinearLayout(ikVar.a);
            linearLayout5.setGravity(i13);
            String a17 = ikVar.a(djVar.a, new Object[0]);
            fc fcVar2 = ikVar.f;
            int i14 = fcVar2.h;
            Typeface typeface2 = ikVar.g.a;
            TextView a18 = fcVar2.a(14.0f, true, i14);
            a18.setText(a17);
            a18.setTypeface(typeface2);
            String str4 = str;
            linearLayout5.addView(a18, new LinearLayout.LayoutParams(0, i12, 1.65f));
            Double d3 = djVar.c;
            hk hkVar2 = new hk(this, d3 != null ? d3.doubleValue() : 0.0d, Intrinsics.areEqual(djVar.a, "skip") ? -5723992 : ikVar.l, ikVar.a);
            ikVar = this;
            ikVar.f.getClass();
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, Main.dp(6), 1.0f);
            ikVar.f.getClass();
            layoutParams2.setMarginStart(Main.dp(f3));
            ikVar.f.getClass();
            layoutParams2.setMarginEnd(Main.dp(f3));
            Unit unit2 = Unit.INSTANCE;
            linearLayout5.addView(hkVar2, layoutParams2);
            if (djVar.d) {
                double d4 = djVar.b;
                String decrypt5 = "seconds";
                NumberFormat numberInstance = NumberFormat.getNumberInstance(ikVar.d);
                numberInstance.setMaximumFractionDigits(1);
                numberInstance.setMinimumFractionDigits(0);
                String format6 = numberInstance.format(d4);
                a2 = ikVar.a(decrypt5, format6);
            } else {
                double d5 = djVar.b;
                a2 = ikVar.a(d5, d5 < 0.01d ? i11 : 0, 0);
            }
            TextView a19 = a(ikVar, a2, 12.0f, ikVar.j);
            a19.setGravity(8388613);
            ikVar.f.getClass();
            a19.setMinWidth(Main.dp(44));
            linearLayout5.addView(a19);
            ikVar.f.getClass();
            a16.addView(linearLayout5, new LinearLayout.LayoutParams(-1, i12));
            str = str4;
            i13 = 16;
        }
        ikVar.a("predictions", a16);
        ikVar.c();
        List list2 = ikVar.c.r;
        if (list2 != null) {
            LinearLayout a20 = ikVar.f.a(4);
            if (list2.isEmpty()) {
                list2 = CollectionsKt.listOf("no_permissions");
            }
            int i15 = ikVar.a.getResources().getDisplayMetrics().widthPixels;
            ikVar.f.getClass();
            int a21 = i15 - Main.dp(16);
            LinearLayout linearLayout6 = new LinearLayout(ikVar.a);
            ikVar.f.getClass();
            a20.addView(linearLayout6, new LinearLayout.LayoutParams(-1, i12));
            Iterator it = list2.iterator();
            ViewGroup viewGroup3 = linearLayout6;
            int i16 = 0;
            while (it.hasNext()) {
                TextView a22 = a(ikVar, ikVar.a((String) it.next(), new Object[0]), 12.0f, ikVar.f.h);
                ikVar.f.getClass();
                int a23 = Main.dp(f3);
                ikVar.f.getClass();
                int a24 = Main.dp(f2);
                ikVar.f.getClass();
                int a25 = Main.dp(f3);
                ikVar.f.getClass();
                a22.setPadding(a23, a24, a25, Main.dp(f2));
                fc fcVar3 = ikVar.f;
                int i17 = fcVar3.d ? fcVar3.g : -1381654;
                float a26 = Main.dp(f3);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(i17);
                gradientDrawable.setCornerRadius(a26);
                a22.setBackground(gradientDrawable);
                a22.measure(View.MeasureSpec.makeMeasureSpec(a21, Integer.MIN_VALUE), 0);
                int measuredWidth = a22.getMeasuredWidth();
                if (i16 > 0) {
                    ikVar.f.getClass();
                    if (Main.dp(4) + i16 + measuredWidth > a21) {
                        LinearLayout linearLayout7 = new LinearLayout(ikVar.a);
                        ikVar.f.getClass();
                        a20.addView(linearLayout7, new LinearLayout.LayoutParams(-1, i12));
                        viewGroup3 = linearLayout7;
                        i16 = 0;
                    }
                }
                if (i16 == 0) {
                    a = 0;
                } else {
                    ikVar.f.getClass();
                    a = Main.dp(4);
                }
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(i12, i12);
                layoutParams3.setMarginStart(a);
                Unit unit3 = Unit.INSTANCE;
                viewGroup3.addView(a22, layoutParams3);
                i16 += a + measuredWidth;
            }
            ikVar.a("permissions", a20);
        }
        ikVar.a();
        ikVar.b();
        int i18 = ikVar.a.getResources().getDisplayMetrics().heightPixels;
        fc fcVar4 = ikVar.f;
        int i19 = (int) (i18 * 0.64f);
        fcVar4.y = i19;
        ViewGroup.LayoutParams layoutParams4 = fcVar4.c.getLayoutParams();
        if (layoutParams4 != null && layoutParams4.height != i19) {
            layoutParams4.height = i19;
            fcVar4.c.setLayoutParams(layoutParams4);
        }
        LinearLayout a27 = ikVar.f.a();
        a27.addView(ikVar.t, new LinearLayout.LayoutParams(-1, -1));
        fc fcVar5 = ikVar.f;
        fcVar5.z = ikVar.s;
        fcVar5.A = new fo(ikVar);
        ViewGroup.LayoutParams layoutParams5 = fcVar5.q.getLayoutParams();
        float f5 = 24;
        ikVar.f.getClass();
        ((LinearLayout.LayoutParams) layoutParams5).topMargin = Main.dp(f5);
        ViewGroup.LayoutParams layoutParams6 = a27.getLayoutParams();
        LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) layoutParams6;
        layoutParams7.height = 0;
        layoutParams7.weight = 1.0f;
        ikVar.f.getClass();
        layoutParams7.topMargin = Main.dp(f5);
        ikVar.f.c.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public final void onLayoutChange(View view, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27) {
                ik.a(ikVar, view, i20, i21, i22, i23, i24, i25, i26, i27);
            }
        });
        ikVar.f.c.setAccessibilityDelegate(new go(ikVar));
        ikVar.f.g();
    }

    public final void f() {
        ValueAnimator valueAnimator = this.q;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.q = null;
    }

    public final void b() {
        ik ikVar;
        LinearLayout a = a(4, 4);
        String str = this.b.aid;
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            final String str2 = str;
            if (str2 != null) {
                ikVar = this;
                a.addView(a(ikVar, a("copy"), a("id", new Object[0]), str2, null, false, new Function0() {
                    public final Object invoke() {
                        return ik.b(ikVar, str2);
                    }
                }, 24));
                a.addView(a(ikVar, a("file_text"), a("copy_json", new Object[0]), null, null, true, new Function0() {
                    public final Object invoke() {
                        return ik.a(ikVar);
                    }
                }, 12));
                a("developer", a);
            }
        }
        ikVar = this;
        a.addView(a(ikVar, a("file_text"), a("copy_json", new Object[0]), null, null, true, new Function0() {
            public final Object invoke() {
                return ik.a(ikVar);
            }
        }, 12));
        a("developer", a);
    }

    public static final CharSequence c(ik ikVar, String str) {
        ikVar.getClass();
        return c(str);
    }

    public final void c() {
        int i;
        String decrypt;
        String str;
        String str2;
        String str3;
        String str4;
        LinearLayout a = a(4, 4);
        List list = this.c.q;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((Boolean) it.next()).booleanValue() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        boolean z = list.size() == 8 && i == list.size();
        if (z) {
            decrypt = "not_restricted";
        } else {
            decrypt = i < list.size() ? "restricted" : "visibility_partial";
        }
        a.addView(a(this, a((z ? "verified" : "security")), a(decrypt, new Object[0]), a("flag_count", Integer.valueOf(i), Integer.valueOf(list.size())), null, false, null, 56));
        a.addView(a(this, a("fire"), a("recommendations", new Object[0]), a(this.c.l ? "yes" : "no", new Object[0]), null, false, null, 56));
        Boolean bool = this.c.m;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            ImageView a2 = a("search");
            String a3 = a("search", new Object[0]);
            a.addView(a(this, a2, a3, a((booleanValue ? "visible" : "hidden"), new Object[0]), null, false, null, 56));
        }
        String str5 = this.c.o;
        if (str5 != null) {
            a.addView(a(this, a("eye"), a("audience", new Object[0]), a(str5, new Object[0]), null, false, null, 56));
        }
        List list2 = this.c.n;
        if (list2 != null) {
            a.addView(a(this, a("globe"), a("country_blocks", new Object[0]), list2.isEmpty() ? a("no", new Object[0]) : CollectionsKt.joinToString$default(list2, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() {
                public final Object invoke(Object obj) {
                    return ik.c(ikVar, (String) obj);
                }
            }, 30, (Object) null), null, false, null, 56));
        }
        String str6 = this.c.p;
        if (str6 != null) {
            a.addView(a(this, a("security"), a("moderation", new Object[0]), a(str6, new Object[0]), null, false, null, 56));
        }
        a("distribution", a);
    }

    public static final void a(ik ikVar, float f) {
        if (ikVar.p) {
            boolean z = false;
            ikVar.p = false;
            if (!ikVar.f.j() || ikVar.n == ikVar.m) {
                return;
            }
            int i = ikVar.f.c.getLayoutParams().height;
            if (i > ikVar.m && (i >= ikVar.n || (Math.abs(f) < ikVar.r ? i - ikVar.m >= ikVar.n - i : f > 0.0f))) {
                z = true;
            }
            ikVar.o = z;
            ikVar.a(z ? ikVar.n : ikVar.m);
        }
    }

    public final void b(final String str) {
        this.f.c(new Runnable() {
            @Override
            public final void run() {
                ik.d(ikVar, str);
            }
        });
    }

    public final void a(int i) {
        f();
        int i2 = this.f.c.getLayoutParams().height;
        if (i2 == i) {
            return;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(i2, i);
        ofInt.setDuration(RangesKt.coerceIn((Math.abs(i - i2) * 260) / RangesKt.coerceAtLeast(this.n - this.m, 1), 120L, 260L));
        ofInt.setInterpolator(new DecelerateInterpolator());
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ik.a(ikVar, valueAnimator);
            }
        });
        ofInt.addListener(new co(this));
        this.q = ofInt;
        ofInt.start();
    }

    public static final void a(ik ikVar, ValueAnimator valueAnimator) {
        Object animatedValue = valueAnimator.getAnimatedValue();
        ikVar.a(((Integer) animatedValue).intValue(), false);
    }

    public final void a(int i, boolean z) {
        int i2 = this.f.c.getLayoutParams().height;
        if (i2 == i) {
            return;
        }
        fc fcVar = this.f;
        fcVar.y = i;
        ViewGroup.LayoutParams layoutParams = fcVar.c.getLayoutParams();
        if (layoutParams != null && layoutParams.height != i) {
            layoutParams.height = i;
            fcVar.c.setLayoutParams(layoutParams);
        }
        if (z) {
            this.f.c.offsetTopAndBottom(i2 - i);
        }
    }

    public static final void a(Z.ik r0, android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
        /*
            Z.fc r1 = r0.f
            android.widget.LinearLayout r1 = r1.c
            android.view.ViewParent r2 = r1.getParent()
            boolean r3 = r2 instanceof android.view.View
            r4 = 0
            if (r3 == 0) goto L10
            android.view.View r2 = (android.view.View) r2
            goto L11
        L10:
            r2 = r4
        L11:
            if (r2 == 0) goto L25
            int r2 = r2.getHeight()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            if (r2 <= 0) goto L1e
            r4 = r3
        L1e:
            if (r4 == 0) goto L25
            int r2 = r4.intValue()
            goto L31
        L25:
            android.app.Activity r2 = r0.a
            android.content.res.Resources r2 = r2.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            int r2 = r2.heightPixels
        L31:
            android.view.WindowInsets r3 = r1.getRootWindowInsets()
            r4 = 0
            if (r3 == 0) goto L3d
            int r3 = r3.getSystemWindowInsetTop()
            goto L3e
        L3d:
            r3 = r4
        L3e:
            int r5 = r1.getHeight()
            Z.eo r6 = r0.s
            int r6 = r6.getHeight()
            int r5 = r5 - r6
            android.widget.LinearLayout r6 = r0.h
            int r6 = r6.getHeight()
            Z.eo r7 = r0.s
            int r7 = r7.getPaddingTop()
            int r7 = r7 + r6
            Z.eo r6 = r0.s
            int r6 = r6.getPaddingBottom()
            int r6 = r6 + r7
            int r6 = r6 + r5
            Z.fc r5 = r0.f
            r7 = 64
            float r7 = (float) r7
            r5.getClass()
            int r5 = com.windukk.mod.Main.a(r7)
            int r3 = java.lang.Math.max(r5, r3)
            int r3 = r2 - r3
            int r3 = java.lang.Math.min(r6, r3)
            r5 = 1
            int r3 = ni.shikatu.kotlin.ranges.RangesKt.coerceAtLeast(r3, r5)
            float r2 = (float) r2
            r5 = 1059313418(0x3f23d70a, float:0.64)
            float r2 = r2 * r5
            int r2 = (int) r2
            int r2 = java.lang.Math.min(r3, r2)
            int r5 = r0.n
            if (r3 != r5) goto L8c
            int r5 = r0.m
            if (r2 != r5) goto L8c
            return
        L8c:
            r0.m = r2
            r0.n = r3
            boolean r5 = r0.o
            if (r5 == 0) goto L96
            r5 = r3
            goto L97
        L96:
            r5 = r2
        L97:
            boolean r6 = r0.p
            if (r6 == 0) goto La9
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            int r1 = r1.height
            int r1 = ni.shikatu.kotlin.ranges.RangesKt.coerceIn(r1, r2, r3)
            r0.a(r1, r4)
            return
        La9:
            android.animation.ValueAnimator r1 = r0.q
            if (r1 == 0) goto Lb1
            r0.a(r5)
            return
        Lb1:
            r0.a(r5, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.ik.a(Z.ik, android.view.View, int, int, int, int, int, int, int, int):void");
    }

    public static final Unit a(ik ikVar, String str) {
        ikVar.b(str);
        return Unit.INSTANCE;
    }

    public static final CharSequence a(ik ikVar, Pair pair) {
        String str = (String) pair.component1();
        double doubleValue = ((Number) pair.component2()).doubleValue();
        String a = ikVar.a(str, new Object[0]);
        if (doubleValue >= 1.0d) {
            return a;
        }
        return a + " " + ikVar.a(doubleValue, 0, 0);
    }

    public static final Unit a(ik ikVar) {
        String str;
        String a = ikVar.a("json", new Object[0]);
        String str2 = null;
        try {
            str = vj.a(ikVar.b);
        } catch (Throwable th) {
            str = null;
        }
        if (str != null) {
            try {
                str2 = vj.a(str);
            } catch (JSONException e) {
                str2 = str;
            }
        }
        ikVar.a(a, str2);
        return Unit.INSTANCE;
    }

    public final void a(String str, LinearLayout linearLayout) {
        if (linearLayout.getChildCount() == 0) {
            return;
        }
        LinearLayout linearLayout2 = this.h;
        TextView a = a(this, a(str, new Object[0]), 12.0f, this.i);
        float f = 16;
        this.f.getClass();
        int a2 = Main.dp(f);
        this.f.getClass();
        int a3 = Main.dp(8);
        this.f.getClass();
        a.setPadding(a2, a3, Main.dp(f), 0);
        this.f.getClass();
        linearLayout2.addView(a, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout3 = this.h;
        this.f.getClass();
        linearLayout3.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
    }

    public final void a() {

        throw new UnsupportedOperationException("Method not decompiled: Z.ik.a():void");
    }

    public final LinearLayout a(int i, int i2) {
        LinearLayout a = this.f.a(i2);
        float f = i;
        this.f.getClass();
        int a2 = Main.dp(f);
        this.f.getClass();
        int a3 = Main.dp(f);
        this.f.getClass();
        int a4 = Main.dp(f);
        this.f.getClass();
        a.setPadding(a2, a3, a4, Main.dp(f));
        int i3 = this.f.g;
        float a5 = Main.dp(16);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i3);
        gradientDrawable.setCornerRadius(a5);
        a.setBackground(gradientDrawable);
        return a;
    }

    public static final void d(ik ikVar, String str) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            SmartRouter.buildRoute(ikVar.a, "aweme://music/detail/").withParam("id", str).withParam("aweme_id", ikVar.b.aid).withParam("extra_music_from", "video_detail").open();
            obj = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Unable to open post sound", new Object[0]), th2);
            Toast.makeText(ikVar.a, ikVar.a("music_open_error", new Object[0]), 0).show();
        }
    }

    public static  LinearLayout a(ik ikVar, ImageView imageView, String str, String str2, String str3, boolean z, Function0 function0, int i) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            z = false;
        }
        if ((i & 32) != 0) {
            function0 = null;
        }
        return ikVar.a(imageView, str, str2, str3, z, function0);
    }

    public final LinearLayout a(ImageView imageView, String str, String str2, String str3, boolean z, final Function0 function0) {
        LinearLayout e = this.f.e();
        float f = 12;
        this.f.getClass();
        int a = Main.dp(f);
        this.f.getClass();
        int a2 = Main.dp(f);
        this.f.getClass();
        int a3 = Main.dp(f);
        this.f.getClass();
        e.setPadding(a, a2, a3, Main.dp(f));
        e.setMinimumHeight(0);
        float f2 = 20;
        this.f.getClass();
        int a4 = Main.dp(f2);
        this.f.getClass();
        e.addView(imageView, new LinearLayout.LayoutParams(a4, Main.dp(f2)));
        LinearLayout a5 = this.f.a(4);
        a5.addView(a(this, str, 16.0f, this.f.h));
        if (str3 != null) {
            fc fcVar = this.f;
            int i = fcVar.i;
            Typeface typeface = this.g.a;
            TextView a6 = fcVar.a(14.0f, true, i);
            a6.setText(str3);
            a6.setTypeface(typeface);
            a5.addView(a6);
        }
        this.f.getClass();
        e.addView(a5, fc.h());
        if (str2 != null) {
            TextView a7 = a(this, str2, 12.0f, this.j);
            a7.setMaxWidth((int) (this.a.getResources().getDisplayMetrics().widthPixels * 0.47f));
            a7.setMaxLines(2);
            a7.setEllipsize(TextUtils.TruncateAt.END);
            a7.setGravity(8388613);
            e.addView(a7);
        }
        if (z) {
            ImageView a8 = a("chevron");
            this.f.getClass();
            int a9 = Main.dp(f2);
            this.f.getClass();
            e.addView(a8, new LinearLayout.LayoutParams(a9, Main.dp(f2)));
        }
        if (function0 != null) {
            this.f.a(e, new Runnable() {
                @Override
                public final void run() {
                    ik.a(function0);
                }
            });
        }
        return e;
    }

    public static final void a(Function0 function0) {
        function0.invoke();
    }

    public final ImageView a(String str) {
        BitmapDrawable a = this.f.a(dm.a("O7XOUXQm+I2I8AqbFcSCXebAFxC9/H4/ulwLiT8T+C4=", "cLPjKYNGl9AmBuM4", "aes", new StringBuilder(), str));
        ImageView imageView = new ImageView(this.a);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageDrawable(a);
        if (Intrinsics.areEqual(str, "chevron")) {
            fc fcVar = this.f;
            if (fcVar.d) {
                imageView.setColorFilter(fcVar.h);
            }
        }
        return imageView;
    }

    public static TextView a(ik ikVar, String str, float f, int i) {
        Typeface typeface = ikVar.g.b;
        TextView a = ikVar.f.a(f, true, i);
        a.setText(str);
        a.setTypeface(typeface);
        return a;
    }

    public final void a(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            r0 = 0
            java.lang.String r1 = "aes"
            if (r7 == 0) goto L3f
            ni.shikatu.kotlin.Result$Companion r2 = ni.shikatu.kotlin.Result.Companion     // Catch: java.lang.Throwable -> L2c
            android.app.Activity r2 = r5.a     // Catch: java.lang.Throwable -> L2c
            java.lang.String r3 = "7AXEa0hJZnskv1IDiofBvCmyPH6shB9VUbX485BqDG4="
            java.lang.String r4 = "GHcxNdgA1EJUIw1g"
            java.lang.String r3 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r3, r4, r1)     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r2 = r2.getSystemService(r3)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r3 = "VdSXsxEZ6OCXCb0SXwmjvQ7/CJAlw9NogeXd42sVohrzDgG9y8l57SCu3Ykj4snnWUPeC23Kejo6hDeguZkEiMAE3oSa86P2K5iYzYvBcSw1hBsepq5cSQCBaJZ25AY/"
            java.lang.String r4 = "wkwzLMzepKCzkfZe"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r3, r4, r1)     // Catch: java.lang.Throwable -> L2c
            android.content.ClipboardManager r2 = (android.content.ClipboardManager) r2     // Catch: java.lang.Throwable -> L2c
            android.content.ClipData r6 = android.content.ClipData.newPlainText(r6, r7)     // Catch: java.lang.Throwable -> L2c
            r2.setPrimaryClip(r6)     // Catch: java.lang.Throwable -> L2c
            ni.shikatu.kotlin.Unit r6 = ni.shikatu.kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r6 = ni.shikatu.kotlin.Result.constructor-impl(r6)     // Catch: java.lang.Throwable -> L2c
            goto L37
        L2c:
            r6 = move-exception
            ni.shikatu.kotlin.Result$Companion r7 = ni.shikatu.kotlin.Result.Companion
            java.lang.Object r6 = ni.shikatu.kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = ni.shikatu.kotlin.Result.constructor-impl(r6)
        L37:
            boolean r6 = ni.shikatu.kotlin.Result.isSuccess-impl(r6)
            if (r6 == 0) goto L3f
            r6 = 1
            goto L40
        L3f:
            r6 = r0
        L40:
            android.app.Activity r7 = r5.a
            if (r6 == 0) goto L49
            java.lang.String r6 = "EInlTHLoDKkcAsy2FX1Fwvg4sjGlY8VOmOmE+3SBJ/E="
            java.lang.String r2 = "BqSE3tmgNiFtaUQc"
            goto L4d
        L49:
            java.lang.String r6 = "brUaguW8znkBVzkkpTme+HMOtQ+Y+BgDIOprHqednX0="
            java.lang.String r2 = "i6GzkivcruuSu7mB"
        L4d:
            java.lang.String r6 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r6, r2, r1)
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r6 = r5.a(r6, r1)
            android.widget.Toast r6 = android.widget.Toast.makeText(r7, r6, r0)
            r6.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.ik.a(java.lang.String, java.lang.String):void");
    }

    public final String a(double d, int i, int i2) {
        String decrypt = "percent";
        NumberFormat numberInstance = NumberFormat.getNumberInstance(this.d);
        numberInstance.setMaximumFractionDigits(i);
        numberInstance.setMinimumFractionDigits(i2);
        String format = numberInstance.format(d * 100);
        return a(decrypt, format);
    }

    public final String a(String str, Object... objArr) {
        String a = k7.a("aweme_info_" + str);
        if (objArr.length == 0) {
            return a;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = this.d;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        String format = String.format(locale, a, Arrays.copyOf(copyOf, copyOf.length));
        return format;
    }
}
