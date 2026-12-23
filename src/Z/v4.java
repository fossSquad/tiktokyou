package Z;

import android.net.Uri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.windukk.mod.hooks.download.DownloadMediaStoreHooks;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import ni.shikatu.kotlin.NoWhenBranchMatchedException;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Triple;
import ni.shikatu.kotlin.collections.ArraysKt;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.collections.MapsKt;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.functions.Function2;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.jvm.internal.PropertyReference1Impl;
import ni.shikatu.kotlin.jvm.internal.StringCompanionObject;
import ni.shikatu.kotlin.ranges.RangesKt;
import ni.shikatu.kotlin.sequences.SequencesKt;
import ni.shikatu.kotlin.text.StringsKt;
import ni.shikatu.kotlinx.serialization.json.JsonArray;
import ni.shikatu.kotlinx.serialization.json.JsonElement;
import ni.shikatu.kotlinx.serialization.json.JsonElementKt;
import ni.shikatu.kotlinx.serialization.json.JsonNull;
import ni.shikatu.kotlinx.serialization.json.JsonObject;
import ni.shikatu.kotlinx.serialization.json.JsonPrimitive;
import java.util.Map;
import ni.shikatu.kotlin.Pair;
import ni.shikatu.kotlin.TuplesKt;

public final class v4 {
    public static final v4 a = new v4();

    public static final String a(o3 o3Var) {
        int i;
        int i2;
        String a2;
        ArrayList arrayList = new ArrayList();
        int i3 = o3Var.h;
        if (i3 > 0) {
            if (i3 >= 1000000) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                a2 = String.format(Locale.US, "%.1f Mbps", Arrays.copyOf(new Object[]{Float.valueOf(i3 / 1000000.0f)}, 1));
            } else {
                a2 = new StringBuilder().append(Math.max(1, i3 / 1000)).append(" Kbps").toString();
            }
            arrayList.add(a2);
        }
        long j = o3Var.g;
        if (j > 0) {
            arrayList.add(a(j));
        }
        if (!o3Var.b() && (i = o3Var.j) > 0 && (i2 = o3Var.k) > 0) {
            arrayList.add(i + "×" + i2);
        }
        if (o3Var.c()) {
            arrayList.add("video + audio");
        }
        String joinToString$default = CollectionsKt.joinToString$default(arrayList, " • ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        return joinToString$default.length() == 0 ? o3Var.b : joinToString$default;
    }

