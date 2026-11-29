package Z;

import android.os.SystemClock;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class h implements ViewTreeObserver.OnPreDrawListener {
    public final  m a;

    public h(m mVar) {
        this.a = mVar;
    }

    @Override
    public final boolean onPreDraw() {
        m mVar = this.a;
        boolean b = n.b();
        if (b != mVar.h) {
            if (b) {
                n.b(mVar);
            }
            mVar.h = b;
            mVar.e = false;
            n.b(mVar, true);
            n.a(mVar, true);
            n.c();
        }
        if (b) {
            if (mVar.g) {
                mVar.g = false;
                n.b(mVar, true);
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
