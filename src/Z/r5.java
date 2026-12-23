package Z;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.windukk.hook.HookMethod;
import com.windukk.mod.hooks.FontHooks;
import java.util.Map;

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
