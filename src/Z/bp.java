package Z;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.windukk.mod.Main;

public final class bp extends FrameLayout {
    public final  ep a;

    public bp(ep epVar, Activity activity) {
        super(activity);
        this.a = epVar;
    }

    @Override
    public final void onDetachedFromWindow() {
        this.a.a();
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = this.a.b.c.getLayoutParams();
        if (layoutParams != null && layoutParams.height != -2) {
            super.onMeasure(i, i2);
            return;
        }
        ep epVar = this.a;
        int round = Math.round(epVar.a.getResources().getDisplayMetrics().heightPixels * 0.67f);
        epVar.b.getClass();
        int a = Main.dp(168.0f);
        epVar.b.getClass();
        int max = Math.max(Main.dp(140.0f), round - a);
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824) {
            max = Math.min(size, max);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE));
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        ViewGroup.LayoutParams layoutParams = this.a.b.c.getLayoutParams();
        if (layoutParams == null) {
            return false;
        }
        int i = layoutParams.height;
        ep epVar = this.a;
        if (i <= epVar.g || i >= epVar.h) {
            return false;
        }
        epVar.a(f2);
        return true;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0 || !this.a.d.canScrollVertically(-1)) {
            iArr[1] = this.a.b(i2);
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        if (i4 < 0) {
            this.a.b(i4);
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        super.onNestedScrollAccepted(view, view2, i);
        ep epVar = this.a;
        if (epVar.h <= epVar.g) {
            return;
        }
        epVar.a();
        epVar.j = true;
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return view2 == this.a.d && (i & 2) != 0;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        super.onStopNestedScroll(view);
        this.a.a(0.0f);
    }
}
