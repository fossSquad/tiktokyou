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

public final class q6 {
    public static final q6 a;

    static {
        a = new q6();
    }

    public static final p6 a(Context context) throws IOException {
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
        String a3 = new StringBuilder().append("ttmod_heap_").append(new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss-SSS", Locale.US).format(new Date())).append(".hprof").toString();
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
            throw SneakyThrow.sneakyThrow(th);
        }
    }

    public static String b(Context context, File file, String str) throws IOException {
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", "application/octet-stream");
        contentValues.put("relative_path", new StringBuilder().append(Environment.DIRECTORY_DOWNLOADS).append("/TikTokYou").toString());
        contentValues.put("is_pending", (Integer) 1);
        Uri insert = contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
        if (insert == null) {
            throw new IOException("MediaStore insert returned null");
        }
        boolean z = false;
        try {
            OutputStream openOutputStream = contentResolver.openOutputStream(insert);
            if (openOutputStream == null) {
                throw new IOException("MediaStore output stream is null");
            }
            try (OutputStream outputStream = openOutputStream;
                 FileInputStream fileInputStream = new FileInputStream(file)) {
                ByteStreamsKt.copyTo(fileInputStream, outputStream, 1048576);
            }
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("is_pending", (Integer) 0);
            Unit unit = Unit.INSTANCE;
            contentResolver.update(insert, contentValues2, null, null);
            z = true;
            return Environment.DIRECTORY_DOWNLOADS + "/TikTokYou/" + str;
        } catch (Throwable th) {
            if (!z) {
                contentResolver.delete(insert, null, null);
            }
            throw th;
        }
    }

    public static String a(Context context, File file, String str) throws IOException {
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        if (externalFilesDir == null) {
            externalFilesDir = context.getFilesDir();
        }
        File resolve = FilesKt.resolve(externalFilesDir, "TikTokYou");
        if (!resolve.exists() && !resolve.mkdirs()) {
            throw new IOException(new StringBuilder().append("Cannot create ").append(resolve.getAbsolutePath()).toString());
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
