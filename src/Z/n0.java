package Z;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class n0 extends AnimatorListenerAdapter {
    public final  o0 a;
    public final  ViewGroup.LayoutParams b;
    public final  View c;

    public n0(o0 o0Var, ViewGroup.LayoutParams layoutParams, View view) {
        this.a = o0Var;
        this.b = layoutParams;
        this.c = view;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        if (this.a.i == animator) {
            this.b.height = -2;
            this.c.requestLayout();
            this.a.i = null;
        }
    }
}
