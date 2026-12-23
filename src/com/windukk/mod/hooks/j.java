package com.windukk.mod.hooks;

import Z.lt;
import Z.m;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;

public final class j implements View.OnAttachStateChangeListener {
    public final m a;
    public final lt b = new lt();
    public boolean c;

    public j(m mVar, View view) {
        this.a = mVar;
        view.addOnAttachStateChangeListener(this);
    }

    public final void a(View view, float f) {
        ViewGroup viewGroup;
        int i = Build.VERSION.SDK_INT;
        float transitionAlpha = i >= 29 ? view.getTransitionAlpha() : view.getAlpha();
        lt ltVar = this.b;
        if (transitionAlpha != ltVar.b) {
            ltVar.a = transitionAlpha;
        }
        float f2 = ltVar.a * f;
        ltVar.b = f2;
        boolean z = f > 0.0f && f < 1.0f && f2 > 0.0f;
        if (z != this.c && (!z || (((view instanceof ViewGroup) || view.getClass() == View.class) && (viewGroup = (ViewGroup) this.a.a.get()) != null && viewGroup.getWidth() != 0 && view.getWidth() >= viewGroup.getWidth() && view.getHasOverlappingRendering()))) {
            this.c = z;
            view.forceHasOverlappingRendering(!z);
            view.invalidate();
        }
        if (transitionAlpha == f2) {
            return;
        }
        if (i >= 29) {
            view.setTransitionAlpha(f2);
        } else {
            view.setAlpha(f2);
        }
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        this.a.b.remove(view);
        view.removeOnAttachStateChangeListener(this);
        a(view, 1.0f);
    }

    public final void a(View view) {
        view.removeOnAttachStateChangeListener(this);
        a(view, 1.0f);
    }
}
