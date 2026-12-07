package Z;

import android.content.Context;
import android.text.TextUtils;
import com.windukk.mod.Main;
import com.windukk.stable.ResourceOverlay;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class x0 {
    public static final char[] a;
    public static final char[] b;
    public static final char[] c;

    static {
        a = new char[]{'.', 'i', 'm', 'g'};
        b = new char[]{'.', 's', 't', 'a', 'm', 'p'};
        c = new char[]{'i', 'm', 'a', 'g', 'e', 's'};
    }

    public static boolean a(File file, File file2, long j, long j2) {
        long currentTimeMillis = System.currentTimeMillis();
        if (file.exists() && file.length() > 0) {
            long lastModified = currentTimeMillis - file.lastModified();
            if (lastModified >= 0 && lastModified < j) {
                return false;
            }
        }
        if (!file2.exists()) {
            return true;
        }
        long lastModified2 = currentTimeMillis - file2.lastModified();
        return lastModified2 < 0 || lastModified2 >= j2;
    }

    public static String b(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                InputStream open = ResourceOverlay.open(context, str);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int read = open.read(bArr);
                            if (read == -1) {
                                String byteArrayOutputStream2 = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                                byteArrayOutputStream.close();
                                open.close();
                                return byteArrayOutputStream2;
                            }
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    if (open != null) {
                        try {
                            open.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (IOException e) {
            } catch (Throwable th3) {
                g7.a(6, g7.a("Failed to read asset %s: %s", new Object[]{str, th3.getMessage()}), null);
                return null;
            }
        }
        return null;
    }

    public static LinkedHashMap c(Context context) {
        int indexOf;
        String a2 = a(new File(a(context), "image_redirects.txt"));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!TextUtils.isEmpty(a2)) {
            for (String str : a2.split("\n")) {
                if (!TextUtils.isEmpty(str) && (indexOf = str.indexOf(9)) > 0 && indexOf < str.length() - 1) {
                    String trim = str.substring(0, indexOf).trim();
                    String trim2 = str.substring(indexOf + 1).trim();
                    if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                        linkedHashMap.put(trim, trim2);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static w0 a(String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("Cache-Control", "no-cache, no-store");
        if (!TextUtils.isEmpty(str2)) {
            linkedHashMap.put("X-Badges-Delta", "1");
        }
        s a2 = t.a(str, Main.userAgent("BadgeHooks"), str2, 2097152, linkedHashMap);
        int i = a2.a;
        String a3 = a2.a();
        String str3 = a2.c;
        String decrypt = "X-Badges-Delta";
        return new w0(i, a3, str3, "1".equals(a2.e.get(decrypt)));
    }

    public static File b(Context context) {
        return new File(a(context), "supporters_cache.txt");
    }

    public static void b(File file) {
        try {
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs() && !parentFile.exists()) {
                throw new IOException("Failed to create " + parentFile.getAbsolutePath());
            }
            if (!file.exists()) {
                new FileOutputStream(file).close();
            }
            file.setLastModified(System.currentTimeMillis());
        } catch (IOException e) {
        }
    }

    public static String a(File file) {
        if (!file.exists()) {
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read != -1) {
                            byteArrayOutputStream.write(bArr, 0, read);
                        } else {
                            String byteArrayOutputStream2 = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                            byteArrayOutputStream.close();
                            fileInputStream.close();
                            return byteArrayOutputStream2;
                        }
                    }
                } finally {
                }
            } finally {
            }
        } catch (IOException e) {
            g7.a(6, g7.a("Failed to read cache file %s: %s", new Object[]{file.getName(), e.getMessage()}), null);
            return null;
        }
    }

    public static File a(Context context, String str) {
        File file = new File(a(context), new String(c));
        char[] cArr = a;
        if (str == null) {
            str = "";
        }
        return new File(file, r6.a(str.getBytes(StandardCharsets.UTF_8)) + new String(cArr));
    }

    public static void a(File file, String str) throws IOException {
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs() && !parentFile.exists()) {
            throw new IOException("Failed to create " + parentFile.getAbsolutePath());
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file, false);
        try {
            fileOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static File a(Context context) {
        return new File(context.getCacheDir() != null ? context.getCacheDir() : context.getFilesDir(), "tty_badges");
    }
}
