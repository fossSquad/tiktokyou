package Z;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class hl extends ClickableSpan {
    public final long a;
    public final int b;

    public hl(long j, int i) {
        this.a = j;
        this.b = i;
    }

    @Override
    public final void onClick(View view) {
        long j = this.a;
        try {
            Method method = il.c;
            Object invoke = method != null ? method.invoke(null, null) : null;
            if (invoke == null) {
                return;
            }
            Object invoke2 = com.windukk.mod.t.d.a(invoke.getClass(), new Class[0]).invoke(invoke, null);
            long longValue = invoke2 instanceof Number ? ((Number) invoke2).longValue() : 0L;
            if (longValue <= 0) {
            } else {
                com.windukk.mod.t.c.a(invoke.getClass(), Float.TYPE).invoke(invoke, Float.valueOf(Math.min(100.0f, Math.max(0.0f, (((float) j) * 100000.0f) / ((float) longValue)))));
            }
        } catch (Throwable th) {
            String decrypt = "Comment timestamp seek error";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        int i = this.b;
        if (i == 0) {
            i = textPaint.linkColor;
        }
        textPaint.setColor(i);
        textPaint.setFakeBoldText(true);
        textPaint.setUnderlineText(false);
    }
}
