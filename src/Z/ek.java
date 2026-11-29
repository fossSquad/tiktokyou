package Z;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class ek extends AnimatorListenerAdapter {
    public final  WeakReference a;
    public final  ViewGroup b;
    public final  GradientDrawable c;

    public ek(WeakReference weakReference, ViewGroup viewGroup, GradientDrawable gradientDrawable) {
        this.a = weakReference;
        this.b = viewGroup;
        this.c = gradientDrawable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        if (pj.p != animator) {
            return;
        }
        pj.p = null;
        View view = (View) this.a.get();
        if (view != null) {
            ViewGroup viewGroup = this.b;
            GradientDrawable gradientDrawable = this.c;
            pj pjVar = pj.a;
            Rect a = view.isShown() ? pj.a(viewGroup, view) : null;
            if (a == null) {
                a = new Rect();
            }
            if (Intrinsics.areEqual(gradientDrawable.getBounds(), a)) {
                return;
            }
            gradientDrawable.setBounds(a);
            gradientDrawable.invalidateSelf();
        }
    }
}
