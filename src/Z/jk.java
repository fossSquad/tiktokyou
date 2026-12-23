package Z;

import android.app.Activity;
import android.graphics.Typeface;
public abstract class jk {
    public static volatile gk a;

    public static final Typeface a(Activity activity, gk gkVar, int i) {
        Typeface build = new Typeface.Builder(activity.getAssets(), "aweme_info/Inter.ttf").setFontVariationSettings("'wght' " + i).build();
        return build == null ? gkVar.b : build;
    }
}
