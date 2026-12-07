package com.windukk.mod.utils;

import Z.jc;
import com.windukk.mod.hooks.EdgeSpeedupHooks;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class b {
    public final jc a;
    public final View b;
    public final a c;
    public final int d;
    public final float e;
    public final float f;
    public final int[] g = new int[2];
    public float h;
    public float i;
    public float j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public VelocityTracker o;

    public b(jc jcVar, View view, a aVar) {
        this.a = jcVar;
        this.b = view;
        this.c = aVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        this.d = viewConfiguration.getScaledTouchSlop();
        this.e = viewConfiguration.getScaledMinimumFlingVelocity() * 4.0f;
        this.f = view.getResources().getDisplayMetrics().density * 40.0f;
    }

    public final boolean a(MotionEvent motionEvent) {
        switch (motionEvent.getActionMasked()) {
            case 0:
                a();
                this.h = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                this.i = rawY;
                this.j = rawY;
                boolean z = !this.a.f && b(this.b, this.h, rawY);
                this.k = z;
                if (z) {
                    this.b.getLocationOnScreen(this.g);
                    this.m = this.i - ((float) this.g[1]) <= this.f;
                    VelocityTracker obtain = VelocityTracker.obtain();
                    this.o = obtain;
                    if (obtain != null) {
                        MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                        obtain2.setLocation(motionEvent.getRawX(), motionEvent.getRawY());
                        obtain.addMovement(obtain2);
                        obtain2.recycle();
                    }
                }
                return this.a.a(motionEvent);
            case 1:
            case 3:
                if (this.k && this.l) {
                    VelocityTracker velocityTracker = this.o;
                    if (velocityTracker != null) {
                        MotionEvent obtain3 = MotionEvent.obtain(motionEvent);
                        obtain3.setLocation(motionEvent.getRawX(), motionEvent.getRawY());
                        velocityTracker.addMovement(obtain3);
                        obtain3.recycle();
                    }
                    this.o.computeCurrentVelocity(1000);
                    float yVelocity = this.o.getYVelocity();
                    boolean z2 = motionEvent.getActionMasked() == 1;
                    a aVar = this.c;
                    if (aVar != null) {
                        aVar.a(z2 ? -yVelocity : 0.0f);
                    }
                    boolean z3 = this.a.d > ((float) this.b.getHeight()) * 0.3f && yVelocity > (-this.e);
                    boolean z4 = yVelocity > this.e && (this.c == null || this.a.d > 0.0f);
                    a();
                    if (z2) {
                        jc jcVar = this.a;
                        if (jcVar.e && (z3 || z4)) {
                            jcVar.dismiss();
                            return true;
                        }
                    }
                    jc jcVar2 = this.a;
                    if (jcVar2.d != 0.0f) {
                        EdgeSpeedupHooks.a(jcVar2, 0.0f, 320L, new OvershootInterpolator(1.5f), null);
                    }
                    return true;
                }
                a();
                return this.a.a(motionEvent);
            case 2:
                if (!this.k) {
                    return this.a.a(motionEvent);
                }
                VelocityTracker velocityTracker2 = this.o;
                if (velocityTracker2 != null) {
                    MotionEvent obtain4 = MotionEvent.obtain(motionEvent);
                    obtain4.setLocation(motionEvent.getRawX(), motionEvent.getRawY());
                    velocityTracker2.addMovement(obtain4);
                    obtain4.recycle();
                }
                float rawY2 = motionEvent.getRawY();
                float abs = Math.abs(motionEvent.getRawX() - this.h);
                float f = rawY2 - this.i;
                if (!this.l && abs > this.d && abs > Math.abs(f)) {
                    this.n = true;
                }
                if (!this.l && !this.n && Math.abs(f) > this.d && Math.abs(f) > abs && (this.m || this.a.d > 0.0f || (rawY2 > this.j && !a(this.b, this.h, this.i)))) {
                    MotionEvent obtain5 = MotionEvent.obtain(motionEvent);
                    obtain5.setAction(3);
                    this.a.a(obtain5);
                    obtain5.recycle();
                    ValueAnimator valueAnimator = this.a.g;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    a aVar2 = this.c;
                    if (aVar2 != null) {
                        aVar2.start();
                    }
                    this.l = true;
                }
                if (this.l) {
                    if (this.c == null) {
                        float f2 = rawY2 - this.j;
                        jc jcVar3 = this.a;
                        if (!jcVar3.e && f2 > 0.0f) {
                            f2 *= 0.25f;
                        }
                        EdgeSpeedupHooks.a(jcVar3, jcVar3.d + f2);
                    } else {
                        int round = Math.round(this.j) - Math.round(rawY2);
                        float max = Math.max(0.0f, this.a.d);
                        if (round > 0 && max > 0.0f) {
                            int min = Math.min(round, Math.round(max));
                            max -= min;
                            round -= min;
                        }
                        float a = round - this.c.a(round);
                        if (!this.a.e) {
                            a *= 0.25f;
                        }
                        EdgeSpeedupHooks.a(this.a, Math.max(0.0f, max - a));
                    }
                    this.j = rawY2;
                    return true;
                }
                this.j = rawY2;
                return this.a.a(motionEvent);
            default:
                return this.l || this.a.a(motionEvent);
        }
    }

    public final boolean b(View view, float f, float f2) {
        if (view.getVisibility() != 0) {
            return false;
        }
        view.getLocationOnScreen(this.g);
        int i = this.g[0];
        if (f >= i && f < view.getWidth() + i) {
            int i2 = this.g[1];
            if (f2 >= i2 && f2 < view.getHeight() + i2) {
                return true;
            }
        }
        return false;
    }

    public final boolean a(View view, float f, float f2) {
        if (!b(view, f, f2)) {
            return false;
        }
        if (view.canScrollVertically(-1)) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (b(childAt, f, f2)) {
                    return a(childAt, f, f2);
                }
            }
        }
        return false;
    }

    public final void a() {
        this.k = false;
        this.l = false;
        this.n = false;
        VelocityTracker velocityTracker = this.o;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.o = null;
        }
    }
}
