package Z;

import android.app.Activity;
import android.view.View;
import ni.shikatu.kotlin.math.MathKt;
import ni.shikatu.kotlin.ranges.RangesKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class sg extends View {
    public sg(fn fnVar, Activity activity) {
        super(activity);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        setMeasuredDimension(size, RangesKt.coerceAtLeast(MathKt.roundToInt((size * 4.0f) / 3.0f), 1));
    }
}
