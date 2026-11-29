package Z;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class zd extends Drawable {
    public final int a;
    public final float[] b;
    public final Paint c;
    public final Path d;

    public zd(int i, float f, int i2, float[] fArr) {
        this.a = i2;
        this.b = fArr;
        Paint paint = new Paint(1);
        paint.setColor(i);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.c = paint;
        this.d = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float width = bounds.width();
        float height = bounds.height();
        this.d.reset();
        int i = 0;
        while (true) {
            int i2 = i + 1;
            float[] fArr = this.b;
            if (i2 < fArr.length) {
                float f = (fArr[i] * width) + bounds.left;
                float f2 = (fArr[i2] * height) + bounds.top;
                if (i == 0) {
                    this.d.moveTo(f, f2);
                } else {
                    this.d.lineTo(f, f2);
                }
                i += 2;
            } else {
                canvas.drawPath(this.d, this.c);
                return;
            }
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return this.a;
    }

    @Override
    public final int getIntrinsicWidth() {
        return this.a;
    }

    @Override
    public final int getOpacity() {
        return -3;
    }

    @Override
    public final void setAlpha(int i) {
        this.c.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.c.setColorFilter(colorFilter);
    }
}
