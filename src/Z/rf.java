package Z;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.windukk.hook.HookBridge;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class rf {
    public static void a() {
        try {
            v9 v9Var = ta.a;
            Method a = ta.a.a(Class.forName("X.06Bt"), Aweme.class);
            if (a.getReturnType() == Boolean.TYPE) {
                HookBridge.hookMethod(a, new pf());
                v9 v9Var2 = ua.a;
                Method a2 = ua.a.a(Class.forName("X.05tI"), Integer.TYPE);
                if (a2.getReturnType() == Void.TYPE) {
                    HookBridge.hookMethod(a2, new qf());
                    a.getName();
                    a2.getName();
                    return;
                }
                throw new NoSuchMethodException("Unexpected SeekBar show-type return type: " + a2);
            }
            throw new NoSuchMethodException("Unexpected SeekBar should-show return type: " + a);
        } catch (Throwable th) {
            String decrypt = "Exception during init";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }
}
