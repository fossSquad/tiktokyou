package Z;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class e2 extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        Context applicationContext;
        if (intent != null && "android.intent.action.BOOT_COMPLETED".equals(intent.getAction())) {
            b0 b0Var = b0.a;
            if (context == null || (applicationContext = context.getApplicationContext()) == null) {
                return;
            }
            b0 b0Var2 = b0.a;
            String decrypt = "boot";
            b0Var2.getClass();
            b0.a(applicationContext, decrypt, 20000L);
        }
    }
}
