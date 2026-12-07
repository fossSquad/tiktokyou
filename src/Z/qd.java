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

import java.lang.reflect.InvocationTargetException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import ni.shikatu.kotlin.collections.ArraysKt;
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

    public static UrlModel a(PhotoModeImageUrlModel photoModeImageUrlModel) throws IllegalAccessException {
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
        Class<?> cls;
        try {
            cls = Class.forName("X.1HeJ");
        } catch (ClassNotFoundException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        String str = v8.a.c[0];
        HookBridge.hookAllMethods(cls, str, new qd$after$1());
    }

    public static void c() {
        v9 v9Var = ba.a;
        Class<?> cls;
        try {
            cls = Class.forName("X.18vq");
        } catch (ClassNotFoundException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        String str = ba.a.c[0];
        HookBridge.hookAllMethods(cls, str, new qd$before$1());
    }

    public static void d() {
        v9 v9Var = ca.a;
        Class<?> cls;
        try {
            cls = Class.forName("X.18pR");
        } catch (ClassNotFoundException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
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
        Class<?> cls;
        try {
            cls = Class.forName("X.1Xep");
        } catch (ClassNotFoundException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        String str = eb.b.c[0];
        HookBridge.hookAllMethods(cls, str, new qd$before$2());
    }

    public static void g() {
        v9 v9Var = vb.a;
        Class<?> cls;
        try {
            cls = Class.forName("com.ss.android.ugc.aweme.watermark.WaterMarkServiceImpl");
        } catch (ClassNotFoundException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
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
        Class<?> cls;
        try {
            cls = Class.forName("com.ss.android.socialbase.downloader.model.DownloadInfo");
        } catch (ClassNotFoundException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        Method a2;
        try {
            a2 = fb.a.a(cls, new Class[0]);
        } catch (NoSuchMethodException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        r = a2;
        Method a3;
        try {
            a3 = fb.b.a(cls, new Class[0]);
        } catch (NoSuchMethodException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        s = a3;
    }

    public static void l() throws ReflectiveOperationException {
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

    public static void m() throws NoSuchFieldException {
        e9 e9Var = eb.a;
        Field a2;
        try {
            a2 = eb.a.a(Class.forName("X.1Xep"));
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        n = a2;
        e9 e9Var2 = tb.a;
        Class<?> cls;
        try {
            cls = Class.forName("com.ss.android.ugc.aweme.services.watermark.WaterMarkBuilder");
        } catch (ClassNotFoundException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        Field a3 = tb.a.a(cls);
        o = a3;
        Field a4 = tb.b.a(cls);
        p = a4;
        Field a5 = tb.c.a(cls);
        q = a5;
    }

    public static UrlModel a(PhotoModeImageUrlModel photoModeImageUrlModel, boolean z) throws IllegalAccessException, InvocationTargetException {
        Method method;
        String str;
        String str2;
        Field field = i;
        if (field == null) {
            field = null;
        }
        Object obj = field.get(photoModeImageUrlModel);
        if (obj == null) {
            return null;
        }
        Field field2 = k;
        if (field2 == null) {
            field2 = null;
        }
        Object obj2 = field2.get(obj);
        if (obj2 == null) {
            return null;
        }
        if (z) {
            method = m;
            if (method == null) {
                method = null;
            }
        } else {
            method = l;
            if (method == null) {
                method = null;
            }
        }
        Object objInvoke = method.invoke(obj2, null);
        if (objInvoke instanceof UrlModel) {
            return (UrlModel) objInvoke;
        }
        return null;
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
        try {
            if (z && (a3 = a(photoModeImageUrlModel, true)) != null) {
                arrayList.add(a3);
            }
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        UrlModel a4;
        try {
            a4 = a(photoModeImageUrlModel);
        } catch (IllegalAccessException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        if (a4 != null) {
            arrayList.add(a4);
        }
        try {
            if (z && (a2 = a(photoModeImageUrlModel, false)) != null) {
                arrayList.add(a2);
            }
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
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

    public static void b(PhotoModeImageUrlModel model) {
        if (model == null || d.contains(model)) {
            return;
        }
        UrlModel source;
        try {
            source = a(model);
        } catch (IllegalAccessException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        UrlModel cleaned = null;
        if (source != null) {
            ArrayList urls = a(source);
            ArrayList kept = new ArrayList();
            int size = urls.size();
            for (int idx = 0; idx < size; idx++) {
                Object url = urls.get(idx);
                if (!c((String) url)) {
                    kept.add(url);
                }
            }
            if (!kept.isEmpty()) {
                if (Intrinsics.areEqual(kept, source.urlList)) {
                    cleaned = source;
                } else {
                    UrlModel copy = new UrlModel();
                    copy.urlList = new ArrayList(kept);
                    copy.uri = source.uri;
                    copy.urlKey = source.urlKey;
                    copy.width = source.width;
                    copy.height = source.height;
                    copy.size = source.size;
                    cleaned = copy;
                }
            }
        }
        if (cleaned == null) {
            return;
        }
        try {
            if (f.get(model) != cleaned) {
                f.set(model, cleaned);
            }
            if (g.get(model) != cleaned) {
                g.set(model, cleaned);
            }
            d.add(model);
        } catch (Throwable th) {
            g7.a(6, g7.a("Watermark field normalize failed", new Object[0]), th);
        }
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
        Object invoke;
        try {
            invoke = method.invoke(obj, null);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        String str = invoke instanceof String ? (String) invoke : null;
        if (str == null) {
            return null;
        }
        Method method2 = s;
        if (method2 == null) {
            method2 = null;
        }
        Object invoke2;
        try {
            invoke2 = method2.invoke(obj, null);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        String str2 = invoke2 instanceof String ? (String) invoke2 : null;
        if (str2 == null || str.length() == 0 || str2.length() == 0) {
            return null;
        }
        return (StringsKt.endsWith$default(str, "/", false, 2, (Object) null) ? new StringBuilder().append(str) : new StringBuilder().append(str).append("/")).append(str2).toString();
    }

    public static final boolean a(String path) throws IOException {
        qd self = a;
        File file = new File(path);
        if (!file.isFile() || file.length() < 12) {
            return false;
        }
        byte[] header = new byte[16];
        FileInputStream input = new FileInputStream(file);
        int headerLength;
        try {
            headerLength = input.read(header);
        } catch (Throwable th) {
            CloseableKt.closeFinally(input, th);
            throw th;
        }
        CloseableKt.closeFinally(input, null);
        if (headerLength < 12) {
            return false;
        }
        boolean heif = Arrays.equals(ArraysKt.copyOfRange(header, 4, 8), new byte[]{102, 116, 121, 112})
                && v.contains(new String(header, 8, 4, StandardCharsets.US_ASCII).toLowerCase(Locale.ROOT));
        if (!heif) {
            return false;
        }
        byte[] bytes = FilesKt.readBytes(file);
        Object decoded;
        try {
            self.a();
            Object factory = u;
            if (factory == null) {
                return false;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            Object value = t.invoke(factory, bytes, Integer.valueOf(0), Integer.valueOf(bytes.length), options);
            decoded = ResultCompat.constructor(value instanceof Bitmap ? (Bitmap) value : null);
        } catch (Throwable th) {
            decoded = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable failure = ResultCompat.exceptionOrNull(decoded);
        if (failure != null) {
            g7.a(6, g7.a("HeifBitmapFactory decode failed", new Object[0]), failure);
        }
        final Bitmap bitmap = (Bitmap) (ResultCompat.isFailure(decoded) ? null : decoded);
        if (bitmap == null) {
            return false;
        }
        File temp = new File(file.getParentFile(), d3.a("h6xUvOb//wHlghZyijEPpiUnpxApEne1Czh7JPfQwSw=", "bbgT1DYeJKGSWlrZ", "aes", new StringBuilder().append(file.getName())));
        boolean converted = false;
        try {
            FileOutputStream output = new FileOutputStream(temp);
            boolean compressed;
            try {
                compressed = bitmap.compress(Bitmap.CompressFormat.JPEG, 95, output);
            } catch (Throwable th) {
                CloseableKt.closeFinally(output, th);
                throw th;
            }
            CloseableKt.closeFinally(output, null);
            if (compressed) {
                if (!temp.renameTo(file)) {
                    FilesKt.copyTo$default(temp, file, true, 0, 4, (Object) null);
                    temp.delete();
                }
                converted = true;
            }
        } catch (Throwable th) {
            try {
                g7.a(6, g7.a("VVIC conversion failed for " + file.getName(), new Object[0]), th);
                temp.delete();
            } catch (Throwable th2) {
                bitmap.recycle();
                throw th2;
            }
        }
        bitmap.recycle();
        return converted;
    }

    public final synchronized void a() throws ReflectiveOperationException {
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

    public static final boolean a(Object obj, String str, String str2) throws IllegalAccessException {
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
        try {
            v9Var.a(obj.getClass(), (Class[]) Arrays.copyOf(clsArr, length)).invoke(obj, Arrays.copyOf(objArr, objArr.length));
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static boolean a(String str, String str2) {
        File file = new File(str);
        File file2 = new File(str2);
        if (!file.isFile()) {
            return false;
        }
        try {
            if (Intrinsics.areEqual(file.getCanonicalPath(), file2.getCanonicalPath())) {
                return true;
            }
        } catch (IOException e) {
            throw SneakyThrow.sneakyThrow(e);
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
