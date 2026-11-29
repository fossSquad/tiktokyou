package Z;

import android.view.View;
import android.widget.BaseAdapter;
import ni.shikatu.kotlin.collections.CollectionsKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class bn extends BaseAdapter {
    public final  fn a;

    public bn(fn fnVar) {
        this.a = fnVar;
    }

    public static final void a(fn fnVar, View view) {
        fnVar.a(true);
    }

    @Override
    public final boolean areAllItemsEnabled() {
        return false;
    }

    @Override
    public final int getCount() {
        fn fnVar = this.a;
        if (!fnVar.y.isEmpty() && (fnVar.E || fnVar.F != null)) {
            fn fnVar2 = this.a;
            int size = fnVar2.y.size();
            return ((((size + r0) - 1) / fnVar2.l) * this.a.l) + 1;
        }
        return this.a.y.size();
    }

    @Override
    public final Object getItem(int i) {
        return (tm) CollectionsKt.getOrNull(this.a.y, i);
    }

    @Override
    public final long getItemId(int i) {
        int itemViewType = getItemViewType(i);
        if (itemViewType == 1) {
            return (-i) - 1;
        }
        if (itemViewType != 2) {
            return i;
        }
        return Long.MAX_VALUE;
    }

    @Override
    public final int getItemViewType(int i) {
        if (i < this.a.y.size()) {
            return 0;
        }
        fn fnVar = this.a;
        int size = fnVar.y.size();
        int i2 = fnVar.l;
        return i == (((size + i2) - 1) / i2) * this.a.l ? 2 : 1;
    }

    @Override

    public final android.view.View getView(int r21, android.view.View r22, android.view.ViewGroup r23) {

        throw new UnsupportedOperationException("Method not decompiled: Z.bn.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override
    public final int getViewTypeCount() {
        return 3;
    }

    @Override
    public final boolean hasStableIds() {
        return true;
    }

    @Override
    public final boolean isEnabled(int i) {
        if (i >= this.a.y.size()) {
            fn fnVar = this.a;
            int size = fnVar.y.size();
            int i2 = fnVar.l;
            int i3 = ((size + i2) - 1) / i2;
            fn fnVar2 = this.a;
            if (i != i3 * fnVar2.l || fnVar2.F == null) {
                return false;
            }
        }
        return true;
    }
}
