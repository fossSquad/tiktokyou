package Z;

import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class qe extends CharacterStyle implements UpdateAppearance {
    @Override
    public final void updateDrawState(TextPaint textPaint) {
        if (re.c()) {
            float max = Math.max(textPaint.getTextSize() * 10.0f, 1.0f);
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, max, 0.0f, re.a, (float[]) null, Shader.TileMode.MIRROR);
            Matrix matrix = new Matrix();
            matrix.setTranslate((((float) (System.currentTimeMillis() % 1800)) / 1800.0f) * max * 2.0f, 0.0f);
            linearGradient.setLocalMatrix(matrix);
            textPaint.setShader(linearGradient);
        }
    }
}
