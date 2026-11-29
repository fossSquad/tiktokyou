package Z;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class ic extends AnimatorListenerAdapter {
    public boolean a;
    public final  jc b;
    public final  Runnable c;

    public ic(jc jcVar, Runnable runnable) {
        this.b = jcVar;
        this.c = runnable;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        this.a = true;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        jc jcVar = this.b;
        if (jcVar.g == animator) {
            jcVar.g = null;
        }
        Runnable runnable = this.c;
        if (runnable == null || this.a) {
            return;
        }
        runnable.run();
    }
}
