package Z;
import java.util.Comparator;
import java.util.Locale;
import ni.shikatu.kotlin.comparisons.ComparisonsKt;

public final class f0 implements Comparator {
    @Override
    public final int compare(Object obj, Object obj2) {
        String a = ((e0) obj).a();
        Locale locale = Locale.getDefault();
        String lowerCase = a.toLowerCase(locale);
        String a2 = ((e0) obj2).a();
        Locale locale2 = Locale.getDefault();
        String lowerCase2 = a2.toLowerCase(locale2);
        return ComparisonsKt.compareValues(lowerCase, lowerCase2);
    }
}
