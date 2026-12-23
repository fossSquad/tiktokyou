package Z;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;

public final class lo extends View {
    public int A;
    public float B;
    public float C;
    public int D;
    public int E;
    public float F;
    public boolean G;
    public int H;
    public int I;
    public float J;
    public int K;
    public float L;
    public final float[] a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final Drawable k;
    public final Drawable l;
    public final pn m;
    public final Paint n;
    public final Paint o;
    public final RectF p;
    public final Path q;
    public final float[] r;
    public final float[] s;
    public final float t;
    public final int u;
    public final ScaleGestureDetector v;
    public int w;
    public int x;
    public float y;
    public boolean z;

    public lo(Context context, short[] sArr, int i, boolean z, int i2, int i3, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2, pn pnVar) {
        super(context);
        this.n = new Paint(1);
        this.o = new Paint(1);
        this.p = new RectF();
        this.q = new Path();
        this.r = new float[8];
        this.s = new float[8];
        this.D = 0;
        this.E = -1;
        this.K = 1;
        this.L = 1.0f;
        int max = Math.max(1, i);
        this.b = max;
        this.c = i2;
        this.d = i3;
        this.e = (i2 & 16777215) | 1627389952;
        this.f = z ? -14803426 : -723722;
        this.g = z ? -11184806 : -3815990;
        this.h = z ? -11908528 : -15329245;
        this.i = z ? -13882324 : -1;
        this.j = z ? -1 : -15329245;
        this.k = bitmapDrawable;
        this.l = bitmapDrawable2;
        this.m = pnVar;
        this.t = getResources().getDisplayMetrics().density;
        this.u = ViewConfiguration.get(context).getScaledTouchSlop();
        this.C = max;
        int min = Math.min(600, Math.max(120, i * 2));
        this.a = new float[min];
        float f = 0.08f;
        for (int i4 = 0; i4 < min; i4++) {
            long j = i4;
            long j2 = min;
            int length = (int) (((j + 1) * sArr.length) / j2);
            int i5 = 0;
            for (int length2 = (int) ((sArr.length * j) / j2); length2 < length; length2 += 4) {
                int abs = Math.abs((int) sArr[length2]);
                if (abs > i5) {
                    i5 = abs;
                }
            }
            float f2 = i5 / 32768.0f;
            this.a[i4] = f2;
            if (f2 > f) {
                f = f2;
            }
        }
        for (int i6 = 0; i6 < min; i6++) {
            this.a[i6] = Math.max(0.08f, (float) Math.pow(r1[i6] / f, 0.72d));
        }
        this.o.setStyle(Paint.Style.STROKE);
        this.o.setStrokeCap(Paint.Cap.ROUND);
        this.o.setStrokeWidth(this.t * 2.0f);
        this.v = new ScaleGestureDetector(context, new ko(this, pnVar));
        setFocusable(true);
        setClickable(true);
    }

    public final float a(float f) {
        return (Math.max(1.0f, getWidth() - ((this.t * 14.0f) * 2.0f)) * ((f - this.B) / this.C)) + (this.t * 14.0f);
    }

    @Override
    public final boolean canScrollVertically(int i) {
        return this.D != 0 || super.canScrollVertically(i);
    }

