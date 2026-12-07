package Z;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.windukk.hook.HookMethod;
import com.windukk.mod.hooks.FontHooks;
import java.util.Map;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class r5 extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Aweme aweme;
        Boolean bool;
        Object[] objArr = hookMethodParam.args;
        Map map = FontHooks.a;
        if (objArr.length >= 2) {
            Object obj = objArr[1];
            if (obj instanceof Aweme) {
                aweme = (Aweme) obj;
                Object obj2 = hookMethodParam.thisObject;
                boolean z = obj2 == null && (bool = (Boolean) FontHooks.a.get(obj2)) != null && bool.booleanValue();
                if (aweme == null && m5.a(aweme, z)) {
                    hookMethodParam.setResult((Object) null);
                    return;
                }
            }
        }
        aweme = null;
        Object obj22 = hookMethodParam.thisObject;
        if (obj22 == null) {
        }
        if (aweme == null) {
        }
    }
}
