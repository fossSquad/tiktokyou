package Z;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.windukk.hook.HookBridge;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Supplier;
import ni.shikatu.kotlin.Lazy;
import ni.shikatu.kotlin.LazyKt;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.ArraysKt;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.jvm.internal.Ref;
import ni.shikatu.kotlin.text.StringsKt;
import java.util.LinkedHashSet;
import java.util.Map;
import ni.shikatu.kotlin.Triple;
import ni.shikatu.kotlin.collections.SetsKt;
import ni.shikatu.kotlin.ranges.RangesKt;
import ni.shikatu.kotlinx.serialization.json.JsonElement;
import ni.shikatu.kotlinx.serialization.json.JsonObject;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class v3 {
    public static final ThreadLocal a = ThreadLocal.withInitial(new Supplier() {
        @Override
        public final Object get() {
            return v3.e();
        }
    });
    public static final Lazy b = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return v3.f();
        }
    });
    public static Class c;
    public static Class d;
    public static Field e;
    public static Field f;
    public static Field g;
    public static Field h;
    public static Field i;
    public static Field j;
    public static Field k;
    public static Field l;

    public static final List a(List list) {
        return list;
    }

    public static void b(final p4 p4Var) {
        ((Handler) b.getValue()).postDelayed(new Runnable() {
            @Override
            public final void run() {
                v3.c(p4Var);
            }
        }, 300000L);
    }

    public static void c() {
        v9 v9Var = s7.a;
        Class<?> cls;
        try {
            cls = Class.forName("com.ss.android.ugc.trill.download.configuration.AwemeVideoDownloadConfiguration", false, v3.class.getClassLoader());
        } catch (ClassNotFoundException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        String str = s7.a.c[0];
        HookBridge.hookAllMethods(cls, str, new v3$before$1());
        g7.a(4, g7.a("Hooked session-scoped AwemeVideo WaterMarkAbility", new Object[0]), null);
    }

    public static final void d() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        try {
            Result.Companion companion = Result.Companion;
            g();
            obj = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Download model mappings unavailable", new Object[0]), th2);
            return;
        }
        try {
            Result.Companion companion3 = Result.Companion;
            b();
            obj2 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th3));
        }
        Throwable th4 = ResultCompat.exceptionOrNull(obj2);
        if (th4 != null) {
            g7.a(6, g7.a("Download factory quality picker unavailable", new Object[0]), th4);
        }
        try {
            Result.Companion companion5 = Result.Companion;
            c();
            obj3 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th5) {
            Result.Companion companion6 = Result.Companion;
            obj3 = ResultCompat.constructor(ResultKt.createFailure(th5));
        }
        Throwable th6 = ResultCompat.exceptionOrNull(obj3);
        if (th6 != null) {
            g7.a(6, g7.a("Session watermark bypass unavailable", new Object[0]), th6);
        }
        try {
            Result.Companion companion7 = Result.Companion;
            a();
            obj4 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th7) {
            Result.Companion companion8 = Result.Companion;
            obj4 = ResultCompat.constructor(ResultKt.createFailure(th7));
        }
        Throwable th8 = ResultCompat.exceptionOrNull(obj4);
        if (th8 != null) {
            g7.a(6, g7.a("Download ability compatibility monitor unavailable", new Object[0]), th8);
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
            g7.a(6, g7.a("Download MediaStore hook unavailable", new Object[0]), th10);
        }
    }

    public static final Boolean e() {
        return Boolean.FALSE;
    }

    public static final Handler f() {
        return new Handler(Looper.getMainLooper());
    }

    public static void g() throws ReflectiveOperationException {
        Object obj;
        e9 e9Var = r8.a;
        Class<?> cls = Class.forName("X.18pZ");
        c = cls;
        e9 e9Var2 = q7.a;
        Class<?> cls2 = Class.forName("com.ss.android.ugc.trill.download.protocol.download.AwemeVideoDownloadAbilityProtocol");
        d = cls2;
        e9 e9Var3 = u8.a;
        Class<?> cls3 = Class.forName("X.14YW");
        e9 e9Var4 = q8.a;
        Class<?> cls4 = Class.forName("X.18vW");
        e9 e9Var5 = r8.a;
        Class cls5 = c;
        if (cls5 == null) {
            cls5 = null;
        }
        Field a2 = e9Var5.a(cls5);
        e = a2;
        e9 e9Var6 = r8.d;
        Class cls6 = c;
        if (cls6 == null) {
            cls6 = null;
        }
        Field a3 = e9Var6.a(cls6);
        f = a3;
        Field a4 = q8.a.a(cls4);
        g = a4;
        Field a5 = u8.a.a(cls3);
        h = a5;
        Field a6 = u8.b.a(cls3);
        i = a6;
        e9 e9Var7 = r8.c;
        Class cls7 = c;
        if (cls7 == null) {
            cls7 = null;
        }
        Field a7 = e9Var7.a(cls7);
        j = a7;
        e9 e9Var8 = r8.b;
        Class cls8 = c;
        if (cls8 == null) {
            cls8 = null;
        }
        Field a8 = e9Var8.a(cls8);
        k = a8;
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor(u8.c.a(cls3));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        l = (Field) (ResultCompat.isFailure(obj) ? null : obj);
    }

