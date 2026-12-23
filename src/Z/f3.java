package Z;

import android.app.Activity;
import android.app.Application;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.util.Log;
import android.widget.Toast;
import com.windukk.stable.NativeCrashGuard;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class f3 {
    public static final AtomicBoolean d;
    public static final AtomicBoolean e;
    public static volatile WeakReference f;
    public static final Set g;

    static {
        d = new AtomicBoolean(false);
        e = new AtomicBoolean(false);
        f = new WeakReference(null);
        g = Collections.newSetFromMap(new WeakHashMap());
    }

    public static void a(Application application) {
        NativeCrashGuard.ensureJavaHandler(new Runnable() { @Override public final void run() { ao.a(); } });
        if (d.compareAndSet(false, true)) {
            application.registerActivityLifecycleCallbacks(new e3());
        }
    }

    public static String b(File file) throws IOException {
        long length = file.length();
        if (length > 0 && length <= 2147483647L) {
            int i = (int) length;
            byte[] bArr = new byte[i];
            FileInputStream fileInputStream = new FileInputStream(file);
            int i2 = 0;
            while (i2 < i) {
                try {
                    int read = fileInputStream.read(bArr, i2, i - i2);
                    if (read < 0) {
                        break;
                    }
                    i2 += read;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            fileInputStream.close();
            return new String(bArr, 0, i2, StandardCharsets.UTF_8);
        }
        return "";
    }

    public static ArrayList a() {
        ArrayList arrayList;
        Set<Activity> set = g;
        synchronized (set) {
            arrayList = new ArrayList(set.size());
            for (Activity activity : set) {
                if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                    arrayList.add(activity);
                }
            }
        }
        return arrayList;
    }

    public static void a(Activity activity) {
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        AtomicBoolean atomicBoolean = e;
        if (atomicBoolean.compareAndSet(false, true) && !fm.a(activity, new Runnable() {
            @Override
            public final void run() {
                f3.e.set(false);
            }
        })) {
            atomicBoolean.set(false);
        }
    }

    public static boolean a(Activity activity, String str) {
        try {
            ClipboardManager clipboardManager = (ClipboardManager) activity.getSystemService("clipboard");
            if (clipboardManager == null) {
                return false;
            }
            clipboardManager.setPrimaryClip(ClipData.newPlainText("tiktok_you_java_crash", str));
            return true;
        } catch (Throwable th) {
            Log.w("TikTokYou-CrashHandler", "Failed to copy crash report from dialog", th);
            Toast.makeText(activity, "Не удалось скопировать crash report", 0).show();
            return false;
        }
    }
}
