package Z;

import com.ss.android.ugc.aweme.search.common.model.ContinuousLoadingAwemeList;
import com.windukk.hook.HookMethod;
import java.util.List;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
class ef extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        ac.a().getClass();
        ac.e();
        ContinuousLoadingAwemeList continuousLoadingAwemeList = (ContinuousLoadingAwemeList) hookMethodParam.thisObject;
        continuousLoadingAwemeList.awemeList = a.a(continuousLoadingAwemeList.awemeList);
        Object result = hookMethodParam.getResult();
        if (result instanceof List) {
            try {
                hookMethodParam.setResult(a.a((List) result));
            } catch (Throwable th) {
            }
        }
    }
}
