package Z;

import java.util.Comparator;
import ni.shikatu.kotlin.comparisons.ComparisonsKt;

public final class cs implements Comparator {
    @Override
    public final int compare(Object obj, Object obj2) {
        Long valueOf = Long.valueOf(((o3) obj).g);
        if (valueOf.longValue() <= 0) {
            valueOf = null;
        }
        Long valueOf2 = Long.valueOf(valueOf != null ? valueOf.longValue() : Long.MAX_VALUE);
        Long valueOf3 = Long.valueOf(((o3) obj2).g);
        Long l = valueOf3.longValue() > 0 ? valueOf3 : null;
        return ComparisonsKt.compareValues(valueOf2, Long.valueOf(l != null ? l.longValue() : Long.MAX_VALUE));
    }
}
