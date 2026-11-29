package Z;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class i implements View.OnAttachStateChangeListener {
    public final  ViewGroup a;
    public final  m b;

    public i(ViewGroup viewGroup, m mVar) {
        this.a = viewGroup;
        this.b = mVar;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        h hVar;
        ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
        if (viewTreeObserver.isAlive() && (hVar = this.b.d) != null) {
            viewTreeObserver.removeOnPreDrawListener(hVar);
        }
        n.b.remove(this.a);
        n.c();
    }
}
