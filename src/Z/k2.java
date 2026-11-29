package Z;

import android.content.ClipboardManager;
import com.windukk.hook.HookBridge;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.collections.SetsKt;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.text.MatchResult;
import ni.shikatu.kotlin.text.Regex;
import ni.shikatu.kotlin.text.RegexOption;
import ni.shikatu.kotlin.text.StringsKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class k2 {
    public static final Regex a = new Regex("https?://[^\\s\\\"'<>]+", RegexOption.IGNORE_CASE);
    public static final Set b = SetsKt.setOf(new String[]{"_r", "_t", "share_item_id", "share_link_id", "share_app_id", "timestamp", "tt_from", "u_code", "ug_btm", "user_id", "source", "utm_source", "utm_medium", "utm_campaign", "enter_from", "enter_method", "iid", "device_id", "region", "sec_user_id", "did", "aid", "web_id", "webid", "mstoken", "share_scene", "share_uid", "share_author_id"});

    public static final void a() {
        HookBridge.hookAllMethods(ClipboardManager.class, "setPrimaryClip", new k2$init$1());
    }

    public static String a(String str) {
        return a.replace(str, new Function1() {
            public final Object invoke(Object obj) {
                return k2.a((MatchResult) obj);
            }
        });
    }

    public static final CharSequence a(MatchResult matchResult) {
        String value = matchResult.getValue();
        if (!new Regex("https?://[^/]*?(tiktok\\.com|tiktokv\\.com|douyin\\.com|musical\\.ly)", RegexOption.IGNORE_CASE).containsMatchIn(value)) {
            return value;
        }
        String substringBefore$default = StringsKt.substringBefore$default(value, '?', (String) null, 2, (Object) null);
        String substringAfter = StringsKt.substringAfter(value, '?', "");
        if (substringAfter.length() == 0) {
            return value;
        }
        List split$default = StringsKt.split$default(StringsKt.substringBefore$default(substringAfter, '#', (String) null, 2, (Object) null), new char[]{'&'}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : split$default) {
            Set set = b;
            String lowerCase = StringsKt.substringBefore$default((String) obj, '=', (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
            if (!set.contains(lowerCase)) {
                arrayList.add(obj);
            }
        }
        return substringBefore$default + CollectionsKt.joinToString$default(arrayList, "&", "?", (CharSequence) null, 0, (CharSequence) null, (Function1) null, 60, (Object) null) + (StringsKt.contains$default(substringAfter, '#', false, 2, (Object) null) ? "#" + StringsKt.substringAfter$default(substringAfter, '#', (String) null, 2, (Object) null) : "");
    }
}
