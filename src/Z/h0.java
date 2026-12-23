package Z;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.windukk.mod.Main;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.IntConsumer;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.functions.Function1;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import ni.shikatu.kotlin.io.CloseableKt;

public abstract class h0 {
    public static final Unit a(Set set, e0 e0Var, Runnable runnable, boolean z) {
        if (z) {
            set.remove(e0Var.a);
        } else {
            set.add(e0Var.a);
        }
        ac.a.getClass();
        ac.a(set);
        runnable.run();
        return Unit.INSTANCE;
    }

    public static void b(Activity activity, List list, final Runnable runnable) {
        fc a = new fc(activity).b(k7.a("auto_streak_recipients_title")).a((CharSequence) k7.a("auto_streak_recipients_desc"));
        ac.a.getClass();
        final Set mutableSet = CollectionsKt.toMutableSet(ac.b());
        final ArrayList arrayList = new ArrayList();
        a.a().addView(a.a(new String[]{k7.a("auto_streak_recipients_mode_all"), k7.a("auto_streak_recipients_mode_selected")}, !ac.c() ? 1 : 0, new IntConsumer() {
            @Override
            public final void accept(int i) {
                h0.a(runnable, arrayList, i);
            }
        }));
        LinearLayout a2 = a.a(4);
        if (list.isEmpty()) {
            CharSequence a3 = k7.a("auto_streak_recipients_empty");
            TextView a4 = a.a(14.0f, false, a.i);
            a4.setLineSpacing(Main.dp(2.0f), 1.0f);
            a4.setText(a3);
            a4.setGravity(17);
            a4.setPadding(Main.dp(8.0f), Main.dp(16.0f), Main.dp(8.0f), Main.dp(16.0f));
            a2.addView(a4);
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final e0 e0Var = (e0) it.next();
                LinearLayout a5 = a(a, e0Var, !mutableSet.contains(e0Var.a), new Function1() {
                    public final Object invoke(Object obj) {
                        return h0.a(mutableSet, e0Var, runnable, ((Boolean) obj).booleanValue());
                    }
                });
                a2.addView(a5);
                arrayList.add(a5);
            }
        }
        ac.a.getClass();
        a(arrayList, ac.c());
        a.a().addView(a.a((View) a2, 0.55f));
        a.b(k7.a("filter_save"), (Runnable) null);
        a.x = new Runnable() {
            @Override
            public final void run() {
                h0.a();
            }
        };
        a.g();
    }

    public static final void a(final i0 i0Var, final Runnable runnable) {
        g0 g0Var = g0.a;
        Function0 function0 = new Function0() {
            public final Object invoke() {
                return h0.a(i0Var, runnable);
            }
        };
        g0Var.getClass();
        g0.b(function0);
    }

    public static final Unit a(final Activity activity, final Runnable runnable) {
        final List a = g0.a();
        activity.runOnUiThread(new Runnable() {
            @Override
            public final void run() {
                h0.a(activity, a, runnable);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void a(Activity activity, List list, Runnable runnable) {
        Object obj;
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            b(activity, list, runnable);
            obj = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Failed to show recipients sheet", new Object[0]), th2);
        }
    }

    public static final void a(Runnable runnable, List list, int i) {
        boolean z = i == 0;
        ac.a.getClass();
        if (ac.c() != z) {
            ac.b(z);
            a(list, z);
            runnable.run();
        }
    }

    public static final void a() {
        Object obj;
        b0.a.getClass();
        ac.a.getClass();
        ac.e().a("");
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor(Main.getApplicationContext());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(obj)) {
            obj = null;
        }
        Context context = (Context) obj;
        if (context == null) {
            return;
        }
        b0.a(context, "recipients", 1000L);
    }

    public static LinearLayout a(final fc fcVar, e0 e0Var, boolean z, final Function1 function1) {
        CharSequence a;
        Activity activity = fcVar.a;
        final LinearLayout e = fcVar.e();
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        int i = fcVar.d ? -12961220 : -1710619;
        float a2 = Main.dp(12.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(a2);
        imageView.setBackground(gradientDrawable);
        e.addView(imageView, new LinearLayout.LayoutParams(Main.dp(24.0f), Main.dp(24.0f)));
        if (e0Var.e) {
            a = e0Var.a();
        } else {
            String str = e0Var.b;
            if (str == null || (a = v1.a(e0Var.a, str)) == null) {
                a = e0Var.a();
            }
        }
        TextView c = fcVar.c(a);
        c.setMaxLines(1);
        c.setEllipsize(TextUtils.TruncateAt.END);
        e.addView(c, fc.h());
        if (e0Var.d > 0) {
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            linearLayout.addView(fcVar.a(fcVar.k, "ic_fire"), new LinearLayout.LayoutParams(Main.dp(16.0f), Main.dp(16.0f)));
            TextView a3 = fcVar.a(12.0f, false, fcVar.k);
            a3.setText(String.valueOf(e0Var.d));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMarginStart(Main.dp(4.0f));
            Unit unit = Unit.INSTANCE;
            linearLayout.addView(a3, layoutParams);
            e.addView(linearLayout);
        }
        final ImageView a4 = fcVar.a(z);
        a4.setContentDescription(e0Var.a());
        e.addView(a4);
        fcVar.a(e, new Runnable() {
            @Override
            public final void run() {
                h0.a(e, a4, fcVar, function1);
            }
        });
        d2 d2Var = tp.a;
        tp.a(e0Var.c, imageView);
        return e;
    }

    public static final void a(LinearLayout linearLayout, ImageView imageView, fc fcVar, Function1 function1) {
        if (linearLayout.isEnabled()) {
            boolean z = !imageView.isSelected();
            fcVar.a(imageView, z);
            function1.invoke(Boolean.valueOf(z));
        }
    }

    public static final void a(List list, boolean z) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            view.setAlpha(z ? 0.45f : 1.0f);
            boolean z2 = !z;
            view.setEnabled(z2);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    viewGroup.getChildAt(i).setEnabled(z2);
                }
            }
        }
    }
}
