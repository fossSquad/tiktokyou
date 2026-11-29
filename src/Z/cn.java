package Z;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import com.windukk.mod.Main;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import ni.shikatu.kotlin.TuplesKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.MapsKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class cn {
    public static final cn a;
    public static final ScheduledExecutorService b;
    public static ScheduledFuture c;
    public static final Object d;
    public static volatile boolean e;
    public static volatile long f;
    public static volatile long g;

    static {
        a = new cn();
        b = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() {
            @Override
            public final Thread newThread(Runnable runnable) {
                return cn.a(runnable);
            }
        });
        d = new Object();
        e = true;
    }

    public static final Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, "TTModSync");
        thread.setDaemon(true);
        return thread;
    }

    public static final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (a) {
            if (f <= 0 || elapsedRealtime - f >= 60000) {
                f = elapsedRealtime;
                Unit unit = Unit.INSTANCE;
                Thread thread = new Thread(new Runnable() {
                    @Override
                    public final void run() {
                        cn.c();
                    }
                }, "TTModSyncNow");
                thread.setDaemon(true);
                thread.start();
            }
        }
    }

    public static final void c() {
        cn cnVar = a;
        cnVar.getClass();
        synchronized (d) {
            cnVar.getClass();
            b(true);
            Unit unit = Unit.INSTANCE;
        }
    }

    public static void d() {
        SharedPreferences sharedPreferences = Main.getApplicationContext().getSharedPreferences("tty_api_sync", 0);
        long currentTimeMillis = System.currentTimeMillis();
        long j = sharedPreferences.getLong("failed_at", 0L);
        long j2 = Long.MAX_VALUE;
        if (((j <= 0 || j > currentTimeMillis) ? Long.MAX_VALUE : currentTimeMillis - j) < 300000) {
            return;
        }
        long j3 = sharedPreferences.getLong("synced_at", 0L);
        if (j3 > 0 && j3 <= currentTimeMillis) {
            j2 = currentTimeMillis - j3;
        }
        if (j2 < 600000) {
            return;
        }
        synchronized (d) {
            a.getClass();
            b(false);
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final synchronized void a(boolean z) {
        synchronized (cn.class) {
            e = z;
            if (g > 0 && SystemClock.elapsedRealtime() - g < 1800000) {
                b();
            }
            ScheduledFuture scheduledFuture = c;
            if (scheduledFuture == null || scheduledFuture.isDone()) {
                c = b.scheduleWithFixedDelay(new Runnable() {
                    @Override
                    public final void run() {
                        cn.a();
                    }
                }, 0L, 60L, TimeUnit.SECONDS);
            }
        }
    }

    public static final void a() {
        try {
            a.getClass();
            d();
        } catch (Throwable th) {
            g7.a(4, g7.a("API sync check failed: %s", new Object[]{th}), null);
        }
    }

    public static void b(boolean r9) {

        throw new UnsupportedOperationException("Method not decompiled: Z.cn.b(boolean):void");
    }

    public static final s a(String str, Context context) {
        String b2 = zm.b("api/v1/sync");
        String a2 = Main.userAgent("Sync");
        dd.a.getClass();
        return t.a(b2, a2, str, 4096, MapsKt.plus(dd.a(context), MapsKt.mapOf(TuplesKt.to("Cache-Control", "no-cache"))));
    }
}
