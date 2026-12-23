package Z;

import android.view.View;

public final class ip implements View.OnAttachStateChangeListener {
    public final  lp a;

    public ip(lp lpVar) {
        this.a = lpVar;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        this.a.a(true);
    }
}
