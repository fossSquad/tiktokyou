package Z;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import com.bytedance.ies.foundation.activity.BaseActivity;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class n3 extends BaseActivity {
    static {
        Color.parseColor("#F5F5F5");
        Color.parseColor("#777778");
    }

    public static void a(Activity activity) {
        Intent launchIntentForPackage = activity.getPackageManager().getLaunchIntentForPackage(activity.getPackageName());
        if (launchIntentForPackage == null) {
            activity.finishAffinity();
            Process.killProcess(Process.myPid());
            return;
        }
        launchIntentForPackage.addFlags(268468224);
        ((AlarmManager) activity.getSystemService("alarm")).set(3, SystemClock.elapsedRealtime() + 300, PendingIntent.getActivity(activity, 21593, launchIntentForPackage, 335544320));
        activity.finishAffinity();
        Process.killProcess(Process.myPid());
    }
}
