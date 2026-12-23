package Z;

import java.util.List;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.coroutines.Continuation;
import ni.shikatu.kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import ni.shikatu.kotlin.jvm.functions.Function2;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.sequences.SequenceScope;

public final class zs extends RestrictedSuspendLambda implements Function2 {
    public Object a;
    public Object b;
    public int c;
    public  Object d;
    public final  List e;
    public final  Object f;
    public final  Object g;

    public zs(List list, Object obj, Object obj2, Continuation continuation) {
        super(2, continuation);
        this.e = list;
        this.f = obj;
        this.g = obj2;
    }

    public static final Object a(Object obj, vr vrVar) throws ReflectiveOperationException {
        sq sqVar = sq.a;
        return sq.a(obj, vrVar);
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zs zsVar = new zs(this.e, this.f, this.g, continuation);
        zsVar.d = obj;
        return zsVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((SequenceScope) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final java.lang.Object invokeSuspend(java.lang.Object r8) {

        throw new UnsupportedOperationException("Method not decompiled: Z.zs.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public static final boolean a(Object obj) throws ReflectiveOperationException {
        sq sqVar = sq.a;
        return Intrinsics.areEqual(sq.b(obj, "isGroupChat"), Boolean.TRUE);
    }
}
