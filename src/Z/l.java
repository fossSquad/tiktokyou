package Z;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

public final class l implements View.OnAttachStateChangeListener {
    public final  ViewGroup a;
    public final  m b;

    public l(ViewGroup viewGroup, m mVar) {
        this.a = viewGroup;
        this.b = mVar;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        k kVar;
        ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
        if (viewTreeObserver.isAlive() && (kVar = this.b.m) != null) {
            viewTreeObserver.removeOnPreDrawListener(kVar);
        }
        n.b.remove(this.a);
        n.c();
    }
}
