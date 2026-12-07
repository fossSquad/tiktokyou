package Z;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.windukk.hook.HookBridge;
import com.windukk.mod.hooks.SignatureFakerHooks;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class re {
    public static final int[] a = {-50340, -20480, -13707917, -15147777, -8560641, -50340};
    public static final Map b = Collections.synchronizedMap(new WeakHashMap());
    public static final Map c = Collections.synchronizedMap(new WeakHashMap());
    public static volatile boolean d;

    public static boolean a(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        if (drawable == null || imageView.getScaleType() == ImageView.ScaleType.CENTER_CROP) {
            return false;
        }
        View view = imageView;
        for (int depth = 0; view != null && depth < 4; depth++) {
            if (a(view.getClass().getName()) || a(String.valueOf(view.getTag())) || a(String.valueOf(view.getContentDescription()))) {
                return false;
            }
            int id = view.getId();
            String entryName = null;
            if (id != -1) {
                try {
                    entryName = view.getResources().getResourceEntryName(id);
                } catch (Throwable ignored) {
                }
            }
            if (a(entryName)) {
                return false;
            }
            ViewParent parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        view = imageView;
        for (int depth = 0; view != null && depth < 4; depth++) {
            if (b(view.getClass().getName()) || b(String.valueOf(view.getTag())) || b(String.valueOf(view.getContentDescription()))) {
                return false;
            }
            int id = view.getId();
            String entryName = null;
            if (id != -1) {
                try {
                    entryName = view.getResources().getResourceEntryName(id);
                } catch (Throwable ignored) {
                }
            }
            if (b(entryName)) {
                return false;
            }
            ViewParent parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        int limit = Math.round(72 * imageView.getResources().getDisplayMetrics().density);
        int width = imageView.getWidth();
        int height = imageView.getHeight();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (width <= 0) {
            width = intrinsicWidth;
        }
        if (height <= 0) {
            height = intrinsicHeight;
        }
        if ((width > 0 && width > limit) || (height > 0 && height > limit)) {
            return false;
        }
        if (intrinsicWidth > 0 && intrinsicHeight > 0 && (intrinsicWidth > limit || intrinsicHeight > limit)) {
            return false;
        }
        return true;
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
