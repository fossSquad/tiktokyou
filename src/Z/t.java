package Z;

import android.os.Looper;
import android.os.SystemClock;
import com.windukk.mod.Main;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Supplier;
import ni.shikatu.kotlin.Lazy;
import ni.shikatu.kotlin.LazyKt;
import ni.shikatu.kotlin.Pair;
import ni.shikatu.kotlin.TuplesKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.MapsKt;
import ni.shikatu.kotlin.io.CloseableKt;
import ni.shikatu.kotlin.io.FilesKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.functions.Function2;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.text.StringsKt;
import ni.shikatu.okhttp3.Cache;
import ni.shikatu.okhttp3.Dispatcher;
import ni.shikatu.okhttp3.MediaType;
import ni.shikatu.okhttp3.OkHttpClient;
import ni.shikatu.okhttp3.Request;
import ni.shikatu.okhttp3.RequestBody;
import ni.shikatu.okhttp3.Response;
import ni.shikatu.okhttp3.ResponseBody;

public abstract class t {
    public static final AtomicBoolean a = new AtomicBoolean();
    public static final ThreadLocal b = ThreadLocal.withInitial(new Supplier() {
        @Override
        public final Object get() {
            return t.c();
        }
    });
    public static final ThreadLocal c = new ThreadLocal();
    public static final Lazy d = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return t.a();
        }
    });
    public static final Lazy f = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return t.d();
        }
    });
    public static final Lazy e = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return t.b();
        }
    });

    public static final OkHttpClient a() {
        Dispatcher dispatcher = new Dispatcher();
        dispatcher.setMaxRequests(16);
        dispatcher.setMaxRequestsPerHost(4);
        OkHttpClient.Builder dispatcher2 = new OkHttpClient.Builder().dispatcher(dispatcher);
        File cacheDir = Main.getApplicationContext().getCacheDir();
        OkHttpClient.Builder cache = dispatcher2.cache(new Cache(FilesKt.resolve(cacheDir, "tty_http"), 8388608L));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return cache.connectTimeout(8L, timeUnit).readTimeout(8L, timeUnit).followRedirects(true).followSslRedirects(true).retryOnConnectionFailure(true).build();
    }

    public static final OkHttpClient b() {
        OkHttpClient.Builder cache = ((OkHttpClient) d.getValue()).newBuilder().cache((Cache) null);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return cache.connectTimeout(15L, timeUnit).readTimeout(120L, timeUnit).writeTimeout(30L, timeUnit).build();
    }

    public static final Boolean c() {
        return Boolean.FALSE;
    }

    public static final OkHttpClient d() {
        return ((OkHttpClient) d.getValue()).newBuilder().connectTimeout(4L, TimeUnit.SECONDS).build();
    }

    public static final Object a(Callable callable) {
        ThreadLocal threadLocal = b;
        Boolean bool = (Boolean) threadLocal.get();
        threadLocal.set(Boolean.TRUE);
        try {
            Object call = callable.call();
            threadLocal.set(bool);
            return call;
        } catch (Throwable th) {
            b.set(bool);
            throw SneakyThrow.sneakyThrow(th);
        }
    }

    public static final s a(String str, final String str2, final String str3, final int i, final Map map) {
        try {
            return (s) a(str, new Function2() {
                public final Object invoke(Object obj, Object obj2) {
                    try {
                        return t.a(str2, str3, i, map, (OkHttpClient) obj, (String) obj2);
                    } catch (IOException e) {
                        throw SneakyThrow.sneakyThrow(e);
                    }
                }
            });
        } catch (IOException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static final s a(String str, final String str2, final byte[] bArr, final String str3, final HashMap hashMap) throws IOException {
        final int i = 16384;
        return (s) a(str, new Function2() {
            public final Object invoke(Object obj, Object obj2) {
                try {
                    return t.a(str2, i, hashMap, bArr, str3, (OkHttpClient) obj, (String) obj2);
                } catch (IOException sneaky) {
                    throw SneakyThrow.sneakyThrow(sneaky);
                }
            }
        });
    }

    public static final s a(String str, int i, Map map, byte[] bArr, String str2, OkHttpClient okHttpClient, String str3) throws IOException {
        return a(okHttpClient, str3, str, (String) null, i, map, RequestBody.Companion.create$default(RequestBody.Companion, bArr, MediaType.Companion.get(str2), 0, 0, 6, (Object) null));
    }

    public static final void a(String str, String str2) {
        a(zm.b("api/v1/ping"), Main.userAgent("Stats"), (String) null, 1024, MapsKt.mapOf(new Pair[]{TuplesKt.to("X-TTY-Ping", str), TuplesKt.to("X-SSAID", str2)}));
    }

    public static final s a(String str, String str2, int i, Map map, OkHttpClient okHttpClient, String str3) throws IOException {
        return a(okHttpClient, str3, str, str2, i, map, (RequestBody) null);
    }

    public static s a(OkHttpClient okHttpClient, String str, String str2, String str3, int i, Map map, RequestBody requestBody) throws IOException, r {
        String str4;
        String str5;
        Request.Builder url = new Request.Builder().url(str);
        Request.Builder method = url.method((requestBody == null ? "GET" : "POST"), requestBody);
        if (str2 != null && str2.length() != 0) {
            method.header("User-Agent", str2);
        }
        if (str3 != null && str3.length() != 0) {
            method.header("If-None-Match", str3);
        }
        for (Map.Entry entry : map.entrySet()) {
            method.header((String) entry.getKey(), (String) entry.getValue());
        }
        Response execute = okHttpClient.newCall(method.build()).execute();
        try {
            if (a.compareAndSet(false, true)) {
                execute.protocol();
            }
            int code = execute.code();
            String header$default = Response.header$default(execute, "ETag", (String) null, 2, (Object) null);
            String httpUrl = execute.request().url().toString();
            if (code == 304) {
                s sVar = new s(code, null, header$default, httpUrl, execute.headers());
                CloseableKt.closeFinally(execute, (Throwable) null);
                return sVar;
            }
            if (execute.isSuccessful()) {
                ResponseBody body = execute.body();
                long contentLength = body.contentLength();
                long j = i;
                if (contentLength <= j) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((1 > contentLength || contentLength > j) ? 8192 : (int) contentLength);
                    InputStream byteStream = body.byteStream();
                    try {
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int read = byteStream.read(bArr);
                            if (read >= 0) {
                                if (byteArrayOutputStream.size() + read <= i) {
                                    byteArrayOutputStream.write(bArr, 0, read);
                                } else {
                                    throw new IOException("Response exceeds " + i + " bytes");
                                }
                            } else {
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(byteStream, (Throwable) null);
                                s sVar2 = new s(code, byteArrayOutputStream.toByteArray(), header$default, httpUrl, execute.headers());
                                CloseableKt.closeFinally(execute, (Throwable) null);
                                return sVar2;
                            }
                        }
                    } finally {
                    }
                } else {
                    throw new IOException("Response too large: " + contentLength);
                }
            } else {
                throw new r(code, str);
            }
        } finally {
        }
    }

    public static final void a(String str, final File file, final String str2, final Map map) {
        final long j = 201326592;
        try {
            a(str, new Function2() {
                public final Object invoke(Object obj, Object obj2) {
                    try {
                        return t.a(file, str2, j, map, (OkHttpClient) obj, (String) obj2);
                    } catch (IOException e) {
                        throw SneakyThrow.sneakyThrow(e);
                    }
                }
            });
        } catch (IOException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static final Unit a(File target, String userAgent, long maxBytes, Map headers, OkHttpClient unusedClient, String url) throws IOException {
        if (maxBytes <= 0) {
            throw new IOException("Invalid download size limit");
        }
        File parent = target.getParentFile();
        if (parent != null && !parent.isDirectory() && !parent.mkdirs()) {
            throw new IOException("Cannot create download directory");
        }
        Request.Builder builder = new Request.Builder().url(url).get();
        if (userAgent != null && userAgent.length() != 0) {
            builder.header("User-Agent", userAgent);
        }
        for (Object entryObject : headers.entrySet()) {
            Map.Entry entry = (Map.Entry) entryObject;
            builder.header((String) entry.getKey(), (String) entry.getValue());
        }
        Request request = builder.build();
        Response response = ((OkHttpClient) e.getValue()).newCall(request).execute();
        Unit result;
        try {
            if (!response.isSuccessful()) {
                throw new r(response.code(), url);
            }
            if (!Intrinsics.areEqual(response.request().url().scheme(), "https")) {
                throw new IOException("Refusing non-HTTPS download");
            }
            ResponseBody body = response.body();
            long contentLength = body.contentLength();
            if (contentLength > maxBytes) {
                throw new IOException("Response too large: " + contentLength);
            }
            File part = new File(target.getParentFile(), target.getName() + ".part");
            try {
                FileOutputStream output = new FileOutputStream(part);
                try {
                    InputStream input = body.byteStream();
                    try {
                        byte[] buffer = new byte[65536];
                        long total = 0;
                        while (true) {
                            int read = input.read(buffer);
                            if (read < 0) {
                                break;
                            }
                            total += read;
                            if (total > maxBytes) {
                                throw new IOException("Response exceeds " + maxBytes + " bytes");
                            }
                            output.write(buffer, 0, read);
                        }
                        if (total <= 0) {
                            throw new IOException("Empty download");
                        }
                        output.flush();
                        output.getFD().sync();
                        result = Unit.INSTANCE;
                    } catch (Throwable th) {
                        CloseableKt.closeFinally(input, th);
                        throw th;
                    }
                    CloseableKt.closeFinally(input, (Throwable) null);
                } catch (Throwable th) {
                    CloseableKt.closeFinally(output, th);
                    throw th;
                }
                CloseableKt.closeFinally(output, (Throwable) null);
                if (target.exists() && !target.delete()) {
                    throw new IOException("Cannot replace " + target.getName());
                }
                if (!part.renameTo(target)) {
                    FilesKt.copyTo$default(part, target, true, 0, 4, (Object) null);
                    if (!part.delete()) {
                        g7.a(6, g7.a("Cannot delete OTA staging file %s", new Object[]{part.getAbsolutePath()}), (Throwable) null);
                    }
                }
            } catch (Throwable th) {
                part.delete();
                target.delete();
                throw th;
            }
        } catch (Throwable th) {
            CloseableKt.closeFinally(response, th);
            throw th;
        }
        CloseableKt.closeFinally(response, (Throwable) null);
        return result;
    }

    public static Object a(String str, Function2 function2) throws IOException {
        Object obj;
        int i;
        OkHttpClient okHttpClient;
        if (!Intrinsics.areEqual(b.get(), Boolean.TRUE)) {
            zm zmVar = zm.a;
            List list = zm.b;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (StringsKt.startsWith$default(str, (String) it.next(), false, 2, (Object) null)) {
                        Looper mainLooper = Looper.getMainLooper();
                        if (mainLooper == null || mainLooper != Looper.myLooper()) {
                            Long l = (Long) c.get();
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (l == null || elapsedRealtime - l.longValue() >= 30000) {
                                long a2 = q.a();
                                if (a2 > 0) {
                                    try {
                                        Thread.sleep(a2);
                                    } catch (InterruptedException e2) {
                                        Thread.currentThread().interrupt();
                                    }
                                }
                                c.set(Long.valueOf(SystemClock.elapsedRealtime()));
                            }
                        }
                    }
                }
            }
        }
        zm zmVar2 = zm.a;
        Iterator it2 = zm.b.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (StringsKt.startsWith$default(str, (String) obj, false, 2, (Object) null)) {
                break;
            }
        }
        String str2 = (String) obj;
        String removePrefix = str2 != null ? StringsKt.removePrefix(str, str2) : null;
        if (removePrefix == null) {
            try {
                SneakyThrow.mayThrow(IOException.class);
                return function2.invoke((OkHttpClient) d.getValue(), str);
            } catch (IOException e3) {
                String str3 = yn.c(e3).a;
                ao aoVar = ao.a;
                ao.a.a(ao.e, str3, 10000);
                throw e3;
            }
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (String str4 : (Iterable<String>) zm.a.c()) {
            int i3 = i2 + 1;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            try {
                if (i2 == 0) {
                    okHttpClient = (OkHttpClient) d.getValue();
                } else {
                    okHttpClient = (OkHttpClient) f.getValue();
                }
                SneakyThrow.mayThrow(IOException.class);
                Object invoke = function2.invoke(okHttpClient, str4 + removePrefix);
                zm.a.a(str4);
                if (i2 > 0) {
                    String decrypt = "fallback_used";
                    ao aoVar2 = ao.a;
                    ao.a.a(ao.e, decrypt, 10000);
                }
                return invoke;
            } catch (IOException e4) {
                zm zmVar3 = zm.a;
                zmVar3.getClass();
                arrayList.add(new vn(StringsKt.trimEnd(StringsKt.removePrefix(str4, "https://"), new char[]{'/'}), e4, SystemClock.elapsedRealtime() - elapsedRealtime2));
                String str5 = yn.c(e4).a;
                ao aoVar3 = ao.a;
                ao.a.a(ao.e, str5, 10000);
                if ((e4 instanceof r) && (i = ((r) e4).a) != 408 && (500 > i || i >= 600)) {
                    if (arrayList.size() == 1) {
                        throw e4;
                    }
                    throw new un(arrayList);
                }
                synchronized (zmVar3) {
                    zm.c.put(str4, Long.valueOf(System.currentTimeMillis() + 600000));
                    i2 = i3;
                }
            }
        }
        throw new un(arrayList);
    }
}
