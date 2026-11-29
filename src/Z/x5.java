package Z;

import android.graphics.Typeface;
import android.widget.TextView;
import com.vapro.vae.stringfog.StringFogRuntime;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract  class x5 {
    public static void a(String str, String str2, String str3, int i, TextView textView) {
        textView.setTypeface(Typeface.create(StringFogRuntime.decrypt(str, str2, str3), i));
    }
}
