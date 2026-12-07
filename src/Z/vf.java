package Z;

import android.view.MotionEvent;
import android.view.View;
import android.widget.ScrollView;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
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
        } else if (motionEvent.getActionMasked() == 2 && getScrollY() <= 0 && motionEvent.getY() - this.a > this.d.b.a(12.0f)) {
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
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.d.g.get() && !this.c) {
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            if (this.c) {
                this.c = false;
                if (this.b >= this.d.b.a(72.0f)) {
                    this.d.b();
                } else if (!this.d.g.get()) {
                    this.b = 0.0f;
                    this.d.f();
                }
                this.b = 0.0f;
                return true;
            }
        } else if (actionMasked == 2) {
            if (!this.c && getScrollY() <= 0 && motionEvent.getY() - this.a > this.d.b.a(12.0f)) {
                this.c = true;
            }
            if (this.c) {
                float fMin = Math.min(Math.max(0.0f, (motionEvent.getY() - this.a) * 0.45f), this.d.b.a(120.0f));
                this.b = fMin;
                this.d.a(fMin);
                return true;
            }
        } else if (actionMasked == 3) {
            if (this.c) {
                this.c = false;
                if (this.b >= this.d.b.a(72.0f)) {
                    this.d.b();
                } else if (!this.d.g.get()) {
                    this.b = 0.0f;
                    this.d.f();
                }
                this.b = 0.0f;
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
