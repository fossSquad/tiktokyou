package Z;

import android.app.Activity;
import android.view.View;
import android.widget.ScrollView;

public final class tk extends ScrollView {
    public final  int a;

    public tk(Activity activity, int i) {
        super(activity);
        this.a = i;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.a, Integer.MIN_VALUE));
    }
}
