package Z;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RecReasonEntry;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.music.model.Music;
import com.windukk.mod.Main;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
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
import ni.shikatu.kotlin.collections.SetsKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.jvm.internal.StringCompanionObject;
import ni.shikatu.kotlin.ranges.RangesKt;
import ni.shikatu.kotlin.text.StringsKt;
import org.json.JSONException;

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
        Object gkVar;
        this.a = activity;
        this.b = aweme;
        this.c = new fk(aweme);
        Locale locale = Locale.getDefault();
        this.d = locale;
        this.e = NumberFormat.getIntegerInstance(locale);
        this.f = new fc(activity).b(a("title", new Object[0]));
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
            gkVar2 = (gk) (ResultCompat.isFailure(gkVar) ? gkVar3 : gkVar);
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

    public static final CharSequence c(ik ikVar, String str) {
        ikVar.getClass();
        return c(str);
    }

    public final void d() {
        LinearLayout section = a(4, 4);
        String region = this.b.region;
        if (region != null && !StringsKt.isBlank(region)) {
            String code = region.toUpperCase(Locale.ROOT);
            ImageView icon;
            if (Intrinsics.areEqual(code, "BY")) {
                icon = a("belarus");
            } else {
                boolean letters = code.length() == 2;
                for (int i = 0; letters && i < code.length(); i++) {
                    char ch = code.charAt(i);
                    if (ch < 'A' || ch > 'Z') {
                        letters = false;
                    }
                }
                if (letters) {
                    BitmapDrawable flag = this.f.a(new StringBuilder().append("flags_new/ic_flag_").append(code.toLowerCase(Locale.ROOT)).toString());
                    if (flag != null) {
                        icon = new ImageView(this.a);
                        icon.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        icon.setImageDrawable(flag);
                    } else {
                        icon = a("globe");
                    }
                } else {
                    icon = a("globe");
                }
            }
            section.addView(a(this, icon, a("region", new Object[0]), c(code), null, false, null, 56));
        }
        if (this.b.createTime > 0) {
            DateFormat format = SetsKt.setOf(new String[]{"ru", "uk", "be"}).contains(this.d.getLanguage())
                    ? new SimpleDateFormat("dd.MM.yyyy, HH:mm", this.d)
                    : DateFormat.getDateTimeInstance(2, 3, this.d);
            ImageView icon = a("clock");
            String label = a("published", new Object[0]);
            String value = format.format(new Date(this.b.createTime * 1000L));
            section.addView(a(this, icon, label, value, null, false, null, 56));
        }
        Double duration = this.c.f;
        if (duration != null) {
            double seconds = duration.doubleValue();
            ImageView icon = a("tv_play");
            String label = a("duration", new Object[0]);
            NumberFormat number = NumberFormat.getNumberInstance(this.d);
            number.setMaximumFractionDigits(1);
            number.setMinimumFractionDigits(0);
            String value = a("seconds", new Object[]{number.format(seconds)});
            section.addView(a(this, icon, label, value, null, false, null, 56));
        }
        Video video = this.c.e;
        if (video != null && video.getWidth() > 0 && video.height > 0) {
            String size = video.getWidth() + "×" + video.height;
            String text = size;
            Long fps = this.c.g;
            if (fps != null) {
                String withFps = a("resolution_fps", new Object[]{size, this.e.format(fps.longValue())});
                if (withFps != null) {
                    text = withFps;
                }
            }
            ImageView icon = a("image");
            String label = a("resolution", new Object[0]);
            section.addView(a(this, icon, label, text, null, false, null, 56));
        }
        a("publication", section);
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
            str = "i1Nx4Rj9G19oyHuQ";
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
                str = "i1Nx4Rj9G19oyHuQ";
                f = 12.0f;
            } else {
                LinearLayout a9 = ikVar.f.a(4);
                a9.setGravity(8388613);
                String decrypt2 = "views_per_hour";
                str = "i1Nx4Rj9G19oyHuQ";
                String format2 = ikVar.e.format(d.doubleValue());
                a9.addView(a(ikVar, ikVar.a(decrypt2, new Object[]{format2}), 16.0f, ikVar.f.h));
                long longValue2 = l2.longValue();
                long j = longValue2 / 86400;
                if (j == 0) {
                    String decrypt3 = "age_hours";
                    String format3 = ikVar.e.format(RangesKt.coerceAtLeast(longValue2 / 3600, 1L));
                    a3 = ikVar.a(decrypt3, new Object[]{format3});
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
                    a3 = ikVar.a(decrypt, new Object[]{format4});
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
                ikVar.f.getClass();
                a10.addView(hkVar, new LinearLayout.LayoutParams(-1, Main.dp(6)));
                LinearLayout linearLayout3 = new LinearLayout(ikVar.a);
                i = 2;
                TextView a11 = a(ikVar, ikVar.a("engagement", new Object[]{ikVar.a(doubleValue, 2, 2)}), f4, ikVar.f.h);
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
            a13.addView(a(ikVar, a14, a15, ikVar.a(decrypt4, new Object[]{format5}), null, false, null, 56));
        }
        ikVar.a("why", a13);
        LinearLayout a16 = ikVar.a(16, 14);
        for (dj djVar : (Iterable<dj>) ikVar.c.k) {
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
                a2 = ikVar.a(decrypt5, new Object[]{format6});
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
                ik.a(ik.this, view, i20, i21, i22, i23, i24, i25, i26, i27);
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
                        return ik.b(ik.this, str2);
                    }
                }, 24));
                a.addView(a(ikVar, a("file_text"), a("copy_json", new Object[0]), null, null, true, new Function0() {
                    public final Object invoke() {
                        return ik.a(ik.this);
                    }
                }, 12));
                a("developer", a);
            }
        }
        ikVar = this;
        a.addView(a(ikVar, a("file_text"), a("copy_json", new Object[0]), null, null, true, new Function0() {
            public final Object invoke() {
                return ik.a(ik.this);
            }
        }, 12));
        a("developer", a);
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
                    return ik.c(ik.this, (String) obj);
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
                ik.d(ik.this, str);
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
                ik.a(ik.this, valueAnimator);
            }
        });
        ofInt.addListener(new co(this));
        this.q = ofInt;
        ofInt.start();
    }

    public static String c(String str) {
        te teVar = null;
        if (str == null) {
            te[] teVarArr = ue.a;
        } else {
            te[] teVarArr2 = ue.a;
            int length = teVarArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                te teVar2 = teVarArr2[i];
                if (teVar2.d.equalsIgnoreCase(str)) {
                    teVar = teVar2;
                    break;
                }
                i++;
            }
        }
        return teVar != null ? teVar.a(Locale.getDefault()) : str;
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

    public static final void a(ik ikVar, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int iIntValue;
        LinearLayout linearLayout = ikVar.f.c;
        Object parent = linearLayout.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            int height = view2.getHeight();
            Integer numValueOf = height > 0 ? Integer.valueOf(height) : null;
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = ikVar.a.getResources().getDisplayMetrics().heightPixels;
            }
        } else {
            iIntValue = ikVar.a.getResources().getDisplayMetrics().heightPixels;
        }
        WindowInsets rootWindowInsets = linearLayout.getRootWindowInsets();
        int systemWindowInsetTop = rootWindowInsets != null ? rootWindowInsets.getSystemWindowInsetTop() : 0;
        int paddingBottom = ikVar.s.getPaddingBottom() + ikVar.s.getPaddingTop() + ikVar.h.getHeight() + (linearLayout.getHeight() - ikVar.s.getHeight());
        ikVar.f.getClass();
        int iCoerceAtLeast = RangesKt.coerceAtLeast(Math.min(paddingBottom, iIntValue - Math.max(Main.dp(64), systemWindowInsetTop)), 1);
        int iMin = Math.min(iCoerceAtLeast, (int) (iIntValue * 0.64f));
        if (iCoerceAtLeast == ikVar.n && iMin == ikVar.m) {
            return;
        }
        ikVar.m = iMin;
        ikVar.n = iCoerceAtLeast;
        int i9 = ikVar.o ? iCoerceAtLeast : iMin;
        if (ikVar.p) {
            ikVar.a(RangesKt.coerceIn(linearLayout.getLayoutParams().height, iMin, iCoerceAtLeast), false);
        } else if (ikVar.q != null) {
            ikVar.a(i9);
        } else {
            ikVar.a(i9, false);
        }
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
        LinearLayout section = a(4, 4);
        Music music = this.c.s;
        if (music != null) {
            String musicId = music.idStr;
            if (musicId != null && StringsKt.isBlank(musicId)) {
                musicId = null;
            }
            if (musicId == null) {
                musicId = music.id > 0 ? String.valueOf(music.id) : null;
            }
            int duration = music.duration;
            Integer durationValue = duration > 0 ? Integer.valueOf(duration) : null;
            Double clip = this.c.t;
            String clipText = null;
            if (clip != null) {
                double seconds = clip.doubleValue();
                NumberFormat number = NumberFormat.getNumberInstance(this.d);
                number.setMaximumFractionDigits(1);
                number.setMinimumFractionDigits(0);
                if (durationValue != null) {
                    clipText = a("sound_clip", new Object[]{number.format(seconds), this.e.format((Object) durationValue)});
                } else {
                    clipText = a("seconds", new Object[]{number.format(seconds)});
                }
            }
            String title = music.musicName;
            if (title == null || StringsKt.isBlank(title)) {
                title = a("audio", new Object[0]);
            }
            ImageView icon = a("music");
            final String openId = musicId;
            Function0 onClick = openId != null ? new Function0() {
                public final Object invoke() {
                    return ik.a(ik.this, openId);
                }
            } : null;
            section.addView(a(this, icon, title, null, clipText, openId != null, onClick, 4));
        }
        Double loudness = this.c.u;
        if (loudness != null) {
            double lufs = loudness.doubleValue();
            ImageView icon = a("headphones");
            String label = a("loudness", new Object[0]);
            NumberFormat number = NumberFormat.getNumberInstance(this.d);
            number.setMaximumFractionDigits(1);
            number.setMinimumFractionDigits(0);
            String value = a("lufs", new Object[]{number.format(lufs)});
            section.addView(a(this, icon, label, value, null, false, null, 56));
        }
        if (!this.c.v.isEmpty()) {
            String composition = CollectionsKt.joinToString$default(this.c.v, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() {
                public final Object invoke(Object obj) {
                    return ik.a(ik.this, (Pair) obj);
                }
            }, 30, (Object) null);
            ImageView icon = a("music_box");
            String label = a("composition", new Object[0]);
            section.addView(a(this, icon, label, composition, null, false, null, 56));
        }
        Music current = this.c.s;
        if (current != null) {
            boolean allowed = current.isCommercialMusic || current.isHasCommerceRight();
            ImageView icon = a("coins");
            String label = a("commercial", new Object[0]);
            String value = a(allowed ? "allowed" : "not_allowed", new Object[0]);
            section.addView(a(this, icon, label, value, null, false, null, 56));
        }
        a("audio", section);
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
        BitmapDrawable a = this.f.a(new StringBuilder().append("aweme_info/").append(str).toString());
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

    public final void a(String str, String str2) {
        Object obj;
        boolean z;
        String str3;
        String str4;
        if (str2 != null) {
            try {
                Result.Companion companion = Result.Companion;
                Object systemService = this.a.getSystemService("clipboard");
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(str, str2));
                obj = ResultCompat.constructor(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            if (ResultCompat.isSuccess(obj)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        Activity activity = this.a;
        Toast.makeText(activity, a((z ? "copied" : "copy_error"), new Object[0]), 0).show();
    }

    public final String a(double d, int i, int i2) {
        String decrypt = "percent";
        NumberFormat numberInstance = NumberFormat.getNumberInstance(this.d);
        numberInstance.setMaximumFractionDigits(i);
        numberInstance.setMinimumFractionDigits(i2);
        String format = numberInstance.format(d * 100);
        return a(decrypt, new Object[]{format});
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
