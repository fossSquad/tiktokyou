package Z;

import android.text.TextUtils;
import android.widget.TextView;
import com.windukk.mod.Main;
import java.util.Map;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.ranges.RangesKt;

public abstract class ys {
    public static final String a(ur urVar, final TextView textView, boolean z) {
        String str;
        String str2;
        final Map map = urVar.e;
        et a = dt.a(urVar.d, z, new Function1() {
            public final Object invoke(Object obj) {
                return ys.a(map, (wr) obj);
            }
        });
        if (!a.a.isEmpty()) {
            String str3 = a.a.size() == 2 ? ", " : "";
            final float min = Math.min(Main.dp(a.c), RangesKt.coerceAtLeast((textView.getResources().getDisplayMetrics().widthPixels - Main.dp(132.0f)) - textView.getPaint().measureText(str3 + a.b), 0.0f) / a.a.size());
            return CollectionsKt.joinToString$default(a.a, str3, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() {
                public final Object invoke(Object obj) {
                    return ys.a(textView, min, (String) obj);
                }
            }, 30, (Object) null) + a.b;
        }
        return k7.a((z ? "dm_feed_all" : "dm_feed_tab"));
    }

    public static final String a(Map map, wr wrVar) {
        pr prVar = (pr) map.get(wrVar);
        if (prVar != null) {
            return prVar.a;
        }
        return null;
    }

    public static final CharSequence a(TextView textView, float f, String str) {
        CharSequence ellipsize = TextUtils.ellipsize(str, textView.getPaint(), f, TextUtils.TruncateAt.END);
        return ellipsize;
    }
}
