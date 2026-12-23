package Z;
import com.windukk.hook.HookBridge;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class sn {
    public static final sn a;
    public static final Map b;
    public static final Set c;
    public static final Set d;
    public static Method e;
    public static Method f;
    public static Field g;
    public static Field h;
    public static Method i;
    public static int j;

    static {
        a = new sn();
        Map synchronizedMap = Collections.synchronizedMap(new WeakHashMap());
        b = synchronizedMap;
        Set synchronizedSet = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        c = synchronizedSet;
        Set synchronizedSet2 = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        d = synchronizedSet2;
    }

    public static final void a(Z.sn r10, android.view.View r11, boolean r12) {

        throw new UnsupportedOperationException("Method not decompiled: Z.sn.a(Z.sn, android.view.View, boolean):void");
    }

    public static final void c() {
        Object obj;
        Object obj2;
        sn snVar = a;
        try {
            Result.Companion companion = Result.Companion;
            snVar.getClass();
            a();
            obj = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Unsent message recall hook unavailable", new Object[0]), th2);
        }
        sn snVar2 = a;
        try {
            Result.Companion companion3 = Result.Companion;
            snVar2.b();
            obj2 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th3));
        }
        Throwable th4 = ResultCompat.exceptionOrNull(obj2);
        if (th4 != null) {
            g7.a(6, g7.a("Unsent message icon hook unavailable", new Object[0]), th4);
        }
    }

    public final void b() {
        Object obj;
        v9 v9Var = com.windukk.mod.c0.a;
        Class<?> cls = Class.forName("X.0Ll6");
        Method a2 = com.windukk.mod.c0.a.a(cls, new Class[0]);
        f = a2;
        e9 e9Var = com.windukk.mod.d0.a;
        e9 e9Var2 = com.windukk.mod.d0.a;
        Field a3 = e9Var.a(Class.forName("X.0Ldt"));
        g = a3;
        e9 e9Var3 = com.windukk.mod.w.a;
        e9 e9Var4 = com.windukk.mod.w.a;
        Field a4 = e9Var3.a(Class.forName("X.0Ldy"));
        h = a4;
        if (e == null) {
            Method a5 = se.a(Class.forName("X.0Eoa"), "getLocalExt", new Class[0]);
            e = a5;
        }
        w7[] w7VarArr = {com.windukk.mod.b0.a, com.windukk.mod.b0.b};
        for (int i2 = 0; i2 < 2; i2++) {
            w7 w7Var = w7VarArr[i2];
            try {
                Result.Companion companion = Result.Companion;
                Method a6 = com.windukk.mod.b0.c.a(Class.forName(w7Var.b), Object.class);
                HookMethod.Unhook hookMethod = HookBridge.hookMethod(a6, new sn$after$1(cls, this));
                obj = ResultCompat.constructor(hookMethod);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            Throwable th2 = ResultCompat.exceptionOrNull(obj);
            if (th2 != null) {
                g7.a(6, g7.a(dm.a("FqLGIm0oxMk+MSWRkvMsWsR5hX89YcyuD3pjKu2Io7+n9Ptrfqq/MKMWYlmPyIX+6sCQ8qug4IshMCTCWp48Xw==", "lznjgEP8zJgokdil", "aes", new StringBuilder(), w7Var.b), new Object[0]), th2);
            }
        }
    }

    public static final void a(sn snVar, Object obj) {
        snVar.getClass();
        e9 e9Var = com.windukk.mod.x.a;
        Class<?> cls = Class.forName("X.0CPF");
        v9 v9Var = com.windukk.mod.y.a;
        Class<?> cls2 = Class.forName("X.0HS4");
        Object invoke = com.windukk.mod.y.a.a(cls2, cls2).invoke(null, com.windukk.mod.x.a.a(cls).get(null));
        if (invoke != null) {
            Object invoke2 = com.windukk.mod.x.b.a(invoke.getClass(), new Class[0]).invoke(invoke, null);
            if (invoke2 != null) {
                Class<?> cls3 = Class.forName("X.0KSs");
                Class<?> cls4 = Class.forName("X.0FTn");
                v9 v9Var2 = com.windukk.mod.v.a;
                se.b(Class.forName("X.0CNi"), com.windukk.mod.v.a.c[0], null, 6, Class.forName("X.0Eoa"), String.class, cls3, cls4).invoke(invoke2, obj, "ttmod_unsent", cls3.getConstructor(String.class).newInstance(String.valueOf(System.currentTimeMillis())), cls4.getConstructor(String.class).newInstance("ttmod_keep_unsent"), Boolean.FALSE, null);
                return;
            }
            throw new IllegalStateException("IM message ext service is unavailable".toString());
        }
        throw new IllegalStateException("IM message service is unavailable".toString());
    }

    public static final boolean a(sn snVar, Object obj, String str) {
        snVar.getClass();
        String a2 = z.a();
        if (a2 == null || Intrinsics.areEqual(str, a2)) {
            return false;
        }
        Object invoke = se.a(obj.getClass(), "getSender", new Class[0]).invoke(obj, null);
        if ((invoke instanceof Long ? (Long) invoke : null) != null) {
            return !Intrinsics.areEqual(String.valueOf(r1.longValue()), a2);
        }
        return false;
    }

    public static void a() {
        Class<?> cls = Class.forName("X.0Eoa");
        Method a2 = se.a(cls, "getLocalExt", new Class[0]);
        e = a2;
        v9 v9Var = com.windukk.mod.z.a;
        Method b2 = se.b(Class.forName("X.0HMB"), com.windukk.mod.z.a.c[0], null, 3, cls, String.class);
        HookBridge.hookMethod(b2, new sn$before$1());
    }
}
