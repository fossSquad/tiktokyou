package com.windukk.mod.hooks;

import Z.n;
import android.view.View;
import java.lang.ref.WeakReference;

public final class l implements Runnable, View.OnAttachStateChangeListener {
    public final WeakReference a;
    public final float b;
    public boolean c;
    public int d;
    public int e = 1;

    public l(View view) {
        this.a = new WeakReference(view);
        this.b = view.getTranslationY();
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        if (this.c) {
            this.c = false;
            view.removeCallbacks(this);
            view.setTranslationY(this.b);
            this.d = 0;
        }
        view.removeOnAttachStateChangeListener(this);
        n.c.remove(view);
    }

    @Override
    public final void run() {
        View view = (View) this.a.get();
        if (view == null || !this.c) {
            return;
        }
        if (view.isAttachedToWindow() && view.hasWindowFocus()) {
            int i = this.d + this.e;
            this.d = i;
            if (Math.abs(i) == 5) {
                this.e = -this.e;
            }
            view.setTranslationY((this.d * view.getResources().getDisplayMetrics().density) + this.b);
            view.postDelayed(this, 4000L);
            return;
        }
        if (this.c) {
            this.c = false;
            view.removeCallbacks(this);
            view.setTranslationY(this.b);
            this.d = 0;
        }
    }
}
