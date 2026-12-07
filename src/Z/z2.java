package Z;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.widget.Toast;
import com.ss.android.ugc.aweme.im.common.model.StickerItem;
import com.ss.android.ugc.aweme.im.message.template.card.StickerTemplate;
import com.ss.android.ugc.aweme.im.message.template.component.AttachmentComponent;
import com.ss.android.ugc.aweme.im.message.template.component.AvatarDuoInfoComponent;
import com.ss.android.ugc.aweme.im.message.template.component.BaseFooterComponent;
import com.ss.android.ugc.aweme.im.message.template.component.BaseHeaderComponent;
import com.ss.android.ugc.aweme.im.message.template.component.BaseRequestComponent;
import com.ss.android.ugc.aweme.im.message.template.component.BaseResponseComponent;
import com.ss.android.ugc.aweme.im.message.template.component.ImageComponent;
import com.ss.android.ugc.aweme.im.message.template.component.MixStudioComponent;
import com.ss.android.ugc.aweme.im.message.template.component.PreviewHintComponent;
import com.ss.android.ugc.aweme.im.message.template.component.StickerCardFallbackInfoComponent;
import com.ss.android.ugc.aweme.im.message.template.component.UserInfoComponent;
import com.windukk.hook.HookBridge;
import com.windukk.mod.Main;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ss.android.ugc.aweme.comment.model.CommentStickerStruct;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class z2 {
    public static final ThreadLocal a = new ThreadLocal();
    public static final Set b = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));

    public static void a() {
        try {
            v9 v9Var = c8.a;
            Class<?> cls = Class.forName("X.0kMj");
            HookBridge.hookAllMethods(cls, c8.a.c[0], new v2(c8.b.a(cls)));
            v9 v9Var2 = d8.a;
            HookBridge.hookAllMethods(Class.forName("X.0kLp"), d8.a.c[0], new w2());
            v9 v9Var3 = com.windukk.mod.n.a;
            HookBridge.hookMethod(v9Var3.a(Class.forName(v9Var3.a.b), new Class[0]), new com.windukk.mod.hooks.commentsticker.a());
            String decrypt = "Initialised";
            Object obj = g7.a;
            g7.a(4, String.valueOf(decrypt), null);
            b();
        } catch (Throwable th) {
            String decrypt2 = "Init error";
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(decrypt2), th);
        }
    }

    public static void b() {
        try {
            Class cls = Integer.TYPE;
            Class cls2 = Long.TYPE;
            com.windukk.mod.hooks.commentsticker.b bVar = new com.windukk.mod.hooks.commentsticker.b(StickerTemplate.class.getConstructor(ImageComponent.class, StickerCardFallbackInfoComponent.class, UserInfoComponent.class, String.class, cls, cls, MixStudioComponent.class, AvatarDuoInfoComponent.class, List.class, cls2, cls2, AttachmentComponent.class, PreviewHintComponent.class, BaseRequestComponent.class, BaseResponseComponent.class, BaseHeaderComponent.class, BaseFooterComponent.class, AttachmentComponent.class));
            w7[] w7VarArr = {com.windukk.mod.o.a, com.windukk.mod.o.b, com.windukk.mod.o.c};
            for (int i = 0; i < 3; i++) {
                w7 w7Var = w7VarArr[i];
                try {
                    HookBridge.hookMethod(com.windukk.mod.o.d.a(w7Var.a(), Context.class, StickerItem.class), bVar);
                } catch (LinkageError | ReflectiveOperationException | RuntimeException e) {
                    String str = "Unable to hook comment sticker template in " + w7Var.b;
                    Object obj = g7.a;
                    g7.a(6, String.valueOf(str), e);
                }
            }
        } catch (LinkageError | ReflectiveOperationException e2) {
            String decrypt = "Unable to resolve comment sticker template constructor";
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(decrypt), e2);
        }
    }

    public static void b(final String str, Context context, final String str2) {
        final Context applicationContext = context != null ? context.getApplicationContext() : Main.getApplicationContext();
        if (str == null) {
            b(applicationContext, k7.a("sticker_unavailable"));
        } else {
            b(applicationContext, k7.a("sticker_downloading"));
            new Thread(new Runnable() {
                @Override
                public final void run() {
                    z2.a(str, applicationContext, str2);
                }
            }, "ttmod-sticker-dl").start();
        }
    }

    public static StickerTemplate a(Context context, StickerItem stickerItem) {
        ImageComponent imageComponent;
        List list;
        try {
            e9 e9Var = com.windukk.mod.g.a;
            Class<?> cls = Class.forName("X.1EUf");
            boolean z = false;
            StickerTemplate stickerTemplate = (StickerTemplate) com.windukk.mod.g.b.a(cls, StickerItem.class, Context.class, AttachmentComponent.class, String.class, BaseHeaderComponent.class).invoke(com.windukk.mod.g.a.a(cls).get(null), stickerItem, context, null, null, null);
            if (stickerTemplate != null && (imageComponent = stickerTemplate.imageComponent) != null && (list = imageComponent.urls) != null && !list.isEmpty()) {
                String str = (String) list.get(0);
                if (str != null && (str.startsWith("https://") || str.startsWith("http://"))) {
                    z = true;
                }
                if (z) {
                    List list2 = stickerItem.blockedActions;
                    if (list2 != null && !list2.isEmpty()) {
                        if (!stickerItem.blockedActions.equals(stickerTemplate.blockedActions)) {
                            return null;
                        }
                    }
                    return stickerTemplate;
                }
            }
            return null;
        } catch (LinkageError | ReflectiveOperationException e) {
            String decrypt = "Unable to build comment sticker template with TikTok generator";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), e);
            return null;
        }
    }

    public static void b(final Context context, final String str) {
        if (context == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public final void run() {
                Toast.makeText(context, str, 0).show();
            }
        });
    }

    public static void a(View view, Object comment, y2 sticker) throws ReflectiveOperationException {
        if (view == null || !b.add(view)) {
            return;
        }
        View anchor;
        try {
            Object found = a(view, d8.b.c[0]);
            anchor = found instanceof View ? (View) found : null;
        } catch (Throwable th) {
            anchor = null;
        }
        if (anchor == null) {
            return;
        }
        ViewGroup parent = (ViewGroup) anchor.getParent();
        if (parent == null) {
            return;
        }
        View sibling;
        try {
            Object found = a(view, d8.c.c[0]);
            sibling = found instanceof View ? (View) found : null;
        } catch (Throwable th) {
            sibling = null;
        }
        View reference = sibling != null ? sibling : anchor;
        int insertAt = parent.indexOfChild(reference) + 1;
        if (insertAt <= 0) {
            insertAt = parent.getChildCount();
        }
        Context context = anchor.getContext();
        v9 buttonVariant = qb.a;
        TextView button = (TextView) Class.forName("X.0AoG").getConstructor(Context.class).newInstance(context);
        button.setText(k7.a("sticker_download"));
        String styleField = sibling != null ? b8.c.c[0] : b8.b.c[0];
        try {
            Object style = a(comment, styleField);
            if (style != null) {
                Object variant = a(style, a8.a.c[0]);
                if (variant instanceof Integer) {
                    qb.a.a(Class.forName("X.0AoG"), Integer.TYPE).invoke(button, (Integer) variant);
                }
            }
        } catch (Throwable th) {
        }
        ViewGroup.LayoutParams source = anchor.getLayoutParams();
        ViewGroup.LayoutParams params;
        if (source instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams linear = (LinearLayout.LayoutParams) source;
            LinearLayout.LayoutParams copy = new LinearLayout.LayoutParams(linear.width, linear.height, linear.weight);
            copy.gravity = linear.gravity;
            copy.setMargins(linear.leftMargin, linear.topMargin, linear.rightMargin, linear.bottomMargin);
            params = copy;
        } else if (source instanceof ViewGroup.MarginLayoutParams) {
            params = new ViewGroup.MarginLayoutParams((ViewGroup.MarginLayoutParams) source);
        } else if (source != null) {
            params = new ViewGroup.LayoutParams(source);
        } else {
            params = new LinearLayout.LayoutParams(0, -2, 1.0f);
        }
        if (params instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.LayoutParams referenceParams = reference.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) params).setMarginStart(referenceParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) referenceParams).getMarginStart() : 0);
        }
        button.setLayoutParams(params);
        String url = sticker.b;
        if (url == null) {
            try {
                url = a(a(comment, b8.a.c[0]));
            } catch (Throwable th) {
                url = null;
            }
        }
        CommentStickerStruct struct = sticker.a;
        final String stickerUrl = url;
        final String stickerName = struct != null ? struct.getName() : null;
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View clicked) {
                z2.b(stickerUrl, clicked.getContext(), stickerName);
            }
        });
        parent.addView(button, insertAt);
        g7.a(4, g7.a("Download button added (url=%s)", new Object[]{Boolean.valueOf(stickerUrl != null)}), (Throwable) null);
    }

    public static void a(String str, Context context, String str2) {
        String str3;
        String str4;
        try {
            byte[] a2 = a(str);
            if (a2 != null && a2.length != 0) {
                b(context, k7.a((a(context, a2, a(a2), str2) != null ? "sticker_saved" : "sticker_save_error")));
                return;
            }
            throw new Exception("empty response");
        } catch (Throwable th) {
            String decrypt = "Download failed";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
            b(context, k7.a("sticker_download_error"));
        }
    }

    public static byte[] a(String str) throws Exception {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setInstanceFollowRedirects(true);
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(20000);
        httpURLConnection.setRequestProperty("User-Agent", "TikTok");
        try {
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode >= 200 && responseCode < 300) {
                InputStream inputStream = httpURLConnection.getInputStream();
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, httpURLConnection.getContentLength()));
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            inputStream.close();
                            return byteArray;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                } finally {
                }
            } else {
                throw new Exception("http " + responseCode);
            }
        } finally {
            httpURLConnection.disconnect();
        }
    }

    public static x2 a(byte[] bArr) {
        if (bArr.length >= 12 && bArr[0] == 82 && bArr[1] == 73 && bArr[2] == 70 && bArr[3] == 70 && bArr[8] == 87 && bArr[9] == 69 && bArr[10] == 66 && bArr[11] == 80) {
            return new x2("webp", "image/webp", false);
        }
        if (bArr.length >= 8 && (bArr[0] & 255) == 137 && bArr[1] == 80 && bArr[2] == 78 && bArr[3] == 71) {
            return new x2("png", "image/png", false);
        }
        if (bArr.length >= 4 && bArr[0] == 71 && bArr[1] == 73 && bArr[2] == 70 && bArr[3] == 56) {
            return new x2("gif", "image/gif", false);
        }
        if (bArr.length >= 3 && (bArr[0] & 255) == 255 && (bArr[1] & 255) == 216 && (bArr[2] & 255) == 255) {
            return new x2("jpg", "image/jpeg", false);
        }
        if (bArr.length >= 12 && bArr[4] == 102 && bArr[5] == 116 && bArr[6] == 121 && bArr[7] == 112) {
            return new x2("mp4", "video/mp4", true);
        }
        return new x2("webp", "image/webp", false);
    }

    public static String a(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            Method method = obj.getClass().getMethod("getUrlList", null);
            method.setAccessible(true);
            Object invoke = method.invoke(obj, null);
            if (invoke instanceof List) {
                for (Object obj2 : (List) invoke) {
                    if (obj2 instanceof String) {
                        String str = (String) obj2;
                        if (str.startsWith("https://") || str.startsWith("http://")) {
                            return str;
                        }
                    }
                }
            }
            return null;
        } catch (ReflectiveOperationException e) {
            return null;
        }
    }

    public static Uri a(Context context, byte[] bArr, x2 x2Var, String str) throws Exception {
        String decrypt;
        File file;
        Uri uri;
        String b2;
        if (str != null && !str.trim().isEmpty()) {
            decrypt = str.replaceAll("[^a-zA-Z0-9_\\-]", "_");
            if (decrypt.length() > 40) {
                decrypt = decrypt.substring(0, 40);
            }
            if (decrypt.isEmpty()) {
                decrypt = "sticker";
            }
        } else {
            decrypt = "sticker";
        }
        String str2 = decrypt + "_" + System.currentTimeMillis() + "." + x2Var.a;
        if (Build.VERSION.SDK_INT >= 29) {
            ContentResolver contentResolver = context.getContentResolver();
            boolean z = x2Var.c;
            if (z) {
                uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            } else {
                uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            }
            if (z) {
                b2 = w3.a();
            } else {
                b2 = w3.b();
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str2);
            contentValues.put("mime_type", x2Var.b);
            contentValues.put("relative_path", b2);
            contentValues.put("is_pending", (Integer) 1);
            Uri insert = contentResolver.insert(uri, contentValues);
            if (insert != null) {
                OutputStream openOutputStream = contentResolver.openOutputStream(insert);
                try {
                    if (openOutputStream != null) {
                        openOutputStream.write(bArr);
                        openOutputStream.close();
                        contentValues.clear();
                        contentValues.put("is_pending", (Integer) 0);
                        contentResolver.update(insert, contentValues, null, null);
                        return insert;
                    }
                    throw new Exception("openOutputStream null");
                } catch (Throwable th) {
                    if (openOutputStream != null) {
                        try {
                            openOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            throw new Exception("insert returned null");
        }
        if (x2Var.c) {
            w3 w3Var = w3.a;
            String decrypt2 = "Videos";
            w3Var.getClass();
            file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), dm.a("IkqrhxU9Cl/Mv29cPTbMVdbhbvbYfXvjjFVlllIkSxI=", "S1gnLtWjSYGKAfWv", "aes", new StringBuilder(), decrypt2));
            file.mkdirs();
        } else {
            w3 w3Var2 = w3.a;
            String decrypt3 = "Photos";
            w3Var2.getClass();
            file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), dm.a("IkqrhxU9Cl/Mv29cPTbMVdbhbvbYfXvjjFVlllIkSxI=", "S1gnLtWjSYGKAfWv", "aes", new StringBuilder(), decrypt3));
            file.mkdirs();
        }
        file.mkdirs();
        File file2 = new File(file, str2);
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            fileOutputStream.write(bArr);
            fileOutputStream.close();
            try {
                MediaScannerConnection.scanFile(context, new String[]{file2.getAbsolutePath()}, new String[]{x2Var.b}, null);
            } catch (Throwable th3) {
            }
            return Uri.fromFile(file2);
        } catch (Throwable th4) {
            try {
                fileOutputStream.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    public static Object a(Object obj, String str) throws NoSuchFieldException {
        for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                declaredField.setAccessible(true);
                try {
                    return declaredField.get(obj);
                } catch (IllegalAccessException e) {
                    throw SneakyThrow.sneakyThrow(e);
                }
            } catch (NoSuchFieldException e) {
            }
        }
        throw new NoSuchFieldException(str);
    }
}
