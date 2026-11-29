package Z;

import android.app.Activity;
import android.graphics.Typeface;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class jk {
    public static volatile gk a;

    public static final Typeface a(Activity activity, gk gkVar, int i) {
        Typeface build = new Typeface.Builder(activity.getAssets(), "aweme_info/Inter.ttf").setFontVariationSettings("'wght' " + i).build();
        return build == null ? gkVar.b : build;
    }
}
