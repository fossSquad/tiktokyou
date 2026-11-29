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

    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            Z.wf r0 = r5.d
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.g
            boolean r0 = r0.get()
            if (r0 == 0) goto L13
            boolean r0 = r5.c
            if (r0 != 0) goto L13
            boolean r6 = super.onTouchEvent(r6)
            return r6
        L13:
            int r0 = r6.getActionMasked()
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L6f
            r3 = 2
            if (r0 == r3) goto L23
            r3 = 3
            if (r0 == r3) goto L6f
            goto La2
        L23:
            boolean r0 = r5.c
            if (r0 != 0) goto L45
            int r0 = r5.getScrollY()
            if (r0 > 0) goto L45
            float r0 = r6.getY()
            float r3 = r5.a
            float r0 = r0 - r3
            Z.wf r3 = r5.d
            Z.hi r3 = r3.b
            r4 = 1094713344(0x41400000, float:12.0)
            int r3 = r3.a(r4)
            float r3 = (float) r3
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L45
            r5.c = r2
        L45:
            boolean r0 = r5.c
            if (r0 == 0) goto La2
            float r6 = r6.getY()
            float r0 = r5.a
            float r6 = r6 - r0
            r0 = 1055286886(0x3ee66666, float:0.45)
            float r6 = r6 * r0
            float r6 = java.lang.Math.max(r1, r6)
            Z.wf r0 = r5.d
            Z.hi r0 = r0.b
            r1 = 1123024896(0x42f00000, float:120.0)
            int r0 = r0.a(r1)
            float r0 = (float) r0
            float r6 = java.lang.Math.min(r6, r0)
            r5.b = r6
            Z.wf r0 = r5.d
            r0.a(r6)
            return r2
        L6f:
            boolean r0 = r5.c
            if (r0 == 0) goto La2
            r6 = 0
            r5.c = r6
            float r6 = r5.b
            Z.wf r0 = r5.d
            Z.hi r0 = r0.b
            r3 = 1116733440(0x42900000, float:72.0)
            int r0 = r0.a(r3)
            float r0 = (float) r0
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 < 0) goto L8d
            Z.wf r6 = r5.d
            r6.b()
            goto L9e
        L8d:
            Z.wf r6 = r5.d
            java.util.concurrent.atomic.AtomicBoolean r6 = r6.g
            boolean r6 = r6.get()
            if (r6 != 0) goto L9e
            r5.b = r1
            Z.wf r6 = r5.d
            r6.f()
        L9e:
            r5.b = r1
            return r2
        La2:
            boolean r6 = super.onTouchEvent(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.vf.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
