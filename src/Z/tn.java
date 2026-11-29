package Z;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class tn extends FrameLayout {
    public final  fn a;

    public tn(fn fnVar, Activity activity) {
        super(activity);
        this.a = fnVar;
    }

    @Override
    public final void onDetachedFromWindow() {
        this.a.b();
        super.onDetachedFromWindow();
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        int i = getLayoutParams().height;
        fn fnVar = this.a;
        if (i <= fnVar.L || i >= fnVar.M) {
            return false;
        }
        fn.a(fnVar, f2);
        return true;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0 || !this.a.J.canScrollVertically(-1)) {
            iArr[1] = fn.a(this.a, i2);
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        if (i4 < 0) {
            fn.a(this.a, i4);
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        super.onNestedScrollAccepted(view, view2, i);
        fn fnVar = this.a;
        fnVar.b();
        fnVar.O = true;
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return view2 == this.a.J && (i & 2) != 0;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        super.onStopNestedScroll(view);
        fn.a(this.a, 0.0f);
    }
}
