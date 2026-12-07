package Z;
import com.windukk.hook.HookBridge;
import java.lang.reflect.Field;
import android.app.Activity;
import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import java.io.OutputStream;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class df {
    public static void a() {
        try {
            v9 v9Var = sa.a;
            HookBridge.hookAllMethods(Class.forName("X.0gy1"), sa.a.c[0], new cf());
        } catch (Exception e) {
            String decrypt = "Exception during init";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), e);
        }
    }

    public static void a(Object obj, boolean z) {
        if (obj == null) {
            return;
        }
        try {
            se.a(obj.getClass(), "invoke", Object.class).invoke(obj, Boolean.valueOf(z));
        } catch (Exception e) {
            String decrypt = "Failed to invoke callback";
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(decrypt), e);
        }
    }

    public static Object a(Class cls, Object obj) {
        if (obj == null) {
            return null;
        }
        for (Class<?> cls2 = obj.getClass(); cls2 != null && cls2 != Object.class; cls2 = cls2.getSuperclass()) {
            for (Field field : cls2.getDeclaredFields()) {
                if (cls.isAssignableFrom(field.getType())) {
                    try {
                        field.setAccessible(true);
                        Object obj2 = field.get(obj);
                        if (obj2 != null) {
                            return obj2;
                        }
                    } catch (IllegalAccessException e) {
                    }
                }
            }
        }
        return null;
    }

    public static boolean a(Activity activity, Bitmap bitmap) {
        OutputStream stream = null;
        try {
            String name = System.currentTimeMillis() + ".jpg";
            ContentResolver resolver = activity.getContentResolver();
            ContentValues values = new ContentValues();
            values.put("_display_name", name);
            values.put("mime_type", "image/jpeg");
            int sdk = Build.VERSION.SDK_INT;
            if (sdk >= 29) {
                values.put("relative_path", w3.b());
                values.put("is_pending", Integer.valueOf(1));
            }
            Uri uri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
            if (uri == null) {
                return false;
            }
            stream = resolver.openOutputStream(uri);
            if (stream == null) {
                return false;
            }
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
            stream.close();
            if (sdk >= 29) {
                values.clear();
                values.put("is_pending", Integer.valueOf(0));
                resolver.update(uri, values, null, null);
            }
            return true;
        } catch (Exception e) {
            g7.a(6, "Error saving bitmap", e);
            return false;
        } finally {
            if (stream != null) {
                try {
                    stream.close();
                } catch (Exception ignored) {
                }
            }
        }
    }
}
