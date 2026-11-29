package Z;
import com.windukk.hook.HookBridge;
import com.windukk.hook.ReplaceMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class o6 {
    public static void a() {
        try {
            HookBridge.hookAllMethods(Class.forName("X.04gJ"), "onFrameMetricsAvailable", ReplaceMethod.DO_NOTHING);
            String decrypt = "Disabled TikTok MainThreadMonitor FrameMetrics leak";
            Object obj = g7.a;
            g7.a(4, String.valueOf(decrypt), null);
        } catch (Throwable th) {
            String decrypt2 = "FrameMetricsLeakHooks init failed";
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(decrypt2), th);
        }
    }
}
