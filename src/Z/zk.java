package Z;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class zk extends AnimatorListenerAdapter {
    public final  al a;

    public zk(al alVar) {
        this.a = alVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        al alVar = this.a;
        alVar.R = -1;
        alVar.T = 1.0f;
        alVar.invalidate();
    }
}
