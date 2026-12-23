package Z;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class dp extends AnimatorListenerAdapter {
    public final  ep a;

    public dp(ep epVar) {
        this.a = epVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ep epVar = this.a;
        if (epVar.l == animator) {
            epVar.l = null;
        }
    }
}
