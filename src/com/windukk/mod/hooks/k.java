package com.windukk.mod.hooks;

import Z.m;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class k extends AnimatorListenerAdapter {
    public final  m a;

    public k(m mVar) {
        this.a = mVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        m mVar = this.a;
        if (animator != mVar.i) {
            return;
        }
        mVar.i = null;
        if (mVar.c) {
            return;
        }
        mVar.a();
    }
}
