package Z;

import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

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
