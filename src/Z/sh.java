package Z;

import android.content.res.ColorStateList;
import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class sh extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        ColorStateList colorStateList;
        ColorStateList a;
        if (ac.a().g()) {
            Object obj = hookMethodParam.args[0];
            if (obj instanceof Integer) {
                int intValue = ((Integer) obj).intValue();
                int a2 = zh.a(intValue);
                if (a2 != intValue) {
                    hookMethodParam.args[0] = Integer.valueOf(a2);
                    return;
                }
                return;
            }
            if (!(obj instanceof ColorStateList) || (a = zh.a((colorStateList = (ColorStateList) obj))) == colorStateList) {
                return;
            }
            hookMethodParam.args[0] = a;
        }
    }
}
