package Z;

import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.List;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class fk {
    public final Long a;
    public final Long b;
    public final Double c;
    public final Double d;
    public final Video e;
    public final Double f;
    public final Long g;
    public final List h;
    public final Long i;
    public final JSONObject j;
    public final List k;
    public final boolean l;
    public final Boolean m;
    public final List n;
    public final String o;
    public final String p;
    public final List q;
    public final List r;
    public final Music s;
    public final Double t;
    public final Double u;
    public final List v;

    public fk(com.ss.android.ugc.aweme.feed.model.Aweme r29) {

        throw new UnsupportedOperationException("Method not decompiled: Z.fk.<init>(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public final dj a(String str, String str2) {
        Double a;
        JSONObject jSONObject = this.j;
        if (jSONObject == null || (a = a(jSONObject, str2)) == null) {
            return null;
        }
        double doubleValue = a.doubleValue();
        return new dj(str, doubleValue, Double.valueOf(doubleValue), false);
    }

    public static Double a(JSONObject jSONObject, String str) {
        double optDouble = jSONObject.optDouble(str);
        Double valueOf = Double.valueOf(optDouble);
        if (Math.abs(optDouble) > Double.MAX_VALUE) {
            valueOf = null;
        }
        if (valueOf != null) {
            double doubleValue = valueOf.doubleValue();
            if (0.0d <= doubleValue && doubleValue <= 1.0d) {
                return valueOf;
            }
        }
        return null;
    }

    public static JSONObject a(String str) {
        Object obj;
        if (str == null) {
            return null;
        }
        if (StringsKt.isBlank(str)) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor(new JSONObject(str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        return (JSONObject) (ResultCompat.isFailure(obj) ? null : obj);
    }
}
