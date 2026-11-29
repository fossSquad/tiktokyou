package Z;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class l implements View.OnLongClickListener {
    @Override
    public final boolean onLongClick(View view) {
        ViewGroup viewGroup;
        ArrayList arrayList = new ArrayList(n.b.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m mVar = (m) obj;
            if (n.b() && (viewGroup = (ViewGroup) mVar.a.get()) != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                mVar.e = true;
                mVar.k = uptimeMillis + 2600;
                n.a(mVar, true);
                viewGroup.postDelayed(new b(mVar, mVar.k), 2640L);
            }
        }
        return true;
    }
}
