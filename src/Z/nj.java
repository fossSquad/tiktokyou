package Z;

import android.view.View;
import java.util.Comparator;
import ni.shikatu.kotlin.comparisons.ComparisonsKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class nj implements Comparator {
    public final  mj a;

    public nj(mj mjVar) {
        this.a = mjVar;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int compare = this.a.compare(obj, obj2);
        return compare != 0 ? compare : ComparisonsKt.compareValues(Float.valueOf(((View) obj2).getElevation()), Float.valueOf(((View) obj).getElevation()));
    }
}
