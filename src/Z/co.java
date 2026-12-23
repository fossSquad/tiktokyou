package Z;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class co extends AnimatorListenerAdapter {
    public final  ik a;

    public co(ik ikVar) {
        this.a = ikVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ik ikVar = this.a;
        if (ikVar.q == animator) {
            ikVar.q = null;
        }
    }
}
