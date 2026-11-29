package Z;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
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
