package Z;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.collections.MapsKt;
import ni.shikatu.kotlin.collections.SetsKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.functions.Function2;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.jvm.internal.Ref;
import ni.shikatu.kotlin.sequences.SequencesKt;
import ni.shikatu.kotlin.text.StringsKt;

public final class ur {
    public static final ScheduledExecutorService r = Executors.newSingleThreadScheduledExecutor();
    public static final zr s;
    public volatile boolean a;
    public volatile boolean b;
    public volatile boolean c;
    public volatile String f;
    public volatile tq i;
    public boolean j;
    public volatile ft p;
    public Aweme q;
    public volatile Set d = SetsKt.emptySet();
    public volatile Map e = MapsKt.emptyMap();
    public volatile WeakReference g = new WeakReference(null);
    public volatile String h = "dm_feed_loading";
    public final IdentityHashMap k = new IdentityHashMap();
    public final LinkedHashMap l = new LinkedHashMap();
    public final LinkedHashSet m = new LinkedHashSet();
    public final ArrayList n = new ArrayList();
    public final LinkedHashMap o = new LinkedHashMap();

    static {
        qr qrVar = qr.a;
        sq sqVar = sq.a;
        s = new zr(qrVar, new rr(), new sr());
    }

    public static final String b(vr vrVar) {
        return vrVar.a;
    }

    public final void a(final vp vpVar) throws ReflectiveOperationException {
        vp vpVar2;
        this.a = true;
        vp vpVar3 = (vp) this.g.get();
        if (vpVar3 != null) {
            vpVar3.e();
        }
        if (!this.b && this.i == null) {
            String str = this.f;
            sq sqVar = sq.a;
            if (Intrinsics.areEqual(str, sq.a())) {
                vpVar.f();
                if (this.c) {
                    if (this.c && this.a && (vpVar2 = (vp) this.g.get()) != null) {
                        vpVar2.g();
                        return;
                    }
                    return;
                }
                final ft ftVar = this.p;
                if (ftVar == null) {
                    return;
                }
                r.execute(new Runnable() {
                    @Override
                    public final void run() {
                        try {
                            ur.a(ur.this, vpVar, ftVar);
                        } catch (ReflectiveOperationException sneaky) {
                            throw SneakyThrow.sneakyThrow(sneaky);
                        }
                    }
                });
                return;
            }
        }
        vpVar.a(true);
    }

    public final void b(final String str) {
        tq tqVar;
        if (!this.j && this.d.isEmpty()) {
            a("dm_feed_loading");
            final String str2 = this.f;
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            tq tqVar2 = new tq(new Function2() {
                public final Object invoke(Object obj, Object obj2) {
                    return ur.a(((Long) obj).longValue(), (Function0) obj2);
                }
            }, new Function0() {
                public final Object invoke() {
                    return Boolean.valueOf(ur.a(ur.this, objectRef));
                }
            }, new Function0() {
                public final Object invoke() {
                    return Boolean.valueOf(ur.a(ur.this, str2, objectRef));
                }
            }, new Function1() {
                public final Object invoke(Object obj) {
                    return ur.a(ur.this, objectRef, str, ((Boolean) obj).booleanValue());
                }
            });
            objectRef.element = tqVar2;
            this.i = tqVar2;
            Object obj = objectRef.element;
            if (obj == null) {
                tqVar = null;
            } else {
                tqVar = (tq) obj;
            }
            tqVar.a(1);
            return;
        }
        a(str);
    }

    public static final Unit a(long j, final Function0 function0) {
        r.schedule(new Runnable() {
            @Override
            public final void run() {
                ur.a(function0);
            }
        }, j, TimeUnit.MILLISECONDS);
        return Unit.INSTANCE;
    }

    public static final void a(Function0 function0) {
        function0.invoke();
    }

    public static final boolean a(ur urVar, Ref.ObjectRef objectRef) {
        tq tqVar;
        if (!urVar.a) {
            return false;
        }
        tq tqVar2 = urVar.i;
        Object obj = objectRef.element;
        if (obj == null) {
            tqVar = null;
        } else {
            tqVar = (tq) obj;
        }
        return tqVar2 == tqVar;
    }

    public static final boolean a(final Z.ur r5, java.lang.String r6, final ni.shikatu.kotlin.jvm.internal.Ref.ObjectRef r7) {

        throw new UnsupportedOperationException("Method not decompiled: Z.ur.a(Z.ur, java.lang.String, ni.shikatu.kotlin.jvm.internal.Ref$ObjectRef):boolean");
    }

    public static final boolean a(ur urVar, Ref.ObjectRef objectRef, List list) {
        tq tqVar;
        if (!urVar.a) {
            return false;
        }
        tq tqVar2 = urVar.i;
        Object obj = objectRef.element;
        if (obj == null) {
            tqVar = null;
        } else {
            tqVar = (tq) obj;
        }
        return tqVar2 == tqVar;
    }

    public static final Unit a(ur urVar, Ref.ObjectRef objectRef, String str, boolean z) {
        Unit unit;
        tq tqVar;
        synchronized (urVar) {
            if (urVar.a) {
                tq tqVar2 = urVar.i;
                Object obj = objectRef.element;
                if (obj == null) {
                    tqVar = null;
                } else {
                    tqVar = (tq) obj;
                }
                if (tqVar2 == tqVar) {
                    if (z) {
                        vp vpVar = (vp) urVar.g.get();
                        if (vpVar != null) {
                            vpVar.a();
                        }
                    } else {
                        urVar.i = null;
                        urVar.j = true;
                        urVar.a(str);
                    }
                }
            }
            unit = Unit.INSTANCE;
        }
        return unit;
    }

