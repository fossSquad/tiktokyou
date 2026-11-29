package Z;

import android.view.SurfaceView;
import android.view.Window;
import com.windukk.hook.HookBridge;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class g6 {
    public static void a() {
        try {
            String decrypt = "setFlags";
            Class cls = Integer.TYPE;
            HookBridge.hookMethod(Window.class.getMethod(decrypt, cls, cls), new d6());
            HookBridge.hookMethod(Window.class.getMethod("addFlags", cls), new e6());
            HookBridge.hookMethod(SurfaceView.class.getMethod("setSecure", Boolean.TYPE), new f6());
        } catch (Exception e) {
            String decrypt2 = "FlagSecure fail";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt2), e);
        }
    }
}
