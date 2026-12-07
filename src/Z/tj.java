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
import android.view.Window;
import java.util.Collection;
import java.util.Map;
import java.util.WeakHashMap;
import ni.shikatu.kotlin.Pair;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.TuplesKt;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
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
        fc a = fcVar.b((CharSequence) k7.a("ui_hide_section")).a((CharSequence) k7.a("ui_hide_quick_hint"));
        LinearLayout a2 = a.a(4);
        PhotoHooks a3 = a.a((View) a2, 0.5f);
        a.a().addView(a3);
        a.d(k7.a("ui_hide_close"), null);
        a(a3, a2, a, activity);
        a.g();
    }

    public static final void a(final ScrollView scrollView, final LinearLayout container, final fc fcVar, final Activity activity) {
        final int scrollY = scrollView.getScrollY();
        container.removeAllViews();
        String screen = xj.b();
        ArrayList current = new ArrayList();
        for (Object rule : xj.a()) {
            if (Intrinsics.areEqual(((wj) rule).d, screen)) {
                current.add(rule);
            }
        }
        if (current.isEmpty()) {
            String text = k7.a("ui_hide_empty");
            TextView empty = fcVar.a(13.0f, false, fcVar.i);
            empty.setText(text);
            empty.setGravity(17);
            empty.setPadding(Main.dp(4.0f), Main.dp(8.0f), Main.dp(4.0f), Main.dp(8.0f));
            container.addView(empty);
        } else {
            pj pjVar = pj.a;
            Window window = activity.getWindow();
            View decor = window != null ? window.getDecorView() : null;
            List visible;
            if (decor == null) {
                visible = CollectionsKt.emptyList();
            } else {
                WeakHashMap tracked = pj.c;
                synchronized (tracked) {
                    ArrayList sameWindow = new ArrayList();
                    for (Object entryObject : tracked.entrySet()) {
                        View view = (View) ((Map.Entry) entryObject).getKey();
                        Object sameRoot;
                        try {
                            sameRoot = ResultCompat.constructor(Boolean.valueOf(view.getRootView() == decor));
                        } catch (Throwable th) {
                            sameRoot = ResultCompat.constructor(ResultKt.createFailure(th));
                        }
                        Boolean fallback = Boolean.FALSE;
                        if (ResultCompat.isFailure(sameRoot)) {
                            sameRoot = fallback;
                        }
                        if (((Boolean) sameRoot).booleanValue()) {
                            sameWindow.add(entryObject);
                        }
                    }
                    ArrayList rules = new ArrayList(CollectionsKt.collectionSizeOrDefault(sameWindow, 10));
                    int windowCount = sameWindow.size();
                    for (int i = 0; i < windowCount; i++) {
                        rules.add(((zi) ((Map.Entry) sameWindow.get(i)).getValue()).a);
                    }
                    ArrayList userRules = new ArrayList();
                    int ruleCount = rules.size();
                    for (int i = 0; i < ruleCount; i++) {
                        Object rule = rules.get(i);
                        boolean builtIn = false;
                        for (Object known : (List) pj.k.getValue()) {
                            if (((wj) known) == rule) {
                                builtIn = true;
                                break;
                            }
                        }
                        if (!builtIn) {
                            userRules.add(rule);
                        }
                    }
                    visible = userRules;
                }
            }
            ArrayList onScreen = new ArrayList();
            ArrayList elsewhere = new ArrayList();
            int currentCount = current.size();
            for (int i = 0; i < currentCount; i++) {
                Object item = current.get(i);
                wj rule = (wj) item;
                boolean shown = false;
                for (Object active : visible) {
                    if (((wj) active).a(rule)) {
                        shown = true;
                        break;
                    }
                }
                if (shown) {
                    onScreen.add(item);
                } else {
                    elsewhere.add(item);
                }
            }
            List groups = CollectionsKt.listOf(new Pair[]{TuplesKt.to(k7.a("ui_hide_on_screen"), onScreen), TuplesKt.to(k7.a("ui_hide_other_screens"), elsewhere)});
            ArrayList nonEmpty = new ArrayList();
            for (Object group : groups) {
                if (!((Collection) ((Pair) group).getSecond()).isEmpty()) {
                    nonEmpty.add(group);
                }
            }
            int groupCount = nonEmpty.size();
            for (int i = 0; i < groupCount; i++) {
                Pair group = (Pair) nonEmpty.get(i);
                String title = (String) group.component1();
                List groupRules = (List) group.component2();
                if (nonEmpty.size() > 1) {
                    TextView header = fcVar.a(13.0f, false, fcVar.i);
                    header.setText(title);
                    header.setGravity(17);
                    header.setPadding(Main.dp(4.0f), Main.dp(8.0f), Main.dp(4.0f), Main.dp(8.0f));
                    container.addView(header);
                }
                for (Object ruleObject : groupRules) {
                    final wj rule = (wj) ruleObject;
                    container.addView(a(fcVar, rule, new Function0() {
                        public final Object invoke() {
                            return tj.b(scrollView, container, fcVar, activity);
                        }
                    }, new Function0() {
                        public final Object invoke() {
                            return tj.b(fcVar, activity, rule);
                        }
                    }));
                }
            }
        }
        scrollView.post(new Runnable() {
            @Override
            public final void run() {
                tj.a(scrollView, scrollY);
            }
        });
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
        CharSequence charSequence = wjVar.b;
        TextView a2 = fcVar.a(14.0f, true, fcVar.h);
        a2.setText(charSequence);
        a2.setSingleLine(true);
        a2.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(a2);
        ImageView a3 = fcVar.a(fcVar.k, wjVar.a() ? "ic_delete" : "ic_hideui_opacity");
        a3.setContentDescription(k7.a(wjVar.a() ? "ui_hide_type_gone_short" : "ui_hide_type_alpha_short"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(Main.dp(12.0f), Main.dp(12.0f));
        layoutParams.setMarginStart(Main.dp(4.0f));
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(a3, layoutParams);
        e.addView(linearLayout, fc.h());
        a.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                tj.a(a, wjVar, fcVar, linearLayout, view);
            }
        });
        ImageView a4 = fcVar.a(fcVar.k, "ic_close");
        a4.setContentDescription(k7.a("ui_hide_restore"));
        a4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                tj.a(wjVar, function0, view);
            }
        });
        e.addView(a4);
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
