package Z;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Debug;
import android.os.Environment;
import android.provider.MediaStore;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.io.ByteStreamsKt;
import ni.shikatu.kotlin.io.CloseableKt;
import ni.shikatu.kotlin.io.FilesKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class q6 {
    public static final q6 a;

    static {
        a = new q6();
    }

    public static final p6 a(Context context) {
        String a2;
        Context applicationContext = context.getApplicationContext();
        File cacheDir = applicationContext.getCacheDir();
        if (cacheDir == null) {
            cacheDir = applicationContext.getFilesDir();
        }
        File resolve = FilesKt.resolve(cacheDir, "tty_heap_dumps");
        if (!resolve.exists() && !resolve.mkdirs()) {
            throw new IOException("Cannot create heap dump directory");
        }
        String a3 = d3.a("S7UBvOJxmnfTt+Oq1GUg8oOA7/BJnX/bPNFeswfWdMM=", "A2jwmitViaqBjaIM", "aes", io.a("WiMrymLmZhkxUxUV57bcS+wboGyDEjjRWNMOQRmLmJo=", "MvHqZepS9hZsy7gl", "aes", new StringBuilder(), new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss-SSS", Locale.US).format(new Date())));
        File resolve2 = FilesKt.resolve(resolve, a3);
        try {
            Debug.dumpHprofData(resolve2.getAbsolutePath());
            long length = resolve2.length();
            if (Build.VERSION.SDK_INT >= 29) {
                a.getClass();
                a2 = b(applicationContext, resolve2, a3);
            } else {
                a.getClass();
                a2 = a(applicationContext, resolve2, a3);
            }
            p6 p6Var = new p6(length, a2);
            if (resolve2.exists() && !resolve2.delete()) {
                g7.a(6, g7.a("Failed to delete temporary heap dump: %s", new Object[]{resolve2.getAbsolutePath()}), null);
            }
            return p6Var;
        } catch (Throwable th) {
            if (resolve2.exists() && !resolve2.delete()) {
                g7.a(6, g7.a("Failed to delete temporary heap dump: %s", new Object[]{resolve2.getAbsolutePath()}), null);
            }
            throw th;
        }
    }

    public static String b(Context context, File file, String str) {
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", "application/octet-stream");
        contentValues.put("relative_path", d3.a("NjdSbfPWq71mceEOpJg0tZBKOnlzmJ8Ue9IJZv/gRF8=", "fJBiHPKsH8tvVr6c", "aes", new StringBuilder().append(Environment.DIRECTORY_DOWNLOADS)));
        boolean z = true;
        contentValues.put("is_pending", (Integer) 1);
        Uri insert = contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
        if (insert != null) {
            try {
                OutputStream openOutputStream = contentResolver.openOutputStream(insert);
                if (openOutputStream != null) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            ByteStreamsKt.copyTo(fileInputStream, openOutputStream, 1048576);
                            CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                            CloseableKt.closeFinally(openOutputStream, (Throwable) null);
                            ContentValues contentValues2 = new ContentValues();
                            contentValues2.put("is_pending", (Integer) 0);
                            Unit unit = Unit.INSTANCE;
                            contentResolver.update(insert, contentValues2, null, null);
                            try {
                                return Environment.DIRECTORY_DOWNLOADS + "/TikTokYou/" + str;
                            } catch (Throwable th) {
                                th = th;
                                if (!z) {
                                    contentResolver.delete(insert, null, null);
                                }
                                throw th;
                            }
                        } finally {
                        }
                    } finally {
                    }
                } else {
                    throw new IOException("MediaStore output stream is null");
                }
            } catch (Throwable th2) {
                th = th2;
                z = false;
            }
        } else {
            throw new IOException("MediaStore insert returned null");
        }
    }

    public static String a(Context context, File file, String str) {
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        if (externalFilesDir == null) {
            externalFilesDir = context.getFilesDir();
        }
        File resolve = FilesKt.resolve(externalFilesDir, "TikTokYou");
        if (!resolve.exists() && !resolve.mkdirs()) {
            throw new IOException(dm.a("80X8c48pfwm1J8MVlEYgp+OXpYlV+ehlJ7i9Kb24u5M=", "oSNs9EGerZSY6dnx", "aes", new StringBuilder(), resolve.getAbsolutePath()));
        }
        File resolve2 = FilesKt.resolve(resolve, str);
        FileOutputStream fileOutputStream = new FileOutputStream(resolve2);
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                ByteStreamsKt.copyTo(fileInputStream, fileOutputStream, 1048576);
                CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                String absolutePath = resolve2.getAbsolutePath();
                return absolutePath;
            } finally {
            }
        } finally {
        }
    }
}
