package Z;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tg extends AnimatorListenerAdapter {
    public final  fn a;

    public tg(fn fnVar) {
        this.a = fnVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        fn fnVar = this.a;
        if (fnVar.P == animator) {
            fnVar.P = null;
        }
    }
}
