package Z;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.widget.Toast;
import com.windukk.mod.Main;
import com.windukk.stable.DynamicStatus;
import com.windukk.stable.DynamicUpdates;
import java.io.File;
import java.io.IOException;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.TuplesKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.MapsKt;
import ni.shikatu.kotlin.text.StringsKt;

public final class dd {
    public static final dd a;
    public static final ScheduledExecutorService b;
    public static final Handler c;
    public static ScheduledFuture d;
    public static final String e;
    public static volatile Throwable f;
    public static final String g;

    static {
        a = new dd();
        e = zm.b("api/v1/updates");
        g = Main.userAgent("Updates");
        b = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() {
            @Override
            public final Thread newThread(Runnable runnable) {
                return dd.a(runnable);
            }
        });
        c = new Handler(Looper.getMainLooper());
    }

    public static final Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, "TTModOta");
        thread.setDaemon(true);
        return thread;
    }

    public static final void b() {
        a.getClass();
        a(false, (bd) null);
    }

    public static final synchronized void c() {
        synchronized (dd.class) {
            ScheduledFuture scheduledFuture = d;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            d = null;
        }
    }

    public static final Unit d(Context context, ad adVar) {
        a.getClass();
        try {
            a(context, adVar, true);
        } catch (IOException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        return Unit.INSTANCE;
    }

    public static final synchronized void a() {
        synchronized (dd.class) {
            ScheduledFuture scheduledFuture = d;
            if (scheduledFuture == null || scheduledFuture.isDone()) {
                d = b.schedule(new Runnable() {
                    @Override
                    public final void run() {
                        dd.b();
                    }
                }, q.a(), TimeUnit.MILLISECONDS);
            }
        }
    }

    public static final void b(bd bdVar) {
        a.getClass();
        a(true, bdVar);
    }

    public static final cd b(boolean z) {
        a.getClass();
        return a(z);
    }

    public static void c(final Context context, final ad adVar) {
        try {
            t.a(new Callable() {
                @Override
                public final Object call() {
                    return dd.d(context, adVar);
                }
            });
        } catch (Throwable th) {
            g7.a(6, g7.a("OTA install failed dynamic=%d", new Object[]{Long.valueOf(adVar.b)}), th);
            c.post(new Runnable() {
                @Override
                public final void run() {
                    dd.b(context);
                }
            });
        }
    }

    public static final void b(Context context, ad adVar) {
        a.getClass();
        c(context, adVar);
    }

    public static final void b(Context context) {
        Toast.makeText(context, k7.a("ota_install_failed"), 0).show();
    }

    public static final synchronized void a(final bd bdVar) {
        synchronized (dd.class) {
            ScheduledFuture scheduledFuture = d;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            d = null;
            b.execute(new Runnable() {
                @Override
                public final void run() {
                    dd.b(bd.this);
                }
            });
        }
    }

    public static void a(final boolean z, final bd bdVar) {
        cd cdVar2;
        f = null;
        try {
            cdVar2 = (cd) t.a(new Callable() {
                @Override
                public final Object call() {
                    return dd.b(z);
                }
            });
        } catch (Throwable th) {
            f = th;
            g7.a(6, g7.a("OTA check failed", new Object[0]), th);
            cdVar2 = cd.d;
        }
        final cd cdVar = cdVar2;
        if (cdVar != cd.d) {
            try {
                Result.Companion companion = Result.Companion;
                Main.getApplicationContext().getSharedPreferences("tty_ota_catalog", 0).edit().putLong("checked_at", System.currentTimeMillis()).apply();
                ResultCompat.constructor(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                ResultCompat.constructor(ResultKt.createFailure(th2));
            }
        }
        String lowerCase = cdVar.name().toLowerCase(Locale.ROOT);
        ao aoVar = ao.a;
        ao.a.a(ao.d, new StringBuilder().append("ota_").append(lowerCase).toString(), 32);
        if (bdVar != null) {
            c.post(new Runnable() {
                @Override
                public final void run() {
                    dd.a(bd.this, cdVar);
                }
            });
        }
    }

    public static final void a(bd bdVar, cd cdVar) {
        bdVar.a(cdVar);
    }

    public static Z.cd a(boolean r22) {

        throw new UnsupportedOperationException("Method not decompiled: Z.dd.a(boolean):Z.cd");
    }

    public static final void a(final Context context, final ad adVar) {
        b.execute(new Runnable() {
            @Override
            public final void run() {
                dd.b(context, adVar);
            }
        });
    }

    public static void a(Context context, ad adVar, boolean z) throws IOException {
        File file = new File(context.getCacheDir(), "tty_ota");
        if (!file.isDirectory() && !file.mkdirs()) {
            throw new IOException("Cannot create OTA cache directory");
        }
        File file2 = new File(file, "update.ttydyn");
        try {
            g7.a(4, g7.a("OTA: downloading stable=%d dynamic=%d", new Object[]{Long.valueOf(adVar.a), Long.valueOf(adVar.b)}), null);
            t.a(adVar.c, file2, g, a(context));
            DynamicUpdates.importPackage(context, file2);
            DynamicStatus status = DynamicUpdates.getStatus(context);
            if (status.pendingSha256 != null) {
                g7.a(4, g7.a("OTA: pending dynamic=%d sha=%s", new Object[]{Long.valueOf(adVar.b), status.pendingSha256}), null);
                ck.a(z);
                if (!file2.exists() || file2.delete()) {
                    return;
                }
                g7.a(6, g7.a("OTA: cannot delete %s", new Object[]{file2.getAbsolutePath()}), null);
                return;
            }
            throw new IOException("OTA package was not committed to the pending slot");
        } catch (Throwable th) {
            if (file2.exists() && !file2.delete()) {
                g7.a(6, g7.a("OTA: cannot delete %s", new Object[]{file2.getAbsolutePath()}), null);
            }
            throw SneakyThrow.sneakyThrow(th);
        }
    }

    public static Map a(Context context) {
        String decrypt;
        ac.a.getClass();
        if (ac.e().E) {
            decrypt = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } else {
            decrypt = "anonymous";
        }
        return (decrypt == null || StringsKt.isBlank(decrypt)) ? MapsKt.emptyMap() : MapsKt.mapOf(TuplesKt.to("X-SSAID", decrypt));
    }
}
