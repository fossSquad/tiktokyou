package Z;

import java.util.Comparator;
import ni.shikatu.kotlin.comparisons.ComparisonsKt;

public final class bs implements Comparator {
    @Override
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt.compareValues(Integer.valueOf(((o3) obj).h), Integer.valueOf(((o3) obj2).h));
    }
}
