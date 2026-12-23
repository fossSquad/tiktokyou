package Z;

import java.util.Comparator;
import ni.shikatu.kotlin.comparisons.ComparisonsKt;

public final class zq implements Comparator {
    public final  yq a;

    public zq(yq yqVar) {
        this.a = yqVar;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int compare = this.a.compare(obj, obj2);
        return compare != 0 ? compare : ComparisonsKt.compareValues(Long.valueOf(((vr) obj).b), Long.valueOf(((vr) obj2).b));
    }
}
