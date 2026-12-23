package Z;

import android.os.SystemClock;
import com.windukk.hook.HookBridge;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import ni.shikatu.kotlin.Lazy;
import ni.shikatu.kotlin.LazyKt;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public abstract class fr {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ScheduledExecutorService b = Executors.newSingleThreadScheduledExecutor();
    public static final Lazy c = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            try {
                return fr.b();
            } catch (ReflectiveOperationException sneaky) {
                throw SneakyThrow.sneakyThrow(sneaky);
            }
        }
    });

    public static void a() throws ReflectiveOperationException {
        Class a2 = com.windukk.mod.w0.l.a();
        String decrypt = "setContentReadIndex";
        Class cls = Long.TYPE;
        Method a3 = se.a(a2, decrypt, cls);
        Field a4 = se.a(a2, "readBadgeCount");
        v9 v9Var = com.windukk.mod.w0.s;
        Method a5 = v9Var.a(Class.forName(v9Var.a.b), cls, String.class);
        v9 v9Var2 = com.windukk.mod.w0.n;
        Method a6 = v9Var2.a(Class.forName(v9Var2.a.b), a2, com.windukk.mod.w0.m.a(), Boolean.TYPE);
        HookBridge.hookMethod(a6, new fr$before$1(a3, a4, a5));
    }

    public static final Method b() throws ReflectiveOperationException {
        v9 v9Var = com.windukk.mod.w0.k;
        return v9Var.a(Class.forName(v9Var.a.b), Long.TYPE, String.class);
    }

    public static final void b(String str, vr vrVar) throws ReflectiveOperationException {
        Object obj;
        Object d;
        Object a2;
        try {
            Result.Companion companion = Result.Companion;
            sq sqVar = sq.a;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (Intrinsics.areEqual(str, sq.a()) && (a2 = sq.a((d = sq.d()), vrVar)) != null) {
            long a3 = sq.a(a2, "getContentReadIndex");
            List list = br.a;
            long j = vrVar.f;
            long a4 = sq.a(a2, "getReadIndex");
            long j2 = vrVar.g;
            if (j > 0 && j > a4 && (vrVar.c() || j2 <= 0 || j2 > a3)) {
                e9 e9Var = com.windukk.mod.w0.e;
                Object obj2 = e9Var.a(Class.forName(e9Var.a.b)).get(d);
                v9 v9Var = com.windukk.mod.w0.f;
                Object invoke = v9Var.a(Class.forName(v9Var.a.b), new Class[0]).invoke(obj2, null);
                final dr drVar = new dr(vrVar.f, vrVar.a);
                final cr crVar = new cr(str, vrVar, a3, sq.a(a2, "getReadBadgeCount"));
                if (a.putIfAbsent(drVar, crVar) != null) {
                    return;
                }
                try {
                    ((Method) c.getValue()).invoke(invoke, Long.valueOf(vrVar.f), vrVar.a);
                    obj = ResultCompat.constructor(b.schedule(new Runnable() {
                        @Override
                        public final void run() {
                            fr.a(dr.this, crVar);
                        }
                    }, 30L, TimeUnit.SECONDS));
                    Throwable th2 = ResultCompat.exceptionOrNull(obj);
                    if (th2 != null) {
                        g7.a(6, g7.a("DM feed mark read failed", new Object[0]), th2);
                    }
                } catch (Throwable th3) {
                    a.remove(drVar, crVar);
                    throw th3;
                }
            }
        }
    }

    public static void a(final String str, final vr vrVar) {
        b.execute(new Runnable() {
            @Override
            public final void run() {
                try {
                    fr.b(str, vrVar);
                } catch (ReflectiveOperationException sneaky) {
                    throw SneakyThrow.sneakyThrow(sneaky);
                }
            }
        });
    }

    public static final void a(dr drVar, cr crVar) {
        a.remove(drVar, crVar);
    }

    public static boolean a(Object obj) throws ReflectiveOperationException {
        Object obj2;
        String str;
        ConcurrentHashMap concurrentHashMap = a;
        boolean z = false;
        if (concurrentHashMap.isEmpty()) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            Object obj3 = se.a((Class) obj.getClass(), "conversation_id").get(obj);
            str = obj3 instanceof String ? (String) obj3 : null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (str == null) {
            return false;
        }
        Object obj4 = se.a((Class) obj.getClass(), "read_message_index").get(obj);
        Long l = obj4 instanceof Long ? (Long) obj4 : null;
        if (l != null) {
            dr drVar = new dr(l.longValue(), str);
            cr crVar = (cr) concurrentHashMap.get(drVar);
            if (crVar == null) {
                return false;
            }
            Object obj5 = se.a((Class) obj.getClass(), "server_message_id").get(obj);
            Long l2 = obj5 instanceof Long ? (Long) obj5 : null;
            if (l2 != null) {
                long longValue = l2.longValue();
                Object obj6 = se.a((Class) obj.getClass(), "content_read_index").get(obj);
                Long l3 = obj6 instanceof Long ? (Long) obj6 : null;
                long longValue2 = l3 != null ? l3.longValue() : 0L;
                if (crVar.f.get()) {
                    String str2 = crVar.a;
                    sq sqVar = sq.a;
                    if (Intrinsics.areEqual(str2, sq.a()) && SystemClock.elapsedRealtime() - crVar.e < 30000) {
                        vr vrVar = crVar.b;
                        if (longValue == vrVar.b && longValue2 <= Math.max(crVar.c, vrVar.g) && concurrentHashMap.remove(drVar, crVar)) {
                            z = true;
                        }
                    }
                }
                obj2 = ResultCompat.constructor(Boolean.valueOf(z));
                Boolean bool = Boolean.FALSE;
                if (ResultCompat.isFailure(obj2)) {
                    obj2 = bool;
                }
                return ((Boolean) obj2).booleanValue();
            }
        }
        return false;
    }
}
