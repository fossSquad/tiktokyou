package Z;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import com.windukk.mod.Main;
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
import org.json.JSONObject;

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

    public static void b(boolean z) {
        Object obj;
        Object obj2;
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor(Main.getApplicationContext());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(obj)) {
            obj = null;
        }
        final Context context = (Context) obj;
        if (context == null) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("tty_api_sync", 0);
        String string = sharedPreferences.getString("state", null);
        final String string2 = sharedPreferences.getString("etag", null);
        if (string == null) {
            string2 = null;
        }
        try {
            Callable callable = new Callable() {
                @Override
                public final Object call() {
                    return cn.a(string2, context);
                }
            };
            s sVar = (s) (z ? t.a(callable) : callable.call());
            if (sVar.a != 304) {
                string = sVar.a();
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            if (sVar.a != 304 && string != null) {
                edit.putString("state", string);
                edit.putString("etag", sVar.c);
            }
            edit.putLong("synced_at", System.currentTimeMillis());
            edit.remove("failed_at");
            edit.apply();
            if (string == null) {
                return;
            }
            try {
                Result.Companion companion3 = Result.Companion;
                obj2 = ResultCompat.constructor(new JSONObject(string));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = ResultCompat.constructor(ResultKt.createFailure(th2));
            }
            JSONObject jSONObject = (JSONObject) (ResultCompat.isFailure(obj2) ? null : obj2);
            if (jSONObject == null) {
                return;
            }
            a(context, jSONObject, z);
        } catch (Throwable th3) {
            sharedPreferences.edit().putLong("failed_at", System.currentTimeMillis()).apply();
            g7.a(4, g7.a("API sync failed: %s", new Object[]{th3}), null);
        }
    }

    public static final s a(String str, Context context) {
        String b2 = zm.b("api/v1/sync");
        String a2 = Main.userAgent("Sync");
        dd.a.getClass();
        return t.a(b2, a2, str, 4096, MapsKt.plus(dd.a(context), MapsKt.mapOf(TuplesKt.to("Cache-Control", "no-cache"))));
    }

    public static void a(android.content.Context r8, org.json.JSONObject r9, boolean r10) {

        throw new UnsupportedOperationException("Method not decompiled: Z.cn.a(android.content.Context, org.json.JSONObject, boolean):void");
    }

    public static final Unit a(String str) {
        os.a(str);
        return Unit.INSTANCE;
    }
}
