package Z;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Handler;
import android.os.Looper;
import android.widget.LinearLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.windukk.mod.Main;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

public abstract class mo {
    public static final int[] a = {1, 2, 4};
    public static final Handler b = new Handler(Looper.getMainLooper());
    public static final ExecutorService c = Executors.newSingleThreadExecutor(new ThreadFactory() {
        @Override
        public final Thread newThread(Runnable runnable) {
            return mo.a(runnable);
        }
    });

    public static  Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, "ttmod-audio-editor");
        thread.setDaemon(true);
        return thread;
    }

    public static void a(Activity activity, Aweme aweme) {
        if (activity.isFinishing() || activity.isDestroyed() || aweme.getVideo() == null) {
            return;
        }
        new jo(activity, aweme).r();
    }

    public static Drawable a(float f, int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(f);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1);
        gradientDrawable2.setCornerRadius(f);
        return new RippleDrawable(ColorStateList.valueOf(i2), gradientDrawable, gradientDrawable2);
    }

    public static void a(LinearLayout linearLayout, int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        int a2 = Main.dp(i);
        gradientDrawable.setSize(a2, a2);
        linearLayout.setDividerDrawable(gradientDrawable);
        linearLayout.setShowDividers(2);
    }

    public static String a(int i) {
        long max = Math.max(0L, i * 100);
        return String.format(Locale.US, "%02d:%02d%c%d", Long.valueOf(max / 60000), Long.valueOf((max / 1000) % 60), Character.valueOf("с".equals(a("unit_sec")) ? ',' : '.'), Long.valueOf((max / 100) % 10));
    }

    public static String a(String str) {
        return k7.a("audio_banner_" + str);
    }
}
