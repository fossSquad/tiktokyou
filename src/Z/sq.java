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
            return sq.i();
        }
    });
    public static final Lazy c = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return sq.h();
        }
    });
    public static final Lazy d = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return sq.g();
        }
    });
    public static final int[] e = CollectionsKt.toIntArray(br.a);
    public static final Lazy f = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return sq.f();
        }
    });
    public static final Lazy g = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return sq.c();
        }
    });
    public static final Lazy h = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return sq.b();
        }
    });
    public static final Lazy i = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return sq.e();
        }
    });

    public static final CharSequence a(vr vrVar) {
        return vrVar.d;
    }

    public static final Method b() {
        v9 v9Var = com.windukk.mod.w0.y;
        return v9Var.a(Class.forName(v9Var.a.b), String.class, String.class);
    }

    public static final Method c() {
        v9 v9Var = m8.e;
        return v9Var.a(Class.forName(v9Var.a.b), String.class, String.class, String.class);
    }

    public static Object d() {
        e9 e9Var = com.windukk.mod.w0.a;
        Object obj = e9Var.a(Class.forName(e9Var.a.b)).get(null);
        v9 v9Var = com.windukk.mod.w0.b;
        Object invoke = v9Var.a(Class.forName(v9Var.a.b), Class.forName("X.0FAb")).invoke(null, obj);
        if (invoke != null) {
            return invoke;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public static final Object e() {
        return Class.forName(com.windukk.mod.w0.w.b).getConstructor(null).newInstance(null);
    }

    public static final Method f() {
        v9 v9Var = m8.b;
        return v9Var.a(Class.forName(v9Var.a.b), String.class);
    }

    public static final Method g() {
        v9 v9Var = com.windukk.mod.w0.t;
        return v9Var.a(Class.forName(v9Var.a.b), String.class, Long.TYPE, Integer.TYPE, int[].class);
    }

    public static final Method h() {
        v9 v9Var = com.windukk.mod.x.c;
        return v9Var.a(Class.forName(v9Var.a.b), String.class, Long.TYPE, List.class, List.class, List.class, Integer.class);
    }

    public static final Method i() {
        v9 v9Var = com.windukk.mod.w0.v;
        return v9Var.a(Class.forName(v9Var.a.b), Class.forName("X.0Eoa"));
    }

    public static final List a(Object obj, String str, long j) {
        Object invoke = ((Method) d.getValue()).invoke(obj, str, Long.valueOf(j), 24, e);
        e9 e9Var = com.windukk.mod.w0.u;
        Object obj2 = e9Var.a(Class.forName(e9Var.a.b)).get(invoke);
        return (List) obj2;
    }

    public static Object b(Object obj, String str) {
        return se.a(obj.getClass(), str, new Class[0]).invoke(obj, null);
    }

    public static boolean c(Object obj) {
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

    public static String a() {
        String a2 = z.a();
        if (a2 == null || Intrinsics.areEqual(a2, "0")) {
            return null;
        }
        return a2;
    }

    public static Object a(Object obj, vr vrVar) {
        v9 v9Var = com.windukk.mod.w0.d;
        Object invoke = v9Var.a(Class.forName(v9Var.a.b), String.class).invoke(obj, vrVar.a);
        if (invoke != null && Intrinsics.areEqual(se.a(invoke.getClass(), "getConversationId", new Class[0]).invoke(invoke, null), vrVar.a) && c(invoke) && Intrinsics.areEqual(se.a(invoke.getClass(), "isGroupChat", new Class[0]).invoke(invoke, null), Boolean.valueOf(vrVar.c()))) {
            return invoke;
        }
        return null;
    }

    public static long a(Object obj, String str) {
        Object b2 = b(obj, str);
        return ((Number) b2).longValue();
    }

    public static Sequence a(Object obj, Object obj2, List list) {
        return SequencesKt.distinctBy(SequencesKt.sequence(new zs(list, obj, obj2, null)), new Function1() {
            public final Object invoke(Object obj3) {
                return sq.a(obj3);
            }
        });
    }

    public static final Object a(Object obj) {
        return b(obj, "getConversationId");
    }

    public static java.util.Map a(java.util.List r12) {

        throw new UnsupportedOperationException("Method not decompiled: Z.sq.a(java.util.List):java.util.Map");
    }
}
