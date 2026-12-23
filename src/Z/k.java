package Z;

import android.os.SystemClock;
import android.view.ViewTreeObserver;

public final class k implements ViewTreeObserver.OnPreDrawListener {
    public final  m a;

    public k(m mVar) {
        this.a = mVar;
    }

    @Override
    public final boolean onPreDraw() {
        m mVar = this.a;
        if (n.c(mVar, false)) {
            n.c();
        }
        if (mVar.n) {
            if (mVar.g) {
                mVar.g = false;
                n.b(mVar, true);
            }
            if ((ac.a() != null && ac.e().i) != mVar.j) {
                n.c(mVar);
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            if (mVar.e && uptimeMillis >= mVar.k) {
                mVar.e = false;
                n.a(mVar, true);
            } else {
                n.a(mVar, false);
            }
        }
        return true;
    }
}
