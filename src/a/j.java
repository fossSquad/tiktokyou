package a;

import android.os.Process;
import android.util.Log;
import com.windukk.stable.NativeCrashGuard;
import com.windukk.stable.RemoteConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicBoolean;

public final class j implements Thread.UncaughtExceptionHandler {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f17b = new AtomicBoolean();

    /* renamed from: c, reason: collision with root package name */
    public static volatile File f18c;
    public static volatile Runnable d;

    /* renamed from: a, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f19a;

    public j(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f19a = uncaughtExceptionHandler;
    }

    public static synchronized void a(File file, Runnable runnable) {
        synchronized (j.class) {
            if (file != null) {
                try {
                    f18c = file;
                } finally {
                }
            }
            if (runnable != null) {
                d = runnable;
            }
            if (f18c != null) {
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                if (!(defaultUncaughtExceptionHandler instanceof j)) {
                    Thread.setDefaultUncaughtExceptionHandler(new j(defaultUncaughtExceptionHandler));
                }
            }
        }
    }

    @Override
    public final void uncaughtException(Thread thread, Throwable th) {
        try {
            a(thread, th);
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f19a;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            } else {
                Process.killProcess(Process.myPid());
                System.exit(10);
            }
        } catch (Throwable th2) {
            if (this.f19a != null) {
                this.f19a.uncaughtException(thread, th);
            } else {
                Process.killProcess(Process.myPid());
                System.exit(10);
            }
            throw th2;
        }
    }

    public static String a(Thread thread, Throwable th, int i, boolean z, boolean z2) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        String replace = thread.getName().replace('\n', ' ').replace('\r', ' ');
        StringBuilder append = new StringBuilder().append("kind=java\npid=").append(i).append("\ntime_ms=").append(System.currentTimeMillis()).append("\nstartup=").append(z ? 1 : 0).append("\nhooks=").append(z2 ? 1 : 0).append("\nttmod_frame=");
        int i2 = 0;
        int i3 = 0;
        loop0: for (Throwable th2 = th; th2 != null && i3 < 16; th2 = th2.getCause()) {
            for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                String className = stackTraceElement.getClassName();
                if (className.startsWith("Z.") || className.startsWith("com.windukk.mod.") || className.startsWith("com.windukk.hook.") || className.startsWith("com.windukk.stable.")) {
                    i2 = 1;
                    break loop0;
                }
            }
            i3++;
        }
        return append.append(i2).append("\nconfig_revision=").append(RemoteConfig.revision()).append("\ndynamic_version=").append(RemoteConfig.dynamicVersion()).append("\nexception=").append(th.getClass().getName()).append("\nthread=").append(replace).append("\n\n").append(stringWriter).toString();
    }

    public static void a(Thread thread, Throwable th) {
        if (f18c == null || !f17b.compareAndSet(false, true)) {
            return;
        }
        try {
            String a2 = a(thread, th, Process.myPid(), NativeCrashGuard.f, true ^ NativeCrashGuard.f42a);
            FileOutputStream fileOutputStream = new FileOutputStream(f18c);
            try {
                fileOutputStream.write(a2.substring(0, Math.min(a2.length(), 262144)).getBytes(StandardCharsets.UTF_8));
                fileOutputStream.close();
                if (d != null) {
                    d.run();
                }
            } finally {
            }
        } catch (Throwable th2) {
            Log.e("TTModCrashGuard", "Failed to write Java crash report", th2);
        }
    }
}
