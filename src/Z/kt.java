package Z;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.SeekBar;
import android.widget.TextView;
import com.windukk.mod.Main;
import ni.shikatu.kotlin.ranges.RangesKt;

public final class kt extends TextView implements ViewTreeObserver.OnPreDrawListener {
    public static volatile kt l;
    public final ViewGroup a;
    public final String b;
    public final SeekBar c;
    public final Rect d;
    public final int[] e;
    public final Paint f;
    public final Path g;
    public final float h;
    public final int i;
    public final int j;
    public float k;

    public kt(ViewGroup viewGroup, String str, SeekBar seekBar) {
        super(viewGroup.getContext());
        this.a = viewGroup;
        this.b = str;
        this.c = seekBar;
        Rect rect = new Rect();
        this.d = rect;
        this.e = new int[2];
        Paint paint = new Paint(1);
        paint.setColor(-1);
        this.f = paint;
        this.g = new Path();
        this.h = Main.dp(12.0f);
        int a = Main.dp(8.0f);
        this.i = a;
        int i = seekBar == null ? 0 : a;
        this.j = i;
        setText(k7.a("caption_ad_skipped"));
        setTextSize(13.0f);
        setTypeface(fc.f());
        setTextColor(-15329245);
        setGravity(17);
        setIncludeFontPadding(false);
        setPadding(Main.dp(13.0f), a, Main.dp(13.0f), i + a);
        measure(View.MeasureSpec.makeMeasureSpec(viewGroup.getWidth() - (a * 2), Integer.MIN_VALUE), 0);
        layout(0, 0, getMeasuredWidth(), getMeasuredHeight());
        if (seekBar == null) {
            viewGroup.getWindowVisibleDisplayFrame(rect);
            setX((viewGroup.getWidth() - getWidth()) / 2.0f);
            setY((rect.bottom - getHeight()) - Main.dp(68.0f));
        }
    }

    public final void a() {
        if (l != this) {
            return;
        }
        animate().cancel();
        this.a.getOverlay().remove(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        if (l == this) {
            l = null;
        }
        this.a.getViewTreeObserver().removeOnPreDrawListener(this);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float height = getHeight() - this.j;
        float width = getWidth();
        float f = this.h;
        canvas.drawRoundRect(0.0f, 0.0f, width, height, f, f, this.f);
        int i = this.j;
        if (i > 0) {
            float coerceIn = RangesKt.coerceIn(this.k, this.h + i, (getWidth() - this.h) - this.j);
            this.g.rewind();
            float f2 = height - 1.0f;
            this.g.moveTo(coerceIn - this.j, f2);
            Path path = this.g;
            float f3 = this.k;
            float f4 = this.j;
            path.lineTo(f3 - (f4 * 0.18f), (f4 * 0.82f) + height);
            Path path2 = this.g;
            float f5 = this.k;
            float height2 = getHeight();
            float f6 = this.k;
            float f7 = this.j;
            path2.quadTo(f5, height2, (0.18f * f7) + f6, (f7 * 0.82f) + height);
            this.g.lineTo(coerceIn + this.j, f2);
            this.g.close();
            canvas.drawPath(this.g, this.f);
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onPreDraw() {
        SeekBar seekBar = this.c;
        if (seekBar == null) {
            return true;
        }
        if (seekBar.isShown() && this.c.getAlpha() != 0.0f && !this.c.isPressed() && this.c.getGlobalVisibleRect(this.d)) {
            float progress = (this.c.getProgress() - this.c.getMin()) / RangesKt.coerceAtLeast(this.c.getMax() - this.c.getMin(), 1);
            if (this.c.getLayoutDirection() == 1) {
                progress = 1.0f - progress;
            }
            this.c.getLocationInWindow(this.e);
            float width = (progress * ((this.c.getWidth() - this.c.getPaddingLeft()) - this.c.getPaddingRight())) + this.c.getPaddingLeft() + this.e[0];
            int width2 = getWidth();
            int width3 = this.a.getWidth();
            setX(RangesKt.coerceIn(width - (width2 / 2.0f), this.i, RangesKt.coerceAtLeast((width3 - width2) - r4, r4)));
            setY((((this.c.getHeight() / 2.0f) + this.e[1]) - getHeight()) - this.i);
            float coerceIn = RangesKt.coerceIn(width - getX(), 2.0f, getWidth() - 2.0f);
            if (this.k != coerceIn) {
                this.k = coerceIn;
                invalidate();
            }
            return true;
        }
        a();
        return true;
    }
}
