package Z;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.windukk.hook.HookMethod;
import com.windukk.mod.hooks.SearchHooks;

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
