package Z;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.windukk.mod.Main;
import com.windukk.mod.hooks.PhotoHooks;
import java.util.ArrayList;
import java.util.List;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function0;

public abstract class tj {
    public static final void a(wj wjVar, Function0 function0, View view) {
        xj.a(wjVar.a, wjVar.e, wjVar.d);
        pj.i();
        function0.invoke();
    }

    public static final void b(Activity activity) {
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        fc fcVar = new fc(activity);
        fcVar.c.setTag("UiHideSheet");
        fc a = fcVar.b(k7.a("ui_hide_section")).a((CharSequence) k7.a("ui_hide_quick_hint"));
        LinearLayout a2 = a.a(4);
        PhotoHooks a3 = a.a((View) a2, 0.5f);
        a.a().addView(a3);
        a.d(k7.a("ui_hide_close"), null);
        a(a3, a2, a, activity);
        a.g();
    }

    public static final void a(final android.widget.ScrollView r20, final android.widget.LinearLayout r21, final Z.fc r22, final android.app.Activity r23) {

        throw new UnsupportedOperationException("Method not decompiled: Z.tj.a(android.widget.ScrollView, android.widget.LinearLayout, Z.fc, android.app.Activity):void");
    }

    public static final Unit b(ScrollView scrollView, LinearLayout linearLayout, fc fcVar, Activity activity) {
        a(scrollView, linearLayout, fcVar, activity);
        return Unit.INSTANCE;
    }

    public static final Unit b(fc fcVar, Activity activity, wj wjVar) {
        a(fcVar, activity, wjVar);
        return Unit.INSTANCE;
    }

    public static final void a(ScrollView scrollView, int i) {
        scrollView.scrollTo(0, i);
    }

    public static void a(fc fcVar, final Activity activity, final wj wjVar) {
        fcVar.c(new Runnable() {
            @Override
            public final void run() {
                tj.a(activity, wjVar);
            }
        });
    }

    public static final void a(final Activity activity, wj wjVar) {
        activity.getWindow().getDecorView();
        zj.a(activity, wjVar.a, wjVar.e, new Runnable() {
            @Override
            public final void run() {
                tj.a(activity);
            }
        });
    }

    public static final void a(Activity activity) {
        b(activity);
    }

    public static LinearLayout a(final fc fcVar, final wj wjVar, final Function0 function0, final Function0 function02) {
        LinearLayout e = fcVar.e();
        fcVar.a(e, new Runnable() {
            @Override
            public final void run() {
                tj.a(function02);
            }
        });
        final ImageView a = fcVar.a(wjVar.f);
        a.setContentDescription(wjVar.b);
        e.addView(a);
        final LinearLayout linearLayout = new LinearLayout(fcVar.a);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setAlpha(wjVar.f ? 1.0f : 0.5f);
        TextView c = fcVar.c(wjVar.b);
        c.setSingleLine(true);
        c.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(c);
        ImageView a2 = fcVar.a(fcVar.k, wjVar.a() ? "ic_delete" : "ic_hideui_opacity");
        a2.setContentDescription(k7.a(wjVar.a() ? "ui_hide_type_gone_short" : "ui_hide_type_alpha_short"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(Main.dp(12.0f), Main.dp(12.0f));
        layoutParams.setMarginStart(Main.dp(4.0f));
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(a2, layoutParams);
        e.addView(linearLayout, fc.h());
        a.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                tj.a(a, wjVar, fcVar, linearLayout, view);
            }
        });
        ImageView a3 = fcVar.a(fcVar.k, "ic_close");
        a3.setContentDescription(k7.a("ui_hide_restore"));
        a3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                tj.a(wj.this, function0, view);
            }
        });
        e.addView(a3);
        return e;
    }

    public static final void a(Function0 function0) {
        function0.invoke();
    }

    public static final void a(ImageView imageView, wj wjVar, fc fcVar, LinearLayout linearLayout, View view) {
        boolean isSelected = imageView.isSelected();
        boolean z = !isSelected;
        List<wj> a = xj.a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(a, 10));
        for (wj wjVar2 : a) {
            if (wjVar2.a(wjVar)) {
                wjVar2 = new wj(wjVar2.a, wjVar2.b, wjVar2.c, wjVar2.d, wjVar2.e, z);
            }
            arrayList.add(wjVar2);
        }
        xj.a(arrayList);
        pj.i();
        fcVar.a(imageView, z);
        linearLayout.setAlpha(!isSelected ? 1.0f : 0.5f);
    }
}
