package Z;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.windukk.mod.Main;
import com.windukk.mod.hooks.download.DownloadMediaStoreHooks;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import ni.shikatu.kotlin.Lazy;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.collections.SetsKt;
import ni.shikatu.kotlin.io.ByteStreamsKt;
import ni.shikatu.kotlin.io.CloseableKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.functions.Function2;
import ni.shikatu.kotlin.ranges.RangesKt;
import ni.shikatu.kotlin.text.StringsKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class k3 {
    public static final ExecutorService a = Executors.newSingleThreadExecutor(new ThreadFactory() {
        @Override
        public final Thread newThread(Runnable runnable) {
            return k3.a(runnable);
        }
    });

    public static final Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, "TikTokYou-DashMux");
        thread.setDaemon(true);
        return thread;
    }

    public static final Unit b(u3 u3Var, Throwable th) {
        u3Var.a();
        return Unit.INSTANCE;
    }

    public static void a(DownloadMediaStoreHooks m3Var, File file, long j, String str, final int i, final int i2, final Function1 function1) {
        Throwable th;
        int i3;
        List list = m3Var.a.urlList;
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            th = null;
            i3 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str2 = (String) next;
            if (StringsKt.startsWith$default(str2, "https://", false, 2, (Object) null) || StringsKt.startsWith$default(str2, "http://", false, 2, (Object) null)) {
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                i3++;
                String str3 = (String) it2.next();
                try {
                    function1.invoke(Integer.valueOf(i));
                    try {
                        a(str3, file, m3Var.f, new Function2() {
                            public final Object invoke(Object obj, Object obj2) {
                                return k3.a(function1, i, i2, ((Long) obj).longValue(), ((Long) obj2).longValue());
                            }
                        });
                        if (file.length() <= 0) {
                            throw new IllegalStateException((str + " track is empty").toString());
                        }
                        AtomicLong atomicLong = r4.a;
                        r4.a(Long.valueOf(j), str, Integer.valueOf(i3), Long.valueOf(file.length()));
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        file.delete();
                        AtomicLong atomicLong2 = r4.a;
                        r4.a(Long.valueOf(j), str, Integer.valueOf(i3), th.getClass().getSimpleName());
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            if (th != null) {
                throw th;
            }
            throw new IllegalStateException(d3.a("fbUg56TepZasDiPeW6VaH+QYFB0Lv6wQ8ID74EDK4W35kdwbWpMVbdvuD2ztItku", "TidmkxCSoNu4Fc55", "aes", new StringBuilder().append(str)));
        }
        throw new IllegalStateException(d3.a("u2Ngd0+w1TuZBCIJsiXwb25NAANlGsZKafeDsJ1iW3YHFkqtFr7za7ndnG0Tucs4", "XsJWtEvxPEk9e1HH", "aes", new StringBuilder().append(str)).toString());
    }

    public static final void a(Context context, p4 p4Var, l3 l3Var, fg fgVar, final u3 u3Var, boolean z) {
        File file = new File(context.getCacheDir(), "tiktokyou_dash/session_" + p4Var.a);
        try {
            if (!file.mkdirs() && !file.isDirectory()) {
                throw new IllegalStateException("Cannot create DASH cache directory".toString());
            }
            File file2 = new File(file, "video.track");
            File file3 = new File(file, "audio.track");
            File file4 = new File(file, "result.mp4");
            a(l3Var.a, file2, p4Var.a, "video", 0, 50, new h3(fgVar));
            a(l3Var.b, file3, p4Var.a, "audio", 50, 85, new i3(fgVar));
            fgVar.a(88);
            a(file2, file3, file4);
            fgVar.a(95);
            a(context, p4Var, file4);
            AtomicLong atomicLong = r4.a;
            r4.a(Long.valueOf(p4Var.a), Long.valueOf(file4.length()));
            j3 j3Var = new j3(u3Var);
            fgVar.a(eg.a, j3Var);
        } catch (Throwable th) {
            try {
                g7.a(6, g7.a("DASH download/mux failed", new Object[0]), th);
                AtomicLong atomicLong2 = r4.a;
                r4.a(Long.valueOf(p4Var.a), th.getClass().getSimpleName(), th.getMessage());
                if (z) {
                    Function0 function0 = new Function0() {
                        public final Object invoke() {
                            return k3.a(u3Var, th);
                        }
                    };
                    fgVar.getClass();
                    fgVar.a(eg.c, function0);
                } else {
                    Function0 function02 = new Function0() {
                        public final Object invoke() {
                            return k3.b(u3Var, th);
                        }
                    };
                    fgVar.getClass();
                    fgVar.a(eg.b, function02);
                }
            } finally {
                a(file);
            }
        }
    }

    public static void a(final p4 p4Var, o3 o3Var, final boolean z, final u3 u3Var) {
        final l3 l3Var = o3Var.t;
        if (l3Var == null) {
            new IllegalArgumentException("DASH selection is missing tracks");
            u3Var.a();
            return;
        }
        final Context a2 = Main.getApplicationContext();
        Lazy lazy = fg.f;
        final fg fgVar = new fg(p4Var);
        a.execute(new Runnable() {
            @Override
            public final void run() {
                k3.a(a2, p4Var, l3Var, fgVar, u3Var, z);
            }
        });
    }

    public static final Unit a(u3 u3Var, Throwable th) {
        u3Var.a();
        return Unit.INSTANCE;
    }

    public static final Unit a(Function1 function1, int i, int i2, long j, long j2) {
        if (j2 > 0) {
            int i3 = i2 - i;
            function1.invoke(Integer.valueOf(RangesKt.coerceIn((int) (i3 * (j / j2)), 0, i3) + i));
        }
        return Unit.INSTANCE;
    }

    public static void a(String str, File file, Map map, Function2 function2) {
        URLConnection openConnection = new URL(str).openConnection();
        HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
        httpURLConnection.setInstanceFollowRedirects(true);
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(30000);
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setRequestProperty("Accept", "*/*");
        httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
        kl.a.getClass();
        kl.a(httpURLConnection, str, map);
        try {
            int responseCode = httpURLConnection.getResponseCode();
            if (200 <= responseCode && responseCode < 300) {
                String contentType = httpURLConnection.getContentType();
                if (contentType == null) {
                    contentType = "";
                }
                String lowerCase = contentType.toLowerCase(Locale.ROOT);
                if (!StringsKt.startsWith$default(lowerCase, "text/", false, 2, (Object) null) && !StringsKt.contains$default(lowerCase, "json", false, 2, (Object) null)) {
                    long contentLengthLong = httpURLConnection.getContentLengthLong();
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream(), 131072);
                    try {
                        OutputStream fileOutputStream = new FileOutputStream(file);
                        BufferedOutputStream bufferedOutputStream = fileOutputStream instanceof BufferedOutputStream ? (BufferedOutputStream) fileOutputStream : new BufferedOutputStream(fileOutputStream, 131072);
                        try {
                            byte[] bArr = new byte[131072];
                            long j = 0;
                            while (true) {
                                int read = bufferedInputStream.read(bArr);
                                if (read >= 0) {
                                    bufferedOutputStream.write(bArr, 0, read);
                                    j += read;
                                    function2.invoke(Long.valueOf(j), Long.valueOf(contentLengthLong));
                                } else {
                                    Unit unit = Unit.INSTANCE;
                                    CloseableKt.closeFinally(bufferedOutputStream, (Throwable) null);
                                    CloseableKt.closeFinally(bufferedInputStream, (Throwable) null);
                                    return;
                                }
                            }
                        } finally {
                        }
                    } finally {
                    }
                } else {
                    throw new IllegalStateException(("Unexpected content type: " + lowerCase).toString());
                }
            } else {
                throw new IllegalStateException(("HTTP " + responseCode).toString());
            }
        } finally {
            httpURLConnection.disconnect();
        }
    }

    public static void a(File file, File file2, File file3) {
        MediaMuxer mediaMuxer;
        Unit unit;
        MediaExtractor mediaExtractor = new MediaExtractor();
        MediaExtractor mediaExtractor2 = new MediaExtractor();
        Unit unit2 = null;
        try {
            mediaExtractor.setDataSource(file.getAbsolutePath());
            mediaExtractor2.setDataSource(file2.getAbsolutePath());
            int a2 = a(mediaExtractor, "video/");
            int a3 = a(mediaExtractor2, "audio/");
            if (a2 < 0) {
                throw new IllegalStateException("Downloaded video has no video track".toString());
            }
            if (a3 < 0) {
                throw new IllegalStateException("Downloaded audio has no audio track".toString());
            }
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(a2);
            MediaFormat trackFormat2 = mediaExtractor2.getTrackFormat(a3);
            a(trackFormat, trackFormat2);
            mediaMuxer = new MediaMuxer(file3.getAbsolutePath(), 0);
            try {
                if (trackFormat.containsKey("rotation-degrees")) {
                    mediaMuxer.setOrientationHint(trackFormat.getInteger("rotation-degrees"));
                }
                int addTrack = mediaMuxer.addTrack(trackFormat);
                int addTrack2 = mediaMuxer.addTrack(trackFormat2);
                mediaMuxer.start();
                a(mediaExtractor, a2, mediaMuxer, addTrack, trackFormat);
                a(mediaExtractor2, a3, mediaMuxer, addTrack2, trackFormat2);
                try {
                    Result.Companion companion = Result.Companion;
                    mediaMuxer.stop();
                    ResultCompat.constructor(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    ResultCompat.constructor(ResultKt.createFailure(th));
                }
                try {
                    Result.Companion companion3 = Result.Companion;
                    mediaMuxer.release();
                    ResultCompat.constructor(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    ResultCompat.constructor(ResultKt.createFailure(th2));
                }
                mediaExtractor.release();
                mediaExtractor2.release();
                if (file3.length() <= 0) {
                    throw new IllegalStateException("Muxer produced an empty file".toString());
                }
                mediaExtractor2 = new MediaExtractor();
                try {
                    mediaExtractor2.setDataSource(file3.getAbsolutePath());
                    if (a(mediaExtractor2, "video/") >= 0) {
                        if (a(mediaExtractor2, "audio/") < 0) {
                            throw new IllegalStateException("Muxed file has no audio track".toString());
                        }
                        return;
                    }
                    throw new IllegalStateException("Muxed file has no video track".toString());
                } finally {
                    mediaExtractor2.release();
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    Result.Companion companion5 = Result.Companion;
                    if (mediaMuxer != null) {
                        mediaMuxer.stop();
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    ResultCompat.constructor(unit);
                } catch (Throwable th4) {
                    Result.Companion companion6 = Result.Companion;
                    ResultCompat.constructor(ResultKt.createFailure(th4));
                }
                try {
                    Result.Companion companion7 = Result.Companion;
                    if (mediaMuxer != null) {
                        mediaMuxer.release();
                        unit2 = Unit.INSTANCE;
                    }
                    ResultCompat.constructor(unit2);
                } catch (Throwable th5) {
                    Result.Companion companion8 = Result.Companion;
                    ResultCompat.constructor(ResultKt.createFailure(th5));
                }
                mediaExtractor.release();
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            mediaMuxer = null;
        }
    }

    public static void a(MediaFormat mediaFormat, MediaFormat mediaFormat2) {
        String string = mediaFormat.getString("mime");
        if (string == null) {
            string = "";
        }
        String string2 = mediaFormat2.getString("mime");
        String str = string2 != null ? string2 : "";
        if (!SetsKt.setOf(new String[]{"video/avc", "video/hevc", "video/mp4v-es", "video/av01"}).contains(string)) {
            throw new IllegalStateException(dm.a("bJZTLcKbI9asrGKtAGBMuIAOi0HKoy7o3izvo8CBp33pmlOVypbAtz6Nu9r9ESyV", "zAACs34NkP9dYypR", "aes", new StringBuilder(), string).toString());
        }
        if (!SetsKt.setOf(new String[]{"audio/mp4a-latm", "audio/mpeg", "audio/opus", "audio/vorbis"}).contains(str)) {
            throw new IllegalStateException(dm.a("I0PkLEzpRrDB4973cllPa5r1pYmnyKk3IzJc7IovOwHO7scGyx0nbP1JCZPlC8pQ", "gNQpasyC7juMyTwt", "aes", new StringBuilder(), str).toString());
        }
    }

    public static int a(MediaExtractor mediaExtractor, String str) {
        int trackCount = mediaExtractor.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            String string = mediaExtractor.getTrackFormat(i).getString("mime");
            if (string == null) {
                string = "";
            }
            if (StringsKt.startsWith$default(string, str, false, 2, (Object) null)) {
                return i;
            }
        }
        return -1;
    }

    public static void a(MediaExtractor mediaExtractor, int i, MediaMuxer mediaMuxer, int i2, MediaFormat mediaFormat) {
        mediaExtractor.selectTrack(i);
        mediaExtractor.seekTo(0L, 2);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(RangesKt.coerceAtMost(Math.max(2097152, mediaFormat.containsKey("max-input-size") ? mediaFormat.getInteger("max-input-size") : 2097152), 33554432));
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        do {
            allocateDirect.clear();
            int readSampleData = mediaExtractor.readSampleData(allocateDirect, 0);
            if (readSampleData < 0) {
                break;
            }
            if (readSampleData <= allocateDirect.capacity()) {
                bufferInfo.offset = 0;
                bufferInfo.size = readSampleData;
                bufferInfo.presentationTimeUs = RangesKt.coerceAtLeast(mediaExtractor.getSampleTime(), 0L);
                bufferInfo.flags = mediaExtractor.getSampleFlags();
                mediaMuxer.writeSampleData(i2, allocateDirect, bufferInfo);
            } else {
                throw new IllegalStateException("Media sample exceeds mux buffer".toString());
            }
        } while (mediaExtractor.advance());
        mediaExtractor.unselectTrack(i);
    }

    public static void a(Context context, p4 p4Var, File file) {
        Uri uri;
        ContentResolver contentResolver = context.getContentResolver();
        Object obj = p4Var.c.aid;
        if (obj == null) {
            obj = Long.valueOf(p4Var.a);
        }
        String a2 = d3.a("pWhMjnHXFY9j/SnxWM1sbytnpy1b7sunXZxhqBOPJnE=", "MN1UBDdJJdRYaDxT", "aes", new StringBuilder().append("TikTok_").append(obj));
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", a2);
        contentValues.put("mime_type", "video/mp4");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            contentValues.put("relative_path", w3.a());
            contentValues.put("is_pending", (Integer) 1);
        }
        if (i >= 29) {
            uri = MediaStore.Video.Media.getContentUri("external_primary");
        } else {
            uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        }
        Uri insert = contentResolver.insert(uri, contentValues);
        if (insert != null) {
            try {
                OutputStream openOutputStream = contentResolver.openOutputStream(insert, "w");
                if (openOutputStream != null) {
                    try {
                        InputStream fileInputStream = new FileInputStream(file);
                        BufferedInputStream bufferedInputStream = fileInputStream instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream : new BufferedInputStream(fileInputStream, 131072);
                        try {
                            ByteStreamsKt.copyTo(bufferedInputStream, openOutputStream, 131072);
                            CloseableKt.closeFinally(bufferedInputStream, (Throwable) null);
                            CloseableKt.closeFinally(openOutputStream, (Throwable) null);
                            if (i >= 29) {
                                ContentValues contentValues2 = new ContentValues();
                                contentValues2.put("is_pending", (Integer) 0);
                                Unit unit = Unit.INSTANCE;
                                contentResolver.update(insert, contentValues2, null, null);
                            }
                        } finally {
                        }
                    } finally {
                    }
                } else {
                    throw new IllegalStateException("MediaStore output stream unavailable".toString());
                }
            } catch (Throwable th) {
                contentResolver.delete(insert, null, null);
                throw th;
            }
        } else {
            throw new IllegalStateException("MediaStore insert returned null".toString());
        }
    }

    public static void a(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    a(file2);
                } else {
                    file2.delete();
                }
            }
        }
        file.delete();
    }
}
