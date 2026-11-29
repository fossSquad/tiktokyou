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

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class on {
    public static final Uri a;

    static {
        a = Uri.parse("https://ttyou.app/account/#buy");
    }

    public static fc a(final Activity activity) {
        String str;
        String str2;
        fc a2 = new fc(activity).b("support_sheet/icon").b((CharSequence) k7.a("badge_sheet_title")).a((CharSequence) k7.a("badge_sheet_subtitle"));
        a2.c.setPadding(0, Main.dp(12.0f), 0, Main.dp(24.0f));
        if (a2.d) {
            View childAt = a2.c.getChildAt(0);
            float a3 = Main.dp(2.0f);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-11053225);
            gradientDrawable.setCornerRadius(a3);
            childAt.setBackground(gradientDrawable);
        }
        ImageView imageView = a2.p;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = Main.dp(80.0f);
        layoutParams.height = Main.dp(80.0f);
        imageView.setLayoutParams(layoutParams);
        ((View) imageView.getParent()).setPadding(Main.dp(8.0f), 0, Main.dp(8.0f), 0);
        TextView textView = a2.q;
        int a4 = Main.dp(22.0f);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) textView.getLayoutParams();
        layoutParams2.topMargin = a4;
        textView.setLayoutParams(layoutParams2);
        TextView textView2 = a2.r;
        int a5 = Main.dp(8.0f);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) textView2.getLayoutParams();
        layoutParams3.topMargin = a5;
        textView2.setLayoutParams(layoutParams3);
        a2.r.setLineSpacing(0.0f, 1.0f);
        LinearLayout a6 = a2.a();
        String decrypt = (a2.d ? "_dark" : "_light");
        FrameLayout frameLayout = new FrameLayout(a2.a);
        frameLayout.addView(new nn(a2, decrypt), new FrameLayout.LayoutParams(-1, -2));
        BitmapDrawable a7 = a2.a(dm.a("j3vuhkdvG3N6tJLW7Sk7SSdBxYSSYug0e8E9hYr6Dp4=", "hTO63fzxR4msmiwv", "aes", new StringBuilder(), dm.a("85AYi+KKHshJ/BcVTXZ7zNuXHtTbnG0kVulmEvWpI2k=", "GrrbT161lpvC6sQ8", "aes", new StringBuilder(), decrypt)));
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        ImageView imageView2 = new ImageView(a2.a);
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(a7);
        imageView2.setImportantForAccessibility(2);
        frameLayout.addView(imageView2, new FrameLayout.LayoutParams(Main.dp(21.0f), -1, 3));
        BitmapDrawable a8 = a2.a(dm.a("j3vuhkdvG3N6tJLW7Sk7SSdBxYSSYug0e8E9hYr6Dp4=", "hTO63fzxR4msmiwv", "aes", new StringBuilder(), dm.a("XToG1mujOXMKGMCNr43+WjhRd79oHjesYi94sFVI40M=", "psmsDCtfy7HJd1mt", "aes", new StringBuilder(), decrypt)));
        ImageView imageView3 = new ImageView(a2.a);
        imageView3.setScaleType(scaleType);
        imageView3.setImageDrawable(a8);
        imageView3.setImportantForAccessibility(2);
        frameLayout.addView(imageView3, new FrameLayout.LayoutParams(Main.dp(21.0f), -1, 5));
        a6.addView(frameLayout, new LinearLayout.LayoutParams(-1, -2));
        int a9 = Main.dp(20.0f);
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) a6.getLayoutParams();
        layoutParams4.topMargin = a9;
        a6.setLayoutParams(layoutParams4);
        TextView a10 = a2.a(k7.a("badge_sheet_support"), new Runnable() {
            @Override
            public final void run() {
                on.b(activity);
            }
        });
        int a11 = Main.dp(a2.d ? 8.0f : 16.0f);
        LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) a10.getLayoutParams();
        layoutParams5.setMarginStart(a11);
        layoutParams5.setMarginEnd(a11);
        a10.setLayoutParams(layoutParams5);
        LinearLayout a12 = a2.a(0);
        while (a2.c.getChildCount() > 1) {
            View childAt2 = a2.c.getChildAt(1);
            a2.c.removeViewAt(1);
            a12.addView(childAt2);
        }
        ScrollView scrollView = new ScrollView(activity);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setOverScrollMode(2);
        scrollView.addView(a12, new FrameLayout.LayoutParams(-1, -2));
        a2.c.addView(scrollView, new LinearLayout.LayoutParams(-1, -2));
        return a2;
    }

    public static void b(Activity activity) {
        try {
            activity.startActivity(new Intent("android.intent.action.VIEW", a).addCategory("android.intent.category.BROWSABLE"));
        } catch (ActivityNotFoundException e) {
            String decrypt = "Failed to open support page";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), e);
        }
    }

    public static LinearLayout a(fc fcVar, Drawable drawable, String str) {
        LinearLayout a2 = fcVar.a(0);
        a2.setPadding(Main.dp(16.0f), Main.dp(16.0f), Main.dp(16.0f), Main.dp(12.0f));
        a2.setMinimumHeight(Main.dp(262.0f));
        int i = fcVar.d ? -14013910 : -1;
        float a3 = Main.dp(16.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(a3);
        a2.setBackground(gradientDrawable);
        a2.setClipToOutline(true);
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        ImageView imageView = new ImageView(fcVar.a);
        imageView.setScaleType(scaleType);
        imageView.setImageDrawable(drawable);
        imageView.setImportantForAccessibility(2);
        a2.addView(imageView, new LinearLayout.LayoutParams(-1, Main.dp(186.0f)));
        TextView a4 = fcVar.a(14.0f, true, fcVar.h);
        a4.setGravity(17);
        a4.setText(k7.a(io.a("UzMZ9hEa7PjMTkPa29EQ7pOERM+MrDVSBZOKMxDF8LY=", "nHov5KgP2R8EFcmN", "aes", new StringBuilder(), str).append("_title").toString()));
        a2.addView(a4, new LinearLayout.LayoutParams(-1, -2));
        int a5 = Main.dp(9.0f);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) a4.getLayoutParams();
        layoutParams.topMargin = a5;
        a4.setLayoutParams(layoutParams);
        TextView a6 = fcVar.a(14.0f, false, fcVar.i);
        a6.setGravity(17);
        a6.setText(k7.a(io.a("yyyGs1sIE9IkQY57fnQhv3mj3NoimUXPeyHwd+Pl3kw=", "TbO671l6C7lxawn7", "aes", new StringBuilder(), str).append("_subtitle").toString()));
        a2.addView(a6, new LinearLayout.LayoutParams(-1, -2));
        int a7 = Main.dp(5.0f);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) a6.getLayoutParams();
        layoutParams2.topMargin = a7;
        a6.setLayoutParams(layoutParams2);
        return a2;
    }
}
