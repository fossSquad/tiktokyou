package Z;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class mn extends AnimatorListenerAdapter {
    public final  int a;
    public final  nn b;

    public mn(nn nnVar, int i) {
        this.b = nnVar;
        this.a = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.b.c(this.a);
        this.b.i = null;
    }
}
