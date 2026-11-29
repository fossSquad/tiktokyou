package Z;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import com.windukk.hook.HookBridge;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class bg {
    private static volatile Parcelable.Creator<PackageInfo> c;
    private static volatile boolean d;
    private static volatile boolean e;
    private static volatile boolean f;
    private static final String a = "308203873082026fa003020102020432c7a2f7300d06092a864886f70d01010b05003074310b30090603550406130238363111300f060355040813085368616e676861693111300f060355040713085368616e6768616931183016060355040a130f6d75736963616c2e6c7920496e632e3110300e060355040b1307616e64726f6964311330110603550403130a6d75736963616c2e6c79301e170d3135303432383034323731375a170d3430303432313034323731375a3074310b30090603550406130238363111300f060355040813085368616e676861693111300f060355040713085368616e6768616931183016060355040a130f6d75736963616c2e6c7920496e632e3110300e060355040b1307616e64726f6964311330110603550403130a6d75736963616c2e6c7930820122300d06092a864886f70d01010105000382010f003082010a0282010100af12e34c0b031e41e6c99ac3b636d4253aa7584ebc9ae4c59244b02979b80969279f32e6e3dfe01a0d7cb6ed4000e8923dd90d7171a337864f6a64c590db204baab97f013fe8c7defe3cab4c16b24cb6959a3cffb9905723c0a1116d002a9cfd721c1e7a16383d47e27ed4387f8dccba6e44d5741da5cb7a295f8c32b52750c3ed5a56f494ff3d667ca3d59c9c3573bf6856677279b84d45d80c53b3a941911abbe9b15cea636abf9ba63e99b2c9ed7afa48fa2f09681fdd559f4792ecf5a26040018efaf7bd411adb0d52e2a5ad8424a776f543583a7e926c6b0337caa4aefa23f9afe52c9933a1fc6e73bc93db8d4e2ab450c2de90648dd19cd7d09c5652bf0203010001a321301f301d0603551d0e0416041422eb1a0c5448d5ffb28177f145dff7ecf6c1fe21300d06092a864886f70d01010b050003820101002f3427639582fa699602cb08659baaf722cc11ce2e29784130f6b46a5a20637eae4f19106a2433aad8433e1f3e26c2904895666f9f4f461c36f37029c251c7060d9c55453ad390375a34bb7855900238590046d7618e02a2cc91bebf9a1fadb9d220bc92c184723c366b6cbffe938bb0ae802f960f87039d1b7c613ba84282845b97fcecad7468decea3d836f7545369193df04d7406c6a02d0bf70dff36476d3d4b578c229296bf8a357049fe7e577993707d2942c4998b2335c0da96894afbd638a17d863c97f7fde2a87845f87b770200df2e8eb720ad3f4fa9fce89ea29e6cfa2fd0d3c4e7eb10f3b4a29a50dbea3bda6ff378c1d14bc009af66db0a16d2";
    private static final ThreadLocal<Boolean> g = ThreadLocal.withInitial(new Supplier() {
        @Override
        public final Object get() {
            Boolean bool;
            bool = Boolean.FALSE;
            return bool;
        }
    });
    private static Signature b = new Signature("308203873082026fa003020102020432c7a2f7300d06092a864886f70d01010b05003074310b30090603550406130238363111300f060355040813085368616e676861693111300f060355040713085368616e6768616931183016060355040a130f6d75736963616c2e6c7920496e632e3110300e060355040b1307616e64726f6964311330110603550403130a6d75736963616c2e6c79301e170d3135303432383034323731375a170d3430303432313034323731375a3074310b30090603550406130238363111300f060355040813085368616e676861693111300f060355040713085368616e6768616931183016060355040a130f6d75736963616c2e6c7920496e632e3110300e060355040b1307616e64726f6964311330110603550403130a6d75736963616c2e6c7930820122300d06092a864886f70d01010105000382010f003082010a0282010100af12e34c0b031e41e6c99ac3b636d4253aa7584ebc9ae4c59244b02979b80969279f32e6e3dfe01a0d7cb6ed4000e8923dd90d7171a337864f6a64c590db204baab97f013fe8c7defe3cab4c16b24cb6959a3cffb9905723c0a1116d002a9cfd721c1e7a16383d47e27ed4387f8dccba6e44d5741da5cb7a295f8c32b52750c3ed5a56f494ff3d667ca3d59c9c3573bf6856677279b84d45d80c53b3a941911abbe9b15cea636abf9ba63e99b2c9ed7afa48fa2f09681fdd559f4792ecf5a26040018efaf7bd411adb0d52e2a5ad8424a776f543583a7e926c6b0337caa4aefa23f9afe52c9933a1fc6e73bc93db8d4e2ab450c2de90648dd19cd7d09c5652bf0203010001a321301f301d0603551d0e0416041422eb1a0c5448d5ffb28177f145dff7ecf6c1fe21300d06092a864886f70d01010b050003820101002f3427639582fa699602cb08659baaf722cc11ce2e29784130f6b46a5a20637eae4f19106a2433aad8433e1f3e26c2904895666f9f4f461c36f37029c251c7060d9c55453ad390375a34bb7855900238590046d7618e02a2cc91bebf9a1fadb9d220bc92c184723c366b6cbffe938bb0ae802f960f87039d1b7c613ba84282845b97fcecad7468decea3d836f7545369193df04d7406c6a02d0bf70dff36476d3d4b578c229296bf8a357049fe7e577993707d2942c4998b2335c0da96894afbd638a17d863c97f7fde2a87845f87b770200df2e8eb720ad3f4fa9fce89ea29e6cfa2fd0d3c4e7eb10f3b4a29a50dbea3bda6ff378c1d14bc009af66db0a16d2");
    public static volatile ThreadLocal<Boolean> h = ThreadLocal.withInitial(new Supplier() {
        @Override
        public final Object get() {
            Boolean bool;
            bool = Boolean.TRUE;
            return bool;
        }
    });

    /* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
    /* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
    public static class a extends HookMethod {
        public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) throws Throwable {
            if (Boolean.TRUE.equals(bg.h.get())) {
                hookMethodParam.setResult(bg.m6$$Nest$smk());
            }
        }
    }

    /* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
    /* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
    public static class b extends HookMethod {
        public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) throws Throwable {
            if (Boolean.TRUE.equals(bg.h.get())) {
                hookMethodParam.setResult(bg.m6$$Nest$smk());
            }
        }
    }

    /* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
    /* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
    public static class c extends HookMethod {
        public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) throws Throwable {
            if (Boolean.TRUE.equals(bg.h.get())) {
                hookMethodParam.setResult(Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
    /* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
    public static class d extends HookMethod {
        public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) throws Throwable {
            PackageInfo a;
            if (Boolean.FALSE.equals(bg.h.get())) {
                return;
            }
            Object[] objArr = hookMethodParam.args;
            if (objArr.length == 0 || !(objArr[0] instanceof String) || (a = bg.a((PackageInfo) hookMethodParam.getResult())) == null) {
                return;
            }
            hookMethodParam.setResult(a);
        }
    }

    /* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
    /* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
    public static class e extends HookMethod {
        public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) throws Throwable {
            if (!Boolean.FALSE.equals(bg.h.get()) && hookMethodParam.args.length > 0 && "com.zhiliaoapp.musically".equals(hookMethodParam.args[0])) {
                hookMethodParam.setResult("com.android.vending");
            }
        }
    }

    /* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
    /* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
    public static class f extends HookMethod {
        public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) throws Throwable {
            if (!Boolean.FALSE.equals(bg.h.get()) && hookMethodParam.args.length > 0 && "com.zhiliaoapp.musically".equals(hookMethodParam.args[0])) {
                bg.a(hookMethodParam.getResult());
            }
        }
    }

    /* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
    /* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
    public static class g extends HookMethod {
        public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) throws Throwable {
            if (Boolean.FALSE.equals(bg.h.get())) {
                return;
            }
            Object result = hookMethodParam.getResult();
            if (result instanceof List) {
                bg.a((List<?>) result);
                hookMethodParam.setResult(result);
            }
        }
    }

    /* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
    /* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
    public static final class i implements InvocationHandler {
        private final Object a;

        private i(Object obj) {
            this.a = obj;
        }

        @Override
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                Object invoke = method.invoke(this.a, objArr);
                String name = method.getName();
                return ("getPackageInfo".equals(name) || "getPackageInfoVersioned".equals(name)) ? bg.a((PackageInfo) invoke) : invoke;
            } catch (InvocationTargetException e) {
                throw e.getTargetException();
            }
        }
    }

    /* renamed from: -$$Nest$smk, reason: not valid java name */
    static /* bridge */  Signature[] m6$$Nest$smk() {
        return k();
    }

    public static void a(Runnable runnable) {
        Boolean bool = h.get();
        h.set(Boolean.FALSE);
        try {
            runnable.run();
        } finally {
            h.set(bool);
        }
    }

    private static void b(Method method) {
        if (method.getParameterTypes().length == 0 || method.getParameterTypes()[0] != String.class) {
            return;
        }
        HookBridge.hookMethod(method, new e());
    }

    private static void c(Method method) {
        HookBridge.hookMethod(method, new g());
    }

    public static void d() {
        f();
    }

    private static void e() throws ClassNotFoundException {
        for (Method method : Class.forName("android.app.ApplicationPackageManager").getDeclaredMethods()) {
            String name = method.getName();
            if ("getPackageInfo".equals(name) || "getPackageArchiveInfo".equals(name) || "getInstalledPackages".equals(name) || "getInstallerPackageName".equals(name) || "getInstallSourceInfo".equals(name)) {
                if ("getInstallerPackageName".equals(name)) {
                    b(method);
                } else if ("getInstallSourceInfo".equals(name)) {
                    a(method);
                } else if (method.getReturnType() == PackageInfo.class || method.getReturnType() == List.class) {
                    if ("getInstalledPackages".equals(name)) {
                        c(method);
                    } else if (method.getParameterTypes().length != 0 && method.getReturnType() == PackageInfo.class && method.getParameterTypes()[0] == String.class) {
                        HookBridge.hookMethod(method, new d());
                    }
                }
            }
        }
    }

    public static void f() {
        Class<?> a2;
        if (f) {
            return;
        }
        f = true;
        try {
            HookBridge.disableHiddenApiRestrictions();
            h();
            g();
            if (Build.VERSION.SDK_INT >= 28 && (a2 = a("android.content.pm.SigningInfo")) != null) {
                HookBridge.hookMethod(a2.getMethod("getApkContentsSigners", null), new a());
                HookBridge.hookMethod(a2.getMethod("getSigningCertificateHistory", null), new b());
                HookBridge.hookMethod(a2.getMethod("hasMultipleSigners", null), new c());
            }
            e();
        } catch (Throwable th) {
            f = false;
            String decrypt = "Error while hooking cert %s";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    private static void g() {
        /*
            java.lang.String r0 = "aes"
            boolean r1 = Z.bg.e
            if (r1 == 0) goto L7
            return
        L7:
            java.lang.String r1 = "Zo6ryuUP9dsfRj156LIGV/6wfJVaMNcGBixoPDInLDLI08YtE4VN6UpeOHYegNWj"
            java.lang.String r2 = "PF3TDTIh4NCeDp4H"
            java.lang.String r1 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r1, r2, r0)     // Catch: java.lang.Throwable -> L5c
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r2 = "Uz9dfTj/6jqiBbTttrBAUGmWxMaWWvOSOWVcdC6zWBY="
            java.lang.String r3 = "oID3HSAiOMLeUPI1"
            java.lang.String r2 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r2, r3, r0)     // Catch: java.lang.Throwable -> L5c
            java.lang.reflect.Field r1 = Z.se.a(r1, r2)     // Catch: java.lang.Throwable -> L5c
            r2 = 0
            java.lang.Object r3 = r1.get(r2)     // Catch: java.lang.Throwable -> L5c
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L56
            java.lang.Class r6 = r3.getClass()     // Catch: java.lang.Throwable -> L5c
            boolean r6 = java.lang.reflect.Proxy.isProxyClass(r6)     // Catch: java.lang.Throwable -> L5c
            if (r6 == 0) goto L33
            goto L56
        L33:
            java.lang.String r6 = "WhEis54PhWVL6w2bNVBLsLTyGv/yuD+c4hBSbM/A+JzzXmGkz1+tuTb/ZPzuUtNF2Ig+Cc/Yxc/Rclg1QDRXlw=="
            java.lang.String r7 = "EoW8gTFeMOUKHgfR"
            java.lang.String r6 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r6, r7, r0)     // Catch: java.lang.Throwable -> L5c
            java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch: java.lang.Throwable -> L5c
            java.lang.ClassLoader r7 = r6.getClassLoader()     // Catch: java.lang.Throwable -> L5c
            java.lang.Class[] r8 = new java.lang.Class[r5]     // Catch: java.lang.Throwable -> L5c
            r8[r4] = r6     // Catch: java.lang.Throwable -> L5c
            Z.bg$i r4 = new Z.bg$i     // Catch: java.lang.Throwable -> L5c
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r3 = java.lang.reflect.Proxy.newProxyInstance(r7, r8, r4)     // Catch: java.lang.Throwable -> L5c
            r1.set(r2, r3)     // Catch: java.lang.Throwable -> L5c
            Z.bg.e = r5     // Catch: java.lang.Throwable -> L5c
            return
        L56:
            if (r3 == 0) goto L59
            r4 = r5
        L59:
            Z.bg.e = r4     // Catch: java.lang.Throwable -> L5c
            return
        L5c:
            r1 = move-exception
            java.lang.String r2 = "HnUC/gUSSU8CDXTtZC2XwhzvqiB2xUQmDt6WvXhXcdSAT9dGhoEIY8mJNo/P9jTz+zCLFMTkd2LQCbhWXyNfAw=="
            java.lang.String r3 = "tonYc8cqAuAAbVed"
            java.lang.String r0 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r2, r3, r0)
            java.lang.Object r2 = Z.g7.a
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2 = 6
            Z.g7.a(r2, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.bg.g():void");
    }

    private static void h() {
        if (d) {
            return;
        }
        try {
            Parcelable.Creator<PackageInfo> creator = PackageInfo.CREATOR;
            if (c == null) {
                c = creator;
            }
            se.a(PackageInfo.class, "CREATOR").set(null, new h());
            a();
            d = true;
        } catch (Throwable th) {
            String decrypt = "Error while installing PackageInfo CREATOR patch %s";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    private static Signature[] k() {
        return new Signature[]{b};
    }

    private static void c(Object obj) {
        if (Build.VERSION.SDK_INT < 28 || obj == null) {
            return;
        }
        Object a2 = a(obj, "mSigningDetails");
        if (a2 == null) {
            a2 = b();
            a(obj, "mSigningDetails", a2);
        }
        b(a2);
        a(obj, "mSigningDetails", a2);
    }

    private static void b(Object obj) {
        if (obj == null) {
            return;
        }
        a(obj, "signatures", k());
        a(obj, "mSignatures", k());
        a(obj, "pastSigningCertificates", k());
        a(obj, "mPastSigningCertificates", k());
        a(obj, "signatureSchemeVersion", 3);
        a(obj, "mSignatureSchemeVersion", 3);
    }

    private static void a(Method method) {
        if (method.getParameterTypes().length == 0 || method.getParameterTypes()[0] != String.class) {
            return;
        }
        HookBridge.hookMethod(method, new f());
    }

    private static Object b() {
        Class<?> a2 = a("android.content.pm.SigningDetails");
        if (a2 == null) {
            a2 = a("android.content.pm.PackageParser$SigningDetails");
        }
        if (a2 == null) {
            return null;
        }
        try {
            return a(a2, (Class<?>[]) new Class[]{Signature[].class, Integer.TYPE});
        } catch (Throwable th) {
            try {
                return a(a2, (Class<?>[]) new Class[]{Signature[].class, Integer.TYPE, Class.forName("android.util.ArraySet"), Signature[].class});
            } catch (Throwable th2) {
                try {
                    return a(a2, (Class<?>[]) new Class[]{Signature[].class, Integer.TYPE, Class.forName("android.util.ArraySet"), Signature[].class, String[].class});
                } catch (Throwable th3) {
                    return null;
                }
            }
        }
    }

    private static Object a(Object obj, String str) {
        if (obj == null) {
            return null;
        }
        try {
            return se.a((Class) obj.getClass(), str).get(obj);
        } catch (Throwable th) {
            return null;
        }
    }

    public static PackageInfo a(PackageInfo packageInfo) {
        if (packageInfo != null && !Boolean.FALSE.equals(h.get()) && "com.zhiliaoapp.musically".equals(packageInfo.packageName)) {
            packageInfo.signatures = k();
            if (Build.VERSION.SDK_INT >= 28) {
                Object a2 = a(packageInfo, "signingInfo");
                if (a2 == null) {
                    a2 = c();
                    a(packageInfo, "signingInfo", a2);
                }
                c(a2);
            }
        }
        return packageInfo;
    }

    private static Object c() {
        Class<?> a2 = a("android.content.pm.SigningInfo");
        if (a2 == null) {
            return null;
        }
        try {
            Constructor<?> declaredConstructor = a2.getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            return declaredConstructor.newInstance(null);
        } catch (Throwable th) {
            return null;
        }
    }

    /* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
    /* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
    public static class h implements Parcelable.Creator<PackageInfo> {
        @Override
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PackageInfo createFromParcel(Parcel parcel) {
            Parcelable.Creator creator = bg.c;
            if (creator != null && creator != this) {
                Boolean bool = Boolean.TRUE;
                ThreadLocal threadLocal = bg.g;
                if (!bool.equals(threadLocal.get())) {
                    Boolean bool2 = (Boolean) threadLocal.get();
                    threadLocal.set(bool);
                    try {
                        PackageInfo a = bg.a((PackageInfo) creator.createFromParcel(parcel));
                        threadLocal.set(bool2);
                        return a;
                    } catch (Throwable th) {
                        bg.g.set(bool2);
                        throw th;
                    }
                }
            }
            return new PackageInfo();
        }

        @Override
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PackageInfo[] newArray(int i) {
            Parcelable.Creator creator = bg.c;
            if (creator != null && creator != this) {
                return (PackageInfo[]) creator.newArray(i);
            }
            return new PackageInfo[i];
        }
    }

    private static void a(Object obj, String str, Object obj2) {
        try {
            se.a((Class) obj.getClass(), str).set(obj, obj2);
        } catch (Throwable th) {
        }
    }

    public static void a(Object obj) {
        if (obj == null) {
            return;
        }
        a(obj, "mInitiatingPackageName", "com.android.vending");
        a(obj, "mInstallingPackageName", "com.android.vending");
        a(obj, "mOriginatingPackageName", "com.android.vending");
        a(obj, "mUpdateOwnerPackageName", "com.android.vending");
    }

    public static void a(List<?> list) {
        if (list == null) {
            return;
        }
        for (Object obj : list) {
            if (obj instanceof PackageInfo) {
                a((PackageInfo) obj);
            }
        }
    }

    private static Object a(Class<?> cls, Class<?>... clsArr) throws Exception {
        Constructor<?> declaredConstructor = cls.getDeclaredConstructor(clsArr);
        declaredConstructor.setAccessible(true);
        Object[] objArr = new Object[clsArr.length];
        for (int i2 = 0; i2 < clsArr.length; i2++) {
            Class<?> cls2 = clsArr[i2];
            if (cls2 == Signature[].class) {
                objArr[i2] = k();
            } else if (cls2 == Integer.TYPE) {
                objArr[i2] = 3;
            } else {
                objArr[i2] = null;
            }
        }
        return declaredConstructor.newInstance(objArr);
    }

    private static void a() {
        try {
            Object obj = se.a(PackageManager.class, "sPackageInfoCache").get(null);
            if (obj != null) {
                se.a(obj.getClass(), "clear", new Class[0]).invoke(obj, null);
            }
        } catch (Throwable th) {
        }
        try {
            Map map = (Map) se.a(Parcel.class, "mCreators").get(null);
            if (map != null) {
                map.clear();
            }
        } catch (Throwable th2) {
        }
        try {
            Map map2 = (Map) se.a(Parcel.class, "sPairedCreators").get(null);
            if (map2 != null) {
                map2.clear();
            }
        } catch (Throwable th3) {
        }
    }

    private static Class<?> a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable th) {
            return null;
        }
    }
}
