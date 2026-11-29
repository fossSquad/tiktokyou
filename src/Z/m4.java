package Z;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.windukk.mod.Main;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import ni.shikatu.kotlin.NoWhenBranchMatchedException;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.jvm.internal.Ref;
import ni.shikatu.kotlin.jvm.internal.StringCompanionObject;
import ni.shikatu.kotlin.text.StringsKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class m4 {
    public static final m4 a = new m4();

    public static String a(o3 o3Var) {
        String a2;
        String str = o3Var.p;
        String str2 = null;
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null && (a2 = a(str)) != null) {
                return a2;
            }
        }
        String str3 = o3Var.q;
        if (str3 != null) {
            if (StringsKt.isBlank(str3)) {
                str3 = null;
            }
            if (str3 != null) {
                str2 = str3.toUpperCase(Locale.US);
            }
        }
        return str2 == null ? "" : str2;
    }

    public static String c(o3 o3Var) {
        if (o3Var.b()) {
            return k7.a("download_quality_audio_only", "Только звук");
        }
        int i = o3Var.l;
        if (i > 0) {
            return i + "p";
        }
        return k7.a("download_quality_unknown", "Неизвестно");
    }

    public final boolean b(final Activity activity, j4 j4Var, final p3 p3Var) {
        Object obj;
        final AtomicBoolean atomicBoolean;
        final fc b;
        jc jcVar;
        final Ref.ObjectRef objectRef;
        final Ref.ObjectRef objectRef2;
        final Function0 function0;
        try {
            Result.Companion companion = Result.Companion;
            i4 i4Var = j4Var instanceof i4 ? (i4) j4Var : null;
            List list = i4Var != null ? i4Var.a : null;
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            atomicBoolean = new AtomicBoolean(false);
            b = new fc(activity).b((CharSequence) k7.a("download_quality_title", "Качество загрузки"));
            jcVar = b.b;
            final LinearLayout a2 = b.a(4);
            b.a().addView(b.a((View) a2, 0.58f));
            b.c(k7.a("download_quality_cancel", "Отмена"), new Runnable() {
                @Override
                public final void run() {
                    m4.a(fc.this);
                }
            });
            List list2 = list;
            objectRef = new Ref.ObjectRef();
            objectRef.element = a(list2);
            objectRef2 = new Ref.ObjectRef();
            objectRef2.element = CollectionsKt.firstOrNull(list2);
            function0 = new Function0() {
                public final Object invoke() {
                    return m4.a(a2, objectRef, this, b, objectRef2, atomicBoolean, p3Var, activity);
                }
            };
            Function0 function02 = new Function0() {
                public final Object invoke() {
                    return m4.a(a2, activity, this, b);
                }
            };
            if (j4Var instanceof h4) {
                function02.invoke();
            } else {
                if (!(j4Var instanceof i4)) {
                    throw new NoWhenBranchMatchedException();
                }
                function0.invoke();
            }
            b.x = new Runnable() {
                @Override
                public final void run() {
                    m4.a(atomicBoolean, p3Var);
                }
            };
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (b.g()) {
            if (j4Var instanceof h4) {
                a(activity, jcVar, atomicBoolean, ((h4) j4Var).a, new Function1() {
                    public final Object invoke(Object obj2) {
                        return m4.a(objectRef, this, objectRef2, function0, (List) obj2);
                    }
                }, new l4(atomicBoolean, b, p3Var));
            }
            obj = ResultCompat.constructor(Boolean.TRUE);
            Throwable th2 = ResultCompat.exceptionOrNull(obj);
            if (th2 != null) {
                g7.a(6, g7.a("Download quality bottom sheet unavailable", new Object[0]), th2);
            }
            Boolean bool = Boolean.FALSE;
            if (ResultCompat.isFailure(obj)) {
                obj = bool;
            }
            return ((Boolean) obj).booleanValue();
        }
        throw new IllegalStateException("sheet not shown".toString());
    }

    public static final void a(Activity activity, j4 j4Var, p3 p3Var) {
        if (a.b(activity, j4Var, p3Var)) {
            return;
        }
        p3Var.a();
    }

    public static final void a(p3 p3Var, o3 o3Var) {
        p3Var.getClass();
        if (p3Var.a.compareAndSet(false, true)) {
            ThreadLocal threadLocal = v3.a;
            v3.a(p3Var.b, o3Var, (List) p3Var.c.invoke(), p3Var.d, p3Var.e);
        }
    }

    public static final void a(AtomicBoolean atomicBoolean, fc fcVar, final p3 p3Var) {
        if (atomicBoolean.compareAndSet(false, true)) {
            fcVar.c(new Runnable() {
                @Override
                public final void run() {
                    m4.a(p3Var);
                }
            });
        }
    }

    public static final void a(p3 p3Var) {
        p3Var.a();
    }

    public static final void a(AtomicBoolean atomicBoolean, fc fcVar, fc fcVar2, final p3 p3Var, final o3 o3Var) {
        if (atomicBoolean.compareAndSet(false, true)) {
            fcVar.c((Runnable) null);
            fcVar2.c(new Runnable() {
                @Override
                public final void run() {
                    m4.b(p3Var, o3Var);
                }
            });
        }
    }

    public static final Unit a(LinearLayout linearLayout, Ref.ObjectRef objectRef, final m4 m4Var, final fc fcVar, Ref.ObjectRef objectRef2, final AtomicBoolean atomicBoolean, final p3 p3Var, final Activity activity) {
        String decrypt;
        String str;
        String str2;
        LinearLayout linearLayout2;
        linearLayout.removeAllViews();
        for (final e4 e4Var : (Iterable) objectRef.element) {
            final o3 o3Var = (o3) CollectionsKt.singleOrNull(e4Var.b);
            if (o3Var != null) {
                m4Var.getClass();
                linearLayout2 = a(fcVar, c(o3Var), a(o3Var), b(o3Var), false, Intrinsics.areEqual(o3Var, objectRef2.element), o3Var.b());
                fcVar.a(linearLayout2, new Runnable() {
                    @Override
                    public final void run() {
                        m4.a(o3Var, atomicBoolean, fcVar, p3Var);
                    }
                });
            } else {
                String str3 = e4Var.a;
                List list = e4Var.b;
                m4Var.getClass();
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str4 = ((o3) it.next()).p;
                    if (str4 != null) {
                        arrayList.add(str4);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    arrayList2.add(a((String) obj));
                }
                String joinToString$default = CollectionsKt.joinToString$default(CollectionsKt.distinct(arrayList2), "/", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                int size2 = e4Var.b.size();
                boolean z = true;
                if (Intrinsics.areEqual(Locale.getDefault().getLanguage(), "ru")) {
                    int i2 = size2 % 100;
                    int i3 = size2 % 10;
                    if (11 <= i2 && i2 < 15) {
                        decrypt = "download_quality_option_many";
                    } else if (i3 == 1) {
                        decrypt = "download_quality_option_one";
                    } else if (2 <= i3 && i3 < 5) {
                        decrypt = "download_quality_option_few";
                    } else {
                        decrypt = "download_quality_option_many";
                    }
                } else if (size2 == 1) {
                    decrypt = "download_quality_option_one";
                } else {
                    decrypt = "download_quality_option_many";
                }
                String decrypt2 = (size2 == 1 ? "%d вариант" : "%d вариантов");
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String format = String.format(Locale.getDefault(), k7.a(decrypt, decrypt2), Arrays.copyOf(new Object[]{Integer.valueOf(size2)}, 1));
                boolean contains = CollectionsKt.contains(e4Var.b, objectRef2.element);
                List list2 = e4Var.b;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (!((o3) it2.next()).b()) {
                            z = false;
                            break;
                        }
                    }
                }
                LinearLayout a2 = a(fcVar, str3, joinToString$default, format, true, contains, z);
                fcVar.a(a2, new Runnable() {
                    @Override
                    public final void run() {
                        m4.a(e4.this, m4Var, activity, atomicBoolean, fcVar, p3Var);
                    }
                });
                linearLayout2 = a2;
            }
            linearLayout.addView(linearLayout2);
        }
        return Unit.INSTANCE;
    }

    public static final void b(final o3 o3Var, AtomicBoolean atomicBoolean, fc fcVar, final p3 p3Var) {
        if (atomicBoolean.compareAndSet(false, true)) {
            fcVar.c(new Runnable() {
                @Override
                public final void run() {
                    m4.a(p3Var, o3Var);
                }
            });
        }
    }

    public static final void b(e4 e4Var, m4 m4Var, Activity activity, AtomicBoolean atomicBoolean, fc fcVar, p3 p3Var) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            final fc b = new fc(activity).b((CharSequence) k7.a("download_quality_variants_title", "Варианты загрузки"));
            b.u = 0.0f;
            LinearLayout a2 = b.a(4);
            for (final o3 o3Var : e4Var.b) {
                m4Var.getClass();
                LinearLayout a3 = a(b, c(o3Var), a(o3Var), b(o3Var), false, Intrinsics.areEqual(o3Var, CollectionsKt.firstOrNull(e4Var.b)), o3Var.b());
                final fc fcVar2 = b;
                final AtomicBoolean atomicBoolean2 = atomicBoolean;
                final fc fcVar3 = fcVar;
                final p3 p3Var2 = p3Var;
                b = fcVar2;
                b.a(a3, new Runnable() {
                    @Override
                    public final void run() {
                        m4.a(atomicBoolean2, fcVar2, fcVar3, p3Var2, o3Var);
                    }
                });
                a2.addView(a3);
                atomicBoolean = atomicBoolean2;
                fcVar = fcVar3;
                p3Var = p3Var2;
            }
            final fc fcVar4 = fcVar;
            b.a().addView(b.a((View) a2, 0.58f));
            b.c(k7.a("download_quality_cancel", "Отмена"), new Runnable() {
                @Override
                public final void run() {
                    m4.a(fcVar, fcVar4);
                }
            });
            obj = ResultCompat.constructor(Boolean.valueOf(b.g()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Download quality variants sheet unavailable", new Object[0]), th2);
        }
    }

    public static final void b(p3 p3Var, o3 o3Var) {
        p3Var.getClass();
        if (p3Var.a.compareAndSet(false, true)) {
            ThreadLocal threadLocal = v3.a;
            v3.a(p3Var.b, o3Var, (List) p3Var.c.invoke(), p3Var.d, p3Var.e);
        }
    }

    public static String b(o3 o3Var) {
        String a2;
        ArrayList arrayList = new ArrayList();
        long j = o3Var.g;
        if (j > 0) {
            arrayList.add(a(j));
        }
        int i = o3Var.h;
        if (i > 0) {
            if (i >= 1000000) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                a2 = String.format(Locale.US, "%.1f Mbps", Arrays.copyOf(new Object[]{Float.valueOf(i / 1000000.0f)}, 1));
            } else {
                a2 = d3.a("hAVru/vItvWNCJosAJ44j0BvDhilxzqWzPOiYZ1+b+Q=", "rvLLejkQbpS9V5c4", "aes", new StringBuilder().append(Math.max(1, i / 1000)));
            }
            arrayList.add(a2);
        }
        if (o3Var.b()) {
            return CollectionsKt.joinToString$default(arrayList, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }
        String joinToString$default = CollectionsKt.joinToString$default(arrayList, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        return joinToString$default.length() == 0 ? v4.a(o3Var) : joinToString$default;
    }

    public static final void a(o3 o3Var, AtomicBoolean atomicBoolean, fc fcVar, p3 p3Var) {
        b(o3Var, atomicBoolean, fcVar, p3Var);
    }

    public static final void a(e4 e4Var, m4 m4Var, Activity activity, AtomicBoolean atomicBoolean, fc fcVar, p3 p3Var) {
        b(e4Var, m4Var, activity, atomicBoolean, fcVar, p3Var);
    }

    public static final Unit a(LinearLayout linearLayout, Activity activity, m4 m4Var, fc fcVar) {
        linearLayout.removeAllViews();
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(17);
        m4Var.getClass();
        linearLayout2.setMinimumHeight(Main.dp(64.0f));
        ProgressBar progressBar = new ProgressBar(activity);
        progressBar.setIndeterminate(true);
        progressBar.setIndeterminateTintList(ColorStateList.valueOf(fcVar.e));
        linearLayout2.addView(progressBar, new LinearLayout.LayoutParams(Main.dp(30.0f), Main.dp(30.0f)));
        String a2 = k7.a("download_quality_loading", "Загрузка…");
        TextView a3 = fcVar.a(14.0f, false, fcVar.i);
        a3.setLineSpacing(Main.dp(2.0f), 1.0f);
        a3.setText(a2);
        a3.setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = Main.dp(8.0f);
        Unit unit = Unit.INSTANCE;
        linearLayout2.addView(a3, layoutParams);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        return unit;
    }

    public static final void a(AtomicBoolean atomicBoolean, p3 p3Var) {
        if (atomicBoolean.compareAndSet(false, true) && p3Var.a.compareAndSet(false, true)) {
            AtomicLong atomicLong = r4.a;
            r4.a(Long.valueOf(p3Var.b.a));
            r4.a(p3Var.b);
        }
    }

    public static final Unit a(Ref.ObjectRef objectRef, m4 m4Var, Ref.ObjectRef objectRef2, Function0 function0, List list) {
        m4Var.getClass();
        objectRef.element = a(list);
        objectRef2.element = CollectionsKt.firstOrNull(list);
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static void a(final android.app.Activity r7, final android.app.Dialog r8, final java.util.concurrent.atomic.AtomicBoolean r9, Z.g4 r10, final ni.shikatu.kotlin.jvm.functions.Function1 r11, Z.l4 r12) {
        /*
            ni.shikatu.kotlin.Result$Companion r0 = ni.shikatu.kotlin.Result.Companion     // Catch: java.lang.Throwable -> L18
            Z.m4$$ExternalSyntheticLambda13 r1 = new Z.m4$$ExternalSyntheticLambda13     // Catch: java.lang.Throwable -> L18
            r2 = r7
            r4 = r8
            r3 = r9
            r6 = r11
            r5 = r12
            r1.<init>()     // Catch: java.lang.Throwable -> L16
            r10.a(r1)     // Catch: java.lang.Throwable -> L16
            ni.shikatu.kotlin.Unit r7 = ni.shikatu.kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L16
            java.lang.Object r7 = ni.shikatu.kotlin.Result.constructor-impl(r7)     // Catch: java.lang.Throwable -> L16
            goto L25
        L16:
            r0 = move-exception
            goto L1a
        L18:
            r0 = move-exception
            r5 = r12
        L1a:
            r7 = r0
            ni.shikatu.kotlin.Result$Companion r8 = ni.shikatu.kotlin.Result.Companion
            java.lang.Object r7 = ni.shikatu.kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = ni.shikatu.kotlin.Result.constructor-impl(r7)
        L25:
            java.lang.Throwable r7 = ni.shikatu.kotlin.Result.exceptionOrNull-impl(r7)
            if (r7 == 0) goto L43
            java.lang.String r8 = "FUsnOXkCPQo6U8h7"
            java.lang.String r9 = "aes"
            java.lang.String r10 = "W7c0FdvB2n+bquoYv1IAjL2HNf3giwT0TZCo+s9mWt31HKedI8dhEvferd8rY4AG"
            java.lang.String r8 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r10, r8, r9)
            r9 = 0
            java.lang.Object[] r9 = new java.lang.Object[r9]
            java.lang.String r8 = Z.g7.a(r8, r9)
            r9 = 6
            Z.g7.a(r9, r8, r7)
            r5.invoke()
        L43:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.m4.a(android.app.Activity, android.app.Dialog, java.util.concurrent.atomic.AtomicBoolean, Z.g4, ni.shikatu.kotlin.jvm.functions.Function1, Z.l4):void");
    }

    public static final void a(Activity activity, final AtomicBoolean atomicBoolean, final Dialog dialog, final Function0 function0, final Function1 function1, final List list) {
        activity.runOnUiThread(new Runnable() {
            @Override
            public final void run() {
                m4.a(atomicBoolean, dialog, list, function0, function1);
            }
        });
    }

    public static final void a(AtomicBoolean atomicBoolean, Dialog dialog, List list, Function0 function0, Function1 function1) {
        if (atomicBoolean.get() || !dialog.isShowing()) {
            return;
        }
        if ((dialog instanceof jc) && ((jc) dialog).f) {
            return;
        }
        if (list.isEmpty()) {
            function0.invoke();
        } else {
            function1.invoke(list);
        }
    }

    public static ArrayList a(List list) {
        String a2;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!((o3) obj).b()) {
                arrayList2.add(obj);
            }
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            o3 o3Var = (o3) obj2;
            Integer valueOf = Integer.valueOf(o3Var.l);
            Object obj3 = linkedHashMap.get(valueOf);
            if (obj3 == null) {
                obj3 = new ArrayList();
                linkedHashMap.put(valueOf, obj3);
            }
            ((Collection) obj3).add(o3Var);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int intValue = ((Number) entry.getKey()).intValue();
            List list2 = (List) entry.getValue();
            if (intValue > 0) {
                a2 = intValue + "p";
            } else {
                a2 = k7.a("download_quality_unknown", "Неизвестно");
            }
            arrayList.add(new e4(a2, list2));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj4 : list) {
            if (((o3) obj4).b()) {
                arrayList3.add(obj4);
            }
        }
        if (!arrayList3.isEmpty()) {
            arrayList.add(new e4(k7.a("download_quality_audio_only", "Только звук"), arrayList3));
        }
        return arrayList;
    }

    public static final void a(fc fcVar) {
        fcVar.c((Runnable) null);
    }

    public static final void a(fc fcVar, fc fcVar2) {
        fcVar.c((Runnable) null);
        fcVar2.c((Runnable) null);
    }

    public static LinearLayout a(fc fcVar, String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        String str4;
        String str5;
        Activity activity = fcVar.a;
        LinearLayout e = fcVar.e();
        e.setPadding(Main.dp(16.0f), Main.dp(14.0f), Main.dp(16.0f), Main.dp(14.0f));
        e.addView(fcVar.a(z2 ? fcVar.e : fcVar.k, (z3 ? "ic_music" : "ic_play")));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        TextView a2 = fcVar.a(14.0f, true, fcVar.h);
        a2.setText(str);
        if (z2) {
            a2.setTextColor(fcVar.e);
        }
        a2.setMaxLines(1);
        linearLayout2.addView(a2);
        if (!StringsKt.isBlank(str2)) {
            TextView a3 = fcVar.a(14.0f, false, fcVar.i);
            a3.setText(str2);
            a3.setMaxLines(1);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMarginStart(Main.dp(8.0f));
            Unit unit = Unit.INSTANCE;
            linearLayout2.addView(a3, layoutParams);
        }
        linearLayout.addView(linearLayout2);
        if (!StringsKt.isBlank(str3)) {
            TextView a4 = fcVar.a(14.0f, false, fcVar.i);
            a4.setText(str3);
            a4.setMaxLines(1);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.topMargin = Main.dp(5.0f);
            Unit unit2 = Unit.INSTANCE;
            linearLayout.addView(a4, layoutParams2);
        }
        if (!StringsKt.isBlank("")) {
            TextView a5 = fcVar.a(11.0f, false, fcVar.i);
            a5.setText("");
            a5.setMaxLines(1);
            a5.setEllipsize(TextUtils.TruncateAt.END);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3.topMargin = Main.dp(3.0f);
            Unit unit3 = Unit.INSTANCE;
            linearLayout.addView(a5, layoutParams3);
        }
        e.addView(linearLayout, fc.h());
        if (z2) {
            String a6 = k7.a("download_quality_best", "Лучшее");
            TextView a7 = fcVar.a(12.0f, false, -1);
            a7.setText(a6);
            a7.setGravity(17);
            a7.setSingleLine(true);
            a7.setPadding(Main.dp(12.0f), Main.dp(8.0f), Main.dp(12.0f), Main.dp(8.0f));
            int i = fcVar.e;
            float a8 = Main.dp(60.0f);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(i);
            gradientDrawable.setCornerRadius(a8);
            a7.setBackground(gradientDrawable);
            e.addView(a7);
        }
        if (z) {
            e.addView(fcVar.i());
        }
        return e;
    }

    public final k4 a(Context context, final j4 j4Var, final p3 p3Var) {
        final Activity activity;
        List list;
        while (true) {
            if (context instanceof ContextWrapper) {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            } else if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = (Activity) f3.f.get();
                if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                    activity = null;
                }
            }
        }
        i4 i4Var = j4Var instanceof i4 ? (i4) j4Var : null;
        Integer valueOf = (i4Var == null || (list = i4Var.a) == null) ? null : Integer.valueOf(list.size());
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed() && (valueOf == null || valueOf.intValue() != 0)) {
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                if (b(activity, j4Var, p3Var)) {
                    return k4.a;
                }
                p3Var.a();
                return k4.c;
            }
            activity.runOnUiThread(new Runnable() {
                @Override
                public final void run() {
                    m4.a(activity, j4Var, p3Var);
                }
            });
            return k4.b;
        }
        g7.a(6, g7.a("Quality sheet unavailable: activity=%s choices=%d", new Object[]{activity != null ? activity.getClass().getName() : "null", Integer.valueOf(valueOf != null ? valueOf.intValue() : -1)}), null);
        p3Var.a();
        return k4.c;
    }

    public static String a(long j) {
        if (j >= 1048576) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Float.valueOf(((float) j) / 1048576.0f)}, 1));
            return format;
        }
        if (j >= 1024) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String format2 = String.format(Locale.US, "%.1f KB", Arrays.copyOf(new Object[]{Float.valueOf(((float) j) / 1024.0f)}, 1));
            return format2;
        }
        return j + " B";
    }

    public static java.lang.String a(java.lang.String r5) {
        /*
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r1 = r5.toLowerCase(r0)
            java.lang.String r2 = "IqCzGk3nGjGASMBapijF117qvhoCx3poun5EcfUFhLUhPkY6UH6pFn4pl1YvaU2G"
            java.lang.String r3 = "8qTA0u6cHTpTZeEN"
            java.lang.String r4 = "aes"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r2, r3, r4)
            int r2 = r1.hashCode()
            switch(r2) {
                case 96323: goto Lb0;
                case 96974: goto L99;
                case 3006243: goto L8a;
                case 3148040: goto L7b;
                case 3148041: goto L63;
                case 3199032: goto L54;
                case 3199082: goto L45;
                case 3214780: goto L36;
                case 3356560: goto L27;
                case 355428636: goto L18;
                default: goto L16;
            }
        L16:
            goto Lc8
        L18:
            java.lang.String r2 = "dIwu0owCSE+OaE7dgYaf31o74saTl0KabuH6NG6T5VQ="
            java.lang.String r3 = "hENt1mPprdv31c86"
            java.lang.String r2 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r2, r3, r4)
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L72
            goto L16
        L27:
            java.lang.String r2 = "ehx1airRT46njJC4UmAwkgg9JKe0dKePbXTE3GcZbaU="
            java.lang.String r3 = "Twp7xEBxiSbUlV5P"
            java.lang.String r2 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r2, r3, r4)
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lbf
            goto L16
        L36:
            java.lang.String r2 = "aH4YCtfxg6+ZoNFcMA2KGNOB2wvMtVJwRZf/e+VYrZs="
            java.lang.String r3 = "FefA4Gmxr8Y483df"
            java.lang.String r2 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r2, r3, r4)
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L72
            goto L16
        L45:
            java.lang.String r2 = "DzhaBKMZzi5zsoFfnc6vwpCRnhlCqS6GK2Y+/x6oBek="
            java.lang.String r3 = "46XDMjCpUZYxPO7x"
            java.lang.String r2 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r2, r3, r4)
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L72
            goto L16
        L54:
            java.lang.String r2 = "IrcpNR4wFpskCND1x1Mk45+H26X0+4WSK4Q4do5FGcc="
            java.lang.String r3 = "eNK43DCJLm4zLKZT"
            java.lang.String r2 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r2, r3, r4)
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L72
            goto L16
        L63:
            java.lang.String r2 = "RMTEzYDoujXEvE42HlT9ABtdWbkZB4vZLSHsNydnd4U="
            java.lang.String r3 = "zpXqF0UqSU5aUTTx"
            java.lang.String r2 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r2, r3, r4)
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L72
            goto L16
        L72:
            java.lang.String r5 = "eflJ5WP/k2hFy46V+B16MiyBLzx4D/iF2SZ3IttpQ/o="
            java.lang.String r0 = "r6WWxz84TxDuThDs"
            java.lang.String r5 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r5, r0, r4)
            return r5
        L7b:
            java.lang.String r2 = "iTCewusi2amw2BFYhnlC4BjcKj7E/aefPXB/N4mKdds="
            java.lang.String r3 = "ykhisxX6aE2u29L0"
            java.lang.String r2 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r2, r3, r4)
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto La7
            goto Lc8
        L8a:
            java.lang.String r2 = "zna6cVcntZdjLFCtYQ/zN1EZBGUAzIRTEnPo6PgLmCQ="
            java.lang.String r3 = "SUyvgJH765OGnbNl"
            java.lang.String r2 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r2, r3, r4)
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto La7
            goto Lc8
        L99:
            java.lang.String r2 = "nqnqmdn3RhrA5RzPsR4E/IY7JN4xDv5hy1Spv3jSGtQ="
            java.lang.String r3 = "Fy8Xo3BDnthFYVKR"
            java.lang.String r2 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r2, r3, r4)
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto Lc8
        La7:
            java.lang.String r5 = "WgBbGmNqgQSQzhGaSPWUkhrOm94TRGMjb22AeVsQTiA="
            java.lang.String r0 = "sLffAHtDHOnGxhYV"
            java.lang.String r5 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r5, r0, r4)
            return r5
        Lb0:
            java.lang.String r2 = "3JQ7SoecyHUO2JXZiSFsFuAwuBabl2uwQ7fA69m23Vw="
            java.lang.String r3 = "suOloUxiARweydgZ"
            java.lang.String r2 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r2, r3, r4)
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lbf
            goto Lc8
        Lbf:
            java.lang.String r5 = "gSRd08yG/hSawUxxP6iLFtFkjBxVZcV9KM53Y9luK6c="
            java.lang.String r0 = "XDNgetlipIwHJYSE"
            java.lang.String r5 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r5, r0, r4)
            return r5
        Lc8:
            java.lang.String r5 = r5.toUpperCase(r0)
            java.lang.String r0 = "8BGvJXBwAu3bIUr0opl+eEnaqZd3aYGR2Y9HFfe5gv5xDMMwMhOymRuUm1aJ6P9N"
            java.lang.String r1 = "HXVzMDe2nUNkH17f"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r0, r1, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.m4.a(java.lang.String):java.lang.String");
    }
}
