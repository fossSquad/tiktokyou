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

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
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
        Class<?> cls = Class.forName("X.0NBI");
        Method a2 = com.windukk.mod.c0.a.a(cls, new Class[0]);
        f = a2;
        e9 e9Var = com.windukk.mod.d0.a;
        e9 e9Var2 = com.windukk.mod.d0.a;
        Field a3 = e9Var.a(Class.forName("X.0NAA"));
        g = a3;
        e9 e9Var3 = com.windukk.mod.w.a;
        e9 e9Var4 = com.windukk.mod.w.a;
        Field a4 = e9Var3.a(Class.forName("X.0NAF"));
        h = a4;
        if (e == null) {
            Method a5 = se.a(Class.forName("X.0Bzr"), "getLocalExt", new Class[0]);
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
                g7.a(6, g7.a(dm.a("B2EhgVaW6CF1r0gJrv0Z4JBJcu3lxbc0WPO8cc8chSJGBPAB/6mc0xaUHz5SSo8cArgDpKQkm1nGyw5DxcAR4Q==", "qLN2l2fyDCHanOZd", "aes", new StringBuilder(), w7Var.b), new Object[0]), th2);
            }
        }
    }

    public static final void a(sn snVar, Object obj) {
        snVar.getClass();
        e9 e9Var = com.windukk.mod.x.a;
        Class<?> cls = Class.forName("X.0Bgf");
        v9 v9Var = com.windukk.mod.y.a;
        Class<?> cls2 = Class.forName("X.0Dql");
        Object invoke = com.windukk.mod.y.a.a(cls2, cls2).invoke(null, com.windukk.mod.x.a.a(cls).get(null));
        if (invoke != null) {
            Object invoke2 = com.windukk.mod.x.b.a(invoke.getClass(), new Class[0]).invoke(invoke, null);
            if (invoke2 != null) {
                Class<?> cls3 = Class.forName("X.0Xci");
                Class<?> cls4 = Class.forName("X.0DTz");
                v9 v9Var2 = com.windukk.mod.v.a;
                se.b(Class.forName("X.0Bf2"), com.windukk.mod.v.a.c[0], null, 6, Class.forName("X.0Bzr"), String.class, cls3, cls4).invoke(invoke2, obj, "ttmod_unsent", cls3.getConstructor(String.class).newInstance(String.valueOf(System.currentTimeMillis())), cls4.getConstructor(String.class).newInstance("ttmod_keep_unsent"), Boolean.FALSE, null);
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
        Class<?> cls = Class.forName("X.0Bzr");
        Method a2 = se.a(cls, "getLocalExt", new Class[0]);
        e = a2;
        v9 v9Var = com.windukk.mod.z.a;
        Method b2 = se.b(Class.forName("X.0Dcd"), com.windukk.mod.z.a.c[0], null, 3, cls, String.class);
        HookBridge.hookMethod(b2, new sn$before$1());
    }
}
