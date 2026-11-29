package Z;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class bl extends View {
    public static final int[] j = {-2013356, -1947071, -2011862, -2272247, -2990075, -3643131, -4231164, -4753905, -5276911, -5734647, -6192376, -6715633, -7304692, -7959023, -8809969, -9857269, -11559669, -14245593, -16735926, -16212126, -16343438, -16605826, -15492217, -15361392, -16278888, -15951960, -15100498, -16608072, -15560000, -16543539, -15757863, -16217875, -13401354, -11567881, -10258442, -9145612, -8163856, -7313173, -6528028, -5808420, -5154094, -4565305, -4042053, -3518801, -3126367, -2799213, -2472060, -2210187, -2079131, -2013356};
    public final Paint a;
    public final Paint b;
    public final RectF c;
    public final float d;
    public final float e;
    public final float f;
    public float g;
    public int h;
    public IntConsumer i;

    public bl(u uVar, int i) {
        super(uVar);
        this.a = new Paint(1);
        this.b = new Paint(1);
        this.c = new RectF();
        float f = uVar.getResources().getDisplayMetrics().density;
        this.d = f;
        this.e = 10.0f * f;
        this.f = f * 5.0f;
        this.h = i;
        float f2 = 0.0f;
        int i2 = Integer.MAX_VALUE;
        int i3 = 0;
        while (true) {
            int[] iArr = j;
            if (i3 < 50) {
                int i4 = iArr[i3];
                int red = Color.red(i) - Color.red(i4);
                int green = Color.green(i) - Color.green(i4);
                int blue = Color.blue(i) - Color.blue(i4);
                int i5 = (blue * blue) + (green * green) + (red * red);
                if (i5 < i2) {
                    f2 = i3 / 49;
                    i2 = i5;
                }
                i3++;
            } else {
                this.g = f2;
                setClickable(true);
                return;
            }
        }
    }

    public final void a(float f) {
        int a;
        float width = getWidth();
        float f2 = this.e;
        float f3 = width - f2;
        if (f3 <= 0.0f) {
            return;
        }
        float max = Math.max(0.0f, Math.min(1.0f, (f - (f2 / 2.0f)) / f3));
        this.g = max;
        float max2 = Math.max(0.0f, Math.min(1.0f, max));
        int[] iArr = j;
        float f4 = max2 * 49;
        int floor = (int) Math.floor(f4);
        int min = Math.min(49, floor + 1);
        float f5 = f4 - floor;
        if (f5 <= 0.0f) {
            a = iArr[floor];
        } else {
            a = cl.a(iArr[floor], iArr[min], f5);
        }
        this.h = a;
        invalidate();
        IntConsumer intConsumer = this.i;
        if (intConsumer != null) {
            intConsumer.accept(this.h);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f = this.f;
        float f2 = (height - f) / 2.0f;
        this.c.set(0.0f, f2, width, f + f2);
        this.a.setShader(new LinearGradient(0.0f, 0.0f, width, 0.0f, j, (float[]) null, Shader.TileMode.CLAMP));
        RectF rectF = this.c;
        float f3 = this.f / 2.0f;
        canvas.drawRoundRect(rectF, f3, f3, this.a);
        this.a.setShader(null);
        float f4 = (width - this.e) * this.g;
        float f5 = this.d * 15.0f;
        float f6 = (height - f5) / 2.0f;
        this.b.setColor(this.h);
        float f7 = this.d * 4.0f;
        canvas.drawRoundRect(f4, f6, f4 + this.e, f6 + f5, f7, f7, this.b);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (motionEvent.getActionMasked()) {
            case 0:
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                a(motionEvent.getX());
                return true;
            case 1:
            case 3:
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
                return true;
            case 2:
                a(motionEvent.getX());
                return true;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
