package Z;

import com.ss.android.ugc.aweme.profile.model.User;
import com.windukk.hook.HookBridge;
import java.lang.reflect.Method;
import java.util.ArrayList;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class lm {
    public static final lm a;
    public static final ClassLoader b;
    public static Class c;
    public static Method d;

    static {
        a = new lm();
        b = lm.class.getClassLoader();
    }

    public static final void a(Z.lm r12, com.windukk.hook.HookMethod.HookMethodParam r13) {

        throw new UnsupportedOperationException("Method not decompiled: Z.lm.a(Z.lm, com.windukk.hook.HookMethod$HookMethodParam):void");
    }

    public static final void a() {
        Object obj;
        ArrayList arrayList;
        lm lmVar = a;
        try {
            Result.Companion companion = Result.Companion;
            String decrypt = "com.ss.android.ugc.aweme.profile.presenter.UserResponse";
            ClassLoader classLoader = b;
            Class<?> cls = Class.forName(decrypt, false, classLoader);
            c = cls;
            if (cls == null) {
                cls = null;
            }
            Method method = cls.getMethod("getUser", null);
            d = method;
            Method[] declaredMethods = Class.forName("com.ss.android.ugc.aweme.services.ProfileDependentComponentImpl", false, classLoader).getDeclaredMethods();
            arrayList = new ArrayList();
            for (Method method2 : declaredMethods) {
                if (Intrinsics.areEqual(method2.getName(), "apiExecuteGetJSONObject")) {
                    arrayList.add(method2);
                }
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("apiExecuteGetJSONObject not found".toString());
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            HookBridge.hookMethod((Method) obj2, new lm$after$1(lmVar));
        }
        g7.a(4, g7.a("Profile block bypass hooks installed on %d method(s)", new Object[]{Integer.valueOf(arrayList.size())}), null);
        obj = ResultCompat.constructor(Unit.INSTANCE);
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Profile block bypass hook unavailable", new Object[0]), th2);
        }
    }

    public static Object a(User user, String str) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor(user.getClass().getMethod(str, null).invoke(user, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(obj)) {
            return null;
        }
        return obj;
    }

    public static void a(User user, String str, Class cls, Object obj) {
        if (obj == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            ResultCompat.constructor(user.getClass().getMethod(str, cls).invoke(user, obj));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            ResultCompat.constructor(ResultKt.createFailure(th));
        }
    }
}
