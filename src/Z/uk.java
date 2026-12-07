package Z;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Handler;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class uk {
    static {
    }

    public static void a(String str, View view) {
        final Activity activity;
        String str2;
        String str3;
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activity = null;
                break;
            } else {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        if (activity == null || activity.isFinishing()) {
            return;
        }
        try {
            final List b = pk.b(str);
            fc b2 = new fc(activity).b((CharSequence) k7.a("caption_pick_title"));
            final fc a = b2.a((CharSequence) k7.a((b.isEmpty() ? "caption_pick_empty" : "caption_pick_subtitle")));
            if (b.isEmpty()) {
                a.d(k7.a("filter_cancel"), null);
                a.g();
                return;
            }
            final boolean[] zArr = new boolean[b.size()];
            xk xkVar = new xk(activity, (int) TypedValue.applyDimension(1, 8.0f, activity.getResources().getDisplayMetrics()));
            for (int i2 = 0; i2 < b.size(); i2++) {
                final int i = i2;
                final TextView a2 = a(a, (String) b.get(i));
                a(a, a2, (String) b.get(i), false);
                a2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        uk.a(zArr, i, a, a2, b, view2);
                    }
                });
                xkVar.addView(a2);
            }
            tk tkVar = new tk(activity, (int) (activity.getResources().getDisplayMetrics().heightPixels * 0.45f));
            tkVar.setVerticalScrollBarEnabled(false);
            tkVar.addView(xkVar, new FrameLayout.LayoutParams(-1, -2));
            a.a().addView(tkVar, new LinearLayout.LayoutParams(-1, -2));
            a.a(k7.a("caption_pick_add"), new Runnable() {
                @Override
                public final void run() {
                    uk.a(b, zArr, a, activity);
                }
            });
            a.d(k7.a("filter_cancel"), null);
            a.g();
        } catch (Throwable th) {
            String decrypt = "Caption phrase picker error";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    public static  void a(boolean[] zArr, int i, fc fcVar, TextView textView, List list, View view) {
        zArr[i] = !zArr[i];
        a(fcVar, textView, (String) list.get(i), zArr[i]);
    }

    public static void a(List list, boolean[] zArr, fc fcVar, final Activity activity) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            if (zArr[i]) {
                if (sb.length() > 0) {
                    sb.append(' ');
                }
                sb.append((String) list.get(i));
            }
        }
        if (sb.length() == 0) {
            return;
        }
        ac a = ac.a();
        String sb2 = sb.toString();
        a.getClass();
        ac.e().e(sb2);
        Handler handler = pk.a;
        ac a2 = ac.a();
        LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(o7.a));
        if (a2 != null) {
            bc e = ac.e();
            if (e.S == null) {
                e.S = new LinkedHashSet();
            }
            LinkedHashSet linkedHashSet2 = e.S;
            linkedHashSet.addAll(linkedHashSet2);
        }
        int hashCode = linkedHashSet.hashCode();
        if (hashCode != pk.q || pk.p.length != linkedHashSet.size()) {
            pk.p = (String[]) linkedHashSet.toArray(new String[0]);
            pk.q = hashCode;
        }
        fcVar.c(new Runnable() {
            @Override
            public final void run() {
                Toast.makeText(activity, k7.a("caption_pick_added"), 0).show();
            }
        });
    }

    public static TextView a(fc fcVar, String str) {
        TextView a = fcVar.a(14.0f, true, fcVar.h);
        a.setText(str);
        a.setGravity(16);
        a.setMinHeight(a(fcVar.a, 32.0f));
        a.setPadding(a(fcVar.a, 12.0f), a(fcVar.a, 7.0f), a(fcVar.a, 12.0f), a(fcVar.a, 7.0f));
        a.setLineSpacing(a(fcVar.a, 2.0f), 1.0f);
        a.setClickable(true);
        a.setFocusable(true);
        return a;
    }

    public static void a(fc fcVar, TextView textView, String str, boolean z) {
        int a = a(fcVar.a, 8.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        float f = a;
        gradientDrawable.setCornerRadius(f);
        if (z) {
            gradientDrawable.setColor((fcVar.e & 16777215) | 855638016);
            gradientDrawable.setStroke(a(fcVar.a, 1.0f), fcVar.e);
            textView.setTextColor(fcVar.e);
            textView.setText(dm.a("KbaAz5meL3XdeFNTlZPwBnhr+0XDg2AwfuQ02GClNag=", "NPGtLW2uUenREQtw", "aes", new StringBuilder(), str));
        } else {
            gradientDrawable.setColor(0);
            gradientDrawable.setStroke(a(fcVar.a, 1.0f), fcVar.n);
            textView.setTextColor(fcVar.h);
            textView.setText(str);
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(f);
        gradientDrawable2.setColor(-1);
        textView.setBackground(new RippleDrawable(ColorStateList.valueOf(fcVar.m), gradientDrawable, gradientDrawable2));
    }

    public static int a(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }
}
