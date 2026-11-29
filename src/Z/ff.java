package Z;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.pages.result.topsearch.core.model.SearchMixFeed;
import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
class ff extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        ac.a().getClass();
        ac.e();
        SearchMixFeed searchMixFeed = (SearchMixFeed) hookMethodParam.thisObject;
        Aweme aweme = (Aweme) hookMethodParam.getResult();
        a.a(searchMixFeed);
        if (a.a(aweme)) {
            hookMethodParam.setResult((Object) null);
        }
    }
}