    public final void a(String str) {
        this.h = str;
        vp vpVar = (vp) this.g.get();
        if (vpVar != null) {
            vpVar.b(str);
        }
    }

    public static final void a(ur urVar, vp vpVar, ft ftVar) throws ReflectiveOperationException {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (urVar.a && urVar.g.get() == vpVar && urVar.p == ftVar) {
            if (urVar.a(ftVar)) {
                vpVar.c();
            }
            obj = ResultCompat.constructor(Unit.INSTANCE);
            Throwable th2 = ResultCompat.exceptionOrNull(obj);
            if (th2 != null) {
                g7.a(6, g7.a("DM inbox check failed", new Object[0]), th2);
            }
        }
    }

    public final boolean a(final ft ftVar) throws ReflectiveOperationException {
        vr vrVar;
        List list;
        String str = this.f;
        if (str == null) {
            return false;
        }
        sq sqVar = sq.a;
        if (!Intrinsics.areEqual(str, sq.a())) {
            return true;
        }
        List emptyList = CollectionsKt.emptyList();
        List list2 = SequencesKt.toList(SequencesKt.flattenSequenceOfIterable(SequencesKt.takeWhile(SequencesKt.sequence(new at(emptyList, str, null)), new Function1() {
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ur.a(ur.this, ftVar, (List) obj));
            }
        })));
        if (!this.a || this.p != ftVar) {
            return false;
        }
        synchronized (this.k) {
            wq wqVar = (wq) this.k.get(this.q);
            vrVar = wqVar != null ? wqVar.a : null;
        }
        if (vrVar != null && sq.a(sq.d(), vrVar) == null) {
            return true;
        }
        synchronized (this.k) {
            list = CollectionsKt.toList(this.n);
        }
        if (this.p == ftVar) {
            List list3 = br.a;
            int indexOf = CollectionsKt.indexOf(list, vrVar);
            HashSet hashSet = CollectionsKt.toHashSet(list);
            HashSet hashSet2 = CollectionsKt.toHashSet(list2);
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (!hashSet.contains((vr) it.next())) {
                        break;
                    }
                }
            }
            List drop = CollectionsKt.drop(list, indexOf + 1);
            if (!(drop instanceof Collection) || !drop.isEmpty()) {
                Iterator it2 = drop.iterator();
                while (it2.hasNext()) {
                    if (!hashSet2.contains((vr) it2.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean a(ur urVar, ft ftVar, List list) {
        return urVar.a && urVar.p == ftVar;
    }

    public static final Unit a(ur urVar, String str, List list) {
        pr prVar;
        urVar.j = true;
        LinkedHashSet b = s.b(list, str);
        synchronized (urVar.k) {
            urVar.n.addAll(list);
            urVar.m.addAll(b);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vr vrVar = (vr) it.next();
            if (!b.contains(vrVar.a()) && !urVar.e.containsKey(vrVar.b()) && !linkedHashMap.containsKey(vrVar.b())) {
                wr b2 = vrVar.b();
                String str2 = vrVar.h;
                if (str2 == null) {
                    prVar = urVar.a(vrVar);
                } else {
                    prVar = new pr(str2, (User) null, vrVar.i, vrVar.k, 16);
                }
                linkedHashMap.put(b2, prVar);
            }
        }
        if (!linkedHashMap.isEmpty()) {
            urVar.e = MapsKt.plus(urVar.e, linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    public final Z.pr a(Z.vr r19) {

        throw new UnsupportedOperationException("Method not decompiled: Z.ur.a(Z.vr):Z.pr");
    }

    public final synchronized Z.uq a(boolean r17) {

        throw new UnsupportedOperationException("Method not decompiled: Z.ur.a(boolean):Z.uq");
    }

    public static final boolean a(Set set, vr vrVar) {
        return set.contains(vrVar.b());
    }

    public static final boolean a(ft ftVar, ur urVar) {
        return ftVar == urVar.p && urVar.a;
    }

    public final void a(Aweme aweme, String str) {
        vr vrVar;
        String str2 = this.f;
        if (str2 != null && this.a && !StringsKt.isBlank(str) && Intrinsics.areEqual(aweme.aid, str)) {
            synchronized (this.k) {
                if (this.q == aweme) {
                    return;
                }
                wq wqVar = (wq) this.k.get(aweme);
                if (wqVar == null || (vrVar = wqVar.a) == null) {
                    vrVar = null;
                } else {
                    this.q = aweme;
                    long j = vrVar.f;
                    Long l = (Long) this.l.get(vrVar.a);
                    if (j <= (l != null ? l.longValue() : 0L)) {
                        return;
                    } else {
                        this.l.put(vrVar.a, Long.valueOf(vrVar.f));
                    }
                }
                if (vrVar == null) {
                    return;
                }
                fr.a(str2, vrVar);
            }
        }
    }

    public final boolean a(Aweme aweme) {
        boolean containsKey;
        synchronized (this.k) {
            containsKey = this.k.containsKey(aweme);
        }
        return containsKey;
    }
}
