package Z;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.style.DynamicDrawableSpan;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class w1 extends DynamicDrawableSpan {
    public final BitmapDrawable a;
    public final x1 b;

    public w1(BitmapDrawable bitmapDrawable, x1 x1Var) {
        this.a = bitmapDrawable;
        this.b = x1Var;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        BitmapDrawable bitmapDrawable = this.a;
        if (bitmapDrawable == null || bitmapDrawable.getBounds() == null) {
            return;
        }
        Rect bounds = this.a.getBounds();
        if (bounds.isEmpty()) {
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        int i6 = fontMetricsInt.descent;
        int height = ((i4 + i6) - ((i6 - fontMetricsInt.ascent) / 2)) - (bounds.height() / 2);
        canvas.save();
        canvas.translate(f, height);
        try {
            this.a.draw(canvas);
        } catch (Throwable th) {
            String decrypt = "Skipped badge draw: %s";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
        canvas.restore();
    }

    @Override
    public final Drawable getDrawable() {
        return this.a;
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        BitmapDrawable bitmapDrawable = this.a;
        if (bitmapDrawable == null || bitmapDrawable.getBounds() == null) {
            return 0;
        }
        Rect bounds = this.a.getBounds();
        if (bounds.isEmpty()) {
            return 0;
        }
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            int i3 = fontMetricsInt2.descent;
            int i4 = fontMetricsInt2.ascent;
            int i5 = bounds.bottom - bounds.top;
            int i6 = (((i3 - i4) / 2) + i4) - (i5 / 2);
            fontMetricsInt.ascent = i6;
            fontMetricsInt.top = i6;
            int i7 = i6 + i5;
            fontMetricsInt.descent = i7;
            fontMetricsInt.bottom = i7;
        }
        return bounds.right;
    }
}
