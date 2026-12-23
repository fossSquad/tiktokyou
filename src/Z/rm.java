package Z;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Toast;
import com.windukk.hook.HookBridge;
import com.windukk.hook.HookMethod;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import ni.shikatu.kotlin.Lazy;
import ni.shikatu.kotlin.LazyKt;
import ni.shikatu.kotlin.Pair;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.TuplesKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.functions.Function3;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.jvm.internal.Ref;

public final class rm {
    public static final rm a;
    public static final Class b;
    public static final Handler c;
    public static final ExecutorService d;
    public static boolean e;
    public static final Lazy f;

    static {
        a = new rm();
        b = Integer.TYPE;
        c = new Handler(Looper.getMainLooper());
        d = Executors.newSingleThreadExecutor();
        f = LazyKt.lazy(new Function0() {
            public final Object invoke() {
                return rm.b();
            }
        });
    }

    public static final void a() {
        Object obj;
        rm rmVar = a;
        try {
            Result.Companion companion = Result.Companion;
            Class a2 = com.windukk.mod.i0.b.a();
            Method a3 = com.windukk.mod.i0.c.a(com.windukk.mod.i0.a.a(), new Class[0]);
            HookMethod.Unhook hookMethod = HookBridge.hookMethod(a3, new rm$after$1(a2, rmVar));
            obj = ResultCompat.constructor(hookMethod);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Profile cleanup hook unavailable", new Object[0]), th2);
        }
    }

    public static final Map b() {
        v9 v9Var = com.windukk.mod.k0.b;
        Object invoke;
        try {
            invoke = v9Var.a(Class.forName(v9Var.a.b), new Class[0]).invoke(null, null);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        return (Map) invoke;
    }

    public static ArrayList c(Object obj) throws ReflectiveOperationException {
        e9 e9Var = com.windukk.mod.k0.a;
        Object obj2 = e9Var.a(Class.forName(e9Var.a.b)).get(obj);
        e9 e9Var2 = com.windukk.mod.k0.d;
        Field a2 = e9Var2.a(Class.forName(e9Var2.a.b));
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : (Iterable<Map.Entry>) ((Map) obj2).entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            pm pmVar = null;
            if ((key instanceof Integer) && value != null) {
                a.getClass();
                Object obj3 = ((Map) f.getValue()).get(Integer.valueOf(a2.getInt(value)));
                String str = obj3 instanceof String ? (String) obj3 : null;
                if (str != null) {
                    pmVar = new pm(((Number) key).intValue(), str);
                }
            }
            if (pmVar != null) {
                arrayList.add(pmVar);
            }
        }
        return arrayList;
    }

