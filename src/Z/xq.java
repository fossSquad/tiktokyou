package Z;

import java.util.Comparator;
import ni.shikatu.kotlin.comparisons.ComparisonsKt;

public final class xq implements Comparator {
    @Override
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt.compareValues(Long.valueOf(((vr) obj).e), Long.valueOf(((vr) obj2).e));
    }
}
