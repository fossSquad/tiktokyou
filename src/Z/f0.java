package Z;
import java.util.Comparator;
import java.util.Locale;
import ni.shikatu.kotlin.comparisons.ComparisonsKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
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
