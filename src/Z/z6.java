package Z;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class z6 extends View {
    public static final int[] k = {-32616, -53161, -3601089};
    public static final float[] l = {0.0f, 0.42f, 1.0f};
    public static final int[] m = {-2130720042, 1224700041, 16724055};
    public static final float[] n = {0.0f, 0.42f, 1.0f};
    public final int[] a;
    public final int[] b;
    public final Paint c;
    public final Paint d;
    public final Matrix e;
    public float f;
    public float g;
    public final y6 h;
    public boolean i;
    public long j;

    public z6(sf sfVar, int i) {
        super(sfVar);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Matrix();
        this.h = new y6(this);
        setWillNotDraw(false);
        this.a = a(k, i);
        this.b = a(m, i);
    }

    public static int[] a(int[] iArr, int i) {
        float f;
        if ((i | (-16777216)) == -119980) {
            return iArr;
        }
        float[] a = a(-119980);
        float[] a2 = a(i);
        int[] iArr2 = new int[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float[] a3 = a(iArr[i2]);
            float f3 = (((a2[0] + a3[0]) - a[0]) + 360.0f) % 360.0f;
            float f4 = a[1];
            if (f4 > 0.0f) {
                f = Math.max(0.0f, Math.min(1.0f, (a2[1] * a3[1]) / f4));
            } else {
                f = a2[1];
            }
            float max = Math.max(0.04f, Math.min(0.97f, (a2[2] + a3[2]) - a[2]));
            int i3 = iArr[i2] & (-16777216);
            float abs = (1.0f - Math.abs((max * 2.0f) - 1.0f)) * f;
            float abs2 = (1.0f - Math.abs(((f3 / 60.0f) % 2.0f) - 1.0f)) * abs;
            float f5 = max - (abs / 2.0f);
            float f6;
            float f7;
            float f8;
            if (f3 < 60.0f) {
                f6 = abs;
                f7 = abs2;
                f8 = 0.0f;
            } else if (f3 < 120.0f) {
                f6 = abs2;
                f7 = abs;
                f8 = 0.0f;
            } else if (f3 < 180.0f) {
                f6 = 0.0f;
                f7 = abs;
                f8 = abs2;
            } else if (f3 < 240.0f) {
                f6 = 0.0f;
                f7 = abs2;
                f8 = abs;
            } else if (f3 < 300.0f) {
                f6 = abs2;
                f7 = 0.0f;
                f8 = abs;
            } else {
                f6 = abs;
                f7 = 0.0f;
                f8 = abs2;
            }
            iArr2[i2] = (Math.round((f6 + f5) * 255.0f) << 16) | (Math.round((f7 + f5) * 255.0f) << 8) | Math.round((f8 + f5) * 255.0f) | i3;
        }
        return iArr2;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.j = SystemClock.uptimeMillis();
        a();
    }

    @Override
    public final void onDetachedFromWindow() {
        this.i = false;
        removeCallbacks(this.h);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        Shader shader = this.c.getShader();
        Shader shader2 = this.d.getShader();
        if (width <= 0 || height <= 0 || shader == null || shader2 == null) {
            return;
        }
        float f = width;
        float uptimeMillis = ((float) (SystemClock.uptimeMillis() - this.j)) * 3.926991E-4f;
        float sin = ((float) Math.sin(uptimeMillis)) * f * 0.07f;
        float f2 = height;
        float cos = ((float) Math.cos(0.65f * uptimeMillis)) * f2 * 0.025f;
        float sin2 = (((float) Math.sin(uptimeMillis * 1.4f)) * 0.06f) + 0.94f;
        this.e.setTranslate(0.0f, -cos);
        shader.setLocalMatrix(this.e);
        float f3 = 1.0f / sin2;
        this.e.setScale(f3, f3);
        Matrix matrix = this.e;
        float f4 = this.f;
        float f5 = f4 - ((sin + f4) * f3);
        float f6 = this.g;
        matrix.postTranslate(f5, f6 - ((cos + f6) * f3));
        shader2.setLocalMatrix(this.e);
        canvas.drawRect(0.0f, 0.0f, f, f2, this.c);
        canvas.drawRect(0.0f, 0.0f, f, f2, this.d);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        Paint paint = this.c;
        float f = i2;
        int[] iArr = this.a;
        float[] fArr = l;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, iArr, fArr, tileMode));
        float f2 = i;
        this.f = 0.5f * f2;
        this.g = 0.14f * f;
        this.d.setShader(new RadialGradient(this.f, this.g, Math.max(1.0f, Math.max(f2, f * 0.48f) * 0.72f), this.b, n, tileMode));
    }

    @Override
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            a();
        } else {
            this.i = false;
            removeCallbacks(this.h);
        }
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            a();
        } else {
            this.i = false;
            removeCallbacks(this.h);
        }
    }

    public static float[] a(int i) {
        float f = ((i >> 16) & 255) / 255.0f;
        float f2 = ((i >> 8) & 255) / 255.0f;
        float f3 = (i & 255) / 255.0f;
        float max = Math.max(f, Math.max(f2, f3));
        float min = Math.min(f, Math.min(f2, f3));
        float f4 = max - min;
        float f5 = (min + max) / 2.0f;
        if (f4 == 0.0f) {
            return new float[]{0.0f, 0.0f, f5};
        }
        float abs = f4 / (1.0f - Math.abs((f5 * 2.0f) - 1.0f));
        float f6 = (max == f ? ((f2 - f3) / f4) % 6.0f : max == f2 ? ((f3 - f) / f4) + 2.0f : ((f - f2) / f4) + 4.0f) * 60.0f;
        if (f6 < 0.0f) {
            f6 += 360.0f;
        }
        return new float[]{f6, abs, f5};
    }

    public final void a() {
        if (!this.i && isAttachedToWindow() && getVisibility() == 0 && getWindowVisibility() == 0) {
            this.i = true;
            postOnAnimation(this.h);
        }
    }
}
