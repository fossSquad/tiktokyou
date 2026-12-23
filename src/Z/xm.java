package Z;

import android.app.Activity;
import android.content.Intent;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PhotoModeImageInfo;
import com.ss.android.ugc.aweme.feed.model.PhotoModeImageUrlModel;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.windukk.mod.b;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import ni.shikatu.kotlin.Lazy;
import ni.shikatu.kotlin.LazyKt;
import ni.shikatu.kotlin.NoWhenBranchMatchedException;
import ni.shikatu.kotlin.Pair;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.TuplesKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.collections.MapsKt;
import ni.shikatu.kotlin.collections.SetsKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.text.StringsKt;
import org.json.JSONObject;

public final class xm {
    public static final xm a;
    public static final Class b;
    public static final Class c;
    public static final Class d;
    public static final Class e;
    public static final Class f;
    public static final Lazy g;
    public static final Lazy h;
    public static final Lazy i;
    public static final Lazy j;
    public static long k;
    public static final Lazy l;
    public static final Lazy m;
    public static final Lazy n;
    public static final Lazy o;
    public static final Lazy p;
    public static final Lazy q;
    public static final Lazy r;
    public static final Set s;

    static {
        a = new xm();
        s = SetsKt.setOf(new Integer[]{24, 429, 2096, 2149, 2483, 2484, 10110, 3002016, 3002048});
        b = Integer.TYPE;
        c = Long.TYPE;
        d = Boolean.TYPE;
        e = Integer.class;
        f = String.class;
        g = LazyKt.lazy(new Function0() {
            public final Object invoke() {
                return xm.a();
            }
        });
        h = LazyKt.lazy(new Function0() {
            public final Object invoke() {
                return xm.f();
            }
        });
        i = LazyKt.lazy(new Function0() {
            public final Object invoke() {
                return xm.c();
            }
        });
        j = LazyKt.lazy(new Function0() {
            public final Object invoke() {
                return xm.d();
            }
        });
        l = LazyKt.lazy(new Function0() {
            public final Object invoke() {
                try {
                    return xm.e();
                } catch (ReflectiveOperationException sneaky) {
                    throw SneakyThrow.sneakyThrow(sneaky);
                }
            }
        });
        m = LazyKt.lazy(new Function0() {
            public final Object invoke() {
                return xm.i();
            }
        });
        n = LazyKt.lazy(new Function0() {
            public final Object invoke() {
                return xm.j();
            }
        });
        o = LazyKt.lazy(new Function0() {
            public final Object invoke() {
                return xm.g();
            }
        });
        p = LazyKt.lazy(new Function0() {
            public final Object invoke() {
                return xm.h();
            }
        });
        q = LazyKt.lazy(new Function0() {
            public final Object invoke() {
                return xm.b();
            }
        });
        r = LazyKt.lazy(new Function0() {
            public final Object invoke() {
                return xm.k();
            }
        });
    }

