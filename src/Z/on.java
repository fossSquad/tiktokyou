package Z;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.windukk.mod.Main;

public abstract class on {
    static {
    }

    public static fc a(final Activity activity) {
        String str;
        String str2;
        fc fcVar = new fc(activity);
        String decrypt = "support_sheet/icon";
        if (fcVar.p == null) {
            ImageView imageView = new ImageView(fcVar.a);
            fcVar.p = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(Main.dp(86.0f), Main.dp(86.0f));
            layoutParams.topMargin = Main.dp(24.0f);
            fcVar.o.addView(fcVar.p, 0, layoutParams);
        }
        fcVar.p.setImageDrawable(fcVar.a(decrypt));
        fcVar.o.setVisibility(0);
        fcVar.d();
        fc a = fcVar.b(k7.a("badge_sheet_title")).a((CharSequence) k7.a("badge_sheet_subtitle"));
        a.c.setPadding(0, Main.dp(12.0f), 0, Main.dp(24.0f));
        if (a.d) {
            View childAt = a.c.getChildAt(0);
            float a2 = Main.dp(2.0f);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-11053225);
            gradientDrawable.setCornerRadius(a2);
            childAt.setBackground(gradientDrawable);
        }
        ImageView imageView2 = a.p;
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) imageView2.getLayoutParams();
        layoutParams2.width = Main.dp(80.0f);
        layoutParams2.height = Main.dp(80.0f);
        imageView2.setLayoutParams(layoutParams2);
        ((View) imageView2.getParent()).setPadding(Main.dp(8.0f), 0, Main.dp(8.0f), 0);
        TextView textView = a.q;
        int a3 = Main.dp(22.0f);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) textView.getLayoutParams();
        layoutParams3.topMargin = a3;
        textView.setLayoutParams(layoutParams3);
        TextView textView2 = a.r;
        int a4 = Main.dp(8.0f);
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) textView2.getLayoutParams();
        layoutParams4.topMargin = a4;
        textView2.setLayoutParams(layoutParams4);
        a.r.setLineSpacing(0.0f, 1.0f);
        LinearLayout a5 = a.a();
        String decrypt2 = (a.d ? "_dark" : "_light");
        FrameLayout frameLayout = new FrameLayout(a.a);
        frameLayout.addView(new nn(a, decrypt2), new FrameLayout.LayoutParams(-1, -2));
        BitmapDrawable a6 = a.a(dm.a("3eq4edolUP6uXMOEf3S5UnXVpNYFF9VEr1qfBY4U7HQ=", "F6YDPcPATGtZPp5z", "aes", new StringBuilder(), dm.a("Fqbler2aB/auo12BMroOhz7iAbUIPT/SPEMvcApbemY=", "P81L3VxlXhTtJUdO", "aes", new StringBuilder(), decrypt2)));
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        ImageView imageView3 = new ImageView(a.a);
        imageView3.setScaleType(scaleType);
        imageView3.setImageDrawable(a6);
        imageView3.setImportantForAccessibility(2);
        frameLayout.addView(imageView3, new FrameLayout.LayoutParams(Main.dp(21.0f), -1, 3));
        BitmapDrawable a7 = a.a(dm.a("3eq4edolUP6uXMOEf3S5UnXVpNYFF9VEr1qfBY4U7HQ=", "F6YDPcPATGtZPp5z", "aes", new StringBuilder(), dm.a("aGu0P7yi9089I/Fzc/z1DCCQWEy24v3KPH1MNurdRn0=", "oHiCpEUBpFir20MW", "aes", new StringBuilder(), decrypt2)));
        ImageView imageView4 = new ImageView(a.a);
        imageView4.setScaleType(scaleType);
        imageView4.setImageDrawable(a7);
        imageView4.setImportantForAccessibility(2);
        frameLayout.addView(imageView4, new FrameLayout.LayoutParams(Main.dp(21.0f), -1, 5));
        a5.addView(frameLayout, new LinearLayout.LayoutParams(-1, -2));
        int a8 = Main.dp(20.0f);
        LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) a5.getLayoutParams();
        layoutParams5.topMargin = a8;
        a5.setLayoutParams(layoutParams5);
        TextView a9 = a.a(k7.a("badge_sheet_support"), new Runnable() {
            @Override
            public final void run() {
                on.b(activity);
            }
        });
        int a10 = Main.dp(a.d ? 8.0f : 16.0f);
        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) a9.getLayoutParams();
        layoutParams6.setMarginStart(a10);
        layoutParams6.setMarginEnd(a10);
        a9.setLayoutParams(layoutParams6);
        LinearLayout a11 = a.a(0);
        while (a.c.getChildCount() > 1) {
            View childAt2 = a.c.getChildAt(1);
            a.c.removeViewAt(1);
            a11.addView(childAt2);
        }
        ScrollView scrollView = new ScrollView(activity);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setOverScrollMode(2);
        scrollView.addView(a11, new FrameLayout.LayoutParams(-1, -2));
        a.c.addView(scrollView, new LinearLayout.LayoutParams(-1, -2));
        return a;
    }

    public static void b(Activity activity) {
        try {
            activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(qs.a.a().a("support", "https://ttyou.app/account/#buy"))).addCategory("android.intent.category.BROWSABLE"));
        } catch (ActivityNotFoundException e) {
            String decrypt = "Failed to open support page";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), e);
        }
    }

    public static LinearLayout a(fc fcVar, Drawable drawable, String str) {
        LinearLayout a = fcVar.a(0);
        a.setPadding(Main.dp(16.0f), Main.dp(16.0f), Main.dp(16.0f), Main.dp(12.0f));
        a.setMinimumHeight(Main.dp(262.0f));
        int i = fcVar.d ? -14013910 : -1;
        float a2 = Main.dp(16.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(a2);
        a.setBackground(gradientDrawable);
        a.setClipToOutline(true);
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        ImageView imageView = new ImageView(fcVar.a);
        imageView.setScaleType(scaleType);
        imageView.setImageDrawable(drawable);
        imageView.setImportantForAccessibility(2);
        a.addView(imageView, new LinearLayout.LayoutParams(-1, Main.dp(186.0f)));
        TextView a3 = fcVar.a(14.0f, true, fcVar.h);
        a3.setGravity(17);
        a3.setText(k7.a(qp.a("j5N9E9ddG/3tjFfVCwNvec2BKO6K1JL5GJ6c+CiB3o4=", "kjoYdrbvQuOfHZXl", "aes", new StringBuilder(), str).append("_title").toString()));
        a.addView(a3, new LinearLayout.LayoutParams(-1, -2));
        int a4 = Main.dp(9.0f);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) a3.getLayoutParams();
        layoutParams.topMargin = a4;
        a3.setLayoutParams(layoutParams);
        TextView a5 = fcVar.a(14.0f, false, fcVar.i);
        a5.setGravity(17);
        a5.setText(k7.a(qp.a("bpxRw9dRPOjocEbFGE3S/zulHBU60KoQgzGSyqdWaYE=", "UhT6ZuT0wYP4R74x", "aes", new StringBuilder(), str).append("_subtitle").toString()));
        a.addView(a5, new LinearLayout.LayoutParams(-1, -2));
        int a6 = Main.dp(5.0f);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) a5.getLayoutParams();
        layoutParams2.topMargin = a6;
        a5.setLayoutParams(layoutParams2);
        return a;
    }
}
