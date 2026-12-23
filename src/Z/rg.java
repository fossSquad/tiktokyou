package Z;

import android.widget.AbsListView;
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
