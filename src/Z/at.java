package Z;

import java.util.Iterator;
import java.util.List;
import ni.shikatu.kotlin.Lazy;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.coroutines.Continuation;
import ni.shikatu.kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import ni.shikatu.kotlin.jvm.functions.Function2;
import ni.shikatu.kotlin.jvm.internal.Ref;
import ni.shikatu.kotlin.sequences.SequenceScope;

public final class at extends RestrictedSuspendLambda implements Function2 {
    public final  String A;
    public Lazy a;
    public Object b;
    public Object c;
    public Lazy d;
    public Iterator e;
    public Object f;
    public String g;
    public Object h;
    public Object i;
    public String j;
    public String k;
    public Ref.LongRef l;
    public Object m;
    public Object n;
    public Object o;
    public Object p;
    public boolean q;
    public long r;
    public long s;
    public long t;
    public long u;
    public int v;
    public int w;
    public int x;
    public  Object y;
    public final  List z;

    public at(List list, String str, Continuation continuation) {
        super(2, continuation);
        this.z = list;
        this.A = str;
    }

    public static final Object a() throws ReflectiveOperationException {
        sq sqVar = sq.a;
        Object obj = com.windukk.mod.x.a.a(Class.forName("X.0CPF")).get(null);
        v9 v9Var = com.windukk.mod.y.a;
        Object invoke = v9Var.a(Class.forName(v9Var.a.b), Class.forName("X.0HS4")).invoke(null, obj);
        if (invoke != null) {
            return invoke;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public final Continuation create(Object obj, Continuation continuation) {
        at atVar = new at(this.z, this.A, continuation);
        atVar.y = obj;
        return atVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((SequenceScope) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final java.lang.Object invokeSuspend(java.lang.Object r57) {

        throw new UnsupportedOperationException("Method not decompiled: Z.at.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public static final Object a(Object obj) throws ReflectiveOperationException {
        sq sqVar = sq.a;
        if (com.windukk.mod.w0.h.a().isInstance(obj)) {
            v9 v9Var = com.windukk.mod.w0.i;
            obj = v9Var.a(Class.forName(v9Var.a.b), new Class[0]).invoke(obj, null);
        }
        e9 e9Var = com.windukk.mod.w0.j;
        Object obj2 = e9Var.a(Class.forName(e9Var.a.b)).get(obj);
        v9 v9Var2 = com.windukk.mod.w0.r;
        Object invoke = v9Var2.a(Class.forName(v9Var2.a.b), new Class[0]).invoke(obj2, null);
        if (invoke != null) {
            return invoke;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }
}