    public static final Method a() {
        v9 v9Var = b.a;
        try {
            return v9Var.a(Class.forName(v9Var.a.b), new Class[0]);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static String b(Object obj) {
        try {
            if (!Intrinsics.areEqual(((Method) h.getValue()).invoke(obj, null), Boolean.TRUE)) {
                return null;
            }
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        Object invoke;
        try {
            invoke = ((Method) i.getValue()).invoke(obj, null);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        String str = invoke instanceof String ? (String) invoke : null;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }

    public static final Method c() {
        v9 v9Var = com.windukk.mod.a.c;
        try {
            return v9Var.a(Class.forName(v9Var.a.b), new Class[0]);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static final Method d() {
        v9 v9Var = com.windukk.mod.a.d;
        try {
            return v9Var.a(Class.forName(v9Var.a.b), new Class[0]);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static final Object e() throws ReflectiveOperationException {
        e9 e9Var = com.windukk.mod.r.a;
        Object newInstance = Class.forName("X.0QpU").getConstructor(null).newInstance(null);
        e9 e9Var2 = com.windukk.mod.r.a;
        return e9Var2.a(Class.forName(e9Var2.a.b)).get(newInstance);
    }

    public static final Method f() {
        v9 v9Var = com.windukk.mod.a.b;
        try {
            return v9Var.a(Class.forName(v9Var.a.b), new Class[0]);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static final Method g() {
        v9 v9Var = com.windukk.mod.u.a;
        try {
            return v9Var.a(Class.forName(v9Var.a.b), new Class[0]);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static final Method h() {
        v9 v9Var = com.windukk.mod.u.b;
        try {
            return v9Var.a(Class.forName(v9Var.a.b), c, TimeUnit.class);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static final Field i() {
        e9 e9Var = fa.a;
        try {
            return e9Var.a(Class.forName(e9Var.a.b));
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static final Field j() {
        e9 e9Var = fa.f;
        try {
            return e9Var.a(Class.forName(e9Var.a.b));
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static final Method k() {
        v9 v9Var = com.windukk.mod.u.d;
        try {
            return v9Var.a(Class.forName(v9Var.a.b), c, TimeUnit.class);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static String b(String str, Throwable th) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Object invoke = th.getClass().getMethod(str, null).invoke(th, null);
            obj = ResultCompat.constructor(invoke instanceof String ? (String) invoke : null);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th2));
        }
        return (String) (ResultCompat.isFailure(obj) ? null : obj);
    }

    public static void a(Activity activity, tm tmVar) {
        Intent putExtra;
        try {
            putExtra = new Intent(activity, Class.forName("com.ss.android.ugc.aweme.detail.ui.DetailActivity", false, w7.class.getClassLoader())).putExtra("id", tmVar.a).putExtra("ids", tmVar.a).putExtra("enter_from", "personal_homepage").putExtra("refer", "personal_homepage");
        } catch (ClassNotFoundException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        activity.startActivity(putExtra);
    }

    public static final Method b() {
        v9 v9Var = com.windukk.mod.u.c;
        try {
            return v9Var.a(Class.forName(v9Var.a.b), new Class[0]);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static Object c(Object obj) throws IOException {
        if (obj != null) {
            Object obj2;
            try {
                obj2 = obj.getClass().getField("status_code").get(obj);
            } catch (ReflectiveOperationException e) {
                throw SneakyThrow.sneakyThrow(e);
            }
            if (Intrinsics.areEqual(obj2, 0)) {
                return obj;
            }
            Object b2 = b(obj, "status_msg");
            String str = null;
            String str2 = b2 instanceof String ? (String) b2 : null;
            Object b3 = b(obj, "prompts");
            String str3 = b3 instanceof String ? (String) b3 : null;
            String str4 = (str2 == null || StringsKt.isBlank(str2)) ? null : str2;
            if (str3 != null && !StringsKt.isBlank(str3)) {
                str = str3;
            }
            String joinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{str4, str}), " / ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            String sb = (joinToString$default.length() > 0 ? new StringBuilder().append("Profile API status: ").append(obj2).append(" (").append(joinToString$default).append(")") : new StringBuilder().append("Profile API status: ").append(obj2)).toString();
            if ((!(obj2 instanceof Integer) || !s.contains(Integer.valueOf(((Number) obj2).intValue()))) && !a(str2) && !a(str3)) {
                throw new IOException(sb);
            }
            throw new ls(sb);
        }
        throw new IllegalStateException("Empty profile API response".toString());
    }

    public static Object b(Object obj, String str) {
        Object obj2;
        try {
            Result.Companion companion = Result.Companion;
            obj2 = ResultCompat.constructor(obj.getClass().getField(str).get(obj));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(obj2)) {
            return null;
        }
        return obj2;
    }

    public static void a(long j2, Function0 function0, Function1 function1) throws InterruptedException {
        long elapsedRealtime = SystemClock.elapsedRealtime() + j2;
        long j3 = -1;
        while (true) {
            function0.invoke();
            long elapsedRealtime2 = elapsedRealtime - SystemClock.elapsedRealtime();
            if (elapsedRealtime2 <= 0) {
                return;
            }
            if (function1 != null) {
                long j4 = (999 + elapsedRealtime2) / 1000;
                if (j4 != j3) {
                    function1.invoke(Long.valueOf(j4));
                    j3 = j4;
                }
            }
            Thread.sleep(Math.min(elapsedRealtime2, 100L));
        }
    }

    public static Object a(long j2, Function0 function0, final Function1 function1, Function0 function02) throws InterruptedException {
        boolean z = false;
        int i2 = 0;
        while (true) {
            long elapsedRealtime = k - SystemClock.elapsedRealtime();
            if (elapsedRealtime > 0) {
                a(elapsedRealtime, function0, null);
            }
            try {
                Object invoke = function02.invoke();
                k = SystemClock.elapsedRealtime() + j2;
                return invoke;
            } catch (Throwable th) {
                try {
                    function0.invoke();
                    if (a(th) && i2 < 5) {
                        long min = Math.min(30000L, 2000 << i2);
                        i2++;
                        try {
                            g7.a(4, g7.a("Profile cleanup rate limited (attempt " + i2 + "/5), retrying in " + min + "ms: " + th.getMessage(), new Object[0]), null);
                            a(min, function0, new Function1() {
                                public final Object invoke(Object obj) {
                                    return xm.a(function1, ((Long) obj).longValue());
                                }
                            });
                            if (function1 != null) {
                                function1.invoke((Object) null);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            z = true;
                            if (!z) {
                                k = SystemClock.elapsedRealtime() + j2;
                            }
                            throw th;
                        }
                    } else {
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        }
    }

    public static final Unit a(Function1 function1, long j2) {
        if (function1 != null) {
            function1.invoke(Long.valueOf(j2));
        }
        return Unit.INSTANCE;
    }

    public static void a(final ym ymVar, final wm wmVar, Function0 function0, Function1 function1) throws InterruptedException {
        a(1000L, function0, function1, new Function0() {
            public final Object invoke() {
                return xm.a(ym.this, wmVar);
            }
        });
    }

    public static final Unit a(ym ymVar, wm wmVar) throws ExecutionException, IOException, InterruptedException, ReflectiveOperationException, TimeoutException {
        Object obj;
        a.getClass();
        switch (ymVar.ordinal()) {
            case 0:
                e9 e9Var = com.windukk.mod.s.a;
                Object obj2 = e9Var.a(Class.forName(e9Var.a.b)).get(null);
                v9 v9Var = com.windukk.mod.s.b;
                Object invoke = v9Var.a(Class.forName(v9Var.a.b), f).invoke(obj2, wmVar.a);
                Future future = (Future) invoke;
                try {
                    obj = future.get(30L, TimeUnit.SECONDS);
                    break;
                } catch (TimeoutException e2) {
                    future.cancel(true);
                    throw e2;
                }
            case 1:
                e9 e9Var2 = com.windukk.mod.s.a;
                Object obj3 = e9Var2.a(Class.forName(e9Var2.a.b)).get(null);
                Map mapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("aweme_id", wmVar.a), TuplesKt.to("type", "0"), TuplesKt.to("channel_id", "0"), TuplesKt.to("enter_from", "personal_homepage"), TuplesKt.to("friends_upvote", "false")});
                v9 v9Var2 = com.windukk.mod.s.c;
                Object invoke2 = v9Var2.a(Class.forName(v9Var2.a.b), Map.class).invoke(obj3, mapOf);
                Future future2 = (Future) invoke2;
                try {
                    obj = future2.get(30L, TimeUnit.SECONDS);
                    break;
                } catch (TimeoutException e3) {
                    future2.cancel(true);
                    throw e3;
                }
            case 2:
                e9 e9Var3 = com.windukk.mod.o0.a;
                Object obj4 = e9Var3.a(Class.forName(e9Var3.a.b)).get(null);
                v9 v9Var3 = com.windukk.mod.o0.h;
                Object invoke3 = v9Var3.a(Class.forName(v9Var3.a.b), new Class[0]).invoke(null, null);
                String jSONObject = invoke3 instanceof Map ? new JSONObject((Map) invoke3).toString() : invoke3 != null ? invoke3.toString() : null;
                v9 v9Var4 = com.windukk.mod.o0.c;
                Class cls = f;
                obj = ((Method) q.getValue()).invoke(((Method) r.getValue()).invoke(v9Var4.a(Class.forName(v9Var4.a.b), cls, e, cls, cls).invoke(obj4, wmVar.a, 0, wmVar.b, jSONObject), 30L, TimeUnit.SECONDS), null);
                break;
            case 3:
                v9 v9Var5 = com.windukk.mod.r.b;
                Object invoke4 = v9Var5.a(Class.forName(v9Var5.a.b), f, b).invoke(l.getValue(), wmVar.a, 0);
                if (invoke4 == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                obj = a(invoke4);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        c(obj);
        return Unit.INSTANCE;
    }

    public static tm a(Object obj, boolean z, boolean z2, String str) {
        UrlModel urlModel;
        Object obj2;
        Object a2 = a(obj, "getAid");
        String str2 = null;
        String str3 = a2 instanceof String ? (String) a2 : null;
        if (str3 != null && !StringsKt.isBlank(str3)) {
            Object a3 = (z || str != null) ? a(obj, "getAuthor") : null;
            if (str != null && (a3 == null || !Intrinsics.areEqual(a(a3, "getUid"), str))) {
                throw new IllegalStateException("Profile item has a different owner".toString());
            }
            if (!z) {
                return new tm(str3, null, null, 0L, z2, null, null);
            }
            Aweme aweme = obj instanceof Aweme ? (Aweme) obj : null;
            if (aweme != null) {
                xm xmVar = a;
                try {
                    Result.Companion companion = Result.Companion;
                    xmVar.getClass();
                    obj2 = ResultCompat.constructor(a(aweme));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = ResultCompat.constructor(ResultKt.createFailure(th));
                }
                if (ResultCompat.isFailure(obj2)) {
                    obj2 = null;
                }
                urlModel = (UrlModel) obj2;
            } else {
                urlModel = null;
            }
            Object a4 = a(obj, "getDesc");
            String str4 = a4 instanceof String ? (String) a4 : null;
            if (a3 != null) {
                xm xmVar2 = a;
                String decrypt = "getUniqueId";
                xmVar2.getClass();
                Object a5 = a(a3, decrypt);
                if (a5 instanceof String) {
                    str2 = (String) a5;
                }
            }
            Object a6 = a(obj, "getCreateTime");
            return new tm(str3, str4, str2, ((Long) a6).longValue(), z2, null, urlModel);
        }
        throw new IllegalStateException("Profile item is missing its ID".toString());
    }

    public static UrlModel a(Aweme aweme) {
        List list;
        PhotoModeImageInfo photoModeImageInfo = aweme.photoModeImageInfo;
        if (photoModeImageInfo != null) {
            PhotoModeImageUrlModel photoModeImageUrlModel = photoModeImageInfo.imagePostCover;
            List list2 = photoModeImageInfo.imageList;
            for (PhotoModeImageUrlModel photoModeImageUrlModel2 : CollectionsKt.listOfNotNull(new PhotoModeImageUrlModel[]{photoModeImageUrlModel, list2 != null ? (PhotoModeImageUrlModel) CollectionsKt.firstOrNull(list2) : null})) {
                Object obj;
                try {
                    obj = ((Field) m.getValue()).get(photoModeImageUrlModel2);
                } catch (IllegalAccessException e) {
                    throw SneakyThrow.sneakyThrow(e);
                }
                UrlModel urlModel = obj instanceof UrlModel ? (UrlModel) obj : null;
                List list3 = urlModel != null ? urlModel.urlList : null;
                if (list3 != null && !list3.isEmpty()) {
                    return urlModel;
                }
                Object obj2;
                try {
                    obj2 = ((Field) n.getValue()).get(photoModeImageUrlModel2);
                } catch (IllegalAccessException e) {
                    throw SneakyThrow.sneakyThrow(e);
                }
                UrlModel urlModel2 = obj2 instanceof UrlModel ? (UrlModel) obj2 : null;
                List list4 = urlModel2 != null ? urlModel2.urlList : null;
                if (list4 != null && !list4.isEmpty()) {
                    return urlModel2;
                }
            }
        }
        Video video = aweme.getVideo();
        if (video == null) {
            return null;
        }
        UrlModel urlModel3 = video.cover;
        if (urlModel3 != null) {
            List list5 = urlModel3.urlList;
            if (list5 == null || list5.isEmpty()) {
                urlModel3 = null;
            }
            if (urlModel3 != null) {
                return urlModel3;
            }
        }
        UrlModel originCover = video.getOriginCover();
        if (originCover == null || (list = originCover.urlList) == null || list.isEmpty()) {
            return null;
        }
        return originCover;
    }

    public static boolean a(Throwable th) {
        Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        while (th != null && newSetFromMap.add(th)) {
            if (th instanceof ls) {
                return true;
            }
            Integer a2 = a("getStatusCode", th);
            if (a2 == null) {
                a2 = a("code", th);
            }
            if (a2 != null && a2.intValue() == 429) {
                return true;
            }
            Integer a3 = a("getErrorCode", th);
            if ((a3 != null && s.contains(a3)) || a(th.getMessage()) || a(b("getErrorMsg", th)) || a(b("getPrompt", th))) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public static boolean a(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        return StringsKt.contains$default(lowerCase, "rate limit", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "ratelimit", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "too many", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "too fast", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "too frequently", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "try again later", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "http 429", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "status=429", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "status 429", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "слишком много", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "слишком быстро", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "слишком часто", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "попробуйте позже", false, 2, (Object) null);
    }

    public static Integer a(String str, Throwable th) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Object invoke = th.getClass().getMethod(str, null).invoke(th, null);
            obj = ResultCompat.constructor(invoke instanceof Integer ? (Integer) invoke : null);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th2));
        }
        return (Integer) (ResultCompat.isFailure(obj) ? null : obj);
    }

    public static Object a(Object obj) {
        try {
            return ((Method) o.getValue()).invoke(((Method) p.getValue()).invoke(obj, 30L, TimeUnit.SECONDS), null);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static Object a(Object obj, String str) {
        try {
            return obj.getClass().getMethod(str, null).invoke(obj, null);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }
}
