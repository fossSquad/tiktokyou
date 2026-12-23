package Z;

import android.app.Activity;
import android.view.View;
import ni.shikatu.kotlin.math.MathKt;
import ni.shikatu.kotlin.ranges.RangesKt;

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
