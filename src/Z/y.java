package Z;

import com.bytedance.lobby.google.GoogleAuth;
import com.ss.android.ugc.aweme.account.login.googleonetap.GoogleOneTapService;
import com.windukk.hook.HookBridge;
import com.windukk.hook.ReplaceMethod;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class y {
    public static void a() {
        try {
            Method method = GoogleAuth.class.getMethod("isAvailable", null);
            Boolean bool = Boolean.FALSE;
            HookBridge.hookMethod(method, ReplaceMethod.returnConstant(bool));
            HookBridge.hookMethod(h9.a.a(GoogleOneTapService.class, String.class, WeakReference.class), ReplaceMethod.returnConstant(bool));
        } catch (Exception e) {
        }
    }
}
