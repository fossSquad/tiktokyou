package Z;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.windukk.mod.Main;
import com.windukk.stable.NativeCrashGuard;
import com.windukk.stable.RemoteConfig;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.collections.SetsKt;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class b0 {
    public static final b0 a;
    public static final Handler b;
    public static final AtomicBoolean c;
    public static final AtomicBoolean d;
    public static final AtomicBoolean e;
    public static final ExecutorService f;
    public static final a0 g;

    static {
        a = new b0();
        b = new Handler(Looper.getMainLooper());
        c = new AtomicBoolean(false);
        d = new AtomicBoolean(false);
        e = new AtomicBoolean(false);
        f = Executors.newSingleThreadExecutor(new ThreadFactory() {
            @Override
            public final Thread newThread(Runnable runnable) {
                return b0.a(runnable);
            }
        });
        g = new a0();
    }

    public static final void a() {
        Object obj;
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
        Context context = (Context) obj;
        if (context == null) {
            g7.a(6, g7.a("Init skipped: context is null", new Object[0]), null);
            return;
        }
        b0 b0Var = a;
        String decrypt = "init";
        b0Var.getClass();
        a(context, decrypt, 20000L);
    }

    public static final void b() {
        Object obj;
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
        Context context = (Context) obj;
        if (context == null) {
            return;
        }
        b0 b0Var = a;
        String decrypt = "settings";
        b0Var.getClass();
        a(context, decrypt, 20000L);
    }

    public static boolean c() {
        if (NativeCrashGuard.areHooksDisabled() || !RemoteConfig.isFeatureEnabled("auto_streak")) {
            return false;
        }
        ac.a.getClass();
        return ac.e().t;
    }

    public static final void b(Context context, String str) {
        Object obj;
        try {
            try {
                Result.Companion companion = Result.Companion;
                obj = ResultCompat.constructor(Main.getApplicationContext());
            } catch (Throwable th) {
                try {
                    g7.a(6, g7.a("Deferred run failed (" + str + ")", new Object[0]), th);
                    return;
                } finally {
                    d.set(false);
                }
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th2));
        }
        if (ResultCompat.isFailure(obj)) {
            obj = null;
        }
        Context context2 = (Context) obj;
        if (context2 != null) {
            context = context2;
        }
        a.getClass();
        a(context, str);
    }

    public static final Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, "auto-streak-nudge");
        thread.setDaemon(true);
        return thread;
    }

    public static final void a(Context context, String str, LocalDate localDate) {
        try {
            a.getClass();
            b(context, str, localDate);
        } finally {
            e.set(false);
        }
    }

    public static void a(long j, long j2) {
        Math.max(1L, SystemClock.elapsedRealtimeNanos() - j);
        Math.max(0L, Debug.threadCpuTimeNanos() - j2);
        Debug.getPss();
    }

    public static void b(final Context context, final String str, long j) {
        if (d.compareAndSet(false, true)) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            b.postDelayed(new Runnable() {
                @Override
                public final void run() {
                    b0.b(context, str);
                }
            }, j);
        }
    }

    public static Set a(Context context, LocalDate localDate) {
        HashSet hashSet;
        SharedPreferences sharedPreferences = context.getSharedPreferences("ttmod_auto_streak_send", 0);
        if (!Intrinsics.areEqual(sharedPreferences.getString("date", ""), localDate.toString())) {
            return SetsKt.emptySet();
        }
        try {
            Set<String> stringSet = sharedPreferences.getStringSet("convs", null);
            return (stringSet == null || (hashSet = CollectionsKt.toHashSet(stringSet)) == null) ? SetsKt.emptySet() : hashSet;
        } catch (Exception e2) {
            return SetsKt.emptySet();
        }
    }

    public static void b(android.content.Context r21, java.lang.String r22, java.time.LocalDate r23) {

        throw new UnsupportedOperationException("Method not decompiled: Z.b0.b(android.content.Context, java.lang.String, java.time.LocalDate):void");
    }

    public static void a(Context context, LocalDate localDate, HashSet hashSet) {
        context.getSharedPreferences("ttmod_auto_streak_send", 0).edit().putString("date", localDate.toString()).putStringSet("convs", new HashSet(hashSet)).apply();
    }

    public static void a(Context context, String str, long j) {
        if (ac.b == null) {
            Context applicationContext = context.getApplicationContext();
            ac.a(applicationContext);
        }
        if (!c()) {
            a(context);
            c.set(false);
            b.removeCallbacks(g);
            return;
        }
        b(context);
        if (c.compareAndSet(false, true)) {
            Handler handler = b;
            a0 a0Var = g;
            handler.removeCallbacks(a0Var);
            handler.postDelayed(a0Var, 300000L);
        }
        b(context, str, j);
    }

    public static void a(final Context context, final String str) {
        LocalDate localDate;
        if (ac.b == null) {
            Context applicationContext = context.getApplicationContext();
            ac.a(applicationContext);
        }
        if (c()) {
            ZonedDateTime now = ZonedDateTime.now();
            ac acVar = ac.a;
            acVar.getClass();
            ZonedDateTime withNano = now.withHour(ac.e().u).withMinute(ac.e().v).withSecond(0).withNano(0);
            final LocalDate localDate2 = null;
            if (!now.isBefore(withNano) && now.isBefore(withNano.plusHours(12L))) {
                localDate = withNano.toLocalDate();
            } else {
                ZonedDateTime minusDays = withNano.minusDays(1L);
                localDate = (now.isBefore(minusDays) || !now.isBefore(minusDays.plusHours(12L))) ? null : minusDays.toLocalDate();
            }
            if (localDate != null) {
                String localDate3 = localDate.toString();
                acVar.getClass();
                String str2 = ac.e().w;
                if (str2 == null) {
                    str2 = "";
                }
                if (!Intrinsics.areEqual(localDate3, str2)) {
                    localDate2 = localDate;
                }
            }
            if (localDate2 != null && e.compareAndSet(false, true)) {
                f.execute(new Runnable() {
                    @Override
                    public final void run() {
                        b0.a(context, str, localDate2);
                    }
                });
            }
        }
    }

    public static void a(Context context) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(AlarmManager.class);
            if (alarmManager == null) {
                return;
            }
            alarmManager.cancel(a(context, "com.windukk.mod.AUTO_STREAK_NUDGE", 44021));
            alarmManager.cancel(a(context, "com.windukk.mod.AUTO_STREAK_NUDGE_BACKUP", 44022));
        } catch (Throwable th) {
            g7.a(6, g7.a("Cancel failed", new Object[0]), th);
        }
    }

    public static PendingIntent a(Context context, String str, int i) {
        Intent action = new Intent(context, (Class<?>) c0.class).setAction(str);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i, action, 201326592);
        return broadcast;
    }

    public static void b(Context context) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(AlarmManager.class);
            if (alarmManager == null) {
                return;
            }
            ZonedDateTime now = ZonedDateTime.now();
            ac.a.getClass();
            int i = ac.e().u;
            ZonedDateTime withNano = now.withHour(i).withMinute(ac.e().v).withSecond(0).withNano(0);
            if (!now.isBefore(withNano)) {
                withNano = withNano.plusDays(1L);
            }
            long epochMilli = withNano.toInstant().toEpochMilli();
            try {
                alarmManager.setExactAndAllowWhileIdle(0, epochMilli, a(context, "com.windukk.mod.AUTO_STREAK_NUDGE", 44021));
            } catch (SecurityException e2) {
            }
            alarmManager.setAndAllowWhileIdle(0, epochMilli, a(context, "com.windukk.mod.AUTO_STREAK_NUDGE_BACKUP", 44022));
        } catch (Throwable th) {
            g7.a(6, g7.a("Schedule failed", new Object[0]), th);
        }
    }
}
