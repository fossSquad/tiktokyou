package Z;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.windukk.hook.HookBridge;
import com.windukk.mod.hooks.SignatureFakerHooks;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class re {
    public static final int[] a = {-50340, -20480, -13707917, -15147777, -8560641, -50340};
    public static final Map b = Collections.synchronizedMap(new WeakHashMap());
    public static final Map c = Collections.synchronizedMap(new WeakHashMap());
    public static volatile boolean d;

    public static boolean a(android.widget.ImageView r9) {

        throw new UnsupportedOperationException("Method not decompiled: Z.re.a(android.widget.ImageView):boolean");
    }

    public static synchronized void b() {
        synchronized (re.class) {
            if (d) {
                return;
            }
            d = true;
            try {
                SignatureFakerHooks meVar = new SignatureFakerHooks();
                HookBridge.hookAllMethods(TextView.class, "setText", meVar);
                HookBridge.hookAllMethods(TextView.class, "setHint", meVar);
                ne neVar = new ne();
                HookBridge.hookAllMethods(ImageView.class, "setImageDrawable", neVar);
                HookBridge.hookAllMethods(ImageView.class, "setImageBitmap", neVar);
                HookBridge.hookAllMethods(ImageView.class, "setImageResource", neVar);
            } catch (Throwable th) {
                g7.a(6, "Init failed", th);
            }
        }
    }

    public static boolean c() {
        return ac.a() != null && ac.e().x;
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str) || "null".equals(str)) {
            return false;
        }
        String replace = str.toLowerCase().replace("musically", "");
        return replace.contains("music") || replace.contains("sound") || replace.contains("song") || replace.contains("audio") || replace.contains("track") || replace.contains("record") || replace.contains("disc");
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str) || "null".equals(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("avatar") || lowerCase.contains("profile") || lowerCase.contains("user") || lowerCase.contains("head") || lowerCase.contains("photo") || lowerCase.contains("author");
    }
}
