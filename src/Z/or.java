package Z;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.windukk.hook.HookBridge;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class or {
    public static final or a;

    static {
        a = new or();
    }

    public static void a(Function1 function1) throws ReflectiveOperationException {
        v9 v9Var = com.windukk.mod.v0.o;
        Method a2 = v9Var.a(Class.forName(v9Var.a.b), Fragment.class, Aweme.class);
        Class a3 = com.windukk.mod.v0.p.a();
        Class a4 = com.windukk.mod.v0.z.a();
        Method a5 = se.a(com.windukk.mod.v0.B.a(), "getItem", new Class[0]);
        e9 e9Var = com.windukk.mod.v0.v;
        Field a6 = e9Var.a(Class.forName(e9Var.a.b));
        WeakHashMap weakHashMap = new WeakHashMap();
        Handler handler = new Handler(Looper.getMainLooper());
        HookBridge.hookMethod(a2, new or$before$1(function1));
        Method b = se.b(a3, com.windukk.mod.v0.t.c[0], null, 2, new Class[0]);
        HookBridge.hookMethod(b, new or$after$1(a4, weakHashMap));
        v9 v9Var2 = com.windukk.mod.v0.q;
        Method a7 = v9Var2.a(Class.forName(v9Var2.a.b), VideoItemParams.class);
        HookBridge.hookMethod(a7, new or$after$2(function1, a2));
        v9 v9Var3 = com.windukk.mod.v0.s;
        Method a8 = v9Var3.a(Class.forName(v9Var3.a.b), new Class[0]);
        HookBridge.hookMethod(a8, new or$after$3(a5, function1, a2));
        v9 v9Var4 = com.windukk.mod.v0.w;
        Method a9 = v9Var4.a(Class.forName(v9Var4.a.b), new Class[0]);
        HookBridge.hookMethod(a9, new or$after$4(a6, a3, weakHashMap, a5, function1, a2));
        v9 v9Var5 = com.windukk.mod.v0.A;
        Method a10 = v9Var5.a(Class.forName(v9Var5.a.b), new Class[0]);
        HookBridge.hookMethod(a10, new or$after$5(a4, a5, function1, a2));
        v9 v9Var6 = com.windukk.mod.v0.y;
        Method a11 = v9Var6.a(Class.forName(v9Var6.a.b), new Class[0]);
        Method a12 = se.a(com.windukk.mod.v0.u.a(), "getContainerView", new Class[0]);
        Method a13 = se.a(a4, "getContainerView", new Class[0]);
        Method a14 = se.a(a3, "getContainerView", new Class[0]);
        v9 v9Var7 = com.windukk.mod.v0.r;
        Method a15 = v9Var7.a(Class.forName(v9Var7.a.b), VideoItemParams.class);
        HookBridge.hookMethod(a15, new or$after$6(function1, handler, weakHashMap, a12, a11, a13, a14, a5, a2));
        v9 v9Var8 = com.windukk.mod.v0.x;
        Method a16 = v9Var8.a(Class.forName(v9Var8.a.b), new Class[0]);
        HookBridge.hookMethod(a16, new or$after$7(a6, a3, function1, a5, handler, weakHashMap, a12, a11, a13, a14, a2));
    }

    public static final void b(Object obj, Aweme aweme, WeakHashMap weakHashMap, Method method, Method method2, Method method3, Method method4, Method method5, Function1 function1, Method method6) {
        Object obj2;
        try {
            Result.Companion companion = Result.Companion;
            a(obj, aweme, weakHashMap, method, method2, method3, method4, method5, function1, method6);
            obj2 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj2);
        if (th2 != null) {
            g7.a(6, g7.a("DM reply slot unavailable", new Object[0]), th2);
        }
    }

    public static final Aweme a(Method method, Object obj) throws ReflectiveOperationException {
        Object invoke = method.invoke(obj, null);
        VideoItemParams videoItemParams = invoke instanceof VideoItemParams ? (VideoItemParams) invoke : null;
        if (videoItemParams != null) {
            return videoItemParams.getAweme();
        }
        return null;
    }

    public static final boolean a(Function1 function1, Method method, Aweme aweme) throws ReflectiveOperationException {
        return ((Boolean) function1.invoke(aweme)).booleanValue() && Intrinsics.areEqual(method.invoke(null, null, aweme), Boolean.TRUE);
    }

    public static final void a(Object obj, Aweme aweme, WeakHashMap weakHashMap, Method method, Method method2, Method method3, Method method4, Method method5, Function1 function1, Method method6) throws ReflectiveOperationException {
        Object obj2;
        if (a(method5, obj) == aweme && a(function1, method6, aweme)) {
            synchronized (weakHashMap) {
                WeakReference weakReference = (WeakReference) weakHashMap.get(obj);
                obj2 = weakReference != null ? weakReference.get() : null;
            }
            if (obj2 != null && a(method5, obj2) == aweme) {
                Object invoke = method.invoke(method2.invoke(obj, null), null);
                ViewGroup viewGroup = invoke instanceof ViewGroup ? (ViewGroup) invoke : null;
                if (viewGroup == null) {
                    return;
                }
                Object invoke2 = method3.invoke(obj2, null);
                View view = invoke2 instanceof View ? (View) invoke2 : null;
                if (view == null) {
                    return;
                }
                if (view.getParent() == null) {
                    viewGroup.addView(view);
                }
                if (view.getParent() != viewGroup) {
                    return;
                }
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt != view) {
                        childAt.setVisibility(8);
                    }
                }
                view.setVisibility(0);
                viewGroup.setVisibility(0);
                Object invoke3 = method4.invoke(obj, null);
                View view2 = invoke3 instanceof View ? (View) invoke3 : null;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            }
        }
    }

    public static final void a(Handler handler, final WeakHashMap weakHashMap, final Method method, final Method method2, final Method method3, final Method method4, final Method method5, final Function1 function1, final Method method6, final Object obj, final Aweme aweme) {
        handler.post(new Runnable() {
            @Override
            public final void run() {
                or.b(obj, aweme, weakHashMap, method, method2, method3, method4, method5, function1, method6);
            }
        });
    }
}
