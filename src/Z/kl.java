package Z;
import android.net.Uri;
import android.webkit.CookieManager;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.text.StringsKt;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class kl {
    public static final kl a;

    static {
        a = new kl();
    }

    public static void a(HttpURLConnection connection, String rawUrl, Map extra) {
        for (Object item : extra.entrySet()) {
            Map.Entry header = (Map.Entry) item;
            String key = (String) header.getKey();
            String value = (String) header.getValue();
            if (!StringsKt.equals(key, "Cookie", true)) {
                connection.setRequestProperty(key, value);
            }
        }
        Object cookieResult;
        try {
            cookieResult = ResultCompat.constructor(CookieManager.getInstance().getCookie(rawUrl));
        } catch (Throwable th) {
            cookieResult = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        String webCookie = (String) (ResultCompat.isFailure(cookieResult) ? null : cookieResult);
        if (webCookie != null && StringsKt.isBlank(webCookie)) {
            webCookie = null;
        }
        Map.Entry cookieHeader = null;
        for (Object item : extra.entrySet()) {
            Map.Entry header = (Map.Entry) item;
            if (StringsKt.equals((String) header.getKey(), "Cookie", true)) {
                cookieHeader = header;
                break;
            }
        }
        String extraCookie = null;
        if (cookieHeader != null) {
            String value = (String) cookieHeader.getValue();
            if (value != null && !StringsKt.isBlank(value)) {
                a.getClass();
                Object hostResult;
                try {
                    hostResult = ResultCompat.constructor(Uri.parse(rawUrl).getHost());
                } catch (Throwable th) {
                    hostResult = ResultCompat.constructor(ResultKt.createFailure(th));
                }
                String host = (String) (ResultCompat.isFailure(hostResult) ? null : hostResult);
                if (host != null) {
                    String lower = host.toLowerCase(Locale.US);
                    if (Intrinsics.areEqual(lower, "tiktok.com") || StringsKt.endsWith$default(lower, ".tiktok.com", false, 2, (Object) null)) {
                        extraCookie = value;
                    }
                }
            }
        }
        List cookies = CollectionsKt.listOfNotNull(new String[]{webCookie, extraCookie});
        if (cookies.isEmpty()) {
            return;
        }
        connection.setRequestProperty("Cookie", CollectionsKt.joinToString$default(cookies, "; ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
    }
}
