package a;

import android.content.Context;
import com.vapro.vae.stringfog.StringFogRuntime;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import ni.shikatu.okhttp3.internal.url._UrlKt;

public abstract class k {
    public static void a(Context context, List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        String absolutePath = context.getFilesDir().getAbsolutePath();
        String absolutePath2 = context.getCacheDir().getAbsolutePath();
        String absolutePath3 = context.getNoBackupFilesDir().getAbsolutePath();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String replace = ((String) it.next()).replace("{filesDir}", absolutePath).replace("{cacheDir}", absolutePath2).replace("{noBackupFilesDir}", absolutePath3);
            Process exec = Runtime.getRuntime().exec(replace);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Thread a2 = a(exec.getInputStream(), byteArrayOutputStream);
            Thread a3 = a(exec.getErrorStream(), byteArrayOutputStream);
            try {
                if (exec.waitFor(30L, TimeUnit.SECONDS)) {
                    try {
                        a2.join(1000L);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    try {
                        a3.join(1000L);
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                    }
                    int exitValue = exec.exitValue();
                    if (exitValue != 0) {
                        String trim = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8).trim();
                        throw new IOException("Command failed (" + exitValue + "): " + replace + (trim.isEmpty() ? _UrlKt.FRAGMENT_ENCODE_SET : "\n".concat(trim)));
                    }
                } else {
                    exec.destroyForcibly();
                    throw new IOException(c.a("BKFli9H4bg/auTuCswrn5rYV26cbHngY/tKhsMmnyNTNLHjf6LQbS2jtX+ozXL+K", "ms1t3URZyxyQ6axP", StringFogRuntime.ALGORITHM_AES, new StringBuilder(), replace));
                }
            } catch (InterruptedException e3) {
                exec.destroyForcibly();
                Thread.currentThread().interrupt();
                throw new IOException("Command interrupted", e3);
            }
        }
    }

    public static  void b(InputStream inputStream, ByteArrayOutputStream byteArrayOutputStream) {
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    return;
                }
                int size = 65536 - byteArrayOutputStream.size();
                if (size > 0) {
                    byteArrayOutputStream.write(bArr, 0, Math.min(read, size));
                }
            } catch (IOException e) {
                return;
            }
        }
    }

    public static Thread a(final InputStream inputStream, final ByteArrayOutputStream byteArrayOutputStream) {
        Thread thread = new Thread(new Runnable() {
            @Override
            public final void run() {
                k.b(inputStream, byteArrayOutputStream);
            }
        }, "tty-manifest-command");
        thread.setDaemon(true);
        thread.start();
        return thread;
    }
}
