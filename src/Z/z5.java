package Z;

import android.graphics.Rect;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ScrollView;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class z5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public int a = -1;
    public final  FrameLayout b;
    public final  c6 c;

    public z5(c6 c6Var, FrameLayout frameLayout) {
        this.c = c6Var;
        this.b = frameLayout;
    }

    @Override
    public final void onGlobalLayout() {
        Rect rect = new Rect();
        this.b.getWindowVisibleDisplayFrame(rect);
        int height = this.b.getRootView().getHeight() - rect.bottom;
        if (height < this.c.a(100.0f)) {
            height = 0;
        }
        if (height == this.a) {
            return;
        }
        this.a = height;
        int max = height > 0 ? Math.max(0, height - this.c.c) : 0;
        this.c.h.setTranslationY(-max);
        c6 c6Var = this.c;
        ScrollView scrollView = c6Var.i;
        int a = c6Var.a(16.0f);
        int a2 = this.c.a(56.0f);
        c6 c6Var2 = this.c;
        scrollView.setPadding(a, a2 + c6Var2.b, c6Var2.a(16.0f), this.c.a(96.0f) + this.c.c + max);
    }
}
