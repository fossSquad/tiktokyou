package Z;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.animation.AnimationUtils;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class ln extends View {
    public final Paint a;
    public final Rect b;
    public final float c;
    public float d;
    public float[] e;
    public float[] f;
    public int[] g;
    public int h;
    public boolean i;
    public boolean j;
    public final long k;
    public long l;
    public final float[] m;
    public final float[] n;
    public final long[] o;
    public final float[] p;
    public final float[] q;
    public int r;
    public int s;
    public int t;
    public final kn u;

    public ln(sf sfVar, int i) {
        super(sfVar);
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Rect();
        this.e = new float[0];
        this.f = new float[0];
        this.g = new int[0];
        this.l = -1L;
        this.m = new float[3];
        this.n = new float[3];
        this.o = new long[3];
        this.p = new float[3];
        this.q = new float[3];
        this.s = 1;
        this.u = new kn(this);
        this.c = sfVar.getResources().getDisplayMetrics().density;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor((-16777216) | i);
        setClickable(false);
        setFocusable(false);
        setImportantForAccessibility(2);
        this.k = AnimationUtils.currentAnimationTimeMillis();
        for (int i2 = 0; i2 < 3; i2++) {
            this.o[i2] = -1;
        }
    }

    public final void a() {
        if (!this.i && isAttachedToWindow() && getVisibility() == 0 && getWindowVisibility() == 0) {
            if (!this.j) {
                invalidate();
            } else {
                this.i = true;
                postOnAnimation(this.u);
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Display display = getDisplay();
        this.s = Math.max(1, Math.round((display != null ? display.getRefreshRate() : 60.0f) / 60.0f));
        boolean areAnimatorsEnabled = ValueAnimator.areAnimatorsEnabled();
        this.j = areAnimatorsEnabled;
        this.l = areAnimatorsEnabled ? AnimationUtils.currentAnimationTimeMillis() : -1L;
        a();
    }

    @Override
    public final void onDetachedFromWindow() {
        this.i = false;
        removeCallbacks(this.u);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        long j;
        int i;
        float f;
        float f2;
        boolean z;
        float f3;
        float f4;
        float f5;
        boolean z2;
        if (this.h == 0) {
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f6 = this.j ? (float) (currentAnimationTimeMillis - this.k) : 0.0f;
        float f7 = 8.975979E-4f * f6;
        float f8 = f6 * 5.7119865E-4f;
        long j2 = this.l;
        long j3 = 0;
        long j4 = j2 >= 0 ? currentAnimationTimeMillis - j2 : Long.MAX_VALUE;
        boolean z3 = j4 < 940;
        long j5 = -1;
        if (!z3) {
            this.l = -1L;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            j = j3;
            i = 3;
            f = 1.0f;
            if (i2 >= 3) {
                break;
            }
            long[] jArr = this.o;
            long j6 = jArr[i2];
            long j7 = j5;
            if (j6 >= j) {
                long j8 = currentAnimationTimeMillis - j6;
                if (j8 >= 1300) {
                    jArr[i2] = j7;
                } else {
                    float f9 = (float) j8;
                    float f10 = 1.0f - (f9 / 1300.0f);
                    this.p[i2] = 0.42f * f9;
                    float min = Math.min(1.0f, f9 / 140.0f);
                    this.q[i2] = (2.0f - min) * f10 * min;
                    i3++;
                }
            }
            i2++;
            j3 = j;
            j5 = j7;
        }
        canvas.save();
        float f11 = this.c;
        canvas.scale(f11, f11);
        int i4 = 0;
        while (i4 < this.h) {
            float f12 = this.e[i4];
            float f13 = this.f[i4];
            if (i3 > 0) {
                int i5 = 0;
                f3 = 0.0f;
                while (i5 < i) {
                    if (this.o[i5] < j) {
                        f5 = f;
                        z2 = z3;
                    } else {
                        float f14 = f12 - this.m[i5];
                        float f15 = f13 - this.n[i5];
                        float f16 = (f15 * f15) + (f14 * f14);
                        f5 = f;
                        z2 = z3;
                        float abs = Math.abs(((float) Math.sqrt(f16)) - this.p[i5]);
                        if (abs < 16.0f) {
                            float f17 = f5 - (abs / 16.0f);
                            f3 = Math.max(f3, (3.0f - (f17 * 2.0f)) * f17 * f17 * this.q[i5]);
                        }
                    }
                    i5++;
                    z3 = z2;
                    f = f5;
                    i = 3;
                }
                f2 = f;
                z = z3;
            } else {
                f2 = f;
                z = z3;
                f3 = 0.0f;
            }
            int round = Math.round(140.25f * f3) + this.g[i4];
            if (round <= 0) {
                f4 = f7;
            } else {
                f4 = f7;
                float max = (f3 * 1.7f) + Math.max(0.8f, Math.min(2.4f, (((float) Math.sin(((0.11f * f13) + (0.021f * f12)) - f8)) * 0.25f) + (((float) Math.sin(((0.052f * f12) - (0.035f * f13)) + f7)) * 0.45f) + 1.55f));
                if (z) {
                    float max2 = (((float) j4) - Math.max(0.0f, ((f2 - (f12 / this.d)) / 0.5f) * 520.0f)) / 420.0f;
                    if (max2 > 0.0f) {
                        if (max2 < f2) {
                            float f18 = max2 - f2;
                            max *= (1.70158f * f18 * f18) + (2.70158f * f18 * f18 * f18) + f2;
                        }
                    }
                }
                this.a.setAlpha(Math.min(255, round));
                canvas.drawCircle(f12, f13, max, this.a);
            }
            i4++;
            f7 = f4;
            z3 = z;
            f = f2;
            i = 3;
        }
        canvas.restore();
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = this.c;
        float f2 = i / f;
        float f3 = i2 / f;
        this.d = f2;
        int i5 = 0;
        if (f2 > 0.0f && f3 > 0.0f) {
            float f4 = f2 - 201.2f;
            int ceil = ((int) Math.ceil((f2 + f3) / 6.0f)) + 2;
            int i6 = (ceil * 2) + 1;
            int i7 = i6 * i6;
            float[] fArr = new float[i7];
            float[] fArr2 = new float[i7];
            int[] iArr = new int[i7];
            int i8 = -ceil;
            for (int i9 = i8; i9 <= ceil; i9++) {
                for (int i10 = i8; i10 <= ceil; i10++) {
                    float f5 = i9;
                    float f6 = i10;
                    float f7 = (2.0f * f6) + (7.6f * f5) + f4;
                    float f8 = (f6 * (-10.0f)) + (f5 * 6.75f) + 6.25f;
                    if (f7 >= -4.1000004f && f7 <= f2 + 4.1000004f && f8 >= -4.1000004f && f8 <= 4.1000004f + f3) {
                        float max = Math.max(0.0f, Math.min(1.0f, ((f7 / f2) - 0.5f) / 0.5f));
                        fArr[i5] = f7;
                        fArr2[i5] = f8;
                        iArr[i5] = Math.round(max * 76.5f);
                        i5++;
                    }
                }
            }
            this.e = fArr;
            this.f = fArr2;
            this.g = iArr;
            this.h = i5;
            return;
        }
        this.h = 0;
    }

    @Override
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            a();
        } else {
            this.i = false;
            removeCallbacks(this.u);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            a();
        } else {
            this.i = false;
            removeCallbacks(this.u);
        }
    }
}
