package Z;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import com.windukk.hook.HookBridge;
import com.windukk.mod.Main;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Locale;
import java.util.function.Function;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import java.io.OutputStream;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class g7 {
    public static final Object a = new Object();
    public static File b;
    public static File c;
    public static final SimpleDateFormat d;
    public static final SimpleDateFormat e;

    static {
        Locale locale = Locale.US;
        d = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", locale);
        e = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss", locale);
    }

    public static void a() {
        if (c == null) {
            return;
        }
        a("========== begin of log ==========\nTime: " + d.format(new Date()) + "\nDevice: " + Build.MANUFACTURER + " " + Build.MODEL + "\nAndroid OS: " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")\nDisplay: " + Build.DISPLAY + "\nBoard: " + Build.BOARD + "\nHardware: " + Build.HARDWARE + "\nABIs: " + Arrays.toString(Build.SUPPORTED_ABIS) + "\nVersion: " + Main.MOD_VERSION + "\nVersion code: 1795797831\n");
    }

    public static void b(final File file) {
        if (file != null) {
            synchronized (a) {
                if (!file.exists()) {
                    file.mkdirs();
                }
                b = file;
                c = new File(file, "session_" + e.format(new Date()) + "_pid" + Process.myPid() + ".log");
                a();
            }
            new Thread(new Runnable() {
                @Override
                public final void run() {
                    g7.c(file);
                }
            }).start();
        }
    }

    public static void c(File file) {
        synchronized (a) {
            File[] d2 = d(file);
            long currentTimeMillis = System.currentTimeMillis() - 432000000;
            for (File file2 : d2) {
                if (file2.lastModified() < currentTimeMillis) {
                    file2.delete();
                }
            }
        }
    }

    public static File[] d(File file) {
        if (file == null) {
            return new File[0];
        }
        File[] listFiles = file.listFiles(new FilenameFilter() {
            @Override
            public final boolean accept(File file2, String str) {
                return g7.a(file2, str);
            }
        });
        if (listFiles == null) {
            return new File[0];
        }
        Arrays.sort(listFiles, Comparator.comparing(new Function() {
            @Override
            public final Object apply(Object obj) {
                String name;
                name = ((File) obj).getName();
                return name;
            }
        }));
        return listFiles;
    }

    public static String a(String str, Object[] objArr) {
        if (str == null) {
            return "null";
        }
        if (objArr.length == 0) {
            return str;
        }
        try {
            return String.format(str, objArr);
        } catch (Throwable th) {
            return str;
        }
    }

    public static File b(Context context) {
        String format;
        synchronized (a) {
            format = e.format(new Date());
        }
        File file;
        try {
            file = new File(jn.a(context), "ttmod_logs_" + format + ".zip");
        } catch (IOException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        boolean pauseNativeLoggingForSnapshot = HookBridge.pauseNativeLoggingForSnapshot();
        try {
            try {
                a(file);
            } catch (IOException e) {
                throw SneakyThrow.sneakyThrow(e);
            }
            return file;
        } finally {
            if (pauseNativeLoggingForSnapshot) {
                HookBridge.resumeNativeLoggingAfterSnapshot();
            }
        }
    }

    public static void a(int i, String str, Throwable th) {
        String str2;
        String str3;
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace.length > 3) {
            str2 = "TTU_" + stackTrace[3].getClassName();
        } else {
            str2 = "TTU_unk";
        }
        if (i == 6) {
            ao.b(str2);
        }
        if (th != null) {
            str = str + '\n' + Log.getStackTraceString(th);
        }
        if (str != null && !str.isEmpty()) {
            StringBuilder sb = null;
            for (int i2 = 0; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                char c2 = (charAt == '\n' || charAt == '\t' || !Character.isISOControl(charAt)) ? charAt : '?';
                if (c2 != charAt) {
                    if (sb == null) {
                        sb = new StringBuilder(str.length());
                        sb.append((CharSequence) str, 0, i2);
                    }
                    sb.append(c2);
                } else if (sb != null) {
                    sb.append(charAt);
                }
            }
            if (sb != null) {
                str = sb.toString();
            }
        }
        Log.println(i, str2, str);
        synchronized (a) {
            if (c != null) {
                String format = d.format(new Date());
                if (i == 3) {
                    str3 = "D";
                } else if (i == 4) {
                    str3 = "I";
                } else {
                    str3 = "E";
                }
                StringBuilder sb2 = new StringBuilder(format.length() + str2.length() + str.length() + 8);
                sb2.append(format).append(' ').append(str3).append('/').append(str2).append(": ").append(str).append('\n');
                a(sb2.toString());
            }
        }
    }

    public static void a(String str) {
        synchronized (a) {
            if (c == null) {
                return;
            }
            try (FileOutputStream fileOutputStream = new FileOutputStream(c, true)) {
                fileOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
            } catch (IOException e) {
            }
        }
    }

    public static f7 a(Context context) throws IOException {
        File filesDir;
        String format;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext.getCacheDir() != null) {
            filesDir = applicationContext.getCacheDir();
        } else {
            filesDir = applicationContext.getFilesDir();
        }
        File file = new File(filesDir, "tty_log_exports");
        if (!file.exists() && !file.mkdirs()) {
            throw new IOException("Cannot create log export directory");
        }
        synchronized (a) {
            format = e.format(new Date());
        }
        String str = "ttmod_logs_" + format + ".zip";
        File file2 = new File(file, str);
        try {
            boolean pauseNativeLoggingForSnapshot = HookBridge.pauseNativeLoggingForSnapshot();
            try {
                try {
                    return new f7(a(applicationContext, file2, str, "application/zip"), file2.length(), a(file2));
                } catch (IOException e) {
                    throw SneakyThrow.sneakyThrow(e);
                }
            } finally {
                if (pauseNativeLoggingForSnapshot) {
                    HookBridge.resumeNativeLoggingAfterSnapshot();
                }
            }
        } finally {
            if (file2.exists() && !file2.delete()) {
                Log.e("TTU_L", "Failed to delete temporary log archive: " + file2.getAbsolutePath());
            }
        }
    }

    public static String a(Context context, File file, String name, String mimeType) throws IOException {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues values = new ContentValues();
            values.put("_display_name", name);
            values.put("mime_type", mimeType);
            values.put("relative_path", Environment.DIRECTORY_DOWNLOADS + "/TikTokYou");
            values.put("is_pending", Integer.valueOf(1));
            Uri uri = context.getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values);
            if (uri == null) {
                throw new IOException("MediaStore insert returned null");
            }
            boolean published = false;
            try {
                OutputStream output = context.getContentResolver().openOutputStream(uri);
                if (output == null) {
                    throw new IOException("MediaStore output stream is null");
                }
                try (OutputStream out = output; FileInputStream input = new FileInputStream(file)) {
                    byte[] buffer = new byte[65536];
                    int read;
                    while ((read = input.read(buffer)) != -1) {
                        out.write(buffer, 0, read);
                    }
                }
                ContentValues done = new ContentValues();
                done.put("is_pending", Integer.valueOf(0));
                context.getContentResolver().update(uri, done, null, null);
                published = true;
                return Environment.DIRECTORY_DOWNLOADS + "/TikTokYou/" + name;
            } catch (Throwable th) {
                if (!published) {
                    context.getContentResolver().delete(uri, null, null);
                }
                throw th;
            }
        }
        File base = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        if (base == null) {
            base = context.getFilesDir();
        }
        File dir = new File(base, "TikTokYou");
        if (!dir.exists() && !dir.mkdirs()) {
            throw new IOException("Cannot create " + dir.getAbsolutePath());
        }
        File target = new File(dir, name);
        try (FileInputStream input = new FileInputStream(file); FileOutputStream output = new FileOutputStream(target)) {
            byte[] buffer = new byte[65536];
            int read;
            while ((read = input.read(buffer)) != -1) {
                output.write(buffer, 0, read);
            }
        }
        return target.getAbsolutePath();
    }

    public static int a(File file) throws IOException {
        int length;
        synchronized (a) {
            File[] d2 = d(b);
            if (d2.length != 0) {
                byte[] bArr = new byte[65536];
                ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(file));
                try {
                    for (File file2 : d2) {
                        ZipEntry zipEntry = new ZipEntry(file2.getName());
                        zipEntry.setTime(file2.lastModified());
                        zipOutputStream.putNextEntry(zipEntry);
                        FileInputStream fileInputStream = new FileInputStream(file2);
                        while (true) {
                            try {
                                int read = fileInputStream.read(bArr);
                                if (read == -1) {
                                    break;
                                }
                                zipOutputStream.write(bArr, 0, read);
                            } finally {
                            }
                        }
                        fileInputStream.close();
                        zipOutputStream.closeEntry();
                    }
                    zipOutputStream.close();
                    length = d2.length;
                } finally {
                }
            } else {
                throw new IOException("No log files found");
            }
        }
        return length;
    }

    public static  boolean a(File file, String str) {
        return str.startsWith("session_") && str.endsWith(".log");
    }
}