    public static final void b(vm vmVar, final om omVar, final AtomicBoolean atomicBoolean, final fn fnVar) {
        Object obj2;
        try {
            Result.Companion companion = Result.Companion;
            Function0 function0 = new Function0() {
                public final Object invoke() {
                    return rm.a(om.this, atomicBoolean);
                }
            };
            vmVar.getClass();
            boolean z = true;
            List a2 = vmVar.a(function0, true, (Function1) null);
            if (vmVar.g == null) {
                z = false;
            }
            obj2 = ResultCompat.constructor(TuplesKt.to(a2, Boolean.valueOf(z)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        final Object obj = obj2;
        c.post(new Runnable() {
            @Override
            public final void run() {
                rm.a(om.this, atomicBoolean, fnVar, obj);
            }
        });
    }

    public static void a(Object obj) throws ReflectiveOperationException {
        Object obj2;
        Object invoke;
        v9 v9Var = com.windukk.mod.i0.d;
        int i = 0;
        Object obj3 = null;
        Object invoke2 = v9Var.a(Class.forName(v9Var.a.b), new Class[0]).invoke(obj, null);
        if (invoke2 != null) {
            v9 v9Var2 = com.windukk.mod.k0.c;
            final Method a2 = v9Var2.a(Class.forName(v9Var2.a.b), b);
            e9 e9Var = com.windukk.mod.k0.e;
            Field a3 = e9Var.a(Class.forName(e9Var.a.b));
            e9 e9Var2 = com.windukk.mod.k0.f;
            Field a4 = e9Var2.a(Class.forName(e9Var2.a.b));
            final WeakReference weakReference = new WeakReference(obj);
            final WeakReference weakReference2 = new WeakReference(invoke2);
            ArrayList c2 = c(invoke2);
            int size = c2.size();
            while (i < size) {
                Object obj4 = c2.get(i);
                i++;
                pm pmVar = (pm) obj4;
                final int i2 = pmVar.a;
                final String str = pmVar.b;
                Iterator it = ym.g.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = obj3;
                        break;
                    } else {
                        obj2 = it.next();
                        if (Intrinsics.areEqual(((ym) obj2).a, str)) {
                            break;
                        }
                    }
                }
                final ym ymVar = (ym) obj2;
                if (ymVar != null && (invoke = a2.invoke(invoke2, Integer.valueOf(i2))) != null) {
                    final WeakReference weakReference3 = new WeakReference(invoke);
                    Object obj5 = a3.get(invoke);
                    View view = obj5 instanceof View ? (View) obj5 : null;
                    Object obj6 = a4.get(invoke);
                    View view2 = obj6 instanceof View ? (View) obj6 : null;
                    View.OnLongClickListener onLongClickListener = new View.OnLongClickListener() {
                        @Override
                        public final boolean onLongClick(View view3) {
                            return rm.a(weakReference, weakReference2, weakReference3, a2, i2, ymVar, str, view3);
                        }
                    };
                    if (view != null) {
                        view.setOnLongClickListener(onLongClickListener);
                    }
                    if (view2 != null) {
                        view2.setOnLongClickListener(onLongClickListener);
                    }
                }
                obj3 = null;
            }
        }
    }

    public static void b(final om omVar, final vm vmVar, final List list, final Set set, final Function1 function1) {
        Function1 function12;
        if (e) {
            function12 = function1;
        } else {
            if (a(omVar.a)) {
                final AtomicBoolean atomicBoolean = new AtomicBoolean();
                final nm nmVar = new nm(omVar, a("profile_cleanup_preparing", Integer.valueOf(list.size())), new Function0() {
                    public final Object invoke() {
                        return rm.b(atomicBoolean);
                    }
                });
                if (!nmVar.a.g()) {
                    function1.invoke((Object) null);
                    return;
                } else {
                    e = true;
                    d.execute(new Runnable() {
                        @Override
                        public final void run() {
                            rm.a(list, nmVar, vmVar, set, omVar, atomicBoolean, function1);
                        }
                    });
                    return;
                }
            }
            function12 = function1;
        }
        function12.invoke((Object) null);
    }

    public static final Unit b(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
        return Unit.INSTANCE;
    }

    public static final Unit b(om omVar, AtomicBoolean atomicBoolean) {
        omVar.a(atomicBoolean);
        return Unit.INSTANCE;
    }

    public static void b(final om omVar, final List list) {
        if (e || !a(omVar.a)) {
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean();
        final nm nmVar = new nm(omVar, a("profile_cleanup_progress", 0, Integer.valueOf(list.size())), new Function0() {
            public final Object invoke() {
                return rm.c(atomicBoolean);
            }
        });
        if (nmVar.a.g()) {
            e = true;
            d.execute(new Runnable() {
                @Override
                public final void run() {
                    rm.a(nm.this, list, omVar, atomicBoolean);
                }
            });
        }
    }

    public static void b(Object obj) {
        xm xmVar = xm.a;
        String decrypt = "getView";
        xmVar.getClass();
        if (xm.a(obj, decrypt) == null) {
            return;
        }
        if (com.windukk.mod.j0.a.a().isInstance(obj)) {
            v9 v9Var = com.windukk.mod.j0.b;
            try {
                v9Var.a(Class.forName(v9Var.a.b), new Class[0]).invoke(obj, null);
            } catch (ReflectiveOperationException e) {
                throw SneakyThrow.sneakyThrow(e);
            }
            return;
        }
        Object a2 = xm.a(obj, "getChildFragmentManager");
        if (a2 == null) {
            return;
        }
        v9 v9Var2 = g9.b;
        Object invoke;
        try {
            invoke = v9Var2.a(Class.forName(v9Var2.a.b), new Class[0]).invoke(a2, null);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        List list = invoke instanceof List ? (List) invoke : null;
        if (list == null) {
            return;
        }
        Iterator it = CollectionsKt.filterNotNull(list).iterator();
        while (it.hasNext()) {
            b(it.next());
        }
    }

    public static final boolean a(WeakReference weakReference, WeakReference weakReference2, WeakReference weakReference3, Method method, int i, ym ymVar, String str, View view) {
        Object obj;
        Object obj2;
        Activity activity;
        Object obj3;
        Object obj4 = weakReference.get();
        if (obj4 == null || (obj = weakReference2.get()) == null || (obj2 = weakReference3.get()) == null) {
            return false;
        }
        rm rmVar = a;
        Context context = view.getContext();
        rmVar.getClass();
        while (context instanceof ContextWrapper) {
            if (!(context instanceof Activity)) {
                Context baseContext = ((ContextWrapper) context).getBaseContext();
                if (baseContext == null || baseContext == context) {
                    break;
                }
                context = baseContext;
            } else {
                activity = (Activity) context;
                break;
            }
        }
        activity = null;
        if (activity == null) {
            return false;
        }
        rm rmVar2 = a;
        try {
            Result.Companion companion = Result.Companion;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj3 = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        try {
            if (method.invoke(obj, Integer.valueOf(i)) == obj2) {
                rmVar2.getClass();
                ArrayList c2;
                try {
                    c2 = c(obj);
                } catch (ReflectiveOperationException e) {
                    throw SneakyThrow.sneakyThrow(e);
                }
                if (!c2.isEmpty()) {
                    int size = c2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj5 = c2.get(i2);
                        i2++;
                        pm pmVar = (pm) obj5;
                        if (pmVar.a == i && Intrinsics.areEqual(pmVar.b, str)) {
                            try {
                                a(activity, obj4, ymVar);
                            } catch (ReflectiveOperationException e) {
                                throw SneakyThrow.sneakyThrow(e);
                            }
                            obj3 = ResultCompat.constructor(Boolean.TRUE);
                            Throwable th2 = ResultCompat.exceptionOrNull(obj3);
                            if (th2 != null) {
                                g7.a(6, g7.a("Could not open profile cleanup", new Object[0]), th2);
                                a.getClass();
                                Toast.makeText(activity, a("profile_cleanup_load_error", new Object[0]), 1).show();
                                obj3 = Boolean.TRUE;
                            }
                            return ((Boolean) obj3).booleanValue();
                        }
                    }
                }
            }
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        return false;
    }

    public static final Unit c(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
        return Unit.INSTANCE;
    }

    public static final Unit c(om omVar, AtomicBoolean atomicBoolean) {
        omVar.a(atomicBoolean);
        return Unit.INSTANCE;
    }

    public static void a(Activity activity, Object obj, ym ymVar) throws ReflectiveOperationException {
        sm smVar;
        Activity activity2;
        String b2;
        Object invoke;
        if (a(activity)) {
            if (e) {
                Toast.makeText(activity, a("profile_cleanup_busy", new Object[0]), 1).show();
                return;
            }
            xm.a.getClass();
            Object invoke2 = ((Method) xm.g.getValue()).invoke(null, null);
            if (invoke2 == null || (b2 = xm.b(invoke2)) == null || (invoke = ((Method) xm.j.getValue()).invoke(invoke2, null)) == null || !Intrinsics.areEqual(xm.a(invoke, "getUid"), b2)) {
                smVar = null;
            } else {
                Object a2 = xm.a(invoke, "getSecUid");
                smVar = new sm(b2, a2 instanceof String ? (String) a2 : null);
            }
            v9 v9Var = com.windukk.mod.i0.f;
            Object invoke3 = v9Var.a(Class.forName(v9Var.a.b), new Class[0]).invoke(obj, null);
            if (smVar == null || invoke3 == null) {
                activity2 = activity;
            } else {
                if (Intrinsics.areEqual(xm.a(invoke3, "getUid"), smVar.a)) {
                    final om omVar = new om(activity, new WeakReference(obj), ymVar, smVar);
                    final AtomicBoolean atomicBoolean = new AtomicBoolean();
                    final vm vmVar = new vm(ymVar, smVar);
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    fn fnVar = new fn(activity, ymVar, new Function0() {
                        public final Object invoke() {
                            return rm.a(atomicBoolean);
                        }
                    }, new Function1() {
                        public final Object invoke(Object obj2) {
                            return rm.a(om.this, (tm) obj2);
                        }
                    }, new Function0() {
                        public final Object invoke() {
                            return rm.a(om.this, vmVar, atomicBoolean, objectRef);
                        }
                    }, new Function3() {
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return rm.a(om.this, vmVar, (List) obj2, (Set) obj3, (Function1) obj4);
                        }
                    }, new Function1() {
                        public final Object invoke(Object obj2) {
                            return rm.a(om.this, (List) obj2);
                        }
                    });
                    objectRef.element = fnVar;
                    if (fnVar.g.g()) {
                        fnVar.a(false);
                        return;
                    }
                    return;
                }
                activity2 = activity;
            }
            Toast.makeText(activity2, a("profile_cleanup_account_changed", new Object[0]), 1).show();
        }
    }

    public static final Unit a(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
        return Unit.INSTANCE;
    }

    public static final Unit a(om omVar, tm tmVar) {
        Object obj;
        a.getClass();
        Activity activity = omVar.a;
        if (a(activity)) {
            try {
                Result.Companion companion = Result.Companion;
                xm.a.getClass();
                Object invoke = ((Method) xm.g.getValue()).invoke(null, (Object[]) null);
                if (!Intrinsics.areEqual(invoke != null ? xm.b(invoke) : null, omVar.d.a)) {
                    throw new mm();
                }
                xm.a(activity, tmVar);
                obj = ResultCompat.constructor(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            Throwable th2 = ResultCompat.exceptionOrNull(obj);
            if (th2 != null) {
                g7.a(6, g7.a("Could not open profile item in player", new Object[0]), th2);
                String decrypt = (th2 instanceof mm ? "profile_cleanup_account_changed" : "profile_cleanup_preview_error");
                a.getClass();
                Toast.makeText(activity, a(decrypt, new Object[0]), 1).show();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit a(om omVar, vm vmVar, AtomicBoolean atomicBoolean, Ref.ObjectRef objectRef) {
        fn fnVar;
        rm rmVar = a;
        Object obj = objectRef.element;
        if (obj == null) {
            fnVar = null;
        } else {
            fnVar = (fn) obj;
        }
        rmVar.getClass();
        a(vmVar, omVar, atomicBoolean, fnVar);
        return Unit.INSTANCE;
    }

    public static final Unit a(om omVar, vm vmVar, List list, Set set, Function1 function1) {
        a.getClass();
        b(omVar, vmVar, list, set, function1);
        return Unit.INSTANCE;
    }

    public static final Unit a(om omVar, List list) {
        a.getClass();
        b(omVar, list);
        return Unit.INSTANCE;
    }

    public static void a(final vm vmVar, final om omVar, final AtomicBoolean atomicBoolean, final fn fnVar) {
        if (e) {
            String a2 = a("profile_cleanup_busy", new Object[0]);
            fnVar.getClass();
            fnVar.E = false;
            fnVar.F = a2;
            fnVar.c();
            fnVar.d();
            return;
        }
        e = true;
        d.execute(new Runnable() {
            @Override
            public final void run() {
                rm.b(vm.this, omVar, atomicBoolean, fnVar);
            }
        });
    }

    public static final Unit a(om omVar, AtomicBoolean atomicBoolean) {
        omVar.a(atomicBoolean);
        return Unit.INSTANCE;
    }

    public static final void a(om omVar, AtomicBoolean atomicBoolean, fn fnVar, Object obj) {
        String str;
        String str2;
        e = false;
        rm rmVar = a;
        Activity activity = omVar.a;
        rmVar.getClass();
        if (a(activity) && !atomicBoolean.get() && fnVar.g.j()) {
            Throwable th = ResultCompat.exceptionOrNull(obj);
            if (th == null) {
                Pair pair = (Pair) obj;
                fnVar.a((List) pair.component1(), ((Boolean) pair.component2()).booleanValue());
                return;
            }
            g7.a(6, g7.a("Could not load profile items", new Object[0]), th);
            String a2 = a((th instanceof mm ? "profile_cleanup_account_changed" : "profile_cleanup_load_error"), new Object[0]);
            fnVar.E = false;
            fnVar.F = a2;
            fnVar.c();
            fnVar.d();
        }
    }

    public static final void a(List list, final nm nmVar, vm vmVar, Set set, final om omVar, final AtomicBoolean atomicBoolean, final Function1 function1) {
        Object obj;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = list.size();
        final rm rmVar = a;
        Function0 function0 = new Function0() {
            public final Object invoke() {
                return rm.a(intRef);
            }
        };
        rmVar.getClass();
        Function1 a2 = a(nmVar, function0);
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor(vmVar.a(list, set, new Function0() {
                public final Object invoke() {
                    return rm.b(om.this, atomicBoolean);
                }
            }, a2, new Function1() {
                public final Object invoke(Object obj2) {
                    return rm.a(intRef, nmVar, rmVar, ((Integer) obj2).intValue());
                }
            }));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        final Object obj2 = obj;
        c.post(new Runnable() {
            @Override
            public final void run() {
                rm.a(nm.this, omVar, obj2, function1, atomicBoolean);
            }
        });
    }

    public static final String a(Ref.IntRef intRef) {
        rm rmVar = a;
        String decrypt = "profile_cleanup_preparing";
        Object[] objArr = {Integer.valueOf(intRef.element)};
        rmVar.getClass();
        return a(decrypt, objArr);
    }

    public static final Unit a(Ref.IntRef intRef, final nm nmVar, final rm rmVar, final int i) {
        intRef.element = i;
        c.post(new Runnable() {
            @Override
            public final void run() {
                rm.a(nm.this, rmVar, i);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void a(nm nmVar, rm rmVar, int i) {
        String decrypt = "profile_cleanup_preparing";
        Object[] objArr = {Integer.valueOf(i)};
        rmVar.getClass();
        String a2 = a(decrypt, objArr);
        nmVar.getClass();
        if (nmVar.a.j() && nmVar.c.isEnabled()) {
            nmVar.b.setText(a2);
        }
    }

    public static final void a(nm nmVar, final om omVar, final Object obj, final Function1 function1, final AtomicBoolean atomicBoolean) {
        e = false;
        nmVar.a(new Function0() {
            public final Object invoke() {
                return rm.a(om.this, obj, function1, atomicBoolean);
            }
        });
    }

    public static final Unit a(om omVar, Object obj, Function1 function1, AtomicBoolean atomicBoolean) {
        String str;
        String str2;
        rm rmVar = a;
        Activity activity = omVar.a;
        rmVar.getClass();
        if (!a(activity)) {
            return Unit.INSTANCE;
        }
        Throwable th = ResultCompat.exceptionOrNull(obj);
        if (th != null && !(th instanceof CancellationException)) {
            g7.a(6, g7.a("Could not prepare profile cleanup", new Object[0]), th);
            Toast.makeText(omVar.a, a((th instanceof mm ? "profile_cleanup_account_changed" : "profile_cleanup_load_error"), new Object[0]), 1).show();
        }
        if (ResultCompat.isFailure(obj)) {
            obj = null;
        }
        function1.invoke(atomicBoolean.get() ? null : obj);
        return Unit.INSTANCE;
    }

    public static final void a(final nm nmVar, final List list, final om omVar, final AtomicBoolean atomicBoolean) {
        Object obj;
        final Ref.IntRef intRef = new Ref.IntRef();
        final rm rmVar = a;
        Function0 function0 = new Function0() {
            public final Object invoke() {
                return rm.a(intRef, list);
            }
        };
        rmVar.getClass();
        Function1 a2 = a(nmVar, function0);
        try {
            Result.Companion companion = Result.Companion;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                wm wmVar = (wm) it.next();
                xm xmVar = xm.a;
                ym ymVar = omVar.c;
                Function0 function02 = new Function0() {
                    public final Object invoke() {
                        return rm.c(om.this, atomicBoolean);
                    }
                };
                xmVar.getClass();
                xm.a(ymVar, wmVar, function02, a2);
                final int i = intRef.element + 1;
                intRef.element = i;
                c.post(new Runnable() {
                    @Override
                    public final void run() {
                        rm.a(nm.this, rmVar, i, list);
                    }
                });
            }
            obj = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        final Object obj2 = obj;
        c.post(new Runnable() {
            @Override
            public final void run() {
                rm.a(nm.this, omVar, obj2, intRef, atomicBoolean, list);
            }
        });
    }

    public static final String a(Ref.IntRef intRef, List list) {
        rm rmVar = a;
        String decrypt = "profile_cleanup_progress";
        Object[] objArr = {Integer.valueOf(intRef.element), Integer.valueOf(list.size())};
        rmVar.getClass();
        return a(decrypt, objArr);
    }

    public static final void a(nm nmVar, rm rmVar, int i, List list) {
        String decrypt = "profile_cleanup_progress";
        Object[] objArr = {Integer.valueOf(i), Integer.valueOf(list.size())};
        rmVar.getClass();
        String a2 = a(decrypt, objArr);
        nmVar.getClass();
        if (nmVar.a.j() && nmVar.c.isEnabled()) {
            nmVar.b.setText(a2);
        }
    }

    public static final void a(nm nmVar, final om omVar, final Object obj, final Ref.IntRef intRef, final AtomicBoolean atomicBoolean, final List list) {
        e = false;
        nmVar.a(new Function0() {
            public final Object invoke() {
                return rm.a(om.this, obj, intRef, atomicBoolean, list);
            }
        });
    }

    public static final Unit a(om omVar, Object obj, Ref.IntRef intRef, AtomicBoolean atomicBoolean, List list) throws ReflectiveOperationException {
        String decrypt;
        rm rmVar = a;
        Activity activity = omVar.a;
        rmVar.getClass();
        if (!a(activity)) {
            return Unit.INSTANCE;
        }
        Throwable th = ResultCompat.exceptionOrNull(obj);
        if (th == null && intRef.element > 0 && !atomicBoolean.get()) {
            loop0:
            {
                Object obj2;
                try {
                    Result.Companion companion = Result.Companion;
                    xm.a.getClass();
                    Object invoke = ((Method) xm.g.getValue()).invoke(null, (Object[]) null);
                    if (!Intrinsics.areEqual(invoke != null ? xm.b(invoke) : null, omVar.d.a)) {
                        break loop0;
                    }
                    Object obj3 = omVar.b.get();
                    if (obj3 == null) {
                        break loop0;
                    }
                    v9 v9Var = com.windukk.mod.i0.d;
                    Object invoke2 = v9Var.a(Class.forName(v9Var.a.b), new Class[0]).invoke(obj3, (Object[]) null);
                    if (invoke2 == null) {
                        break loop0;
                    }
                    v9 v9Var2 = com.windukk.mod.i0.e;
                    Method a2 = v9Var2.a(Class.forName(v9Var2.a.b), b);
                    ArrayList c2 = c(invoke2);
                    int size = c2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj4 = c2.get(i);
                        i++;
                        pm pmVar = (pm) obj4;
                        int i2 = pmVar.a;
                        String str = pmVar.b;
                        boolean z = omVar.c == ym.d && Intrinsics.areEqual(str, "profile_tab_private");
                        if (Intrinsics.areEqual(str, omVar.c.a) || z) {
                            Object invoke3 = a2.invoke(obj3, Integer.valueOf(i2));
                            if (invoke3 != null) {
                                if (omVar.c == ym.e) {
                                    b(invoke3);
                                } else if (com.windukk.mod.j0.e.a().isInstance(invoke3)) {
                                    v9 v9Var3 = com.windukk.mod.j0.f;
                                    Object invoke4 = v9Var3.a(Class.forName(v9Var3.a.b), new Class[0]).invoke(invoke3, null);
                                    if (invoke4 != null) {
                                        xm xmVar = xm.a;
                                        String decrypt2 = "manualListRefresh";
                                        xmVar.getClass();
                                        xm.a(invoke4, decrypt2);
                                    }
                                } else if (com.windukk.mod.j0.a.a().isInstance(invoke3)) {
                                    v9 v9Var4 = com.windukk.mod.j0.b;
                                    v9Var4.a(Class.forName(v9Var4.a.b), new Class[0]).invoke(invoke3, null);
                                } else if (com.windukk.mod.j0.c.a().isInstance(invoke3)) {
                                    v9 v9Var5 = com.windukk.mod.j0.d;
                                    v9Var5.a(Class.forName(v9Var5.a.b), String.class).invoke(invoke3, "fresh_from_assem");
                                }
                            }
                        }
                    }
                    obj2 = ResultCompat.constructor(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = ResultCompat.constructor(ResultKt.createFailure(th2));
                }
                Throwable th3 = ResultCompat.exceptionOrNull(obj2);
                if (th3 != null) {
                    g7.a(6, g7.a("Could not refresh profile after cleanup", new Object[0]), th3);
                }
            }
        }
        if (th == null) {
            decrypt = "profile_cleanup_done";
        } else if (th instanceof mm) {
            decrypt = "profile_cleanup_account_changed";
        } else if (th instanceof CancellationException) {
            decrypt = "profile_cleanup_stopped";
        } else {
            g7.a(6, g7.a("Could not remove profile item", new Object[0]), th);
            decrypt = "profile_cleanup_remove_error";
        }
        rm rmVar2 = a;
        String decrypt3 = "profile_cleanup_progress";
        Object[] objArr = {Integer.valueOf(intRef.element), Integer.valueOf(list.size())};
        rmVar2.getClass();
        fc a3 = new fc(omVar.a).b(a(decrypt, new Object[0])).a((CharSequence) a(decrypt3, objArr));
        a3.b(omVar.a.getString(R.string.ok), (Runnable) null);
        a3.g();
        return Unit.INSTANCE;
    }

    public static Function1 a(final nm nmVar, final Function0 function0) {
        return new Function1() {
            public final Object invoke(Object obj) {
                return rm.a(function0, nmVar, (Long) obj);
            }
        };
    }

    public static final Unit a(Function0 function0, final nm nmVar, Long l) {
        final String str;
        if (l != null) {
            a.getClass();
            str = a("profile_cleanup_rate_limited", l);
        } else {
            str = (String) function0.invoke();
        }
        c.post(new Runnable() {
            @Override
            public final void run() {
                rm.a(nm.this, str);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void a(nm nmVar, String str) {
        nmVar.getClass();
        if (nmVar.a.j() && nmVar.c.isEnabled()) {
            nmVar.b.setText(str);
        }
    }

    public static boolean a(Activity activity) {
        return (activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }

    public static String a(String str, Object... objArr) {
        String a2 = k7.a(str);
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        String format = String.format(a2, Arrays.copyOf(copyOf, copyOf.length));
        return format;
    }
}
