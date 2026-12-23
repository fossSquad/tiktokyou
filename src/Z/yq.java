package Z;

import java.util.Comparator;
import ni.shikatu.kotlin.comparisons.ComparisonsKt;

public final class yq implements Comparator {
    public final  xq a;

    public yq(xq xqVar) {
        this.a = xqVar;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int compare = this.a.compare(obj, obj2);
        return compare != 0 ? compare : ComparisonsKt.compareValues(Long.valueOf(((vr) obj).f), Long.valueOf(((vr) obj2).f));
    }
}
