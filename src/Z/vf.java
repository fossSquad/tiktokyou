package Z;

import android.view.MotionEvent;
import android.view.View;
import android.widget.ScrollView;

public final class vf extends ScrollView {
    public float a;
    public float b;
    public boolean c;
    public final  wf d;
    public final Runnable e;
    public boolean f;

    public vf(wf wfVar, sf sfVar) {
        super(sfVar);
        this.d = wfVar;
        this.e = new Runnable() {
            @Override
            public final void run() {
                vf.this.a();
            }
        };
    }

    public final void a() {
        int scrollY = getScrollY();
        wf wfVar = this.d;
        int max = Math.max(1, wfVar.k.getTop() - wfVar.u);
        if (this.f || scrollY <= 0 || scrollY >= max) {
            return;
        }
        if (scrollY < max / 2.0f) {
            max = 0;
        }
        smoothScrollTo(getScrollX(), max);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f = true;
            removeCallbacks(this.e);
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (actionMasked == 1 || actionMasked == 3 || (actionMasked == 0 && !dispatchTouchEvent)) {
            this.f = false;
            removeCallbacks(this.e);
            int scrollY = getScrollY();
            if (!this.f && scrollY > 0) {
                wf wfVar = this.d;
                if (scrollY < Math.max(1, wfVar.k.getTop() - wfVar.u)) {
                    postDelayed(this.e, 80L);
                }
            }
        }
        return dispatchTouchEvent;
    }

    @Override
    public final void onDetachedFromWindow() {
        this.f = false;
        removeCallbacks(this.e);
        super.onDetachedFromWindow();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.d.g.get()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 0) {
            this.a = motionEvent.getY();
            this.c = false;
        } else if (motionEvent.getActionMasked() == 2 && getScrollY() <= 0 && motionEvent.getY() - this.a > hi.a(this.d.b.a, 12.0f)) {
            this.c = true;
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int max = Math.max(0, View.MeasureSpec.getSize(i2) - this.d.u);
        if (this.d.k.getMinimumHeight() != max) {
            this.d.k.setMinimumHeight(max);
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (i2 != i4) {
            removeCallbacks(this.e);
            int scrollY = getScrollY();
            if (this.f || scrollY <= 0) {
                return;
            }
            wf wfVar = this.d;
            if (scrollY < Math.max(1, wfVar.k.getTop() - wfVar.u)) {
                postDelayed(this.e, 80L);
            }
        }
    }

    @Override

    public final boolean onTouchEvent(android.view.MotionEvent r6) {

        throw new UnsupportedOperationException("Method not decompiled: Z.vf.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
