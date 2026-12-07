package Z;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class w extends Drawable {
    public final Paint a;
    public final int b;

    public w(int i, int i2) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = i2;
        paint.setColor(i);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(i2 * 2.0f);
    }

    @Override
    public final void draw(Canvas canvas) {
        float f = getBounds().left;
        float f2 = getBounds().top;
        for (int i = 0; i < 3; i++) {
            int i3 = this.b;
            float f3 = f2 + (((i * 6) + 2) * i3);
            canvas.drawCircle((i3 * 2) + f, f3, i3 * 1.3f, this.a);
            int i2 = this.b;
            canvas.drawLine(f + (i2 * 7), f3, f + (i2 * 21), f3, this.a);
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return this.b * 16;
    }

    @Override
    public final int getIntrinsicWidth() {
        return this.b * 22;
    }

    @Override
    public final int getOpacity() {
        return -3;
    }

    @Override
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }
}
