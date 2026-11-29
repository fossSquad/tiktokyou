package Z;

import android.graphics.Rect;
import android.view.View;
import java.util.Comparator;
import ni.shikatu.kotlin.comparisons.ComparisonsKt;
import ni.shikatu.kotlin.ranges.RangesKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class lj implements Comparator {
    @Override
    public final int compare(Object obj, Object obj2) {
        Rect rect = pj.e;
        ((View) obj).getGlobalVisibleRect(rect);
        Long valueOf = Long.valueOf(RangesKt.coerceAtLeast(rect.height(), 1L) * RangesKt.coerceAtLeast(rect.width(), 1L));
        ((View) obj2).getGlobalVisibleRect(rect);
        return ComparisonsKt.compareValues(valueOf, Long.valueOf(RangesKt.coerceAtLeast(rect.height(), 1L) * RangesKt.coerceAtLeast(rect.width(), 1L)));
    }
}
