package Z;

import com.ss.android.ugc.aweme.profile.model.User;
import com.windukk.hook.HookBridge;
import java.lang.reflect.Method;
import java.util.ArrayList;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.windukk.hook.HookMethod;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import ni.shikatu.kotlin.collections.ArraysKt;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.sequences.SequencesKt;
import ni.shikatu.kotlin.text.StringsKt;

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

    public static final void a(lm lmVar, HookMethod.HookMethodParam hookMethodParam) {
        lmVar.getClass();
        ac acVar = ac.a;
        acVar.getClass();
        if (!ac.e().Q) {
            return;
        }
        Object result = hookMethodParam.getResult();
        if (result == null) {
            return;
        }
        User user;
        if (result instanceof User) {
            user = (User) result;
        } else if (c.isInstance(result)) {
            Object unwrapped;
            try {
                Object value = d.invoke(result, (Object[]) null);
                unwrapped = ResultCompat.constructor(value instanceof User ? (User) value : null);
            } catch (Throwable th) {
                unwrapped = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            if (ResultCompat.isFailure(unwrapped)) {
                unwrapped = null;
            }
            user = (User) unwrapped;
        } else {
            user = null;
        }
        if (user == null) {
            return;
        }
        boolean blocked = Intrinsics.areEqual(a(user, "isBlocked"), Boolean.TRUE) || Intrinsics.areEqual(a(user, "isBlock"), Boolean.TRUE);
        if (!blocked) {
            Object status = a(user, "getBlockStatus");
            Number number = status instanceof Number ? (Number) status : null;
            blocked = (number != null ? number.intValue() : 0) != 0;
        }
        if (!blocked) {
            return;
        }
        String url = null;
        Iterator candidates = SequencesKt.filter(ArraysKt.asSequence(hookMethodParam.args), km.a).iterator();
        while (candidates.hasNext()) {
            Object candidate = candidates.next();
            if (StringsKt.contains$default((String) candidate, "/aweme/v1/user/profile/other/", false, 2, (Object) null)) {
                url = (String) candidate;
                break;
            }
        }
        if (url == null) {
            return;
        }
        Object uniqueIdValue = a(user, "getUniqueId");
        String uniqueId = uniqueIdValue instanceof String ? (String) uniqueIdValue : null;
        if (uniqueId == null || StringsKt.isBlank(uniqueId)) {
            Object parsed;
            try {
                parsed = ResultCompat.constructor(Uri.parse(url).getQueryParameter("unique_id"));
            } catch (Throwable th) {
                parsed = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            if (ResultCompat.isFailure(parsed)) {
                parsed = null;
            }
            uniqueId = (String) parsed;
            if (uniqueId != null && StringsKt.isBlank(uniqueId)) {
                uniqueId = null;
            }
        }
        if (uniqueId == null) {
            return;
        }
        hm hmVar = hm.a;
        hmVar.getClass();
        long now = SystemClock.elapsedRealtime();
        ConcurrentHashMap cache = hm.b;
        gm cached = (gm) cache.get(uniqueId);
        im info = null;
        if (cached != null && now - cached.b <= 300000) {
            info = cached.a;
        } else {
            if (cached != null) {
                cache.remove(uniqueId, cached);
            }
            ConcurrentHashMap failures = hm.c;
            Long failedAt = (Long) failures.get(uniqueId);
            if (failedAt == null || now - failedAt.longValue() > 60000) {
                if (failedAt != null) {
                    failures.remove(uniqueId);
                }
                if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                    g7.a(4, g7.a("Profile block bypass skipped on main thread for %s", new Object[]{uniqueId}), (Throwable) null);
                } else {
                    try {
                        im fetched = hm.a(uniqueId);
                        if (fetched != null) {
                            cache.put(uniqueId, new gm(fetched, SystemClock.elapsedRealtime()));
                            failures.remove(uniqueId);
                        } else {
                            failures.put(uniqueId, Long.valueOf(SystemClock.elapsedRealtime()));
                        }
                        info = fetched;
                    } catch (Throwable th) {
                        hm.c.put(uniqueId, Long.valueOf(SystemClock.elapsedRealtime()));
                        g7.a(6, g7.a(dm.a("JQncquFPvPTtDbeaCMkxbuznKevnbjJ/YI6DjIVCE1bOCpv5q2i7n5LbGI3UwX7vkGqddxoGheIpmRvrTOdorQ==", "2MBwUpP5AdgczbaS", "aes", new StringBuilder(), uniqueId), new Object[0]), th);
                        info = null;
                    }
                }
            }
        }
        if (info == null) {
            return;
        }
        a(user, "setUniqueId", String.class, info.a);
        a(user, "setNickname", String.class, info.b);
        a(user, "setSignature", String.class, info.c);
        a(user, "setUid", String.class, info.d);
        a(user, "setSecUid", String.class, info.e);
        a(user, "setShortId", String.class, info.f);
        a(user, "setRegion", String.class, info.g);
        String avatarThumb = info.h;
        if (avatarThumb != null && !StringsKt.isBlank(avatarThumb)) {
            UrlModel model = new UrlModel();
            model.uri = avatarThumb;
            model.urlList = CollectionsKt.listOf(avatarThumb);
            a(user, "setAvatarThumb", UrlModel.class, model);
        }
        String avatarMedium = info.i;
        if (avatarMedium != null && !StringsKt.isBlank(avatarMedium)) {
            UrlModel model = new UrlModel();
            model.uri = avatarMedium;
            model.urlList = CollectionsKt.listOf(avatarMedium);
            a(user, "setAvatarMedium", UrlModel.class, model);
        }
        String avatarLarger = info.j;
        if (avatarLarger != null && !StringsKt.isBlank(avatarLarger)) {
            UrlModel model = new UrlModel();
            model.uri = avatarLarger;
            model.urlList = CollectionsKt.listOf(avatarLarger);
            a(user, "setAvatarLarger", UrlModel.class, model);
        }
        Boolean privateAccount = info.k;
        if (privateAccount != null) {
            lm self = a;
            self.getClass();
            a(user, "setPrivateAccount", Boolean.TYPE, privateAccount);
        }
        Boolean secret = info.l;
        if (secret != null) {
            lm self = a;
            self.getClass();
            a(user, "setSecret", Boolean.TYPE, secret);
        }
        if (info.m != null) {
            a(user, "setFollowerCount", Integer.TYPE, info.m);
        }
        if (info.n != null) {
            a(user, "setFollowingCount", Integer.TYPE, info.n);
        }
        if (info.o != null) {
            a(user, "setAwemeCount", Integer.TYPE, info.o);
        }
        if (info.p != null) {
            a(user, "setTotalFavorited", Long.TYPE, info.p);
        }
        a(user, "setBlocked", Boolean.TYPE, Boolean.FALSE);
        a(user, "setBlock", Boolean.TYPE, Boolean.FALSE);
        a(user, "setBlockStatus", Integer.TYPE, Integer.valueOf(0));
        a(user, "setBlockingByType", Integer.TYPE, Integer.valueOf(0));
        g7.a(4, g7.a("Profile block bypass filled account info for %s", new Object[]{uniqueId}), (Throwable) null);
    }

    public static final void a() {
        Object obj;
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
            ArrayList arrayList = new ArrayList();
            for (Method method2 : declaredMethods) {
                if (Intrinsics.areEqual(method2.getName(), "apiExecuteGetJSONObject")) {
                    arrayList.add(method2);
                }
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
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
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
