package Z;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class g3 extends Drawable {
    public final int a;
    public final Paint b;

    public g3(float f, int i) {
        this.a = i;
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.b = paint;
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float width = bounds.width() * 0.2f;
        float f = bounds.left + width;
        float f2 = bounds.top + width;
        float f3 = bounds.right - width;
        float f4 = bounds.bottom - width;
        canvas.drawLine(f, f2, f3, f4, this.b);
        canvas.drawLine(f3, f2, f, f4, this.b);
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
        this.b.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
    }
}
