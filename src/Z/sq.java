package Z;

import java.lang.reflect.Method;
import java.util.List;
import ni.shikatu.kotlin.Lazy;
import ni.shikatu.kotlin.LazyKt;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.sequences.Sequence;
import ni.shikatu.kotlin.sequences.SequencesKt;

public final class sq {
    public static final sq a = new sq();
    public static final Lazy b = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            try {
                return sq.i();
            } catch (ReflectiveOperationException sneaky) {
                throw SneakyThrow.sneakyThrow(sneaky);
            }
        }
    });
    public static final Lazy c = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            try {
                return sq.h();
            } catch (ReflectiveOperationException sneaky) {
                throw SneakyThrow.sneakyThrow(sneaky);
            }
        }
    });
    public static final Lazy d = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            try {
                return sq.g();
            } catch (ReflectiveOperationException sneaky) {
                throw SneakyThrow.sneakyThrow(sneaky);
            }
        }
    });
    public static final int[] e = CollectionsKt.toIntArray(br.a);
    public static final Lazy f = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            try {
                return sq.f();
            } catch (ReflectiveOperationException sneaky) {
                throw SneakyThrow.sneakyThrow(sneaky);
            }
        }
    });
    public static final Lazy g = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            try {
                return sq.c();
            } catch (ReflectiveOperationException sneaky) {
                throw SneakyThrow.sneakyThrow(sneaky);
            }
        }
    });
    public static final Lazy h = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            try {
                return sq.b();
            } catch (ReflectiveOperationException sneaky) {
                throw SneakyThrow.sneakyThrow(sneaky);
            }
        }
    });
    public static final Lazy i = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            try {
                return sq.e();
            } catch (ReflectiveOperationException sneaky) {
                throw SneakyThrow.sneakyThrow(sneaky);
            }
        }
    });

    public static final CharSequence a(vr vrVar) {
        return vrVar.d;
    }

    public static final Method b() throws ReflectiveOperationException {
        v9 v9Var = com.windukk.mod.w0.y;
        return v9Var.a(Class.forName(v9Var.a.b), String.class, String.class);
    }

    public static final Method c() throws ReflectiveOperationException {
        v9 v9Var = m8.e;
        return v9Var.a(Class.forName(v9Var.a.b), String.class, String.class, String.class);
    }

    public static Object d() throws ReflectiveOperationException {
        e9 e9Var = com.windukk.mod.w0.a;
        Object obj = e9Var.a(Class.forName(e9Var.a.b)).get(null);
        v9 v9Var = com.windukk.mod.w0.b;
        Object invoke = v9Var.a(Class.forName(v9Var.a.b), Class.forName("X.0FAb")).invoke(null, obj);
        if (invoke != null) {
            return invoke;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public static final Object e() throws ReflectiveOperationException {
        return Class.forName(com.windukk.mod.w0.w.b).getConstructor(null).newInstance(null);
    }

    public static final Method f() throws ReflectiveOperationException {
        v9 v9Var = m8.b;
        return v9Var.a(Class.forName(v9Var.a.b), String.class);
    }

    public static final Method g() throws ReflectiveOperationException {
        v9 v9Var = com.windukk.mod.w0.t;
        return v9Var.a(Class.forName(v9Var.a.b), String.class, Long.TYPE, Integer.TYPE, int[].class);
    }

    public static final Method h() throws ReflectiveOperationException {
        v9 v9Var = com.windukk.mod.x.c;
        return v9Var.a(Class.forName(v9Var.a.b), String.class, Long.TYPE, List.class, List.class, List.class, Integer.class);
    }

    public static final Method i() throws ReflectiveOperationException {
        v9 v9Var = com.windukk.mod.w0.v;
        return v9Var.a(Class.forName(v9Var.a.b), Class.forName("X.0Eoa"));
    }

    public static final List a(Object obj, String str, long j) throws ReflectiveOperationException {
        Object invoke = ((Method) d.getValue()).invoke(obj, str, Long.valueOf(j), 24, e);
        e9 e9Var = com.windukk.mod.w0.u;
        Object obj2 = e9Var.a(Class.forName(e9Var.a.b)).get(invoke);
        return (List) obj2;
    }

    public static Object b(Object obj, String str) throws ReflectiveOperationException {
        return se.a(obj.getClass(), str, new Class[0]).invoke(obj, null);
    }

    public static boolean c(Object obj) throws ReflectiveOperationException {
        Object b2 = b(obj, "isGroupChat");
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(b2, bool)) {
            if (Intrinsics.areEqual(se.a(obj.getClass(), "isMember", new Class[0]).invoke(obj, null), bool)) {
                if (!Intrinsics.areEqual(se.a(obj.getClass(), "isDissolved", new Class[0]).invoke(obj, null), bool)) {
                    return true;
                }
            }
            return false;
        }
        if (Intrinsics.areEqual(se.a(obj.getClass(), "isSingleChat", new Class[0]).invoke(obj, null), bool)) {
            if (!Intrinsics.areEqual(se.a(obj.getClass(), "isStranger", new Class[0]).invoke(obj, null), bool)) {
                return true;
            }
        }
        return false;
    }

    public static String a() throws ReflectiveOperationException {
        String a2 = z.a();
        if (a2 == null || Intrinsics.areEqual(a2, "0")) {
            return null;
        }
        return a2;
    }

    public static Object a(Object obj, vr vrVar) throws ReflectiveOperationException {
        v9 v9Var = com.windukk.mod.w0.d;
        Object invoke = v9Var.a(Class.forName(v9Var.a.b), String.class).invoke(obj, vrVar.a);
        if (invoke != null && Intrinsics.areEqual(se.a(invoke.getClass(), "getConversationId", new Class[0]).invoke(invoke, null), vrVar.a) && c(invoke) && Intrinsics.areEqual(se.a(invoke.getClass(), "isGroupChat", new Class[0]).invoke(invoke, null), Boolean.valueOf(vrVar.c()))) {
            return invoke;
        }
        return null;
    }

    public static long a(Object obj, String str) throws ReflectiveOperationException {
        Object b2 = b(obj, str);
        return ((Number) b2).longValue();
    }

    public static Sequence a(Object obj, Object obj2, List list) {
        return SequencesKt.distinctBy(SequencesKt.sequence(new zs(list, obj, obj2, null)), new Function1() {
            public final Object invoke(Object obj3) {
                try {
                    return sq.a(obj3);
                } catch (ReflectiveOperationException sneaky) {
                    throw SneakyThrow.sneakyThrow(sneaky);
                }
            }
        });
    }

    public static final Object a(Object obj) throws ReflectiveOperationException {
        return b(obj, "getConversationId");
    }

    public static java.util.Map a(java.util.List r12) {

        throw new UnsupportedOperationException("Method not decompiled: Z.sq.a(java.util.List):java.util.Map");
    }
}
