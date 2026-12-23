package Z;

import android.app.Activity;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.icu.text.PluralRules;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.windukk.mod.Main;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.IntConsumer;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.collections.SetsKt;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class ct {
    public final Activity a;
    public final Function1 b;
    public final fc c;
    public final bt d;
    public final Map e;
    public final LinkedHashMap f;
    public final LinkedHashMap g;
    public final PluralRules h;
    public final BitmapDrawable i;
    public final BitmapDrawable j;
    public TextView k;

    public ct(Activity activity, ur urVar, Function1 function1) {
        Map a;
        String str;
        String str2;
        this.a = activity;
        this.b = function1;
        this.c = new fc(activity);
        this.d = new bt(urVar.d);
        synchronized (urVar.k) {
            List list = br.a;
            ArrayList arrayList = urVar.n;
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!urVar.m.contains(((vr) obj).a())) {
                    arrayList2.add(obj);
                }
            }
            a = br.a(arrayList2, urVar.l);
        }
        this.e = a;
        Map map = urVar.e;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            wr wrVar = (wr) entry.getKey();
            if (this.e.containsKey(wrVar) || urVar.d.contains(wrVar)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.f = linkedHashMap;
        this.g = new LinkedHashMap();
        this.h = PluralRules.forLocale(Locale.getDefault());
        BitmapDrawable a2 = this.c.a("dm_feed/checked");
        if (a2 != null) {
            a2.setTint(this.c.e);
        } else {
            a2 = null;
        }
        this.i = a2;
        fc fcVar = this.c;
        this.j = fcVar.a((fcVar.d ? "dm_feed/off_dark" : "dm_feed/off"));
    }

    public final void a() {
        this.c.b(k7.a("dm_feed_senders")).a((CharSequence) k7.a("dm_feed_senders_hint"));
        this.c.c.setPadding(Main.dp(8.0f), Main.dp(12.0f), Main.dp(8.0f), Main.dp(24.0f));
        LinearLayout a = this.c.a();
        LinearLayout a2 = this.c.a(new String[]{k7.a("dm_feed_all_option"), k7.a("dm_feed_selected_option")}, !this.d.b ? 1 : 0, new IntConsumer() {
            @Override
            public final void accept(int i) {
                ct.a(ct.this, i);
            }
        });
        a.addView(a2);
        LinearLayout a3 = this.c.a(4);
        for (Map.Entry entry : this.f.entrySet()) {
            a3.addView(a((wr) entry.getKey(), (pr) entry.getValue()));
        }
        if (this.f.isEmpty()) {
            a2.getChildAt(1).setEnabled(false);
            fc fcVar = this.c;
            String a4 = k7.a("dm_feed_empty");
            TextView a5 = fcVar.a(14.0f, false, fcVar.i);
            a5.setLineSpacing(Main.dp(2.0f), 1.0f);
            a5.setText(a4);
            a5.setGravity(17);
            a.addView(a5);
        } else {
            View a6 = this.c.a((View) a3, 0.492f);
            this.c.getClass();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.weight = 1.0f;
            Unit unit = Unit.INSTANCE;
            a.addView(a6, layoutParams);
        }
        TextView b = this.c.b(k7.a("filter_save"), new Runnable() {
            @Override
            public final void run() {
                ct.a(ct.this);
            }
        });
        this.k = b;
        if (!this.c.d) {
            ViewGroup.LayoutParams layoutParams2 = b.getLayoutParams();
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
            layoutParams3.setMarginStart(Main.dp(8.0f));
            layoutParams3.setMarginEnd(Main.dp(8.0f));
        }
        ViewGroup.LayoutParams layoutParams4 = this.c.q.getLayoutParams();
        ((LinearLayout.LayoutParams) layoutParams4).topMargin = Main.dp(12.0f);
        ViewGroup.LayoutParams layoutParams5 = a.getLayoutParams();
        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
        layoutParams6.topMargin = Main.dp(12.0f);
        layoutParams6.weight = 1.0f;
        TextView textView = this.k;
        if (textView == null) {
            textView = null;
        }
        ViewParent parent = textView.getParent();
        ViewGroup.LayoutParams layoutParams7 = ((View) parent).getLayoutParams();
        ((LinearLayout.LayoutParams) layoutParams7).topMargin = Main.dp(16.0f);
        b();
        this.c.g();
    }

    public final void b() {
        TextView textView;
        Drawable.ConstantState constantState;
        Iterator it = this.g.entrySet().iterator();
        while (true) {
            textView = null;
            r3 = null;
            Drawable drawable = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            wr wrVar = (wr) entry.getKey();
            ImageView imageView = (ImageView) entry.getValue();
            bt btVar = this.d;
            btVar.getClass();
            boolean z = btVar.b || btVar.a.contains(wrVar);
            ViewParent parent = imageView.getParent();
            View view = (View) parent;
            view.setEnabled(true ^ this.d.b);
            view.setAlpha(this.d.b ? 0.5f : 1.0f);
            view.setSelected(z);
            BitmapDrawable bitmapDrawable = z ? this.i : this.j;
            if (bitmapDrawable != null && (constantState = bitmapDrawable.getConstantState()) != null) {
                drawable = constantState.newDrawable();
            }
            imageView.setImageDrawable(drawable);
        }
        TextView textView2 = this.k;
        if (textView2 == null) {
        } else {
            textView = textView2;
        }
        bt btVar2 = this.d;
        fc.a(textView, btVar2.b || !btVar2.a.isEmpty());
    }

    public static final void a(ct ctVar, int i) {
        ctVar.d.b = i == 0;
        ctVar.b();
    }

    public static final void a(ct ctVar) {
        Function1 function1 = ctVar.b;
        bt btVar = ctVar.d;
        function1.invoke(btVar.b ? SetsKt.emptySet() : CollectionsKt.toSet(btVar.a));
    }

    public final LinearLayout a(final wr wrVar, pr prVar) {
        String format;
        LinearLayout e = this.c.e();
        e.setPadding(Main.dp(16.0f), Main.dp(12.0f), Main.dp(16.0f), Main.dp(12.0f));
        t2 t2Var = new t2(this.a);
        t2Var.a(prVar);
        e.addView(t2Var, new LinearLayout.LayoutParams(Main.dp(36.0f), Main.dp(36.0f)));
        LinearLayout a = this.c.a(3);
        TextView c = this.c.c(prVar.a);
        c.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        c.setEllipsize(truncateAt);
        this.c.getClass();
        a.addView(c, new LinearLayout.LayoutParams(-1, -2));
        fc fcVar = this.c;
        TextView a2 = fcVar.a(12.0f, false, fcVar.k);
        if (!wrVar.b) {
            format = k7.a("dm_feed_direct");
        } else {
            int i = prVar.d;
            if (i <= 0) {
                format = k7.a("dm_feed_group");
            } else {
                String select = this.h.select(i);
                if (!Intrinsics.areEqual(select, "one") && !Intrinsics.areEqual(select, "few")) {
                    select = "other";
                }
                format = String.format(k7.a("dm_feed_members_" + select), Arrays.copyOf(new Object[]{Integer.valueOf(prVar.d)}, 1));
            }
        }
        a2.setText(format);
        a2.setMaxLines(1);
        a2.setEllipsize(truncateAt);
        this.c.getClass();
        a.addView(a2, new LinearLayout.LayoutParams(-1, -2));
        this.c.getClass();
        e.addView(a, fc.h());
        fc fcVar2 = this.c;
        TextView a3 = fcVar2.a(12.0f, false, fcVar2.k);
        Integer num = (Integer) this.e.get(wrVar);
        a3.setText(String.valueOf(num != null ? num.intValue() : 0));
        e.addView(a3);
        ImageView imageView = new ImageView(this.a);
        this.g.put(wrVar, imageView);
        e.addView(imageView, new LinearLayout.LayoutParams(Main.dp(20.0f), Main.dp(20.0f)));
        this.c.a(e, new Runnable() {
            @Override
            public final void run() {
                ct.a(ct.this, wrVar);
            }
        });
        return e;
    }

    public static final void a(ct ctVar, wr wrVar) {
        bt btVar = ctVar.d;
        btVar.getClass();
        if (!btVar.b && !btVar.a.add(wrVar)) {
            btVar.a.remove(wrVar);
        }
        ctVar.b();
    }
}
