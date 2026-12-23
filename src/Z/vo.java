package Z;

import android.content.Context;
import android.util.TypedValue;

public abstract  class vo {
    public static float a(Context context, int i, float f) {
        return TypedValue.applyDimension(i, f, context.getResources().getDisplayMetrics());
    }
}