// Download quality picker hook body. Opens a session for the download request, collects every known
    // video/audio URL as an o3 choice (official selection, no-watermark/download addresses, misc JSON,
    // bitrate list, play addresses, audio tracks, music), then either picks a >=1080p choice directly or shows
    // the quality dialog (optionally after the async o4 fetch). Returns true when the original call is consumed.
    // The bare StringFog decrypts of debug names ('sessions', 'awemeField', log formats) are dead log leftovers.
    public static boolean a(Object request, final Member member, final Object[] args) throws IllegalAccessException {
        Map sessions = r4.b;
        p4 existing = (p4) sessions.get(request);
        if (existing != null) {
            AtomicBoolean handled = existing.f;
            if (handled != null && handled.get()) {
                return false;
            }
        }
        Object awemeValue = g.get(request);
        Aweme aweme = awemeValue instanceof Aweme ? (Aweme) awemeValue : null;
        if (aweme == null) {
            return false;
        }
        Video video = aweme.getVideo();
        if (video == null) {
            return false;
        }
        Object urlContainer = f.get(request);
        UrlModel selectedUrl = null;
        if (urlContainer != null) {
            Object selected = h.get(urlContainer);
            if (selected instanceof UrlModel) {
                selectedUrl = (UrlModel) selected;
            }
        }
        String scene = null;
        if (urlContainer != null) {
            Field sceneField = l;
            Object sceneValue = sceneField != null ? sceneField.get(urlContainer) : null;
            if (sceneValue instanceof String) {
                scene = (String) sceneValue;
            }
        }
        final p4 session = new p4(r4.a.getAndIncrement(), request, aweme, selectedUrl, scene);
        sessions.put(request, session);
        // log: "session=%d created aweme=%s scene=%s official=%s"
        Long sessionId = Long.valueOf(session.a);
        Object createdAid;
        try {
            String id = aweme.aid;
            if (id == null) {
                id = "unknown";
            }
            createdAid = ResultCompat.constructor(id);
        } catch (Throwable th) {
            createdAid = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(createdAid)) {
            createdAid = "unknown";
        }
        r4.a(new Object[]{sessionId, (String) createdAid, scene, v4.b(selectedUrl)});
        if (!session.f.compareAndSet(false, true)) {
            return false;
        }
        ArrayList candidates = new ArrayList();
        v4 picker = v4.a;
        UrlModel noWatermark = v4.d(video, "getDownloadNoWatermarkAddr");
        boolean sameAsNoWatermark;
        if (selectedUrl == null || noWatermark == null) {
            sameAsNoWatermark = selectedUrl == noWatermark;
        } else {
            sameAsNoWatermark = Intrinsics.areEqual(v4.a(selectedUrl), v4.a(noWatermark));
        }
        o3 official = picker.a(video, selectedUrl, "official.selected", s4.a, sameAsNoWatermark ? dk.a : dk.c, zc.b, 930, (String) null);
        if (official != null) {
            candidates.add(official);
        }
        o3 noWatermarkChoice = picker.a(video, noWatermark, "video.downloadNoWatermarkAddr", s4.b, dk.a, zc.b, 920, (String) null);
        if (noWatermarkChoice != null) {
            candidates.add(noWatermarkChoice);
        }
        o3 downloadChoice = picker.a(video, v4.d(video, "getDownloadAddr"), "video.downloadAddr", s4.c, dk.b, zc.b, 900, (String) null);
        if (downloadChoice != null) {
            candidates.add(downloadChoice);
        }
        o3 newDownloadChoice = picker.a(video, v4.d(video, "getNewDownloadAddr"), "video.newDownloadAddr", s4.d, dk.c, zc.b, 890, (String) null);
        if (newDownloadChoice != null) {
            candidates.add(newDownloadChoice);
        }
        String misc = v4.c(video, "getMiscDownloadAddrs");
        String miscJson = misc != null ? StringsKt.trim(misc).toString() : null;
        if (miscJson == null) {
            miscJson = "";
        }
        List miscChoices;
        if (miscJson.length() == 0) {
            miscChoices = CollectionsKt.emptyList();
        } else {
            Object parsed;
            try {
                JsonElement element = e7.b(miscJson);
                JsonObject object = element instanceof JsonObject ? (JsonObject) element : null;
                List result;
                if (object == null) {
                    result = CollectionsKt.emptyList();
                } else {
                    LinkedHashSet allowedKeys = SetsKt.linkedSetOf(new String[]{"suffix_scene"});
                    if (scene != null) {
                        String trimmed = StringsKt.trim(scene).toString();
                        if (trimmed != null) {
                            String lower = trimmed.toLowerCase(Locale.US);
                            if (lower != null) {
                                if (lower.length() <= 0) {
                                    lower = null;
                                }
                                if (lower != null) {
                                    allowedKeys.add(lower);
                                }
                            }
                        }
                    }
                    ArrayList entries = new ArrayList();
                    if (v4.a(object) && scene == null) {
                        o3 single = picker.a(video, (JsonElement) object, (String) null);
                        if (single != null) {
                            entries.add(single);
                        }
                    } else {
                        for (Map.Entry entry : object.entrySet()) {
                            String key = (String) entry.getKey();
                            JsonElement value = (JsonElement) entry.getValue();
                            if (!allowedKeys.contains(key.toLowerCase(Locale.US))) {
                                // log: "misc key=%s rejected reason=other_scene"
                                r4.a(new Object[]{key});
                                continue;
                            }
                            o3 choice = picker.a(video, value, key);
                            if (choice != null) {
                                entries.add(choice);
                            }
                        }
                    }
                    result = entries;
                }
                parsed = ResultCompat.constructor(result);
            } catch (Throwable th) {
                parsed = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            Throwable failure = ResultCompat.exceptionOrNull(parsed);
            if (failure != null) {
                // log: "misc parse failed=%s"
                r4.a(new Object[]{failure.getClass().getSimpleName()});
            }
            List empty = CollectionsKt.emptyList();
            if (ResultCompat.isFailure(parsed)) {
                parsed = empty;
            }
            miscChoices = (List) parsed;
        }
        CollectionsKt.addAll(candidates, miscChoices);
        CollectionsKt.addAll(candidates, picker.b(video));
        ArrayList playChoices = new ArrayList();
        List playSources = CollectionsKt.listOf(new Triple[]{
                new Triple("getPlayAddrH264", "video.playAddrH264", Integer.valueOf(360)),
                new Triple("getPlayAddr", "video.playAddr", Integer.valueOf(340)),
                new Triple("getH264PlayAddr", "video.h264PlayAddrLegacy", Integer.valueOf(320)),
                new Triple("getPlayAddrBytevc1", "video.playAddrBytevc1", Integer.valueOf(300))});
        Iterator sourceIterator = playSources.iterator();
        while (sourceIterator.hasNext()) {
            Triple source = (Triple) sourceIterator.next();
            String getter = (String) source.component1();
            String identity = (String) source.component2();
            int order = ((Number) source.component3()).intValue();
            o3 choice = picker.a(video, v4.d(video, getter), identity, s4.h, dk.c, zc.c, order, (String) null);
            if (choice != null) {
                playChoices.add(choice);
            }
        }
        CollectionsKt.addAll(candidates, playChoices);
        ArrayList audioChoices = new ArrayList();
        List audioBitrates = (List) se.a(List.class, video, "bitRateAudio");
        String audioIdentity = "video.bitRateAudio";
        if (audioBitrates == null) {
            audioBitrates = CollectionsKt.emptyList();
        }
        Iterator audioIterator = audioBitrates.iterator();
        while (audioIterator.hasNext()) {
            Object meta = se.b(audioIterator.next(), "getAudioMeta");
            if (meta == null) {
                continue;
            }
            UrlModel audioUrl = v4.a(meta);
            if (audioUrl == null) {
                continue;
            }
            int bitrate = (int) RangesKt.coerceAtMost(v4.b(meta, "getBitrate"), 2147483647L);
            o3 choice = v4.a(picker, video, audioUrl, audioIdentity, s4.j, dk.a, zc.d, ci.b, bitrate, 0, 0, 0, v4.c(meta, "getQuality"), v4.c(meta, "getCodecType"), v4.c(meta, "getFormat"), 150, null, null, null, null, 753664);
            if (choice != null) {
                audioChoices.add(choice);
            }
        }
        List playUrls = CollectionsKt.listOf(new UrlModel[]{v4.d(video, "getPlayAddr"), v4.d(video, "getPlayAddrH264"), v4.d(video, "getPlayAddrBytevc1")});
        Iterator playUrlIterator = playUrls.iterator();
        while (playUrlIterator.hasNext()) {
            List bitrates = se.a((Object) playUrlIterator.next(), "getAudioBitrate");
            if (bitrates == null) {
                continue;
            }
            Iterator bitrateIterator = bitrates.iterator();
            while (bitrateIterator.hasNext()) {
                Object meta = se.b(bitrateIterator.next(), "getAudioMeta");
                if (meta == null) {
                    continue;
                }
                UrlModel audioUrl = v4.a(meta);
                if (audioUrl == null) {
                    continue;
                }
                int bitrate = (int) RangesKt.coerceAtMost(v4.b(meta, "getBitrate"), 2147483647L);
                o3 choice = v4.a(picker, video, audioUrl, "video.audioBitrate", s4.j, dk.a, zc.d, ci.b, bitrate, 0, 0, 0, v4.c(meta, "getQuality"), v4.c(meta, "getCodecType"), v4.c(meta, "getFormat"), 100, null, null, null, null, 753664);
                if (choice != null) {
                    audioChoices.add(choice);
                }
            }
        }
        UrlModel musicUrl = v4.d(se.b(aweme, "getMusic"), "getPlayUrl");
        o3 musicChoice = v4.a(picker, video, musicUrl, "aweme.music.playUrl", s4.j, dk.a, zc.d, ci.b, 0, 0, 0, 0, "music", v4.c(musicUrl), null, 20, null, null, null, null, 753664);
        if (musicChoice != null) {
            audioChoices.add(musicChoice);
        }
        CollectionsKt.addAll(candidates, audioChoices);
        CollectionsKt.addAll(candidates, picker.a(video));
        final List choices = picker.a(candidates);
        Object withoutWatermark = se.b(aweme, "getDownloadWithoutWatermark");
        if (withoutWatermark == null) {
            withoutWatermark = se.b(aweme, "isDownloadWithoutWatermark");
        }
        // log: "aweme=%s scene=%s without_watermark=%s choices=%d"
        Object finalAid;
        try {
            finalAid = ResultCompat.constructor(aweme.aid);
        } catch (Throwable th) {
            finalAid = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(finalAid)) {
            finalAid = null;
        }
        r4.a(new Object[]{finalAid, scene, withoutWatermark, Integer.valueOf(choices.size())});
        v4.a("final", choices);
        if (!choices.isEmpty()) {
            Iterator choiceIterator = choices.iterator();
            while (choiceIterator.hasNext()) {
                o3 choice = (o3) choiceIterator.next();
                if (!choice.b() && choice.l >= 1080) {
                    a(session, choices, member, args);
                    return true;
                }
            }
        }
        if (!y5.a().z) {
            a(session, aweme, video, choices, member, args);
            return true;
        }
        o4.a(aweme, video, new Function1() {
            public final Object invoke(Object obj) {
                return v3.a(choices, session, member, args, (List) obj);
            }
        });
        return true;
    }

    public static void b() {
        v9 v9Var = p8.a;
        Class<?> cls;
        try {
            cls = Class.forName("X.1QZ7");
        } catch (ClassNotFoundException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        String str = p8.a.c[0];
        HookBridge.hookAllMethods(cls, str, new v3$before$2());
        g7.a(4, g7.a("Hooked download factory quality picker (session scoped)", new Object[0]), null);
    }

    public static final void c(p4 p4Var) {
        r4.a(p4Var);
    }

    public static boolean a(p4 p4Var, o3 o3Var) throws IllegalAccessException {
        String str;
        Object obj;
        String str2;
        String str3;
        String str4;
        UrlModel urlModel = o3Var.a;
        List list = urlModel.urlList;
        if (list == null || list.isEmpty()) {
            return false;
        }
        Object obj2 = p4Var.b;
        Field field = f;
        String str5 = null;
        if (field == null) {
            field = null;
        }
        Object obj3 = field.get(obj2);
        if (obj3 == null) {
            return false;
        }
        String str6 = urlModel.uri;
        String str7 = urlModel.urlKey;
        List list2 = urlModel.urlList;
        String[] strArr = {str6, str7, list2 != null ? (String) CollectionsKt.firstOrNull(list2) : null};
        int i2 = 0;
        while (true) {
            if (i2 < 3) {
                str = strArr[i2];
                if (str != null && !StringsKt.isBlank(str) && !StringsKt.equals(str, "null", true)) {
                    break;
                }
                i2++;
            } else {
                str = null;
                break;
            }
        }
        if (str == null) {
            str2 = null;
        } else {
            try {
                Result.Companion companion = Result.Companion;
                v9 v9Var = s8.a;
                Object invoke = s8.a.a(Class.forName("X.0D7D", false, v3.class.getClassLoader()), String.class).invoke(null, str);
                String str8 = invoke instanceof String ? (String) invoke : null;
                if (str8 == null || StringsKt.isBlank(str8)) {
                    str8 = null;
                }
                obj = ResultCompat.constructor(str8);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            if (ResultCompat.isFailure(obj)) {
                obj = null;
            }
            str2 = (String) obj;
            if (str2 == null) {
                str2 = a(str);
            }
        }
        if (str2 == null) {
            return false;
        }
        Field field2 = h;
        if (field2 == null) {
            field2 = null;
        }
        field2.set(obj3, urlModel);
        Field field3 = i;
        if (field3 == null) {
            field3 = null;
        }
        field3.set(obj3, str2);
        Field field4 = j;
        if (field4 == null) {
            field4 = null;
        }
        field4.set(obj2, str2);
        if (o3Var.b()) {
            Field field5 = k;
            if (field5 == null) {
                field5 = null;
            }
            field5.set(obj2, o3Var.a());
        }
        AtomicLong atomicLong = r4.a;
        p4Var.g = o3Var;
        p4Var.h = str2;
        ConcurrentHashMap concurrentHashMap = r4.d;
        long j2 = p4Var.a;
        boolean b2 = o3Var.b();
        o3 o3Var2 = o3Var.b() ? o3Var : null;
        String a2 = o3Var2 != null ? o3Var2.a() : null;
        o3 o3Var3 = o3Var.b() ? o3Var : null;
        if (o3Var3 != null) {
            str5 = (Intrinsics.areEqual(o3Var3.a(), ".mp3") ? "audio/mpeg" : "audio/mp4");
        }
        concurrentHashMap.put(str2, new q4(j2, str2, b2, a2, str5));
        r4.a(Long.valueOf(p4Var.a), o3Var.b, o3Var.d, o3Var.e, o3Var.f, str2);
        UrlModel urlModel2 = p4Var.d;
        UrlModel urlModel3 = o3Var.a;
        if (urlModel3 != null && urlModel2 != null) {
            Intrinsics.areEqual(v4.a(urlModel3), v4.a(urlModel2));
        }
        v4.b(o3Var.a);
        return true;
    }

    public static void a(p4 p4Var, o3 o3Var, List list, Member member, Object[] objArr) {
        Object obj = null;
        if (o3Var.c == s4.g) {
            AtomicLong atomicLong = r4.a;
            r4.a(Long.valueOf(p4Var.a), o3Var.b);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                o3 o3Var2 = (o3) next;
                if (o3Var2.c != s4.g && !o3Var2.c() && !o3Var2.b()) {
                    obj = next;
                    break;
                }
            }
            o3 o3Var3 = (o3) obj;
            ExecutorService executorService = ie.a;
            ie.a(p4Var, o3Var, o3Var3 != null, new t3(o3Var3, p4Var, member, objArr));
            return;
        }
        if (o3Var.c()) {
            AtomicLong atomicLong2 = r4.a;
            r4.a(Long.valueOf(p4Var.a));
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                o3 o3Var4 = (o3) next2;
                if (o3Var4.c != s4.g && !o3Var4.c() && !o3Var4.b()) {
                    obj = next2;
                    break;
                }
            }
            o3 o3Var5 = (o3) obj;
            ExecutorService executorService2 = k3.a;
            k3.a(p4Var, o3Var, o3Var5 != null, new u3(o3Var5, p4Var, member, objArr));
            return;
        }
        a(o3Var, p4Var, member, objArr);
    }

    public static final Unit a(List list, p4 p4Var, Member member, Object[] objArr, List list2) {
        List[] listArr = {list, list2};
        v4 v4Var = v4.a;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 2; i2++) {
            CollectionsKt.addAll(arrayList, listArr[i2]);
        }
        List a2 = v4Var.a(arrayList);
        v4.a("merged", a2);
        a(p4Var, a2, member, objArr);
        return Unit.INSTANCE;
    }

    public static void a(p4 p4Var, final List list, Member member, Object[] objArr) {
        if (list.isEmpty()) {
            AtomicLong atomicLong = r4.a;
            r4.a(Long.valueOf(p4Var.a));
            a((o3) null, p4Var, member, objArr);
            return;
        }
        if (y5.a().z) {
            a(p4Var, (o3) CollectionsKt.first(list), list, member, objArr);
            return;
        }
        m4 m4Var = m4.a;
        Context a2 = a(p4Var);
        p3 p3Var = new p3(new AtomicBoolean(false), p4Var, new Function0() {
            public final Object invoke() {
                return v3.a(list);
            }
        }, member, objArr);
        m4Var.a(a2, new i4(list), p3Var);
    }

    public static void a(p4 p4Var, final Aweme aweme, final Video video, final List list, Member member, Object[] objArr) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = list;
        p3 p3Var = new p3(new AtomicBoolean(false), p4Var, new Function0() {
            public final Object invoke() {
                return v3.a(objectRef);
            }
        }, member, objArr);
        m4 m4Var = m4.a;
        Context a2 = a(p4Var);
        g4 g4Var = new g4() {
            @Override
            public final void a(f4 f4Var) {
                v3.a(aweme, video, objectRef, list, f4Var);
            }
        };
        m4Var.a(a2, new h4(g4Var), p3Var);
    }

    public static final List a(Ref.ObjectRef objectRef) {
        return (List) objectRef.element;
    }

    public static final void a(Aweme aweme, Video video, final Ref.ObjectRef objectRef, final List list, final f4 f4Var) {
        o4 o4Var = o4.a;
        Function1 function1 = new Function1() {
            public final Object invoke(Object obj) {
                return v3.a(objectRef, list, f4Var, (List) obj);
            }
        };
        o4Var.getClass();
        o4.a(aweme, video, function1);
    }

    public static final Unit a(Ref.ObjectRef objectRef, List list, f4 f4Var, List list2) {
        List[] listArr = {list, list2};
        v4 v4Var = v4.a;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 2; i2++) {
            CollectionsKt.addAll(arrayList, listArr[i2]);
        }
        List a2 = v4Var.a(arrayList);
        v4.a("merged", a2);
        objectRef.element = a2;
        f4Var.a(a2);
        return Unit.INSTANCE;
    }

    public static Context a(p4 p4Var) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Field field = e;
            if (field == null) {
                field = null;
            }
            Object obj2 = field.get(p4Var.b);
            obj = ResultCompat.constructor(obj2 instanceof Context ? (Context) obj2 : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        return (Context) (ResultCompat.isFailure(obj) ? null : obj);
    }

    public static void a(o3 o3Var, p4 p4Var, final Member member, final Object[] objArr) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            if (o3Var != null && !a(p4Var, o3Var)) {
                g7.a(4, g7.a("Download selection rejected; restoring official flow", new Object[0]), null);
            }
            AtomicLong atomicLong = r4.a;
            obj = ResultCompat.constructor(r4.a(p4Var, new Function0() {
                public final Object invoke() {
                    return v3.a(member, objArr);
                }
            }));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Selected download start failed", new Object[0]), th2);
            r4.a(p4Var);
        }
        if (ResultCompat.isSuccess(obj)) {
            b(p4Var);
        }
    }

    public static final Object a(Member member, Object[] objArr) {
        ThreadLocal threadLocal = a;
        threadLocal.set(Boolean.TRUE);
        try {
            Object invokeOriginalMethod = HookBridge.invokeOriginalMethod(member, (Object) null, Arrays.copyOf(objArr, objArr.length));
            threadLocal.remove();
            return invokeOriginalMethod;
        } catch (Throwable th) {
            a.remove();
            throw SneakyThrow.sneakyThrow(th);
        }
    }

    public static void a() {
        e9 e9Var = o8.a;
        Class<?> cls;
        try {
            cls = Class.forName("X.1QZB");
        } catch (ClassNotFoundException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        Field a2;
        try {
            a2 = o8.a.a(cls);
        } catch (NoSuchFieldException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        e9 e9Var2 = q7.a;
        Class cls2 = d;
        if (cls2 == null) {
            cls2 = null;
        }
        Field a3;
        try {
            a3 = e9Var2.a(cls2);
        } catch (NoSuchFieldException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        String str = o8.b.c[0];
        HookBridge.hookAllMethods(cls, str, new v3$before$3(a2, a3));
    }

    public static String a(String str) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            Charset charset = StandardCharsets.UTF_8;
            byte[] bytes = str.getBytes(charset);
            byte[] digest = messageDigest.digest(bytes);
            obj = ResultCompat.constructor(ArraysKt.joinToString$default(digest, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() {
                public final Object invoke(Object obj2) {
                    return v3.a(((Byte) obj2).byteValue());
                }
            }, 30, (Object) null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(obj)) {
            obj = null;
        }
        return (String) obj;
    }

    public static final CharSequence a(byte b2) {
        String format = String.format(Locale.US, "%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b2 & 255)}, 1));
        return format;
    }
}
