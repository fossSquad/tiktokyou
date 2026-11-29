package Z;

import com.ss.android.ugc.aweme.search.pages.result.topsearch.core.model.SearchMixFeedList;
import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
class kf extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        ac.a().getClass();
        ac.e();
        SearchMixFeedList searchMixFeedList = (SearchMixFeedList) hookMethodParam.thisObject;
        searchMixFeedList.mItems = a.b(searchMixFeedList.mItems);
        Object result = hookMethodParam.getResult();
        if (result instanceof SearchMixFeedList) {
            SearchMixFeedList searchMixFeedList2 = (SearchMixFeedList) result;
            searchMixFeedList2.mItems = a.b(searchMixFeedList2.mItems);
            hookMethodParam.setResult(searchMixFeedList2);
        }
    }
}
