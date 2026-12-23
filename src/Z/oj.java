package Z;

import android.view.View;
import java.util.Comparator;
import ni.shikatu.kotlin.comparisons.ComparisonsKt;

public final class oj implements Comparator {
    public final  nj a;

    public oj(nj njVar) {
        this.a = njVar;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int compare = this.a.compare(obj, obj2);
        return compare != 0 ? compare : ComparisonsKt.compareValues(Float.valueOf(((View) obj2).getZ()), Float.valueOf(((View) obj).getZ()));
    }
}
