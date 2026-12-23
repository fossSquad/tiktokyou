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

import java.util.ArrayList;
import java.util.List;
import ni.shikatu.kotlin.NoWhenBranchMatchedException;
import ni.shikatu.kotlin.Unit;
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

    // Restored by hand from the Dalvik bytecode: jadx mis-structured the loop and try/catch/finally here.
    public static void b(Context context, String str, LocalDate localDate) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        long jThreadCpuTimeNanos = Debug.threadCpuTimeNanos();
        Debug.getPss();
        boolean fetched = false;
        try {
            l0 l0VarC = z.c();
            if (l0VarC instanceof k0) {
                return;
            }
            if (!(l0VarC instanceof j0)) {
                throw new NoWhenBranchMatchedException();
            }
            fetched = true;
            u0.a.getClass();
            synchronized (u0.c) {
                u0.d = false;
                u0.e = null;
                Unit unit = Unit.INSTANCE;
            }
            HashSet hashSet = CollectionsKt.toHashSet(a(context, localDate));
            ArrayList arrayList = ((j0) l0VarC).a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                d0 d0Var = (d0) obj;
                g0.a.getClass();
                g0.a(d0Var, false);
            }
            g0 g0Var = g0.a;
            ArrayList arrayList2 = ((j0) l0VarC).a;
            g0Var.getClass();
            g0.a((List) arrayList2);
            ArrayList arrayList3 = ((j0) l0VarC).a;
            int size2 = arrayList3.size();
            int eligible = 0;
            int sent = 0;
            int i2 = 0;
            while (i2 < size2) {
                d0 d0Var2 = (d0) arrayList3.get(i2);
                i2++;
                ZonedDateTime now = ZonedDateTime.now();
                ac acVar = ac.a;
                acVar.getClass();
                int hour = ac.e().u;
                int minute = ac.e().v;
                ZonedDateTime target = now.withHour(hour).withMinute(minute).withSecond(0).withNano(0);
                LocalDate window;
                if (!now.isBefore(target) && now.isBefore(target.plusHours(12L))) {
                    window = target.toLocalDate();
                } else {
                    ZonedDateTime previous = target.minusDays(1L);
                    window = (!now.isBefore(previous) && now.isBefore(previous.plusHours(12L))) ? previous.toLocalDate() : null;
                }
                if (window == null) {
                    break;
                }
                String str2 = d0Var2.a;
                acVar.getClass();
                boolean z = ac.c() || !(str2 == null || ac.b().contains(str2));
                if (z && hashSet.add(d0Var2.b)) {
                    eligible++;
                    u0 u0Var = u0.a;
                    String str3 = d0Var2.e;
                    String str4 = d0Var2.b;
                    u0Var.getClass();
                    if (u0.a(str3, str4)) {
                        a(context, localDate, hashSet);
                        sent++;
                        try {
                            Thread.sleep(3000L);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    } else {
                        hashSet.remove(d0Var2.b);
                    }
                }
            }
            ArrayList arrayList4 = ((j0) l0VarC).a;
            ArrayList arrayList5 = new ArrayList();
            int size3 = arrayList4.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList4.get(i3);
                i3++;
                ac acVar2 = ac.a;
                String str5 = ((d0) obj2).a;
                acVar2.getClass();
                if (ac.c() || !(str5 == null || ac.b().contains(str5))) {
                    arrayList5.add(obj2);
                }
            }
            Set setA = a(context, localDate);
            boolean allSent = true;
            if (!arrayList5.isEmpty()) {
                int size4 = arrayList5.size();
                int i4 = 0;
                while (i4 < size4) {
                    Object obj3 = arrayList5.get(i4);
                    i4++;
                    if (!setA.contains(((d0) obj3).b)) {
                        allSent = false;
                        break;
                    }
                }
            }
            if (allSent) {
                ac acVar3 = ac.a;
                String string = localDate.toString();
                acVar3.getClass();
                ac.e().a(string);
            }
            g7.a(4, g7.a("Finished (%s): eligible=%d sent=%d", new Object[]{str, Integer.valueOf(eligible), Integer.valueOf(sent)}), null);
        } catch (Throwable th) {
            g7.a(6, g7.a("Failed (%s)", new Object[]{str}), th);
        } finally {
            if (!fetched) {
                g7.a(4, g7.a("Will retry later: failed to fetch streak data", new Object[0]), null);
            }
            a(jElapsedRealtimeNanos, jThreadCpuTimeNanos);
        }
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
