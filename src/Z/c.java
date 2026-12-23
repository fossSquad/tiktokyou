package Z;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

public final class c implements View.OnClickListener {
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
                m mVar = (m) obj;
                if ((mVar == null || !mVar.i) ? false : n.a((Activity) mVar.d.get(), mVar)) {
                    n.b(mVar);
                }
            }
        }
        ac.e().c(z2);
        n.a(true);
    }
}
