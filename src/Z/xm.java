package Z;

import android.app.Activity;
import android.content.Intent;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PhotoModeImageInfo;
import com.ss.android.ugc.aweme.feed.model.PhotoModeImageUrlModel;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.text.StringsKt;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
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

    static {
        a = new xm();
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
                return xm.e();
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

    public static final um a(xm xmVar, long j2, boolean z) throws ReflectiveOperationException, IOException {
        xmVar.getClass();
        e9 e9Var = com.windukk.mod.h0.a;
        Object obj = e9Var.a(Class.forName(e9Var.a.b)).get(null);
        v9 v9Var = com.windukk.mod.h0.b;
        Object invoke = v9Var.a(Class.forName(v9Var.a.b), c, b).invoke(obj, Long.valueOf(j2), 20);
        if (invoke != null) {
            Object c2 = c(a(invoke));
            Object obj2 = c2.getClass().getField("items").get(c2);
            List list = obj2 instanceof List ? (List) obj2 : null;
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            List filterNotNull = CollectionsKt.filterNotNull(list);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(filterNotNull, 10));
            for (Object obj3 : filterNotNull) {
                a.getClass();
                arrayList.add(a(obj3, z, false, (String) null));
            }
            Long l = null;
            if (Intrinsics.areEqual(c2.getClass().getField("hasMore").get(c2), 1)) {
                Object obj4 = c2.getClass().getField("maxCursor").get(c2);
                l = obj4 instanceof Long ? (Long) obj4 : null;
                if (l == null) {
                    throw new IllegalStateException("Favorites response is missing the next cursor".toString());
                }
            }
            return new um(arrayList, l);
        }
        throw new IllegalStateException("Required value was null.".toString());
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

    public static final Object e() {
        e9 e9Var = com.windukk.mod.r.a;
        Object newInstance;
        try {
            newInstance = Class.forName("X.0Hcs").getConstructor(null).newInstance(null);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        e9 e9Var2 = com.windukk.mod.r.a;
        try {
            return e9Var2.a(Class.forName(e9Var2.a.b)).get(newInstance);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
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
            throw new IOException("Profile API status: " + obj2);
        }
        throw new IllegalStateException("Empty profile API response".toString());
    }

    public static final um a(xm xmVar, ym ymVar, sm smVar, long j2, boolean z, boolean z2) throws ReflectiveOperationException, IOException {
        String str;
        Object a2;
        xmVar.getClass();
        Long l2 = null;
        if (z) {
            Class a3 = com.windukk.mod.h0.e.a();
            v9 v9Var = com.windukk.mod.h0.f;
            Class cls = d;
            Class cls2 = f;
            Class cls3 = b;
            str = "aes";
            a2 = v9Var.a(Class.forName(v9Var.a.b), cls, cls2, cls2, cls3, c, cls3, cls2, cls3, cls3, e, a3, cls2, cls, cls2, cls2, cls3).invoke(null, Boolean.FALSE, smVar.a, smVar.b, 14, Long.valueOf(j2), 20, null, 0, 0, 1000, a3.getConstructor(null).newInstance(null), "", Boolean.TRUE, "personal_homepage", "", 0);
        } else {
            str = "aes";
            if (ymVar == ym.d) {
                e9 e9Var = com.windukk.mod.h0.a;
                Object obj = e9Var.a(Class.forName(e9Var.a.b)).get(null);
                v9 v9Var2 = com.windukk.mod.h0.c;
                Class cls4 = b;
                Class cls5 = f;
                Method a4 = v9Var2.a(Class.forName(v9Var2.a.b), cls4, cls5, cls5, cls4, c, cls5, cls4, Boolean.class);
                Long valueOf = Long.valueOf(j2);
                String str2 = smVar.b;
                if (str2 == null || StringsKt.isBlank(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    Object invoke = a4.invoke(obj, 0, null, null, 1, valueOf, str2, 20, null);
                    if (invoke != null) {
                        a2 = a(invoke);
                    }
                    a2 = null;
                } else {
                    throw new IllegalStateException("Required value was null.".toString());
                }
            } else {
                e9 e9Var2 = com.windukk.mod.h0.a;
                Object obj2 = e9Var2.a(Class.forName(e9Var2.a.b)).get(null);
                v9 v9Var3 = com.windukk.mod.h0.d;
                Class cls6 = b;
                Method a5 = v9Var3.a(Class.forName(v9Var3.a.b), cls6, cls6, c, f, cls6);
                Long valueOf2 = Long.valueOf(j2);
                String str3 = smVar.b;
                if (str3 == null || StringsKt.isBlank(str3)) {
                    str3 = null;
                }
                if (str3 != null) {
                    Object invoke2 = a5.invoke(obj2, 0, 0, valueOf2, str3, 20);
                    if (invoke2 != null) {
                        a2 = a(invoke2);
                    }
                    a2 = null;
                } else {
                    throw new IllegalStateException("Required value was null.".toString());
                }
            }
        }
        Object c2 = c(a2);
        Object a6 = a(c2, "getItems");
        List list = a6 instanceof List ? (List) a6 : null;
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        List filterNotNull = CollectionsKt.filterNotNull(list);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(filterNotNull, 10));
        for (Object obj3 : filterNotNull) {
            xm xmVar2 = a;
            String str4 = smVar.a;
            if (ymVar != ym.d) {
                str4 = null;
            }
            xmVar2.getClass();
            arrayList.add(a(obj3, z2, z, str4));
        }
        if (Intrinsics.areEqual(a(c2, "isHasMore"), Boolean.TRUE)) {
            Object a7 = a(c2, "getMaxCursor");
            l2 = (Long) a7;
        }
        return new um(arrayList, l2);
    }

    public static final um a(xm xmVar, sm smVar, long j2, boolean z) throws ReflectiveOperationException, IOException {
        xmVar.getClass();
        v9 v9Var = com.windukk.mod.o0.g;
        Method a2 = v9Var.a(Class.forName(v9Var.a.b), new Class[0]);
        e9 e9Var = com.windukk.mod.o0.f;
        Object invoke = a2.invoke(e9Var.a(Class.forName(e9Var.a.b)).get(null), null);
        e9 e9Var2 = com.windukk.mod.o0.a;
        Object obj = e9Var2.a(Class.forName(e9Var2.a.b)).get(null);
        v9 v9Var2 = com.windukk.mod.o0.b;
        Class cls = f;
        Class cls2 = e;
        Method a3 = v9Var2.a(Class.forName(v9Var2.a.b), cls, c, b, cls2, cls, Object.class, List.class, cls2, d, cls);
        String str = smVar.a;
        Long valueOf = Long.valueOf(j2);
        v9 v9Var3 = com.windukk.mod.o0.d;
        Object invoke2 = v9Var3.a(Class.forName(v9Var3.a.b), new Class[0]).invoke(null, null);
        v9 v9Var4 = com.windukk.mod.o0.e;
        Object invoke3 = a3.invoke(obj, str, valueOf, 12, 0, invoke2, null, null, invoke, Boolean.FALSE, v9Var4.a(Class.forName(v9Var4.a.b), new Class[0]).invoke(null, null));
        if (invoke3 != null) {
            Object c2 = c(a(invoke3));
            Object obj2 = c2.getClass().getField("repostList").get(c2);
            List list = obj2 instanceof List ? (List) obj2 : null;
            Object obj3 = c2.getClass().getField("upvoteLists").get(c2);
            List list2 = obj3 instanceof List ? (List) obj3 : null;
            if (list2 == null) {
                list2 = CollectionsKt.emptyList();
            }
            List filterNotNull = CollectionsKt.filterNotNull(list2);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj4 : filterNotNull) {
                Object obj5 = obj4.getClass().getField("itemId").get(obj4);
                String str2 = obj5 instanceof String ? (String) obj5 : null;
                if (str2 != null) {
                    Object obj6 = obj4.getClass().getField("upvotes").get(obj4);
                    List list3 = obj6 instanceof List ? (List) obj6 : null;
                    if (list3 != null) {
                        for (Object obj7 : CollectionsKt.filterNotNull(list3)) {
                            Object obj8 = obj7.getClass().getField("user").get(obj7);
                            if (obj8 != null && Intrinsics.areEqual(a(obj8, "getUid"), smVar.a)) {
                                Object obj9 = obj7.getClass().getField("upvoteId").get(obj7);
                                String str3 = obj9 instanceof String ? (String) obj9 : null;
                                if (str3 != null && !StringsKt.isBlank(str3)) {
                                    linkedHashMap.put(str2, str3);
                                }
                            }
                        }
                    }
                }
            }
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            List filterNotNull2 = CollectionsKt.filterNotNull(list);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(filterNotNull2, 10));
            for (Object obj10 : filterNotNull2) {
                a.getClass();
                tm a4 = a(obj10, z, false, (String) null);
                arrayList.add(new tm(a4.a, a4.b, a4.c, a4.d, a4.e, (String) linkedHashMap.get(a4.a), a4.g));
            }
            return new um(arrayList, Intrinsics.areEqual(c2.getClass().getField("hasMore").get(c2), Boolean.TRUE) ? Long.valueOf(j2 + 12) : null);
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public static final Method a() {
        v9 v9Var = com.windukk.mod.b.a;
        try {
            return v9Var.a(Class.forName(v9Var.a.b), new Class[0]);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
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

    public static void a(ym ymVar, wm wmVar) throws ReflectiveOperationException, InterruptedException, TimeoutException, ExecutionException, IOException {
        Object obj;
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
                v9 v9Var4 = com.windukk.mod.o0.c;
                Class cls = f;
                obj = ((Method) q.getValue()).invoke(((Method) r.getValue()).invoke(v9Var4.a(Class.forName(v9Var4.a.b), cls, e, cls, cls).invoke(obj4, wmVar.a, 0, wmVar.b, invoke3), 30L, TimeUnit.SECONDS), null);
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

    public static void a(ym ymVar, wm wmVar, Function0 function0) {
        while (true) {
            function0.invoke();
            long elapsedRealtime = k - SystemClock.elapsedRealtime();
            if (elapsedRealtime > 0) {
                try {
                    Thread.sleep(Math.min(elapsedRealtime, 100L));
                } catch (InterruptedException e) {
                    throw SneakyThrow.sneakyThrow(e);
                }
            } else {
                try {
                    a.getClass();
                    try {
                        a(ymVar, wmVar);
                    } catch (IOException | InterruptedException | ReflectiveOperationException | ExecutionException | TimeoutException e) {
                        throw SneakyThrow.sneakyThrow(e);
                    }
                    Unit unit = Unit.INSTANCE;
                    return;
                } finally {
                    k = SystemClock.elapsedRealtime() + 1000;
                }
            }
        }
    }
}
