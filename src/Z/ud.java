package Z;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.windukk.hook.HookMethod;
import com.windukk.mod.hooks.SearchHooks;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class ud extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        String str;
        Object[] objArr = hookMethodParam.args;
        if (objArr == null || objArr.length == 0) {
            return;
        }
        Object obj = objArr[0];
        if (obj instanceof Aweme) {
            Aweme aweme = (Aweme) obj;
            String str2 = ha.d.c[0];
            if (SearchHooks.a(aweme)) {
                SearchHooks.b(aweme);
                String str3 = SearchHooks.h;
                try {
                    str = aweme.getAid();
                } catch (Throwable th) {
                    str = null;
                }
                SearchHooks.b((str3 == null || !str3.equals(str)) ? SearchHooks.f : SearchHooks.i);
            }
        }
    }
}