    @Override
    public final void onDetachedFromWindow() {
        a();
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        Canvas canvas2;
        float f3;
        float f4;
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0 || this.b <= 0) {
            return;
        }
        float f5 = this.t;
        float f6 = f5 * 14.0f;
        float f7 = 6.0f * f5;
        float f8 = (44.0f * f5) + f7;
        float f9 = f5 * 10.0f;
        float f10 = f5 * 4.0f;
        float f11 = (48.0f * f5) + f10;
        float f12 = f5 * 2.0f;
        float f13 = f12 + f10;
        float f14 = f11 - f12;
        float f15 = height;
        float f16 = f15 * 0.5f;
        float f17 = 16.0f * f5;
        float f18 = f5 * 3.0f;
        this.n.setColor(this.f);
        float f19 = width;
        this.p.set(0.0f, f7, f19, f8);
        canvas.drawRoundRect(this.p, f9, f9, this.n);
        canvas.save();
        canvas.clipRect(0.0f, f7, f19, f8);
        this.o.setColor(this.g);
        float f20 = this.t * 2.0f;
        a(canvas, f20, f19 - f20, f18, f16, f12, f17);
        canvas.restore();
        float a = a(this.w);
        float a2 = a(this.x);
        float f21 = a - f6;
        float f22 = a2 + f6;
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, f19, f15);
        this.n.setColor(this.h);
        this.p.set(f21, f10, f22, f11);
        canvas.drawRoundRect(this.p, f9, f9, this.n);
        int i = this.A;
        if (i == 1) {
            this.n.setColor(this.c);
            a(canvas, f21, f10, a, f11, f9, true);
            f2 = f21;
            f = a;
            canvas2 = canvas;
            f3 = a2;
        } else {
            f = a;
            f2 = f21;
            if (i == 2) {
                this.n.setColor(this.c);
                canvas2 = canvas;
                a(canvas2, a2, f10, f22, f11, f9, false);
                f3 = a2;
            } else {
                canvas2 = canvas;
                f3 = a2;
            }
        }
        Drawable drawable = this.k;
        float f23 = f6 * 0.5f;
        float f24 = f2 + f23;
        if (drawable == null) {
            f4 = 12.0f;
        } else {
            int round = Math.round(this.t * 10.0f);
            int round2 = Math.round(this.t * 12.0f);
            f4 = 12.0f;
            int round3 = Math.round(f24 - (round * 0.5f));
            int round4 = Math.round(f16 - (round2 * 0.5f));
            drawable.setBounds(round3, round4, round + round3, round2 + round4);
            drawable.setColorFilter(-1, PorterDuff.Mode.SRC_IN);
            drawable.draw(canvas2);
        }
        Drawable drawable2 = this.l;
        float f25 = f3 + f23;
        if (drawable2 != null) {
            int round5 = Math.round(this.t * 10.0f);
            int round6 = Math.round(this.t * f4);
            int round7 = Math.round(f25 - (round5 * 0.5f));
            int round8 = Math.round(f16 - (round6 * 0.5f));
            drawable2.setBounds(round7, round8, round5 + round7, round6 + round8);
            drawable2.setColorFilter(-1, PorterDuff.Mode.SRC_IN);
            drawable2.draw(canvas2);
        }
        if (f3 > f) {
            float f26 = this.t * 2.0f;
            this.n.setColor(this.d);
            this.p.set(f, f13, f3, f14);
            canvas2.drawRoundRect(this.p, f26, f26, this.n);
            float a3 = a(this.y);
            canvas2.save();
            canvas2.clipRect(f, f13, f3, f14);
            if (!this.z) {
                this.o.setColor(isEnabled() ? this.c : this.g);
                float f27 = this.t * 2.0f;
                canvas2 = canvas;
                a(canvas2, f27, f19 - f27, f18, f16, f12, f17);
            } else {
                float max = Math.max(f, Math.min(f3, a3));
                canvas2.save();
                canvas2.clipRect(f, f13, max, f14);
                this.o.setColor(this.c);
                float f28 = this.t * 2.0f;
                a(canvas2, f28, f19 - f28, f18, f16, f12, f17);
                canvas2.restore();
                canvas2.save();
                canvas2.clipRect(max, f13, f3, f14);
                this.o.setColor(this.e);
                float f29 = this.t * 2.0f;
                a(canvas2, f29, f19 - f29, f18, f16, f12, f17);
                canvas.restore();
                canvas2 = canvas;
            }
            canvas2.restore();
        }
        float a4 = a(this.y);
        float f30 = this.t;
        if (a4 >= (-4.0f) * f30 && a4 <= (f30 * 4.0f) + f19) {
            this.n.setColor(this.i);
            RectF rectF = this.p;
            float f31 = this.t * 2.0f;
            rectF.set(a4 - f31, 0.0f, f31 + a4, f15);
            RectF rectF2 = this.p;
            float f32 = this.t * 2.0f;
            canvas2.drawRoundRect(rectF2, f32, f32, this.n);
            this.n.setColor(this.j);
            RectF rectF3 = this.p;
            float f33 = this.t * 1.0f;
            rectF3.set(a4 - f33, f33, a4 + f33, f15 - f33);
            RectF rectF4 = this.p;
            float f34 = this.t * 1.0f;
            canvas2.drawRoundRect(rectF4, f34, f34, this.n);
        }
        canvas2.restore();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (isEnabled()) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (isEnabled()) {
            if (i == 21 || i == 22) {
                int i2 = i == 21 ? -1 : 1;
                if (this.K == 1) {
                    pn pnVar = this.m;
                    int i3 = this.w + i2;
                    int i4 = this.x - 5;
                    int[] iArr = mo.a;
                    pnVar.a(Math.max(0, Math.min(i4, i3)), this.x, 1);
                } else {
                    pn pnVar2 = this.m;
                    int i5 = this.w;
                    int i6 = this.x + i2;
                    int i7 = this.b;
                    int[] iArr2 = mo.a;
                    pnVar2.a(i5, Math.max(i5 + 5, Math.min(i7, i6)), 2);
                }
                return true;
            }
            if (i == 19 || i == 20) {
                int i8 = i == 19 ? 1 : 2;
                this.K = i8;
                this.m.a(i8);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled() || this.b < 5) {
            return false;
        }
        this.v.onTouchEvent(motionEvent);
        if (this.v.isInProgress()) {
            a();
            return true;
        }
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.E = motionEvent.getPointerId(0);
                this.F = motionEvent.getX();
                this.G = false;
                float f = this.t * 14.0f;
                float a = a(this.w);
                float a2 = a(this.x);
                float f2 = f * 0.5f;
                float f3 = this.t * 24.0f;
                float abs = Math.abs(this.F - (a - f2));
                float abs2 = Math.abs(this.F - (f2 + a2));
                if (Math.min(abs, abs2) <= f3) {
                    int i = abs <= abs2 ? 1 : 2;
                    this.D = i;
                    this.K = i;
                } else {
                    float f4 = this.F;
                    if (f4 >= a && f4 <= a2) {
                        this.D = 3;
                    } else if (this.C < this.b - 0.5f) {
                        this.D = 4;
                    } else {
                        this.D = 3;
                    }
                }
                this.H = this.w;
                this.I = this.x;
                this.J = this.B;
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                return true;
            case 1:
                if (!this.G) {
                    int i2 = this.D;
                    if (i2 == 1) {
                        this.m.a(this.A != 1 ? 1 : 0);
                    } else if (i2 == 2) {
                        this.m.a(this.A != 2 ? 2 : 0);
                    } else if (this.A != 0) {
                        this.m.a(0);
                    } else if (this.C >= this.b - 0.5f) {
                        int i3 = this.x - this.w;
                        int round = Math.round((((this.F - (this.t * 14.0f)) / Math.max(1.0f, getWidth() - ((this.t * 14.0f) * 2.0f))) * this.C) + this.B) - (i3 / 2);
                        int i4 = this.b - i3;
                        int[] iArr = mo.a;
                        int max = Math.max(0, Math.min(i4, round));
                        this.m.a(max, i3 + max, 0);
                    }
                }
                a();
                super.performClick();
                return true;
            case 2:
                int findPointerIndex = motionEvent.findPointerIndex(this.E);
                if (this.D == 0 || findPointerIndex < 0) {
                    return false;
                }
                float x = motionEvent.getX(findPointerIndex) - this.F;
                if (!this.G && Math.abs(x) > this.u * 0.4f) {
                    this.G = true;
                }
                if (!this.G) {
                    return true;
                }
                float max2 = (x / Math.max(1.0f, getWidth() - ((this.t * 14.0f) * 2.0f))) * this.C;
                int round2 = Math.round(max2);
                int i5 = this.D;
                if (i5 == 1) {
                    int i6 = this.H + round2;
                    int i7 = this.I - 5;
                    int[] iArr2 = mo.a;
                    int max3 = Math.max(0, Math.min(i7, i6));
                    if (max3 != this.w || this.A != 1) {
                        this.m.a(max3, this.x, 1);
                    }
                } else if (i5 == 2) {
                    int i8 = this.I + round2;
                    int i9 = this.H + 5;
                    int i10 = this.b;
                    int[] iArr3 = mo.a;
                    int max4 = Math.max(i9, Math.min(i10, i8));
                    if (max4 != this.x || this.A != 2) {
                        this.m.a(this.w, max4, 2);
                    }
                } else if (i5 == 3) {
                    int i11 = this.I;
                    int i12 = this.H;
                    int i13 = i11 - i12;
                    int i14 = i12 + round2;
                    int i15 = this.b - i13;
                    int[] iArr4 = mo.a;
                    int max5 = Math.max(0, Math.min(i15, i14));
                    int i16 = i13 + max5;
                    if (max5 != this.w || i16 != this.x || this.A != 0) {
                        this.m.a(max5, i16, 0);
                    }
                } else if (i5 == 4) {
                    float f5 = this.J - max2;
                    float max6 = Math.max(0.0f, this.b - this.C);
                    int[] iArr5 = mo.a;
                    float max7 = Math.max(0.0f, Math.min(max6, f5));
                    if (Math.abs(max7 - this.B) > 0.05f) {
                        this.B = max7;
                        invalidate();
                        pn pnVar = this.m;
                        float f6 = this.B;
                        jo joVar = pnVar.a;
                        joVar.H = f6;
                        joVar.u();
                    }
                }
                return true;
            case 3:
                a();
                return true;
            case 4:
            case 5:
            default:
                return true;
            case 6:
                if (motionEvent.getPointerId(motionEvent.getActionIndex()) == this.E) {
                    a();
                }
                return true;
        }
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (isEnabled() && (i == 4096 || i == 8192)) {
            int i2 = i == 4096 ? 1 : -1;
            if (this.K == 1) {
                pn pnVar = this.m;
                int i3 = this.w + i2;
                int i4 = this.x - 5;
                int[] iArr = mo.a;
                pnVar.a(Math.max(0, Math.min(i4, i3)), this.x, 1);
            } else {
                pn pnVar2 = this.m;
                int i5 = this.w;
                int i6 = this.x + i2;
                int i7 = this.b;
                int[] iArr2 = mo.a;
                pnVar2.a(i5, Math.max(i5 + 5, Math.min(i7, i6)), 2);
            }
            return true;
        }
        return super.performAccessibilityAction(i, bundle);
    }

    @Override
    public final boolean performClick() {
        super.performClick();
        return true;
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        Canvas canvas2;
        float f7 = f;
        while (f7 <= f2) {
            float max = (((f7 - (this.t * 14.0f)) / Math.max(1.0f, getWidth() - ((this.t * 14.0f) * 2.0f))) * this.C) + this.B;
            float f8 = 0.0f;
            if (max < 0.0f) {
                canvas2 = canvas;
            } else {
                float f9 = this.b;
                if (max > f9) {
                    canvas2 = canvas;
                } else {
                    if (max >= 0.0f && max <= f9) {
                        int round = Math.round((max / f9) * (this.a.length - 1));
                        int length = this.a.length - 1;
                        int[] iArr = mo.a;
                        f8 = this.a[Math.max(0, Math.min(length, round))];
                    }
                    float f10 = ((f6 - f5) * f8) + f5;
                    canvas2 = canvas;
                    canvas2.drawLine(f7, f4 - f10, f7, f4 + f10, this.o);
                }
            }
            f7 += f3;
            canvas = canvas2;
        }
    }

    public final void a() {
        this.D = 0;
        this.E = -1;
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, float f5, boolean z) {
        this.q.reset();
        this.p.set(f, f2, f3, f4);
        float[] fArr = z ? this.r : this.s;
        if (z) {
            fArr[0] = f5;
            fArr[1] = f5;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f5;
            fArr[7] = f5;
        } else {
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = f5;
            fArr[3] = f5;
            fArr[4] = f5;
            fArr[5] = f5;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
        }
        this.q.addRoundRect(this.p, fArr, Path.Direction.CW);
        canvas.drawPath(this.q, this.n);
    }
}
