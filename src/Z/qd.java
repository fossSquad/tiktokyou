package Z;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PhotoModeImageInfo;
import com.ss.android.ugc.aweme.feed.model.PhotoModeImageUrlModel;
import com.windukk.hook.HookBridge;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Supplier;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.collections.SetsKt;
import ni.shikatu.kotlin.io.CloseableKt;
import ni.shikatu.kotlin.io.FilesKt;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.text.StringsKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class qd {
    public static final qd a = new qd();
    public static final ThreadLocal b = ThreadLocal.withInitial(new Supplier() {
        @Override
        public final Object get() {
            return qd.h();
        }
    });
    public static final ThreadLocal c = ThreadLocal.withInitial(new Supplier() {
        @Override
        public final Object get() {
            return qd.j();
        }
    });
    public static final Set d;
    public static Field e;
    public static Field f;
    public static Field g;
    public static Field h;
    public static Field i;
    public static Field j;
    public static Field k;
    public static Method l;
    public static Method m;
    public static Field n;
    public static Field o;
    public static Field p;
    public static Field q;
    public static Method r;
    public static Method s;
    public static Method t;
    public static Object u;
    public static final Set v;

    static {
        Set synchronizedSet = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        d = synchronizedSet;
        v = SetsKt.setOf(new String[]{"vvic", "heic", "heix", "hevc", "hevx", "mif1", "msf1"});
    }

    public static UrlModel a(PhotoModeImageUrlModel photoModeImageUrlModel) {
        Field field = e;
        if (field == null) {
            field = null;
        }
        Object obj = field.get(photoModeImageUrlModel);
        UrlModel urlModel = obj instanceof UrlModel ? (UrlModel) obj : null;
        if (!a(urlModel).isEmpty()) {
            return urlModel;
        }
        Field field2 = h;
        if (field2 == null) {
            field2 = null;
        }
        Object obj2 = field2.get(photoModeImageUrlModel);
        List list = obj2 instanceof List ? (List) obj2 : null;
        if (list != null && !list.isEmpty()) {
            for (Object obj3 : list) {
                if (obj3 != null) {
                    Field field3 = j;
                    if (field3 == null) {
                        field3 = null;
                    }
                    Object obj4 = field3.get(obj3);
                    UrlModel urlModel2 = obj4 instanceof UrlModel ? (UrlModel) obj4 : null;
                    if (!a(urlModel2).isEmpty()) {
                        return urlModel2;
                    }
                }
            }
        }
        return null;
    }

    public static void b() {
        v9 v9Var = v8.a;
        Class<?> cls = Class.forName("X.1HeJ");
        String str = v8.a.c[0];
        HookBridge.hookAllMethods(cls, str, new qd$after$1());
    }

    public static void c() {
        v9 v9Var = ba.a;
        Class<?> cls = Class.forName("X.18vq");
        String str = ba.a.c[0];
        HookBridge.hookAllMethods(cls, str, new qd$before$1());
    }

    public static void d() {
        v9 v9Var = ca.a;
        Class<?> cls = Class.forName("X.18pR");
        String str = ca.a.c[0];
        HookBridge.hookAllMethods(cls, str, new qd$after$2());
    }

    public static void e() {
        String str = ea.a.c[0];
        HookBridge.hookAllMethods(PhotoModeImageInfo.class, str, new qd$after$3());
        String str2 = ea.b.c[0];
        HookBridge.hookAllMethods(PhotoModeImageInfo.class, str2, new qd$after$4());
        String str3 = r7.a.c[0];
        HookBridge.hookAllMethods(Aweme.class, str3, new qd$after$5());
    }

    public static void f() {
        e9 e9Var = eb.a;
        Class<?> cls = Class.forName("X.1Xep");
        String str = eb.b.c[0];
        HookBridge.hookAllMethods(cls, str, new qd$before$2());
    }

    public static void g() {
        v9 v9Var = vb.a;
        Class<?> cls = Class.forName("com.ss.android.ugc.aweme.watermark.WaterMarkServiceImpl");
        String str = vb.a.c[0];
        HookBridge.hookAllMethods(cls, str, new qd$before$3());
        String str2 = vb.b.c[0];
        HookBridge.hookAllMethods(cls, str2, new qd$before$4());
        v9 v9Var2 = vb.c;
        a(cls, v9Var2, 1, 2);
        v9 v9Var3 = vb.d;
        a(cls, v9Var3, 0, 1);
        v9 v9Var4 = vb.e;
        a(cls, v9Var4, 0, 1);
        v9 v9Var5 = vb.f;
        a(cls, v9Var5, 0, 1);
        String str3 = vb.h.c[0];
        HookBridge.hookAllMethods(cls, str3, new qd$before$5());
        String str4 = vb.g.c[0];
        HookBridge.hookAllMethods(cls, str4, new qd$before$6());
    }

    public static final Boolean h() {
        return Boolean.FALSE;
    }

    public static final void i() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        try {
            Result.Companion companion = Result.Companion;
            l();
            e();
            d();
            obj = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Photo URL hooks unavailable", new Object[0]), th2);
        }
        try {
            Result.Companion companion3 = Result.Companion;
            k();
            c();
            obj2 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th3));
        }
        Throwable th4 = ResultCompat.exceptionOrNull(obj2);
        if (th4 != null) {
            g7.a(6, g7.a("Photo VVIC conversion hook unavailable", new Object[0]), th4);
        }
        try {
            Result.Companion companion5 = Result.Companion;
            m();
            f();
            g();
            obj3 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th5) {
            Result.Companion companion6 = Result.Companion;
            obj3 = ResultCompat.constructor(ResultKt.createFailure(th5));
        }
        Throwable th6 = ResultCompat.exceptionOrNull(obj3);
        if (th6 != null) {
            g7.a(6, g7.a("Photo watermark hooks unavailable", new Object[0]), th6);
        }
        try {
            Result.Companion companion7 = Result.Companion;
            b();
            obj4 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th7) {
            Result.Companion companion8 = Result.Companion;
            obj4 = ResultCompat.constructor(ResultKt.createFailure(th7));
        }
        Throwable th8 = ResultCompat.exceptionOrNull(obj4);
        if (th8 != null) {
            g7.a(6, g7.a("Edit-save watermark gate hook unavailable", new Object[0]), th8);
        }
        try {
            Result.Companion companion9 = Result.Companion;
            AtomicBoolean atomicBoolean = d4.a;
            d4.c();
            obj5 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th9) {
            Result.Companion companion10 = Result.Companion;
            obj5 = ResultCompat.constructor(ResultKt.createFailure(th9));
        }
        Throwable th10 = ResultCompat.exceptionOrNull(obj5);
        if (th10 != null) {
            g7.a(6, g7.a("Photo MediaStore path hook unavailable", new Object[0]), th10);
        }
    }

    public static final Boolean j() {
        return Boolean.FALSE;
    }

    public static void k() {
        v9 v9Var = fb.a;
        Class<?> cls = Class.forName("com.ss.android.socialbase.downloader.model.DownloadInfo");
        Method a2 = fb.a.a(cls, new Class[0]);
        r = a2;
        Method a3 = fb.b.a(cls, new Class[0]);
        s = a3;
    }

    public static void l() {
        e9 e9Var = fa.a;
        Class<?> cls = Class.forName("com.ss.android.ugc.aweme.feed.model.PhotoModeImageUrlModel");
        Field a2 = fa.a.a(cls);
        e = a2;
        Field a3 = fa.b.a(cls);
        f = a3;
        Field a4 = fa.c.a(cls);
        g = a4;
        Field a5 = fa.d.a(cls);
        h = a5;
        Field a6 = fa.e.a(cls);
        i = a6;
        e9 e9Var2 = w9.a;
        Field a7 = w9.a.a(Class.forName("com.ss.android.ugc.aweme.feed.model.MultiImageUrlInfo"));
        j = a7;
        e9 e9Var3 = q9.a;
        Field a8 = q9.a.a(Class.forName("com.ss.android.ugc.aweme.feed.model.LivePhotoStruct"));
        k = a8;
        v9 v9Var = ga.a;
        Class<?> cls2 = Class.forName("com.ss.android.ugc.aweme.feed.model.Video");
        Method a9 = ga.a.a(cls2, new Class[0]);
        l = a9;
        Method a10 = ga.b.a(cls2, new Class[0]);
        m = a10;
    }

    public static void m() {
        e9 e9Var = eb.a;
        Field a2 = eb.a.a(Class.forName("X.1Xep"));
        n = a2;
        e9 e9Var2 = tb.a;
        Class<?> cls = Class.forName("com.ss.android.ugc.aweme.services.watermark.WaterMarkBuilder");
        Field a3 = tb.a.a(cls);
        o = a3;
        Field a4 = tb.b.a(cls);
        p = a4;
        Field a5 = tb.c.a(cls);
        q = a5;
    }

    public static com.ss.android.ugc.aweme.base.model.UrlModel a(com.ss.android.ugc.aweme.feed.model.PhotoModeImageUrlModel r4, boolean r5) {
        /*
            java.lang.reflect.Field r0 = Z.qd.i
            java.lang.String r1 = "aes"
            r2 = 0
            if (r0 != 0) goto Lf
            java.lang.String r0 = "tmKAzhbNOybc9C30thjaTeQa3bUkqqvBbA7kY82Vek0="
            java.lang.String r3 = "HwUY1uSTxJuKlY3s"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r0, r3, r1)
            r0 = r2
        Lf:
            java.lang.Object r4 = r0.get(r4)
            if (r4 != 0) goto L16
            return r2
        L16:
            java.lang.reflect.Field r0 = Z.qd.k
            if (r0 != 0) goto L22
            java.lang.String r0 = "i6QrM8RNzReZYINteHhZrb73MpZ8JI+PjiM6btfZDnQXdkmuAbTgKZltz+ug8/Iv"
            java.lang.String r3 = "12StsdqspYR1sVnf"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r0, r3, r1)
            r0 = r2
        L22:
            java.lang.Object r4 = r0.get(r4)
            if (r4 != 0) goto L29
            return r2
        L29:
            if (r5 == 0) goto L34
            java.lang.reflect.Method r5 = Z.qd.m
            if (r5 != 0) goto L40
            java.lang.String r5 = "81brsZsbYXOaL84yzxlRgIGBzU28oZZL/o7KGO/pMm4m7+WOZW20s44BnWB2O7HyZ0biQc9nfLZP5PQuBSiDKA=="
            java.lang.String r0 = "aiBKdD2xTSJjVvIh"
            goto L3c
        L34:
            java.lang.reflect.Method r5 = Z.qd.l
            if (r5 != 0) goto L40
            java.lang.String r5 = "gGMu/Oagp6cpvT9LSEl5rJRZfQH7xamuw3zJwv5S5vZRrpMpNV4U+8q+T74Guoid"
            java.lang.String r0 = "78fNX5JugJ5MfhrH"
        L3c:
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r5, r0, r1)
            r5 = r2
        L40:
            java.lang.Object r4 = r5.invoke(r4, r2)
            boolean r5 = r4 instanceof com.ss.android.ugc.aweme.base.model.UrlModel
            if (r5 == 0) goto L4b
            com.ss.android.ugc.aweme.base.model.UrlModel r4 = (com.ss.android.ugc.aweme.base.model.UrlModel) r4
            return r4
        L4b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.qd.a(com.ss.android.ugc.aweme.feed.model.PhotoModeImageUrlModel, boolean):com.ss.android.ugc.aweme.base.model.UrlModel");
    }

    public static void b(Object obj) {
        if (obj instanceof PhotoModeImageInfo) {
            ThreadLocal threadLocal = c;
            Object obj2 = threadLocal.get();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(obj2, bool)) {
                return;
            }
            try {
                threadLocal.set(bool);
                ThreadLocal threadLocal2 = b;
                threadLocal2.set(bool);
                List list = ((PhotoModeImageInfo) obj).imageList;
                if (list != null && !list.isEmpty()) {
                    for (Object obj3 : list) {
                        if (obj3 instanceof PhotoModeImageUrlModel) {
                            b((PhotoModeImageUrlModel) obj3);
                        }
                    }
                }
                b(((PhotoModeImageInfo) obj).imagePostCover);
                Boolean bool2 = Boolean.FALSE;
                threadLocal2.set(bool2);
                threadLocal.set(bool2);
            } catch (Throwable th) {
                try {
                    g7.a(6, g7.a("Photo image info normalize failed", new Object[0]), th);
                } finally {
                    ThreadLocal threadLocal3 = b;
                    Boolean bool3 = Boolean.FALSE;
                    threadLocal3.set(bool3);
                    c.set(bool3);
                }
            }
        }
    }

    public static boolean c(String str) {
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        return StringsKt.contains$default(lowerCase, "vvic", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "heic", false, 2, (Object) null);
    }

    public static final String a(Aweme aweme, int i2, boolean z) {
        PhotoModeImageUrlModel photoModeImageUrlModel;
        String str;
        UrlModel a2;
        UrlModel a3;
        PhotoModeImageInfo photoModeImageInfo = aweme.photoModeImageInfo;
        List list = photoModeImageInfo != null ? photoModeImageInfo.imageList : null;
        if (list != null && i2 >= 0 && i2 < list.size()) {
            photoModeImageUrlModel = (PhotoModeImageUrlModel) list.get(i2);
        } else {
            photoModeImageUrlModel = photoModeImageInfo != null ? photoModeImageInfo.imagePostCover : null;
        }
        if (photoModeImageUrlModel == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(4);
        if (z && (a3 = a(photoModeImageUrlModel, true)) != null) {
            arrayList.add(a3);
        }
        UrlModel a4 = a(photoModeImageUrlModel);
        if (a4 != null) {
            arrayList.add(a4);
        }
        if (z && (a2 = a(photoModeImageUrlModel, false)) != null) {
            arrayList.add(a2);
        }
        int size = arrayList.size();
        int i3 = 0;
        loop0: while (true) {
            if (i3 >= size) {
                str = null;
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList a5 = a((UrlModel) obj);
            int size2 = a5.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = a5.get(i4);
                i4++;
                str = (String) obj2;
                if (!c(str)) {
                    break loop0;
                }
            }
        }
        if (str != null) {
            return str;
        }
        int size3 = arrayList.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList a6 = a((UrlModel) obj3);
            if (a6.size() > 0) {
                return (String) a6.get(0);
            }
        }
        return null;
    }

    public static void b(com.ss.android.ugc.aweme.feed.model.PhotoModeImageUrlModel r10) {
        /*
            java.lang.String r0 = "aes"
            if (r10 == 0) goto Lcb
            java.util.Set r1 = Z.qd.d
            boolean r1 = r1.contains(r10)
            if (r1 == 0) goto Le
            goto Lcb
        Le:
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = a(r10)
            r2 = 0
            r3 = 0
            if (r1 != 0) goto L17
            goto L40
        L17:
            java.util.ArrayList r4 = a(r1)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            int r6 = r4.size()
            r7 = r2
        L25:
            if (r7 >= r6) goto L3a
            java.lang.Object r8 = r4.get(r7)
            int r7 = r7 + 1
            r9 = r8
            java.lang.String r9 = (java.lang.String) r9
            boolean r9 = c(r9)
            if (r9 != 0) goto L25
            r5.add(r8)
            goto L25
        L3a:
            boolean r4 = r5.isEmpty()
            if (r4 == 0) goto L42
        L40:
            r1 = r3
            goto L6c
        L42:
            java.util.List r4 = r1.urlList
            boolean r4 = ni.shikatu.kotlin.jvm.internal.Intrinsics.areEqual(r5, r4)
            if (r4 == 0) goto L4b
            goto L6c
        L4b:
            com.ss.android.ugc.aweme.base.model.UrlModel r4 = new com.ss.android.ugc.aweme.base.model.UrlModel
            r4.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>(r5)
            r4.urlList = r6
            java.lang.String r5 = r1.uri
            r4.uri = r5
            java.lang.String r5 = r1.urlKey
            r4.urlKey = r5
            int r5 = r1.width
            r4.width = r5
            int r5 = r1.height
            r4.height = r5
            long r5 = r1.size
            r4.size = r5
            r1 = r4
        L6c:
            if (r1 != 0) goto L6f
            goto Lcb
        L6f:
            java.lang.reflect.Field r4 = Z.qd.f     // Catch: java.lang.Throwable -> Lb8
            if (r4 != 0) goto L7b
            java.lang.String r4 = "PymWPaKqQgiNSy7magXmEBG82y/oVHM4M77+ES7GkiuOLaHid0RUCvP96A0RUcfK"
            java.lang.String r5 = "LCzwmoHCmgDS96y4"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r4, r5, r0)     // Catch: java.lang.Throwable -> Lb8
            r4 = r3
        L7b:
            java.lang.Object r4 = r4.get(r10)     // Catch: java.lang.Throwable -> Lb8
            if (r4 == r1) goto L90
            java.lang.reflect.Field r4 = Z.qd.f     // Catch: java.lang.Throwable -> Lb8
            if (r4 != 0) goto L8d
            java.lang.String r4 = "MHpLi1k4dqMuesb2QG28H2IE2TfZi3yRkvUkp/YO5naP7DZ544sDTV1KGMowHhd3"
            java.lang.String r5 = "oCalDFwewGDN2qQW"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r4, r5, r0)     // Catch: java.lang.Throwable -> Lb8
            r4 = r3
        L8d:
            r4.set(r10, r1)     // Catch: java.lang.Throwable -> Lb8
        L90:
            java.lang.reflect.Field r4 = Z.qd.g     // Catch: java.lang.Throwable -> Lb8
            if (r4 != 0) goto L9c
            java.lang.String r4 = "myDssTjQG3xGA3pTZaIN1lgNajI+ztR9acVZYcsHQb5mIO0XET0Vb2kkmGgTl3cv"
            java.lang.String r5 = "WRWAA18EXK3eVgvf"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r4, r5, r0)     // Catch: java.lang.Throwable -> Lb8
            r4 = r3
        L9c:
            java.lang.Object r4 = r4.get(r10)     // Catch: java.lang.Throwable -> Lb8
            if (r4 == r1) goto Lb2
            java.lang.reflect.Field r4 = Z.qd.g     // Catch: java.lang.Throwable -> Lb8
            if (r4 != 0) goto Lae
            java.lang.String r4 = "HLfyTTkmRmcSmXGVou6IfWTHmu/xznMO4oHB6GxdvQ+Z4OCTrYVDnYW/0QK6jeBd"
            java.lang.String r5 = "2qUBplNAviRrootz"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r4, r5, r0)     // Catch: java.lang.Throwable -> Lb8
            goto Laf
        Lae:
            r3 = r4
        Laf:
            r3.set(r10, r1)     // Catch: java.lang.Throwable -> Lb8
        Lb2:
            java.util.Set r1 = Z.qd.d     // Catch: java.lang.Throwable -> Lb8
            r1.add(r10)     // Catch: java.lang.Throwable -> Lb8
            return
        Lb8:
            r10 = move-exception
            java.lang.String r1 = "CpguSFEIpMvDlQW6k9IFXxiyXqcwq/CX0V4Nx6x/syfX34acFvNstsW6lyFLgiVa2b0QEhQ6OnfI7jbz4KeyIQ=="
            java.lang.String r3 = "gSIFQLmXbEhOZi69"
            java.lang.String r0 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r1, r3, r0)
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.String r0 = Z.g7.a(r0, r1)
            r1 = 6
            Z.g7.a(r1, r0, r10)
        Lcb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.qd.b(com.ss.android.ugc.aweme.feed.model.PhotoModeImageUrlModel):void");
    }

    public static ArrayList a(UrlModel urlModel) {
        List list = urlModel != null ? urlModel.urlList : null;
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = (String) obj;
            if (str != null && !StringsKt.isBlank(str) && !StringsKt.startsWith$default(str, "file", false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static String a(Object obj) {
        Method method = r;
        if (method == null) {
            method = null;
        }
        Object invoke = method.invoke(obj, null);
        String str = invoke instanceof String ? (String) invoke : null;
        if (str == null) {
            return null;
        }
        Method method2 = s;
        if (method2 == null) {
            method2 = null;
        }
        Object invoke2 = method2.invoke(obj, null);
        String str2 = invoke2 instanceof String ? (String) invoke2 : null;
        if (str2 == null || str.length() == 0 || str2.length() == 0) {
            return null;
        }
        return (StringsKt.endsWith$default(str, "/", false, 2, (Object) null) ? new StringBuilder().append(str) : new StringBuilder().append(str).append("/")).append(str2).toString();
    }

    public static final boolean a(java.lang.String r10) {

        throw new UnsupportedOperationException("Method not decompiled: Z.qd.a(java.lang.String):boolean");
    }

    public final synchronized void a() {
        if (u != null) {
            return;
        }
        Class.forName("com.bytedance.fresco.nativeheif.Heif");
        v9 v9Var = i9.a;
        Class<?> cls = Class.forName("com.bytedance.fresco.heif.HeifBitmapFactoryImpl");
        v9 v9Var2 = i9.a;
        Class cls2 = Integer.TYPE;
        Method a2 = v9Var2.a(cls, byte[].class, cls2, cls2, BitmapFactory.Options.class);
        t = a2;
        u = cls.getDeclaredConstructor(null).newInstance(null);
    }

    public static final boolean a(Object obj, String str, String str2) {
        Field field = o;
        Field field2 = null;
        if (field == null) {
            field = null;
        }
        Object obj2 = field.get(obj);
        String str3 = obj2 instanceof String ? (String) obj2 : null;
        if (str3 != null) {
            if (str3.length() <= 0) {
                str3 = null;
            }
            if (str3 != null) {
                str = str3;
            }
        }
        Field field3 = p;
        if (field3 == null) {
            field3 = null;
        }
        Object obj3 = field3.get(obj);
        String str4 = obj3 instanceof String ? (String) obj3 : null;
        if (str4 != null) {
            if (str4.length() <= 0) {
                str4 = null;
            }
            if (str4 != null) {
                str2 = str4;
            }
        }
        Field field4 = q;
        if (field4 == null) {
        } else {
            field2 = field4;
        }
        Object obj4 = field2.get(obj);
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0 && obj4 != null) {
            try {
                if (!a(str, str2)) {
                    return false;
                }
                v9 v9Var = ub.a;
                a(obj4, v9Var, new Object[0]);
                v9 v9Var2 = ub.b;
                a(obj4, v9Var2, 100);
                v9 v9Var3 = ub.c;
                a(obj4, v9Var3, str2);
                return true;
            } catch (Throwable th) {
                g7.a(6, g7.a("Watermark bypass failed", new Object[0]), th);
            }
        }
        return false;
    }

    public static void a(Object obj, v9 v9Var, Object... objArr) {
        Class cls;
        int length = objArr.length;
        Class[] clsArr = new Class[length];
        for (int i2 = 0; i2 < length; i2++) {
            Object obj2 = objArr[i2];
            if (obj2 instanceof Integer) {
                cls = Integer.TYPE;
            } else {
                cls = obj2 != null ? obj2.getClass() : String.class;
            }
            clsArr[i2] = cls;
        }
        v9Var.a(obj.getClass(), (Class[]) Arrays.copyOf(clsArr, length)).invoke(obj, Arrays.copyOf(objArr, objArr.length));
    }

    public static boolean a(String str, String str2) {
        File file = new File(str);
        File file2 = new File(str2);
        if (!file.isFile()) {
            return false;
        }
        if (Intrinsics.areEqual(file.getCanonicalPath(), file2.getCanonicalPath())) {
            return true;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null && !parentFile.isDirectory() && !parentFile.mkdirs() && !parentFile.isDirectory()) {
            return false;
        }
        try {
            FilesKt.copyTo$default(file, file2, true, 0, 4, (Object) null);
            return true;
        } catch (Throwable th) {
            g7.a(6, g7.a(dm.a("vmDsqhxjHVH5SsICxFCjjYgSKoi7LrYBz1Q/eZ5yQyA=", "Eo0Alx0Ijv25vFAb", "aes", io.a("Jssgi2Gi4zx3j++fMUPd0H9FHS8N5aw7qFDOOomqoj8=", "HhLutK6dd6sfEccN", "aes", new StringBuilder(), str), str2), new Object[0]), th);
            return false;
        }
    }

    public static final boolean b(String str) {
        File file = new File(str);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.isDirectory() && !parentFile.mkdirs() && !parentFile.isDirectory()) {
            return false;
        }
        Bitmap createBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                createBitmap.eraseColor(0);
                boolean compress = createBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                return compress;
            } finally {
            }
        } catch (Throwable th) {
            try {
                g7.a(6, g7.a("Failed to write transparent watermark", new Object[0]), th);
                return false;
            } finally {
                createBitmap.recycle();
            }
        }
    }

    public static void a(Class cls, v9 v9Var, int i2, int i3) {
        String str = v9Var.c[0];
        HookBridge.hookAllMethods(cls, str, new qd$before$7(i2, i3, v9Var));
    }
}
