package Z;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import ni.shikatu.kotlin.Lazy;
import ni.shikatu.kotlin.LazyKt;
import ni.shikatu.kotlin.NoWhenBranchMatchedException;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.ranges.RangesKt;
import ni.shikatu.kotlin.text.StringsKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class fg {
    public static final Lazy f = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return fg.f();
        }
    });
    public static final Lazy g = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return fg.g();
        }
    });
    public static final Lazy h = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return fg.h();
        }
    });
    public static final Lazy i = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return fg.d();
        }
    });
    public static final Lazy j = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return fg.e();
        }
    });
    public static final Lazy k = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return fg.c();
        }
    });
    public static final Lazy l = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return fg.b();
        }
    });
    public static final Lazy m = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return fg.i();
        }
    });
    public static final Lazy n = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return fg.a();
        }
    });
    public final p4 a;
    public final Handler b;
    public final AtomicInteger c;
    public final AtomicBoolean d;
    public Object e;

    public fg(p4 p4Var) {
        this.a = p4Var;
        Handler handler = new Handler(Looper.getMainLooper());
        this.b = handler;
        this.c = new AtomicInteger(-1);
        this.d = new AtomicBoolean(false);
        handler.post(new Runnable() {
            @Override
            public final void run() {
                fg.a(fg.this);
            }
        });
    }

    public static String a(p4 p4Var) {
        Object obj;
        Field field = (Field) n.getValue();
        String str = null;
        if (field != null) {
            try {
                Result.Companion companion = Result.Companion;
                Object obj2 = field.get(p4Var.b);
                obj = ResultCompat.constructor(obj2 instanceof String ? (String) obj2 : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            if (ResultCompat.isFailure(obj)) {
                obj = null;
            }
            String str2 = (String) obj;
            if (str2 != null) {
                if (StringsKt.isBlank(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    return str2;
                }
            }
        }
        String str3 = p4Var.e;
        if (str3 != null && !StringsKt.isBlank(str3)) {
            str = str3;
        }
        if (str != null) {
            return str;
        }
        return "download";
    }

    public static final Method b() {
        return t8.e.a((Class) f.getValue(), new Class[0]);
    }

    public static final Method c() {
        return t8.d.a((Class) f.getValue(), Integer.TYPE);
    }

    public static final Method d() {
        return t8.b.a((Class) f.getValue(), Integer.TYPE);
    }

    public static final Method e() {
        return t8.c.a((Class) f.getValue(), new Class[0]);
    }

    public static final Class f() {
        v9 v9Var = t8.a;
        return Class.forName("X.18KZ", false, fg.class.getClassLoader());
    }

    public static final Constructor g() {
        Constructor declaredConstructor = ((Class) f.getValue()).getDeclaredConstructor(Integer.TYPE, Aweme.class, String.class);
        declaredConstructor.setAccessible(true);
        return declaredConstructor;
    }

    public static final Method h() {
        return t8.a.a((Class) f.getValue(), Context.class);
    }

    public static final Field i() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            e9 e9Var = q8.c;
            e9 e9Var2 = q8.a;
            obj = ResultCompat.constructor(e9Var.a(Class.forName("X.18vW", false, fg.class.getClassLoader())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(obj)) {
            obj = null;
        }
        return (Field) obj;
    }

    public static final void a(Z.fg r8) {
        /*
            r8.getClass()
            r0 = 0
            r1 = 0
            ni.shikatu.kotlin.Result$Companion r2 = ni.shikatu.kotlin.Result.Companion     // Catch: java.lang.Throwable -> L5f
            ni.shikatu.kotlin.Lazy r2 = Z.fg.g     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L5f
            java.lang.reflect.Constructor r2 = (java.lang.reflect.Constructor) r2     // Catch: java.lang.Throwable -> L5f
            Z.p4 r3 = r8.a     // Catch: java.lang.Throwable -> L5f
            ni.shikatu.kotlin.Lazy r4 = Z.fg.m     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> L5f
            java.lang.reflect.Field r4 = (java.lang.reflect.Field) r4     // Catch: java.lang.Throwable -> L5f
            if (r4 == 0) goto L45
            java.lang.Object r3 = r3.b     // Catch: java.lang.Throwable -> L2a
            int r3 = r4.getInt(r3)     // Catch: java.lang.Throwable -> L2a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r3 = ni.shikatu.kotlin.Result.constructor-impl(r3)     // Catch: java.lang.Throwable -> L2a
            goto L35
        L2a:
            r3 = move-exception
            ni.shikatu.kotlin.Result$Companion r4 = ni.shikatu.kotlin.Result.Companion     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r3 = ni.shikatu.kotlin.ResultKt.createFailure(r3)     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r3 = ni.shikatu.kotlin.Result.constructor-impl(r3)     // Catch: java.lang.Throwable -> L5f
        L35:
            boolean r4 = ni.shikatu.kotlin.Result.isFailure-impl(r3)     // Catch: java.lang.Throwable -> L5f
            if (r4 == 0) goto L3c
            r3 = r0
        L3c:
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch: java.lang.Throwable -> L5f
            if (r3 == 0) goto L45
            int r3 = r3.intValue()     // Catch: java.lang.Throwable -> L5f
            goto L46
        L45:
            r3 = r1
        L46:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L5f
            Z.p4 r4 = r8.a     // Catch: java.lang.Throwable -> L5f
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r4.c     // Catch: java.lang.Throwable -> L5f
            java.lang.String r4 = a(r4)     // Catch: java.lang.Throwable -> L5f
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r5, r4}     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r2 = r2.newInstance(r3)     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r2 = ni.shikatu.kotlin.Result.constructor-impl(r2)     // Catch: java.lang.Throwable -> L5f
            goto L6a
        L5f:
            r2 = move-exception
            ni.shikatu.kotlin.Result$Companion r3 = ni.shikatu.kotlin.Result.Companion
            java.lang.Object r2 = ni.shikatu.kotlin.ResultKt.createFailure(r2)
            java.lang.Object r2 = ni.shikatu.kotlin.Result.constructor-impl(r2)
        L6a:
            java.lang.Throwable r3 = ni.shikatu.kotlin.Result.exceptionOrNull-impl(r2)
            r4 = 6
            java.lang.String r5 = "aes"
            if (r3 == 0) goto L84
            java.lang.String r6 = "sreMnlR1tYqRL1v3jDi9fwFxzKmKhRdxaliYn7P8qcRvJxCv3j9MR/cKLB16Lgvvfn7ak3JiGvDkjUH3WBXQzQ=="
            java.lang.String r7 = "wFbD6oyTnnaYaTRF"
            java.lang.String r6 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r6, r7, r5)
            java.lang.Object[] r7 = new java.lang.Object[r1]
            java.lang.String r6 = Z.g7.a(r6, r7)
            Z.g7.a(r4, r6, r3)
        L84:
            boolean r3 = ni.shikatu.kotlin.Result.isFailure-impl(r2)
            if (r3 == 0) goto L8b
            r2 = r0
        L8b:
            r8.e = r2
            if (r2 == 0) goto L103
            ni.shikatu.kotlin.Result$Companion r3 = ni.shikatu.kotlin.Result.Companion     // Catch: java.lang.Throwable -> Ldf
            ni.shikatu.kotlin.Lazy r3 = Z.fg.h     // Catch: java.lang.Throwable -> Ldf
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> Ldf
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch: java.lang.Throwable -> Ldf
            java.lang.ref.WeakReference r6 = Z.f3.f     // Catch: java.lang.Throwable -> Ldf
            java.lang.Object r6 = r6.get()     // Catch: java.lang.Throwable -> Ldf
            android.app.Activity r6 = (android.app.Activity) r6     // Catch: java.lang.Throwable -> Ldf
            if (r6 == 0) goto Lb0
            boolean r7 = r6.isFinishing()     // Catch: java.lang.Throwable -> Ldf
            if (r7 != 0) goto Lb0
            boolean r7 = r6.isDestroyed()     // Catch: java.lang.Throwable -> Ldf
            if (r7 != 0) goto Lb0
            goto Lb4
        Lb0:
            android.content.Context r6 = com.windukk.mod.Main.a()     // Catch: java.lang.Throwable -> Ldf
        Lb4:
            java.lang.Object[] r6 = new java.lang.Object[]{r6}     // Catch: java.lang.Throwable -> Ldf
            r3.invoke(r2, r6)     // Catch: java.lang.Throwable -> Ldf
            ni.shikatu.kotlin.Lazy r3 = Z.fg.i     // Catch: java.lang.Throwable -> Ldf
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> Ldf
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch: java.lang.Throwable -> Ldf
            java.util.concurrent.atomic.AtomicInteger r6 = r8.c     // Catch: java.lang.Throwable -> Ldf
            int r6 = r6.get()     // Catch: java.lang.Throwable -> Ldf
            int r6 = ni.shikatu.kotlin.ranges.RangesKt.coerceAtLeast(r6, r1)     // Catch: java.lang.Throwable -> Ldf
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> Ldf
            java.lang.Object[] r6 = new java.lang.Object[]{r6}     // Catch: java.lang.Throwable -> Ldf
            java.lang.Object r2 = r3.invoke(r2, r6)     // Catch: java.lang.Throwable -> Ldf
            java.lang.Object r2 = ni.shikatu.kotlin.Result.constructor-impl(r2)     // Catch: java.lang.Throwable -> Ldf
            goto Lea
        Ldf:
            r2 = move-exception
            ni.shikatu.kotlin.Result$Companion r3 = ni.shikatu.kotlin.Result.Companion
            java.lang.Object r2 = ni.shikatu.kotlin.ResultKt.createFailure(r2)
            java.lang.Object r2 = ni.shikatu.kotlin.Result.constructor-impl(r2)
        Lea:
            java.lang.Throwable r2 = ni.shikatu.kotlin.Result.exceptionOrNull-impl(r2)
            if (r2 == 0) goto L103
            java.lang.String r3 = "lhJ/hKWwvOu096uqkkD5g9VcFUVNaYdOGNyi0p72mO9FoRGDn8MQTs9r5RD6RljXcvDVf+F62AxhBin2YeOVtQ=="
            java.lang.String r6 = "sz3t9tamZpvNDOnb"
            java.lang.String r3 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r3, r6, r5)
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r1 = Z.g7.a(r3, r1)
            Z.g7.a(r4, r1, r2)
            r8.e = r0
        L103:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.fg.a(Z.fg):void");
    }

    public final void a(int i2) {
        if (this.d.get()) {
            return;
        }
        final int coerceIn = RangesKt.coerceIn(i2, 0, 99);
        if (this.c.getAndSet(coerceIn) == coerceIn) {
            return;
        }
        this.b.post(new Runnable() {
            @Override
            public final void run() {
                fg.a(fg.this, coerceIn);
            }
        });
    }

    public static final void a(fg fgVar, int i2) {
        Object obj;
        Object obj2;
        if (fgVar.d.get() || (obj = fgVar.e) == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj2 = ResultCompat.constructor(((Method) i.getValue()).invoke(obj, Integer.valueOf(i2)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj2);
        if (th2 != null) {
            g7.a(6, g7.a("Stock download progress update failed", new Object[0]), th2);
        }
    }

    public final void a(final eg egVar, final Function0 function0) {
        if (this.d.compareAndSet(false, true)) {
            this.b.post(new Runnable() {
                @Override
                public final void run() {
                    fg.a(fgVar, function0, egVar);
                }
            });
        }
    }

    public static final void a(fg fgVar, Function0 function0, eg egVar) {
        Object obj;
        Object invoke;
        Object obj2 = fgVar.e;
        if (obj2 != null) {
            try {
                Result.Companion companion = Result.Companion;
                int ordinal = egVar.ordinal();
                if (ordinal == 0) {
                    invoke = ((Method) j.getValue()).invoke(obj2, null);
                } else if (ordinal == 1) {
                    invoke = ((Method) k.getValue()).invoke(obj2, -1);
                } else if (ordinal == 2) {
                    invoke = ((Method) l.getValue()).invoke(obj2, null);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                obj = ResultCompat.constructor(invoke);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            Throwable th2 = ResultCompat.exceptionOrNull(obj);
            if (th2 != null) {
                g7.a(6, g7.a("Stock download progress completion failed", new Object[0]), th2);
            }
            ResultCompat.box(obj);
        }
        fgVar.e = null;
        function0.invoke();
    }

    public static final Field a() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            e9 e9Var = q8.b;
            e9 e9Var2 = q8.a;
            obj = ResultCompat.constructor(e9Var.a(Class.forName("X.18vW", false, fg.class.getClassLoader())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(obj)) {
            obj = null;
        }
        return (Field) obj;
    }
}
