package com.windukk.mod.hooks;

import android.os.Bundle;
import com.windukk.hook.HookMethod;
import ni.shikatu.kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$before$1", "Lcom/windukk/hook/HookMethod;", "beforeHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)

public final class DmFeedHooks$before$13 extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        try {
            DmFeedHooks.a.getClass();
            if (DmFeedHooks.p()) {
                Bundle bundle = new Bundle();
                bundle.putString("com.ss.android.ugc.aweme.intent.extra.TAB_HOX_AND_PROTOCOL_TAG", "FRIENDS_TAB");
                bundle.putInt("EXTRA_TOPIC_TAB_INDEX", 1003);
                bundle.putInt("EXTRA_TOPIC_FEED_ID", 1003);
                bundle.putString("EXTRA_TOPIC_WATCHED_ALL_STRING", "");
                bundle.putInt("com.ss.android.ugc.aweme.intent.extra.FEED_TYPE", 1053);
                bundle.putString("com.ss.android.ugc.aweme.intent.extra.EVENT_TYPE", "homepage_ttmod_dm");
                bundle.putString("EXTRA_TOPIC_TAB_HOX_TAG", "FRIENDS_TAB");
                bundle.putString("com.ss.android.ugc.aweme.intent.extra.FEED_PANEL_SCENE", "Topic");
                hookMethodParam.setResult(bundle);
            }
        } catch (Throwable th) {
            g7.a(6, g7.a(dm.a("wD+yCjNjFmGEZFEuVPGbjbghh3Cfptllo0VGCxn629LIKUFA2kd05Hqk7FwqeVdM", "6e2swj7n2NeQ2xbR", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th);
        }
    }
}