    public static final String b(UrlModel urlModel) {
        Object obj;
        if (urlModel == null) {
            return "null";
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor(urlModel.urlList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(obj)) {
            obj = null;
        }
        List list = (List) obj;
        String str = urlModel.urlKey;
        return new StringBuilder().append("key=").append(str).append(",uri=").append(urlModel.uri).append(",urls=").append(list != null ? list.size() : 0).toString();
    }

    public static final String c(o3 o3Var) {
        return a(o3Var.a);
    }

    public static final ArrayList d(o3 o3Var) {
        List list = o3Var.a.urlList;
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = (String) obj;
            if (StringsKt.startsWith$default(str, "https://", false, 2, (Object) null) || StringsKt.startsWith$default(str, "http://", false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static UrlModel e(Object obj, String str) {
        JsonObject jsonObject;
        UrlModel b;
        JsonArray a2 = e7.a(obj);
        if (a2 == null) {
            return null;
        }
        if (a2 instanceof JsonObject) {
            jsonObject = (JsonObject) a2;
        } else {
            if (a2 instanceof JsonArray) {
                List createListBuilder = CollectionsKt.createListBuilder();
                a((JsonElement) a2, createListBuilder);
                return b(CollectionsKt.build(createListBuilder), str);
            }
            jsonObject = null;
        }
        if (jsonObject == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = CollectionsKt.listOf(new String[]{"main_url", "backup_url", "backup_url_1", "backup_url_2", "backup_url_3", "fallback_url", "url", "download_url", "play_url"}).iterator();
        while (it.hasNext()) {
            a((JsonElement) jsonObject.get((String) it.next()), arrayList);
        }
        Iterator it2 = CollectionsKt.listOf(new String[]{"url_list", "url_list_dash", "backup_url_list"}).iterator();
        while (it2.hasNext()) {
            a((JsonElement) jsonObject.get((String) it2.next()), arrayList);
        }
        Iterator it3 = CollectionsKt.listOf(new String[]{"play_addr", "download_addr", "url_model"}).iterator();
        while (it3.hasNext()) {
            a((JsonElement) jsonObject.get((String) it3.next()), arrayList);
        }
        if (arrayList.isEmpty() || (b = b((List) arrayList, b(c(jsonObject, "url_key"), c(jsonObject, "uri"), c(jsonObject, "file_id"), str))) == null) {
            return null;
        }
        b.uri = b(c(jsonObject, "uri"), c(jsonObject, "file_id"), str);
        b.size = a(b(jsonObject, "data_size"), b(jsonObject, "size"), b(jsonObject, "file_size"));
        b.width = a(a(jsonObject, "width"), a(jsonObject, "vwidth"), a(jsonObject, "video_width"));
        b.height = a(a(jsonObject, "height"), a(jsonObject, "vheight"), a(jsonObject, "video_height"));
        return b;
    }

    public static int f(UrlModel urlModel) {
        return a(urlModel, "getWidth");
    }

    public final ArrayList c(Video video) {
        Video video2 = video;
        String str = "aes";
        boolean z = true;
        int i = 3;
        List<Triple> listOf = CollectionsKt.listOf(new Triple[]{new Triple(video2, "getRawBitRate", "video.rawBitRate"), new Triple(video2, "getBitRate", "video.bitRate"), new Triple(d(video2, "getPlayAddr"), "getRawBitRate", "playAddr.rawBitRate"), new Triple(d(video2, "getPlayAddr"), "getBitRate", "playAddr.bitRate"), new Triple(d(video2, "getPlayAddrH264"), "getRawBitRate", "playAddrH264.rawBitRate"), new Triple(d(video2, "getPlayAddrBytevc1"), "getRawBitRate", "playAddrBytevc1.rawBitRate"), new Triple(d(video2, "getProperPlayAddr"), "getRawBitRate", "properPlayAddr.rawBitRate"), new Triple(d(video2, "getPlayAddr3DFallback"), "getRawBitRate", "playAddr3DFallback.rawBitRate"), new Triple(d(video2, "getUIAlikeDownloadAddr"), "getRawBitRate", "uiAlikeDownloadAddr.rawBitRate")});
        ArrayList arrayList = new ArrayList();
        Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        for (Triple triple : listOf) {
            Serializable serializable = (Serializable) triple.component1();
            String str2 = (String) triple.component2();
            String str3 = (String) triple.component3();
            List a2 = se.a(serializable, str2);
            if (a2 != null) {
                AtomicLong atomicLong = r4.a;
                r4.a(str3, Integer.valueOf(a2.size()));
                for (Object obj : a2) {
                    if (obj == null) {
                        video2 = video;
                        z = z;
                    } else if (newSetFromMap.add(obj)) {
                        Object b = se.b(obj, "isDash");
                        Boolean bool = b instanceof Boolean ? (Boolean) b : null;
                        boolean booleanValue = bool != null ? bool.booleanValue() : false;
                        UrlModel d = d(obj, "getPlayAddr");
                        if (d != null) {
                            String c = c(obj, "getGearName");
                            if (booleanValue) {
                                a(str3 + "[" + c + "]", d, "dash_deferred");
                            } else {
                                int a3 = a(obj, "getBitRate");
                                int a4 = a(obj, "getQualityType");
                                int a5 = a(a(obj, "getVideoWidth"), f(d));
                                boolean z2 = z;
                                int a6 = a(a(obj, "getVideoHeight"), e(d));
                                String str4 = str3 + "[" + c + "]";
                                ArrayList arrayList2 = arrayList;
                                s4 s4Var = s4.f;
                                String str5 = d.urlKey;
                                String str6 = d.uri;
                                String[] strArr = new String[i];
                                strArr[0] = c;
                                strArr[z2 ? 1 : 0] = str5;
                                strArr[2] = str6;
                                dk a7 = a(strArr);
                                zc zcVar = zc.c;
                                String str7 = str3;
                                ci ciVar = ci.a;
                                String c2 = c(obj, "getCodecType");
                                if (c2 == null && (c2 = c(obj, "getEncodedType")) == null) {
                                    c2 = c(d);
                                }
                                String str8 = str;
                                Set set = newSetFromMap;
                                o3 a8 = a(this, video2, d, str4, s4Var, a7, zcVar, ciVar, a3, a4, a5, a6, c, c2, c(obj, "getFormat"), 700, null, null, null, null, 1015808);
                                if (a8 == null) {
                                    video2 = video;
                                    arrayList = arrayList2;
                                    z = z2 ? 1 : 0;
                                    newSetFromMap = set;
                                    str3 = str7;
                                    str = str8;
                                    i = 3;
                                } else {
                                    if (!a8.d()) {
                                        arrayList2.add(a8);
                                    }
                                    video2 = video;
                                    arrayList = arrayList2;
                                    z = z2 ? 1 : 0;
                                    newSetFromMap = set;
                                    str3 = str7;
                                    str = str8;
                                    i = 3;
                                }
                            }
                        }
                    }
                }
                video2 = video;
                z = z;
            }
        }
        return arrayList;
    }

    public static String c(UrlModel urlModel) {
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append(urlModel != null ? urlModel.urlKey : null).append(' ').append(urlModel != null ? urlModel.uri : null);
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor(urlModel != null ? urlModel.urlList : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(obj)) {
            obj = null;
        }
        List list = (List) obj;
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        Iterator it = CollectionsKt.take(list, 2).iterator();
        while (it.hasNext()) {
            sb.append(' ').append((String) it.next());
        }
        String lowerCase = sb.toString().toLowerCase(Locale.US);
        if (StringsKt.contains$default(lowerCase, "bytevc2", false, 2, (Object) null)) {
            return "bytevc2";
        }
        if (!StringsKt.contains$default(lowerCase, "h264", false, 2, (Object) null) && !StringsKt.contains$default(lowerCase, "avc", false, 2, (Object) null)) {
            if (!StringsKt.contains$default(lowerCase, "bytevc1", false, 2, (Object) null) && !StringsKt.contains$default(lowerCase, "h265", false, 2, (Object) null) && !StringsKt.contains$default(lowerCase, "hevc", false, 2, (Object) null)) {
                if (!StringsKt.contains$default(lowerCase, "aac", false, 2, (Object) null) && !StringsKt.contains$default(lowerCase, "m4a", false, 2, (Object) null)) {
                    if (StringsKt.contains$default(lowerCase, "mp3", false, 2, (Object) null)) {
                        return "mp3";
                    }
                    return null;
                }
                return "aac";
            }
            return "hevc";
        }
        return "avc";
    }

    public final o3 a(Video video, JsonElement jsonElement, String str) {
        dk a2;
        UrlModel e = e(jsonElement, str);
        if (e == null) {
            return null;
        }
        if (StringsKt.equals(str, "suffix_scene", true)) {
            a2 = dk.b;
        } else {
            a2 = a(str, e.urlKey, e.uri);
        }
        return a(video, e, new StringBuilder().append("video.miscDownloadAddrs[").append(str).append("]").toString(), s4.e, a2, zc.b, 860, str);
    }

    public final ArrayList b(Video video) {
        ArrayList arrayList = new ArrayList();
        for (Triple triple : CollectionsKt.listOf(new Triple[]{new Triple("getPlayAddrH264", "video.playAddrH264", 360), new Triple("getPlayAddr", "video.playAddr", 340), new Triple("getH264PlayAddr", "video.h264PlayAddrLegacy", 320), new Triple("getPlayAddrBytevc1", "video.playAddrBytevc1", 300)})) {
            Video video2 = video;
            o3 a2 = a(video2, d(video, (String) triple.component1()), (String) triple.component2(), s4.h, dk.c, zc.c, ((Number) triple.component3()).intValue(), null);
            if (a2 == null) {
                video = video2;
            } else {
                arrayList.add(a2);
                video = video2;
            }
        }
        return arrayList;
    }

    public final ArrayList a(Aweme aweme, Video video) {
        long j;
        UrlModel a2;
        UrlModel a3;
        Video video2 = video;
        ArrayList arrayList = new ArrayList();
        String str = "aes";
        List list = (List) se.a(List.class, video2, "bitRateAudio");
        String decrypt = "video.bitRateAudio";
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        Iterator it = list.iterator();
        while (true) {
            j = 2147483647L;
            if (!it.hasNext()) {
                break;
            }
            Object b = se.b(it.next(), "getAudioMeta");
            if (b != null && (a3 = a(b)) != null) {
                int coerceAtMost = (int) RangesKt.coerceAtMost(b(b, "getBitrate"), 2147483647L);
                s4 s4Var = s4.j;
                dk dkVar = dk.a;
                zc zcVar = zc.d;
                ci ciVar = ci.b;
                String c = c(b, "getQuality");
                String c2 = c(b, "getCodecType");
                String c3 = c(b, "getFormat");
                String str2 = str;
                ArrayList arrayList2 = arrayList;
                o3 a4 = a(this, video2, a3, decrypt, s4Var, dkVar, zcVar, ciVar, coerceAtMost, 0, 0, 0, c, c2, c3, 150, null, null, null, null, 753664);
                if (a4 == null) {
                    arrayList = arrayList2;
                    str = str2;
                } else {
                    arrayList2.add(a4);
                    arrayList = arrayList2;
                    str = str2;
                }
            }
        }
        ArrayList arrayList3 = arrayList;
        String str3 = str;
        Iterator it2 = CollectionsKt.listOf(new UrlModel[]{d(video2, "getPlayAddr"), d(video2, "getPlayAddrH264"), d(video2, "getPlayAddrBytevc1")}).iterator();
        while (it2.hasNext()) {
            List a5 = se.a((UrlModel) it2.next(), "getAudioBitrate");
            if (a5 != null) {
                Iterator it3 = a5.iterator();
                while (it3.hasNext()) {
                    Object b2 = se.b(it3.next(), "getAudioMeta");
                    if (b2 != null && (a2 = a(b2)) != null) {
                        String str4 = str3;
                        o3 a6 = a(this, video2, a2, "video.audioBitrate", s4.j, dk.a, zc.d, ci.b, (int) RangesKt.coerceAtMost(b(b2, "getBitrate"), j), 0, 0, 0, c(b2, "getQuality"), c(b2, "getCodecType"), c(b2, "getFormat"), 100, null, null, null, null, 753664);
                        if (a6 == null) {
                            video2 = video;
                            j = 2147483647L;
                            str3 = str4;
                        } else {
                            arrayList3.add(a6);
                            video2 = video;
                            j = 2147483647L;
                            str3 = str4;
                        }
                    }
                }
                video2 = video;
            }
        }
        String str5 = str3;
        if (aweme != null) {
            UrlModel d = d(se.b(aweme, "getMusic"), "getPlayUrl");
            o3 a7 = a(this, video, d, "aweme.music.playUrl", s4.j, dk.a, zc.d, ci.b, 0, 0, 0, 0, "music", c(d), null, 20, null, null, null, null, 753664);
            if (a7 != null) {
                arrayList3.add(a7);
            }
        }
        return arrayList3;
    }

    public static final boolean b(o3 o3Var) {
        return !o3Var.b() && o3Var.d();
    }

    public static final int b(o3 o3Var, o3 o3Var2) {
        return a(o3Var2, o3Var);
    }

    public static final int b(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    public static long b(Object obj, String str) {
        Object b = se.b(obj, str);
        Number number = b instanceof Number ? (Number) b : null;
        if (number != null) {
            return number.longValue();
        }
        return 0L;
    }

    public static long b(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get(str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return 0L;
        }
        Long longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive);
        if (longOrNull != null) {
            return longOrNull.longValue();
        }
        Double doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive);
        Long valueOf = doubleOrNull != null ? Long.valueOf((long) doubleOrNull.doubleValue()) : null;
        if (valueOf != null) {
            return valueOf.longValue();
        }
        return 0L;
    }

    public static UrlModel b(List list, String str) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (a((String) obj)) {
                arrayList.add(obj);
            }
        }
        List distinct = CollectionsKt.distinct(arrayList);
        if (distinct.isEmpty()) {
            return null;
        }
        UrlModel urlModel = new UrlModel();
        urlModel.urlList = new ArrayList(distinct);
        urlModel.uri = str;
        urlModel.urlKey = str;
        return urlModel;
    }

    public static String c(Object obj, String str) {
        Object b = se.b(obj, str);
        String str2 = b instanceof String ? (String) b : null;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return null;
        }
        return str2;
    }

    public static String c(JsonObject jsonObject, String str) {
        JsonPrimitive jsonPrimitive = (JsonElement) jsonObject.get(str);
        if (jsonPrimitive == null || Intrinsics.areEqual(jsonPrimitive, JsonNull.INSTANCE)) {
            return null;
        }
        return jsonPrimitive instanceof JsonPrimitive ? JsonElementKt.getContentOrNull(jsonPrimitive) : jsonPrimitive.toString();
    }

    // DASH choices: parses every video-model JSON (video.videoModelStr/Map/Object and the play addresses'
    // dashVideoModelStr/Map) for dynamic_video_list/dynamic_audio_list, pairing each video track with the audio
    // track of the same file id (or the highest-bitrate one); then adds the isDash raw bitrates of the play
    // addresses with their audio bitrate tracks. Each video choice carries its audio in an l3.
    public final ArrayList a(Video video) {
        ArrayList result = new ArrayList();
        LinkedHashSet modelJsons = new LinkedHashSet();
        a(modelJsons, se.b(video, "getVideoModelStr"), "video.videoModelStr");
        a(modelJsons, se.b(video, "getVideoModelMap"), "video.videoModelMap");
        a(modelJsons, se.b(video, "getVideoModelObject"), "video.videoModelObject");
        List playAddrs = CollectionsKt.listOf(new Pair[]{
                TuplesKt.to("playAddr", d(video, "getPlayAddr")),
                TuplesKt.to("playAddrH264", d(video, "getPlayAddrH264")),
                TuplesKt.to("playAddrBytevc1", d(video, "getPlayAddrBytevc1")),
                TuplesKt.to("properPlayAddr", d(video, "getProperPlayAddr")),
                TuplesKt.to("playAddr3DFallback", d(video, "getPlayAddr3DFallback"))});
        Iterator addrIterator = playAddrs.iterator();
        while (addrIterator.hasNext()) {
            Pair pair = (Pair) addrIterator.next();
            String name = (String) pair.component1();
            UrlModel addr = (UrlModel) pair.component2();
            a(modelJsons, se.b(addr, "getDashVideoModelStr"), new StringBuilder().append(name).append(".dashVideoModelStr").toString());
            a(modelJsons, se.b(addr, "getDashVideoModelMap"), new StringBuilder().append(name).append(".dashVideoModelMap").toString());
        }
        // log: "dash model inventory count=%d hasDash=%s hasVideoModel=%s objectClass=%s"
        Integer inventoryCount = Integer.valueOf(modelJsons.size());
        Object hasDash = se.b(video, "hasDashBitrate");
        Object hasVideoModel = se.b(video, "hasVideoModel");
        Object modelObject = se.b(video, "getVideoModelObject");
        r4.a(new Object[]{inventoryCount, hasDash, hasVideoModel, modelObject != null ? modelObject.getClass().getName() : null});
        Iterator jsonIterator = modelJsons.iterator();
        while (jsonIterator.hasNext()) {
            String json = (String) jsonIterator.next();
            Object parsed;
            try {
                JsonElement element = e7.b(json);
                JsonObject root = element instanceof JsonObject ? (JsonObject) element : null;
                List choices;
                if (root == null) {
                    choices = CollectionsKt.emptyList();
                } else {
                    Object dynamicVideo = root.get("dynamic_video");
                    JsonObject container = dynamicVideo instanceof JsonObject ? (JsonObject) dynamicVideo : null;
                    if (container == null) {
                        container = root;
                    }
                    Object videoListValue = container.get("dynamic_video_list");
                    JsonArray videoList = videoListValue instanceof JsonArray ? (JsonArray) videoListValue : null;
                    if (videoList == null) {
                        // log: "dash model skipped reason=no_dynamic_video_list keys=%s"
                        r4.a(new Object[]{CollectionsKt.take(root.keySet(), 12)});
                        choices = CollectionsKt.emptyList();
                    } else {
                        Object audioListValue = container.get("dynamic_audio_list");
                        JsonArray audioList = audioListValue instanceof JsonArray ? (JsonArray) audioListValue : null;
                        if (audioList == null) {
                            audioList = new JsonArray(CollectionsKt.emptyList());
                        }
                        // log: "dash model parsed videos=%d audios=%d"
                        r4.a(new Object[]{Integer.valueOf(videoList.size()), Integer.valueOf(audioList.size())});
                        ArrayList audioTracks = new ArrayList();
                        Iterator audioIterator = audioList.iterator();
                        while (audioIterator.hasNext()) {
                            JsonElement audioElement = (JsonElement) audioIterator.next();
                            DownloadMediaStoreHooks track = a(audioElement instanceof JsonObject ? (JsonObject) audioElement : null, true);
                            if (track != null) {
                                audioTracks.add(track);
                            }
                        }
                        ArrayList modelChoices = new ArrayList();
                        int audioCount = audioTracks.size();
                        for (int i = 0; i < audioCount; i++) {
                            DownloadMediaStoreHooks track = (DownloadMediaStoreHooks) audioTracks.get(i);
                            o3 audioChoice = a(this, video, track.a, "video.videoModel.audio", s4.j, dk.a, zc.d, ci.b, track.e, 0, 0, 0, "video_audio", track.c, track.d, 140, null, null, null, null, 753664);
                            if (audioChoice != null) {
                                modelChoices.add(audioChoice);
                            }
                        }
                        Iterator videoIterator = videoList.iterator();
                        while (videoIterator.hasNext()) {
                            JsonElement videoElement = (JsonElement) videoIterator.next();
                            JsonObject videoJson = videoElement instanceof JsonObject ? (JsonObject) videoElement : null;
                            if (videoJson == null) {
                                continue;
                            }
                            DownloadMediaStoreHooks videoTrack = a(videoJson, false);
                            if (videoTrack == null) {
                                continue;
                            }
                            String audioFileId = c(videoJson, "audio_file_id");
                            if (audioFileId == null || StringsKt.isBlank(audioFileId)) {
                                audioFileId = null;
                            }
                            DownloadMediaStoreHooks matchedAudio = null;
                            int trackCount = audioTracks.size();
                            for (int i = 0; i < trackCount; i++) {
                                DownloadMediaStoreHooks candidate = (DownloadMediaStoreHooks) audioTracks.get(i);
                                if (audioFileId != null && Intrinsics.areEqual(candidate.b, audioFileId)) {
                                    matchedAudio = candidate;
                                    break;
                                }
                            }
                            if (matchedAudio == null) {
                                Iterator bestIterator = audioTracks.iterator();
                                if (bestIterator.hasNext()) {
                                    Object best = bestIterator.next();
                                    if (bestIterator.hasNext()) {
                                        int bestBitrate = ((DownloadMediaStoreHooks) best).e;
                                        do {
                                            Object next = bestIterator.next();
                                            int bitrate = ((DownloadMediaStoreHooks) next).e;
                                            if (bestBitrate < bitrate) {
                                                best = next;
                                                bestBitrate = bitrate;
                                            }
                                        } while (bestIterator.hasNext());
                                    }
                                    matchedAudio = (DownloadMediaStoreHooks) best;
                                }
                                if (matchedAudio == null) {
                                    continue;
                                }
                            }
                            o3 choice = a(video, videoTrack, matchedAudio, videoJson);
                            if (choice != null) {
                                modelChoices.add(choice);
                            }
                        }
                        choices = modelChoices;
                    }
                }
                parsed = ResultCompat.constructor(choices);
            } catch (Throwable th) {
                parsed = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            Throwable failure = ResultCompat.exceptionOrNull(parsed);
            if (failure != null) {
                // log: "video_model parse failed=%s"
                r4.a(new Object[]{failure.getClass().getSimpleName()});
            }
            List empty = CollectionsKt.emptyList();
            if (ResultCompat.isFailure(parsed)) {
                parsed = empty;
            }
            CollectionsKt.addAll(result, (List) parsed);
        }
        List playUrls = CollectionsKt.listOf(new UrlModel[]{d(video, "getPlayAddr"), d(video, "getPlayAddrH264"), d(video, "getPlayAddrBytevc1")});
        ArrayList bitrateChoices = new ArrayList();
        Iterator urlIterator = playUrls.iterator();
        while (urlIterator.hasNext()) {
            UrlModel playUrl = (UrlModel) urlIterator.next();
            List audioBitrates = se.a(playUrl, "getAudioBitrate");
            if (audioBitrates == null) {
                audioBitrates = CollectionsKt.emptyList();
            }
            ArrayList audioTracks = new ArrayList();
            Iterator audioIterator = audioBitrates.iterator();
            while (audioIterator.hasNext()) {
                Object meta = se.b(audioIterator.next(), "getAudioMeta");
                DownloadMediaStoreHooks track = null;
                if (meta != null) {
                    UrlModel audioUrl = a(meta);
                    if (audioUrl != null) {
                        track = new DownloadMediaStoreHooks(audioUrl, c(meta, "getFileId"), c(meta, "getCodecType"), c(meta, "getFormat"), (int) RangesKt.coerceAtMost(b(meta, "getBitrate"), 2147483647L), MapsKt.emptyMap());
                    }
                }
                if (track != null) {
                    audioTracks.add(track);
                }
            }
            if (audioTracks.isEmpty()) {
                continue;
            }
            int audioCount = audioTracks.size();
            for (int i = 0; i < audioCount; i++) {
                DownloadMediaStoreHooks track = (DownloadMediaStoreHooks) audioTracks.get(i);
                o3 audioChoice = a(a, video, track.a, "video.audioBitrate.dash", s4.j, dk.a, zc.d, ci.b, track.e, 0, 0, 0, "video_audio", track.c, track.d, 130, null, null, null, null, 753664);
                if (audioChoice != null) {
                    bitrateChoices.add(audioChoice);
                }
            }
            List rawBitRates = se.a(playUrl, "getRawBitRate");
            if (rawBitRates == null) {
                continue;
            }
            Iterator rawIterator = rawBitRates.iterator();
            while (rawIterator.hasNext()) {
                Object bitRate = rawIterator.next();
                Object isDashValue = se.b(bitRate, "isDash");
                Boolean isDash = isDashValue instanceof Boolean ? (Boolean) isDashValue : null;
                if (!(isDash != null ? isDash.booleanValue() : false)) {
                    continue;
                }
                UrlModel url = d(bitRate, "getPlayAddr");
                if (url == null) {
                    continue;
                }
                String urlKey = c(bitRate, "getUrlKey");
                if (urlKey == null) {
                    urlKey = url.urlKey;
                }
                String codec = c(bitRate, "getCodecType");
                if (codec == null) {
                    codec = c(bitRate, "getEncodedType");
                    if (codec == null) {
                        codec = c(url);
                    }
                }
                DownloadMediaStoreHooks videoTrack = new DownloadMediaStoreHooks(url, urlKey, codec, c(bitRate, "getFormat"), a(bitRate, "getBitRate"), MapsKt.emptyMap());
                String audioFileId = c(bitRate, "getAudioFileId");
                DownloadMediaStoreHooks matchedAudio = null;
                int trackCount = audioTracks.size();
                for (int i = 0; i < trackCount; i++) {
                    DownloadMediaStoreHooks candidate = (DownloadMediaStoreHooks) audioTracks.get(i);
                    if (audioFileId != null && Intrinsics.areEqual(candidate.b, audioFileId)) {
                        matchedAudio = candidate;
                        break;
                    }
                }
                if (matchedAudio == null) {
                    Iterator bestIterator = audioTracks.iterator();
                    if (bestIterator.hasNext()) {
                        Object best = bestIterator.next();
                        if (bestIterator.hasNext()) {
                            int bestBitrate = ((DownloadMediaStoreHooks) best).e;
                            do {
                                Object next = bestIterator.next();
                                int bitrate = ((DownloadMediaStoreHooks) next).e;
                                if (bestBitrate < bitrate) {
                                    best = next;
                                    bestBitrate = bitrate;
                                }
                            } while (bestIterator.hasNext());
                        }
                        matchedAudio = (DownloadMediaStoreHooks) best;
                    }
                    if (matchedAudio == null) {
                        continue;
                    }
                }
                int width = a(new int[]{a(bitRate, "getVideoWidth"), f(url)});
                int height = a(new int[]{a(bitRate, "getVideoHeight"), e(url)});
                String gearName = c(bitRate, "getGearName");
                String label = new StringBuilder().append("video.dashBitrate[").append(gearName).append("]").toString();
                dk kind = a(new String[]{gearName, url.urlKey, url.uri});
                zc tier = a(gearName, (String) null, (String) null) ? zc.a : zc.d;
                o3 choice = a(this, video, url, label, s4.i, kind, tier, ci.c, videoTrack.e, a(bitRate, "getQualityType"), width, height, gearName, videoTrack.c, videoTrack.d, 800, null, null, new l3(videoTrack, matchedAudio), null, 884736);
                if (choice != null) {
                    if (choice.d()) {
                        choice = null;
                    }
                    if (choice != null) {
                        bitrateChoices.add(choice);
                    }
                }
            }
        }
        CollectionsKt.addAll(result, bitrateChoices);
        return result;
    }

    public static String b(String... strArr) {
        for (String str : strArr) {
            if (str != null && !StringsKt.isBlank(str)) {
                return str;
            }
        }
        return null;
    }

    public static int e(UrlModel urlModel) {
        return a(urlModel, "getHeight");
    }

    public static boolean d(UrlModel urlModel) {
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append(urlModel.urlKey).append(' ').append(urlModel.uri);
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor(urlModel.urlList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(obj)) {
            obj = null;
        }
        List list = (List) obj;
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        Iterator it = CollectionsKt.take(list, 3).iterator();
        while (it.hasNext()) {
            sb.append(' ').append((String) it.next());
        }
        String lowerCase = sb.toString().toLowerCase(Locale.US);
        List listOf = CollectionsKt.listOf(new String[]{"mime_type=audio", "mime_type%3daudio", "audio_mpeg", "audio_mp4", "/audio/"});
        if ((listOf instanceof Collection) && listOf.isEmpty()) {
            return false;
        }
        Iterator it2 = listOf.iterator();
        while (it2.hasNext()) {
            if (StringsKt.contains$default(lowerCase, (CharSequence) it2.next(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public static UrlModel d(Object obj, String str) {
        Object b = se.b(obj, str);
        return (UrlModel) (UrlModel.class.isInstance(b) ? UrlModel.class.cast(b) : null);
    }

    public static void a(LinkedHashSet linkedHashSet, Object obj, String str) {
        String str2;
        if (obj instanceof String) {
            str2 = (String) (!StringsKt.isBlank((String) obj) ? obj : null);
        } else {
            JsonElement a2 = e7.a(obj);
            if (a2 != null) {
                if (!(a2 instanceof JsonObject) && !(a2 instanceof JsonArray)) {
                    a2 = null;
                }
                if (a2 != null) {
                    str2 = a2.toString();
                }
            }
            str2 = null;
        }
        AtomicLong atomicLong = r4.a;
        r4.a(str, Boolean.valueOf(obj != null), obj != null ? obj.getClass().getName() : null, Integer.valueOf(str2 != null ? str2.length() : 0));
        if (str2 == null || StringsKt.isBlank(str2)) {
            return;
        }
        linkedHashSet.add(str2);
    }

    public final o3 a(Video video, DownloadMediaStoreHooks m3Var, DownloadMediaStoreHooks m3Var2, JsonObject jsonObject) {
        String c = c(jsonObject, "gear_name");
        if (c == null || StringsKt.isBlank(c)) {
            c = null;
        }
        String c2 = c(jsonObject, "definition");
        if (c2 == null || StringsKt.isBlank(c2)) {
            c2 = null;
        }
        String c3 = c(jsonObject, "quality");
        if (c3 == null || StringsKt.isBlank(c3)) {
            c3 = null;
        }
        String c4 = c(jsonObject, "logo_type");
        o3 a2 = a(this, video, m3Var.a, new StringBuilder().append("video.videoModel[").append(c).append("]").toString(), s4.i, a(c4, c, c2), a(c, c2, c3) ? zc.a : zc.d, ci.c, m3Var.e, a(jsonObject, "quality"), a(a(jsonObject, "vwidth"), a(jsonObject, "width"), f(m3Var.a)), a(a(jsonObject, "vheight"), a(jsonObject, "height"), e(m3Var.a)), c, m3Var.c, m3Var.d, 820, null, c4, new l3(m3Var, m3Var2), null, 819200);
        if (a2 == null || a2.d()) {
            return null;
        }
        return a2;
    }

    public static DownloadMediaStoreHooks a(JsonObject jsonObject, boolean z) {
        UrlModel e;
        String str;
        String str2;
        String str3;
        if (jsonObject == null || (e = e(jsonObject, c(jsonObject, "file_id"))) == null) {
            return null;
        }
        int a2 = a(a(jsonObject, "bitrate"), a(jsonObject, "real_bitrate"));
        String c = c(jsonObject, "file_id");
        String str4 = (c == null || StringsKt.isBlank(c)) ? null : c;
        String c2 = c(jsonObject, (z ? "codec_type" : "codec"));
        if (c2 != null) {
            if (StringsKt.isBlank(c2)) {
                c2 = null;
            }
            if (c2 != null) {
                str3 = c2;
                String c3 = c(jsonObject, "format");
                return new DownloadMediaStoreHooks(e, str4, str3, (c3 != null || StringsKt.isBlank(c3)) ? null : c3, a2, MapsKt.emptyMap());
            }
        }
        String c4 = c(jsonObject, "codec_type");
        str3 = (c4 == null || StringsKt.isBlank(c4)) ? null : c4;
        String c32 = c(jsonObject, "format");
        return new DownloadMediaStoreHooks(e, str4, str3, (c32 != null || StringsKt.isBlank(c32)) ? null : c32, a2, MapsKt.emptyMap());
    }

    public static UrlModel a(Object obj) {
        Object b = se.b(obj, "getUrlList");
        if (b == null) {
            return null;
        }
        int i = 0;
        List listOf = CollectionsKt.listOf(new String[]{"getMainUrl", "getBackupUrl", "getFallbackUrl"});
        ArrayList arrayList = new ArrayList();
        Iterator it = listOf.iterator();
        while (it.hasNext()) {
            String c = c(b, (String) it.next());
            if (c != null) {
                arrayList.add(c);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            if (a((String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        List distinct = CollectionsKt.distinct(arrayList2);
        if (distinct.isEmpty()) {
            return null;
        }
        UrlModel urlModel = new UrlModel();
        urlModel.urlList = new ArrayList(distinct);
        urlModel.uri = c(obj, "getFileId");
        urlModel.urlKey = c(obj, "getFileId");
        urlModel.size = b(obj, "getSize");
        urlModel.width = (int) RangesKt.coerceAtMost(b(obj, "getWidth"), 2147483647L);
        urlModel.height = (int) RangesKt.coerceAtMost(b(obj, "getHeight"), 2147483647L);
        return urlModel;
    }

    public final o3 a(Video video, UrlModel urlModel, String str, s4 s4Var, dk dkVar, zc zcVar, int i, String str2) {
        return a(this, video, urlModel, str, s4Var, dkVar, zcVar, ci.a, 0, 0, f(urlModel), e(urlModel), null, c(urlModel), null, i, str2, null, null, null, 983040);
    }

// R8 merged the Kotlin `$default` bridge with the body: `defaults` is the default-argument mask.
    // Bit 18 stands for a boolean parameter that R8 removed (callers always passed true; the default is false).
    public static o3 a(v4 v4Var, Video video, UrlModel url, String identity, s4 s4Var, dk dkVar, zc zcVar, ci ciVar, int bitrate, int qualityHint, int width, int height, String label, String codecHint, String audioCodec, int order, String extra1, String extra2, l3 l3Var, Map extras, int defaults) {
        String extraFirst = (defaults & 32768) != 0 ? null : extra1;
        String extraSecond = (defaults & 65536) != 0 ? null : extra2;
        l3 meta = (defaults & 131072) != 0 ? null : l3Var;
        boolean strict = (defaults & 262144) == 0;
        Map extraMap = (defaults & 524288) != 0 ? MapsKt.emptyMap() : extras;
        if (url == null) {
            return null;
        }
        Object urlsResult;
        try {
            urlsResult = ResultCompat.constructor(url.urlList);
        } catch (Throwable th) {
            urlsResult = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(urlsResult)) {
            urlsResult = null;
        }
        List urls = (List) urlsResult;
        if (urls == null) {
            urls = CollectionsKt.emptyList();
        }
        boolean usable = false;
        for (Object candidateUrl : urls) {
            if (a((String) candidateUrl)) {
                usable = true;
                break;
            }
        }
        if (!usable || (!strict && d(url))) {
            a(identity, url, "unusable_url");
            return null;
        }
        // The bytecode repeats this check; it cannot be reached unless d() changes its answer.
        if (!strict && d(url)) {
            return null;
        }
        String codec = codecHint != null ? codecHint : c(url);
        if (!strict && StringsKt.equals(codec, "bytevc2", true)) {
            a(identity, url, "unsupported_bytevc2");
            return null;
        }
        boolean watermarkAsset = false;
        if (ciVar != ci.b) {
            String codecs = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{codec, audioCodec}), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null).toLowerCase(Locale.US);
            if (StringsKt.contains$default(codecs, "aac", false, 2, (Object) null) || StringsKt.contains$default(codecs, "mp4a", false, 2, (Object) null)) {
                String urlKey = url.urlKey;
                if (urlKey != null && StringsKt.isBlank(urlKey)) {
                    urlKey = null;
                }
                String uri = url.uri;
                if (uri != null && StringsKt.isBlank(uri)) {
                    uri = null;
                }
                String key = b(new String[]{urlKey, uri});
                if (key != null) {
                    String assetId = key.toLowerCase(Locale.US);
                    if (assetId != null) {
                        watermarkAsset = (urlKey == null && uri != null && StringsKt.startsWith(uri, "v", true) && uri.length() >= 12)
                                || (StringsKt.startsWith$default(assetId, "v", false, 2, (Object) null) && assetId.length() >= 12
                                    && (StringsKt.contains$default(assetId, "0000gc", false, 2, (Object) null) || StringsKt.contains$default(assetId, "gc000", false, 2, (Object) null)));
                        if (watermarkAsset) {
                            AtomicLong logSequence = r4.a;
                            // Format (stripped): "candidate identity=%s rejected reason=raw_aac_watermark_asset".
                            r4.a(new Object[]{StringsKt.take(assetId, 32)});
                        }
                    }
                }
            }
        }
        dk source = watermarkAsset ? dk.b : dkVar;
        int resolvedWidth = a(new int[]{width, f(url), a((Object) video, "getWidth")});
        int resolvedHeight = a(new int[]{height, e(url), a((Object) video, "getHeight")});
        int shortSide = (resolvedWidth <= 0 || resolvedHeight <= 0) ? Math.max(resolvedWidth, resolvedHeight) : Math.min(resolvedWidth, resolvedHeight);
        int quality = 0;
        if (shortSide > 0) {
            int[] ladder = {144, 240, 360, 480, 540, 576, 720, 1080, 1440, 2160, 4320};
            ArrayList fitting = new ArrayList();
            for (int i = 0; i < 11; i++) {
                int step = ladder[i];
                if (step <= shortSide) {
                    fitting.add(Integer.valueOf(step));
                }
            }
            Integer best = (Integer) CollectionsKt.maxOrNull((Iterable<Integer>) fitting);
            if (best != null) {
                quality = best.intValue();
            }
        }
        int score = (bitrate / 10000) + (RangesKt.coerceIn(qualityHint, 0, 999) + (quality * 1000));
        Object sizeResult;
        try {
            sizeResult = ResultCompat.constructor(Long.valueOf(url.size));
        } catch (Throwable th) {
            sizeResult = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Long zero = Long.valueOf(0L);
        if (ResultCompat.isFailure(sizeResult)) {
            sizeResult = zero;
        }
        long size = ((Number) sizeResult).longValue();
        o3 candidate = new o3(url, identity, s4Var, source, zcVar, ciVar, size, bitrate, qualityHint, resolvedWidth, resolvedHeight, quality, score, order, label, codec, audioCodec, extraFirst, extraSecond, meta, extraMap);
        a(identity, url, "accepted:" + candidate.d + ":" + candidate.e + ":" + candidate.f);
        return candidate;
    }

    public final List a(ArrayList arrayList) {
        String str;
        String str2;
        DownloadMediaStoreHooks m3Var;
        Set set = SequencesKt.toSet(SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(arrayList), new Function1() {
            public final Object invoke(Object obj) {
                return Boolean.valueOf(v4.b((o3) obj));
            }
        }), new Function1() {
            public final Object invoke(Object obj) {
                return v4.c((o3) obj);
            }
        }));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            o3 o3Var = (o3) obj;
            String a2 = a(o3Var.a);
            if (!o3Var.d() && (o3Var.b() || !set.contains(a2))) {
                if (!o3Var.b() && o3Var.l <= 0) {
                    a(o3Var.b, o3Var.a, "missing_resolution");
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append((o3Var.b() ? "audio:" : "video:"));
                    sb.append(a2);
                    if (o3Var.c()) {
                        StringBuilder append = sb.append(':');
                        l3 l3Var = o3Var.t;
                        append.append(a((l3Var == null || (m3Var = l3Var.b) == null) ? null : m3Var.a));
                    }
                    String sb2 = sb.toString();
                    o3 o3Var2 = (o3) linkedHashMap.get(sb2);
                    if (o3Var2 == null || a(o3Var, o3Var2) > 0) {
                        linkedHashMap.put(sb2, o3Var);
                    }
                }
            } else {
                AtomicLong atomicLong = r4.a;
                r4.a(o3Var.b, a2);
            }
        }
        Collection values = linkedHashMap.values();
        final Function2 function2 = new Function2() {
            public final Object invoke(Object obj2, Object obj3) {
                return Integer.valueOf(v4.b((o3) obj2, (o3) obj3));
            }
        };
        List mutableList = CollectionsKt.toMutableList(CollectionsKt.sortedWith(values, new Comparator() {
            @Override
            public final int compare(Object obj2, Object obj3) {
                return v4.a(function2, obj2, obj3);
            }
        }));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : mutableList) {
            if (((o3) obj2).b()) {
                arrayList2.add(obj2);
            }
        }
        final u4 u4Var = new u4(this);
        o3 o3Var3 = (o3) CollectionsKt.maxWithOrNull(arrayList2, new Comparator() {
            @Override
            public final int compare(Object obj3, Object obj4) {
                return v4.b(u4Var, obj3, obj4);
            }
        });
        CollectionsKt.removeAll(mutableList, new PropertyReference1Impl() {
            {
            }

            public final Object get(Object obj3) {
                return Boolean.valueOf(((o3) obj3).b());
            }
        });
        if (o3Var3 != null) {
            mutableList.add(o3Var3);
        }
        return mutableList;
    }

    public static final int a(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    public static int a(o3 o3Var, o3 o3Var2) {
        int i;
        int i2;
        int i3 = 1;
        if (o3Var.b() != o3Var2.b()) {
            return o3Var.b() ? -1 : 1;
        }
        int i4 = o3Var.l;
        int i5 = o3Var2.l;
        if (i4 != i5) {
            return Intrinsics.compare(i4, i5);
        }
        int i6 = o3Var.h;
        int i7 = o3Var2.h;
        if (i6 != i7) {
            return Intrinsics.compare(i6, i7);
        }
        long j = o3Var.g;
        int i8 = 0;
        boolean z = 1 <= j && j < 524288;
        long j2 = o3Var2.g;
        if (z != (1 <= j2 && j2 < 524288)) {
            return z ? -1 : 1;
        }
        int i9 = o3Var.m;
        int i10 = o3Var2.m;
        if (i9 != i10) {
            return Intrinsics.compare(i9, i10);
        }
        if (j != j2) {
            return Intrinsics.compare(j, j2);
        }
        switch (o3Var.d.ordinal()) {
            case 0:
                i = 4;
                break;
            case 1:
                i = 0;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        switch (o3Var2.d.ordinal()) {
            case 0:
                i8 = 4;
                break;
            case 1:
                break;
            case 2:
                i8 = 2;
                break;
            case 3:
                i8 = 3;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        int compare = Intrinsics.compare(i, i8);
        if (compare != 0) {
            return compare;
        }
        switch (o3Var.e.ordinal()) {
            case 0:
                i2 = 4;
                break;
            case 1:
                i2 = 3;
                break;
            case 2:
                i2 = 1;
                break;
            case 3:
                i2 = 2;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        switch (o3Var2.e.ordinal()) {
            case 0:
                i3 = 4;
                break;
            case 1:
                i3 = 3;
                break;
            case 2:
                break;
            case 3:
                i3 = 2;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        int compare2 = Intrinsics.compare(i2, i3);
        return compare2 != 0 ? compare2 : Intrinsics.compare(o3Var.n, o3Var2.n);
    }

    public static void a(JsonElement jsonElement, List list) {
        if (jsonElement == null || Intrinsics.areEqual(jsonElement, JsonNull.INSTANCE)) {
            return;
        }
        if (jsonElement instanceof JsonArray) {
            Iterator it = ((Iterable) jsonElement).iterator();
            while (it.hasNext()) {
                a((JsonElement) it.next(), list);
            }
            return;
        }
        if (jsonElement instanceof JsonObject) {
            Iterator it2 = CollectionsKt.listOf(new String[]{"main_url", "backup_url", "backup_url_1", "backup_url_2", "backup_url_3", "fallback_url", "url", "download_url", "play_url"}).iterator();
            while (it2.hasNext()) {
                a((JsonElement) ((JsonObject) jsonElement).get((String) it2.next()), list);
            }
            Iterator it3 = CollectionsKt.listOf(new String[]{"url_list", "url_list_dash", "backup_url_list"}).iterator();
            while (it3.hasNext()) {
                a((JsonElement) ((JsonObject) jsonElement).get((String) it3.next()), list);
            }
            return;
        }
        if (jsonElement instanceof JsonPrimitive) {
            String contentOrNull = JsonElementKt.getContentOrNull((JsonPrimitive) jsonElement);
            String obj = contentOrNull != null ? StringsKt.trim(contentOrNull).toString() : null;
            if (obj == null) {
                obj = "";
            }
            if (!StringsKt.startsWith$default(obj, "{", false, 2, (Object) null) && !StringsKt.startsWith$default(obj, "[", false, 2, (Object) null)) {
                if (a(obj)) {
                    list.add(obj);
                    return;
                }
                return;
            } else {
                JsonElement b = e7.b(obj);
                if (b != null) {
                    a(b, list);
                    return;
                }
                return;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    public static boolean a(JsonObject jsonObject) {
        List listOf = CollectionsKt.listOf(new String[]{"url_list", "main_url", "download_url", "play_url", "uri", "url_key"});
        if ((listOf instanceof Collection) && listOf.isEmpty()) {
            return false;
        }
        Iterator it = listOf.iterator();
        while (it.hasNext()) {
            if (jsonObject.containsKey((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static dk a(String... strArr) {
        String lowerCase = CollectionsKt.joinToString$default(ArraysKt.filterNotNull(strArr), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null).toLowerCase(Locale.US);
        if (lowerCase.length() == 0) {
            return dk.c;
        }
        List listOf = CollectionsKt.listOf(new String[]{"no_watermark", "nowatermark", "no_water", "without_watermark", "no_logo", "nologo"});
        if (!(listOf instanceof Collection) || !listOf.isEmpty()) {
            Iterator it = listOf.iterator();
            while (it.hasNext()) {
                if (StringsKt.contains$default(lowerCase, (CharSequence) it.next(), false, 2, (Object) null)) {
                    return dk.a;
                }
            }
        }
        List listOf2 = CollectionsKt.listOf(new String[]{"watermark", "with_logo", "logo_watermark"});
        if (!(listOf2 instanceof Collection) || !listOf2.isEmpty()) {
            Iterator it2 = listOf2.iterator();
            while (it2.hasNext()) {
                if (StringsKt.contains$default(lowerCase, (CharSequence) it2.next(), false, 2, (Object) null)) {
                    return dk.b;
                }
            }
        }
        return dk.c;
    }

    public static boolean a(String str, String str2, String str3) {
        String joinToString$default = CollectionsKt.joinToString$default(CollectionsKt.filterNotNull(CollectionsKt.listOf(new String[]{str2, str3})), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        Locale locale = Locale.US;
        String lowerCase = joinToString$default.toLowerCase(locale);
        String str4 = null;
        if (!StringsKt.contains$default(lowerCase, "origin", false, 2, (Object) null) && !StringsKt.contains$default(lowerCase, "original", false, 2, (Object) null)) {
            if (str != null) {
                str4 = str.toLowerCase(locale);
            }
            if (str4 == null) {
                str4 = "";
            }
            if (!Intrinsics.areEqual(str4, "original") && !Intrinsics.areEqual(str4, "origin")) {
                return false;
            }
        }
        return true;
    }

    public static String a(UrlModel urlModel) {
        Object obj;
        Object obj2;
        if (urlModel == null) {
            return "null";
        }
        String b = b(urlModel.urlKey, urlModel.uri);
        if (b != null) {
            return b;
        }
        try {
            Result.Companion companion = Result.Companion;
            List list = urlModel.urlList;
            obj = ResultCompat.constructor((String) CollectionsKt.firstOrNull(list));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(obj)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            return "object:" + System.identityHashCode(urlModel);
        }
        try {
            Result.Companion companion3 = Result.Companion;
            Uri parse = Uri.parse(str);
            obj2 = ResultCompat.constructor(parse.getScheme() + "://" + parse.getHost() + parse.getPath());
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th2));
        }
        String substringBefore$default = StringsKt.substringBefore$default(str, '?', (String) null, 2, (Object) null);
        if (ResultCompat.isFailure(obj2)) {
            obj2 = substringBefore$default;
        }
        return (String) obj2;
    }

    public static void a(String str, UrlModel urlModel, String str2) {
        Object obj;
        AtomicLong atomicLong = r4.a;
        String b = b(urlModel);
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor(Long.valueOf(urlModel != null ? urlModel.size : 0L));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        r4.a(str, str2, b, ResultCompat.isFailure(obj) ? 0L : obj, Integer.valueOf(f(urlModel)), Integer.valueOf(e(urlModel)));
    }

    public static int a(Object obj, String str) {
        Object b = se.b(obj, str);
        Number number = b instanceof Number ? (Number) b : null;
        if (number != null) {
            return number.intValue();
        }
        return 0;
    }

    public static int a(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get(str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return 0;
        }
        Integer intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        Long longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive);
        Integer valueOf = longOrNull != null ? Integer.valueOf((int) RangesKt.coerceIn(longOrNull.longValue(), -2147483648L, 2147483647L)) : null;
        if (valueOf != null) {
            return valueOf.intValue();
        }
        Double doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive);
        Integer valueOf2 = doubleOrNull != null ? Integer.valueOf((int) doubleOrNull.doubleValue()) : null;
        if (valueOf2 != null) {
            return valueOf2.intValue();
        }
        return 0;
    }

    public static boolean a(String str) {
        return StringsKt.startsWith$default(str, "https://", false, 2, (Object) null) || StringsKt.startsWith$default(str, "http://", false, 2, (Object) null);
    }

    public static String a(long j) {
        if (j >= 1048576) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Float.valueOf(((float) j) / 1048576.0f)}, 1));
            return format;
        }
        if (j >= 1024) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String format2 = String.format(Locale.US, "%.1f KB", Arrays.copyOf(new Object[]{Float.valueOf(((float) j) / 1024.0f)}, 1));
            return format2;
        }
        return j + " B";
    }

    public static void a(List list, String str) {
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            o3 o3Var = (o3) obj;
            AtomicLong atomicLong = r4.a;
            r4.a(str, Integer.valueOf(i), o3Var.b, Integer.valueOf(o3Var.l), Integer.valueOf(o3Var.h), o3Var.d, o3Var.e, o3Var.f, o3Var.p, a(o3Var.a));
            i = i2;
        }
    }

    public static int a(int... iArr) {
        Integer num;
        int length = iArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                num = null;
                break;
            }
            int i2 = iArr[i];
            if (i2 > 0) {
                num = Integer.valueOf(i2);
                break;
            }
            i++;
        }
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static long a(long... jArr) {
        Long l;
        int length = jArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                l = null;
                break;
            }
            long j = jArr[i];
            if (j > 0) {
                l = Long.valueOf(j);
                break;
            }
            i++;
        }
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }
}
