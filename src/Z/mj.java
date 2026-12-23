package Z;

import android.view.View;
import java.util.Comparator;
import ni.shikatu.kotlin.comparisons.ComparisonsKt;

public final class mj implements Comparator {
    public final  lj a;

    public mj(lj ljVar) {
        this.a = ljVar;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int compare = this.a.compare(obj, obj2);
        if (compare != 0) {
            return compare;
        }
        View view = (View) obj;
        pj pjVar = pj.a;
        if (!view.isClickable() && !view.isLongClickable() && !view.isFocusable()) {
            i = 1;
        } else {
            i = 0;
        }
        View view2 = (View) obj2;
        if (!view2.isClickable() && !view2.isLongClickable() && !view2.isFocusable()) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        return ComparisonsKt.compareValues(i, i2);
    }
}
