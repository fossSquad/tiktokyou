package Z;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.windukk.mod.Main;
import ni.shikatu.kotlin.ranges.RangesKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class hk extends View {
    public final Paint a;
    public final  ik b;
    public final  double c;
    public final  int d;

    public hk(ik ikVar, double d, int i, Activity activity) {
        super(activity);
        this.b = ikVar;
        this.c = d;
        this.d = i;
        this.a = new Paint(1);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        float f = height / 2.0f;
        this.a.setColor(this.b.k);
        canvas.drawRoundRect(0.0f, 0.0f, width, height, f, f, this.a);
        if (this.c <= 0.0d) {
            return;
        }
        this.a.setColor(this.d);
        this.b.f.getClass();
        canvas.drawRoundRect(0.0f, 0.0f, RangesKt.coerceAtMost(Math.max(Main.dp(2), (float) (RangesKt.coerceAtMost(this.c, 1.0d) * width)), width), height, f, f, this.a);
    }
}
