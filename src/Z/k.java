package Z;

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class k implements View.OnClickListener {
    @Override
    public final void onClick(View view) {
        if (ac.a() == null) {
            return;
        }
        boolean z = ac.e().f;
        boolean z2 = !z;
        if (!z) {
            ArrayList arrayList = new ArrayList(n.b.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                n.b((m) obj);
            }
        }
        ac.e().c(z2);
        ArrayList arrayList2 = new ArrayList(n.b.values());
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            m mVar = (m) obj2;
            mVar.h = z2;
            mVar.e = false;
            n.b(mVar, true);
            n.a(mVar, true);
        }
        n.c();
    }
}
