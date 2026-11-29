package Z;

import android.widget.AbsListView;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class rg implements AbsListView.OnScrollListener {
    public final  fn a;

    public rg(fn fnVar) {
        this.a = fnVar;
    }

    @Override
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
        fn fnVar = this.a;
        if (!fnVar.D || fnVar.E || fnVar.F != null || i2 <= 0) {
            return;
        }
        int i4 = i + i2;
        int size = fnVar.y.size();
        fn fnVar2 = this.a;
        if (i4 >= size - (fnVar2.l * 2)) {
            fnVar2.J.removeCallbacks(fnVar2.S);
            fn fnVar3 = this.a;
            fnVar3.J.post(fnVar3.S);
        }
    }

    @Override
    public final void onScrollStateChanged(AbsListView absListView, int i) {
    }
}
