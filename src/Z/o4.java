package Z;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.text.StringsKt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.windukk.mod.hooks.download.DownloadMediaStoreHooks;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import ni.shikatu.kotlin.collections.MapsKt;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlinx.serialization.json.JsonArray;
import ni.shikatu.kotlinx.serialization.json.JsonElement;
import ni.shikatu.kotlinx.serialization.json.JsonElementKt;
import ni.shikatu.kotlinx.serialization.json.JsonNull;
import ni.shikatu.kotlinx.serialization.json.JsonObject;
import ni.shikatu.kotlinx.serialization.json.JsonPrimitive;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class o4 {
    public static final o4 a;
    public static final ExecutorService b;
    public static final Handler c;
    public static final ConcurrentHashMap d;

    static {
        a = new o4();
        b = Executors.newSingleThreadExecutor(new ThreadFactory() {
            @Override
            public final Thread newThread(Runnable runnable) {
                return o4.a(runnable);
            }
        });
        c = new Handler(Looper.getMainLooper());
        d = new ConcurrentHashMap();
    }

    public static final Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, "TikTokYou-DownloadWeb");
        thread.setDaemon(true);
        return thread;
    }

    public static void a(Aweme aweme, final Video video, final Function1 function1) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor(aweme.aid);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        final String str = null;
        if (ResultCompat.isFailure(obj)) {
            obj = null;
        }
        String str2 = (String) obj;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            str = str2;
        }
        if (str == null) {
            function1.invoke(CollectionsKt.emptyList());
            return;
        }
        ConcurrentHashMap concurrentHashMap = d;
        n4 n4Var = (n4) concurrentHashMap.get(str);
        if (n4Var != null) {
            if (SystemClock.elapsedRealtime() - n4Var.b <= (!n4Var.a.isEmpty() ? 600000L : 60000L)) {
                function1.invoke(n4Var.a);
                return;
            }
            concurrentHashMap.remove(str, n4Var);
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final Function1 function12 = new Function1() {
            public final Object invoke(Object obj2) {
                return o4.a(atomicBoolean, function1, (List) obj2);
            }
        };
        c.postDelayed(new Runnable() {
            @Override
            public final void run() {
                o4.a(atomicBoolean, str, function1);
            }
        }, 2500L);
        b.execute(new Runnable() {
            @Override
            public final void run() {
                o4.a(str, function12, video);
            }
        });
    }

    public static final Unit a(AtomicBoolean atomicBoolean, final Function1 function1, final List list) {
        if (atomicBoolean.compareAndSet(false, true)) {
            c.post(new Runnable() {
                @Override
                public final void run() {
                    o4.a(function1, list);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final void a(Function1 function1, List list) {
        function1.invoke(list);
    }

    public static final void a(AtomicBoolean atomicBoolean, String str, Function1 function1) {
        if (atomicBoolean.compareAndSet(false, true)) {
            AtomicLong atomicLong = r4.a;
            r4.a(str, 2500L);
            function1.invoke(CollectionsKt.emptyList());
        }
    }

    public static final void a(String str, Function1 function1, Video video) {
        Object obj;
        Integer num;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        o4 o4Var = a;
        try {
            Result.Companion companion = Result.Companion;
            o4Var.getClass();
            obj = ResultCompat.constructor(a(str, video));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            AtomicLong atomicLong = r4.a;
            r4.a(str, th2.toString());
        }
        List emptyList = CollectionsKt.emptyList();
        if (ResultCompat.isFailure(obj)) {
            obj = emptyList;
        }
        List list = (List) obj;
        d.put(str, new n4(list, SystemClock.elapsedRealtime()));
        AtomicLong atomicLong2 = r4.a;
        Boolean valueOf = Boolean.valueOf(!list.isEmpty());
        Long valueOf2 = Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime);
        Integer valueOf3 = Integer.valueOf(list.size());
        Iterator it = list.iterator();
        if (it.hasNext()) {
            Integer valueOf4 = Integer.valueOf(((o3) it.next()).l);
            while (it.hasNext()) {
                Integer valueOf5 = Integer.valueOf(((o3) it.next()).l);
                if (valueOf4.compareTo(valueOf5) < 0) {
                    valueOf4 = valueOf5;
                }
            }
            num = valueOf4;
        } else {
            num = null;
        }
        r4.a(str, valueOf, valueOf2, valueOf3, Integer.valueOf(num != null ? num.intValue() : 0));
        function1.invoke(list);
    }

// Web enrichment: downloads https://www.tiktok.com/@_/video/<id> with a desktop Chrome user agent, reads the
    // __UNIVERSAL_DATA_FOR_REHYDRATION__ JSON (webapp.video-detail or webapp.reflow.video.detail ->
    // itemInfo.itemStruct.video) and turns its bitrateInfo/bitrateAudioInfo into o3 choices. Requests for the
    // returned URLs carry the page's cookies, User-Agent and Referer. DASH entries are paired with an audio track.
    public static List a(String awemeId, Video video) {
        for (int i = 0; i < awemeId.length(); i++) {
            if (!Character.isDigit(awemeId.charAt(i))) {
                throw new IllegalArgumentException("Unexpected aweme id".toString());
            }
        }
        String pageUrl = dm.a("Fh3Uu+phCPMXzvGuM0ZUYoVirVGdqbkKij0hyx9Bt1WYFl8ws6s8sucBdVZhyUXw2BvyOuyXjr9bp3O9zvnmJw==", "Qey8l42EuETjA3as", "aes", new StringBuilder(), awemeId);
        s response = t.a(pageUrl, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/149.0.0.0 Safari/537.36", (String) null, 2097152, MapsKt.emptyMap());
        String html = response.a();
        if (html == null) {
            throw new IllegalStateException("Empty TikTok webpage".toString());
        }
        int marker = StringsKt.indexOf$default(html, "__UNIVERSAL_DATA_FOR_REHYDRATION__", 0, false, 6, (Object) null);
        if (marker < 0) {
            throw new IllegalStateException("TikTok universal data marker missing".toString());
        }
        int tagEnd = StringsKt.indexOf$default(html, '>', marker, false, 4, (Object) null);
        if (tagEnd < 0) {
            throw new IllegalStateException("TikTok universal data tag malformed".toString());
        }
        int closingTag = StringsKt.indexOf(html, "</script>", tagEnd, true);
        if (closingTag < 0) {
            throw new IllegalStateException("TikTok universal data closing tag missing".toString());
        }
        String payload = StringsKt.trim(html.substring(tagEnd + 1, closingTag)).toString();
        if (payload.length() <= 0) {
            payload = null;
        }
        if (payload == null) {
            throw new IllegalStateException("TikTok universal data is empty".toString());
        }
        JsonElement rootElement = e7.b(payload);
        JsonObject root = rootElement instanceof JsonObject ? (JsonObject) rootElement : null;
        if (root == null) {
            throw new IllegalStateException("TikTok universal data malformed".toString());
        }
        Object scopeValue = root.get("__DEFAULT_SCOPE__");
        JsonObject scope = scopeValue instanceof JsonObject ? (JsonObject) scopeValue : null;
        if (scope == null) {
            throw new IllegalStateException("TikTok web scope missing".toString());
        }
        Object detailValue = scope.get("webapp.video-detail");
        JsonObject detail = detailValue instanceof JsonObject ? (JsonObject) detailValue : null;
        if (detail == null) {
            Object reflowValue = scope.get("webapp.reflow.video.detail");
            detail = reflowValue instanceof JsonObject ? (JsonObject) reflowValue : null;
            if (detail == null) {
                throw new IllegalStateException("TikTok video detail missing".toString());
            }
        }
        Object itemInfoValue = detail.get("itemInfo");
        JsonObject itemInfo = itemInfoValue instanceof JsonObject ? (JsonObject) itemInfoValue : null;
        JsonElement itemStructValue = itemInfo != null ? (JsonElement) itemInfo.get("itemStruct") : null;
        JsonObject itemStruct = itemStructValue instanceof JsonObject ? (JsonObject) itemStructValue : null;
        if (itemStruct == null) {
            throw new IllegalStateException("TikTok itemStruct missing".toString());
        }
        Object videoValue = itemStruct.get("video");
        JsonObject videoJson = videoValue instanceof JsonObject ? (JsonObject) videoValue : null;
        if (videoJson == null) {
            throw new IllegalStateException("TikTok video JSON missing".toString());
        }
        // kl.setCookieValues(...) inlined: name=value parts of every Set-Cookie header, first value per name.
        List setCookies = response.e.values("Set-Cookie");
        ArrayList cookiePairs = new ArrayList();
        Iterator setCookieIterator = setCookies.iterator();
        while (setCookieIterator.hasNext()) {
            String cookie = StringsKt.trim(StringsKt.substringBefore$default((String) setCookieIterator.next(), ';', (String) null, 2, (Object) null)).toString();
            if (!StringsKt.contains$default(cookie, '=', false, 2, (Object) null)) {
                cookie = null;
            }
            if (cookie != null) {
                cookiePairs.add(cookie);
            }
        }
        HashSet cookieNames = new HashSet();
        ArrayList uniqueCookies = new ArrayList();
        int pairCount = cookiePairs.size();
        for (int i = 0; i < pairCount; i++) {
            Object cookie = cookiePairs.get(i);
            if (cookieNames.add(StringsKt.substringBefore$default((String) cookie, '=', (String) null, 2, (Object) null))) {
                uniqueCookies.add(cookie);
            }
        }
        String cookieHeader = CollectionsKt.joinToString$default(uniqueCookies, "; ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        if (cookieHeader.length() <= 0) {
            cookieHeader = null;
        }
        Map headerBuilder = MapsKt.createMapBuilder();
        headerBuilder.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/149.0.0.0 Safari/537.36");
        headerBuilder.put("Referer", "https://www.tiktok.com/");
        if (cookieHeader != null) {
            headerBuilder.put("Cookie", cookieHeader);
        }
        Map requestHeaders = MapsKt.build(headerBuilder);
        // log: "web enrichment aweme=%s cookies=%d"
        int cookieCount = 0;
        if (cookieHeader != null) {
            List parts = StringsKt.split$default(cookieHeader, new String[]{"; "}, false, 0, 6, (Object) null);
            if (parts != null) {
                cookieCount = parts.size();
            }
        }
        r4.a(new Object[]{awemeId, Integer.valueOf(cookieCount)});
        String[] bitrateKeys = {"bitrateInfo", "bit_rate"};
        JsonArray bitrateInfo = null;
        for (int i = 0; i < 2; i++) {
            Object value = videoJson.get(bitrateKeys[i]);
            bitrateInfo = value instanceof JsonArray ? (JsonArray) value : null;
            if (bitrateInfo != null) {
                break;
            }
        }
        if (bitrateInfo == null) {
            return CollectionsKt.emptyList();
        }
        String[] audioKeys = {"bitrateAudioInfo", "bitrate_audio_info"};
        JsonArray audioInfo = null;
        for (int i = 0; i < 2; i++) {
            Object value = videoJson.get(audioKeys[i]);
            audioInfo = value instanceof JsonArray ? (JsonArray) value : null;
            if (audioInfo != null) {
                break;
            }
        }
        List audioTracks;
        if (audioInfo == null) {
            audioTracks = CollectionsKt.emptyList();
        } else {
            ArrayList tracks = new ArrayList();
            Iterator audioIterator = audioInfo.iterator();
            while (audioIterator.hasNext()) {
                JsonElement audioElement = (JsonElement) audioIterator.next();
                JsonObject audio = audioElement instanceof JsonObject ? (JsonObject) audioElement : null;
                DownloadMediaStoreHooks track = null;
                if (audio != null) {
                    String[] listKeys = {"UrlList", "urlList", "url_list"};
                    JsonObject urlList = null;
                    for (int i = 0; i < 3; i++) {
                        Object value = audio.get(listKeys[i]);
                        urlList = value instanceof JsonObject ? (JsonObject) value : null;
                        if (urlList != null) {
                            break;
                        }
                    }
                    if (urlList != null) {
                        List urlKeys = CollectionsKt.listOf(new String[]{"MainUrl", "BackupUrl", "FallbackUrl", "main_url", "backup_url", "fallback_url"});
                        ArrayList urls = new ArrayList();
                        Iterator keyIterator = urlKeys.iterator();
                        while (keyIterator.hasNext()) {
                            JsonElement value = (JsonElement) urlList.get((String) keyIterator.next());
                            String text;
                            if (value == null || Intrinsics.areEqual(value, JsonNull.INSTANCE)) {
                                text = null;
                            } else if (value instanceof JsonPrimitive) {
                                text = JsonElementKt.getContentOrNull((JsonPrimitive) value);
                            } else {
                                text = value.toString();
                            }
                            String trimmed = text != null ? StringsKt.trim(text).toString() : null;
                            if (trimmed != null) {
                                urls.add(trimmed);
                            }
                        }
                        String fileId = v4.b(new String[]{v4.c(audio, "FileId"), v4.c(audio, "fileId"), v4.c(audio, "file_id")});
                        UrlModel audioUrl = v4.b(fileId, urls);
                        if (audioUrl != null) {
                            audioUrl.size = v4.a(new long[]{v4.b(audio, "AudioDataSize"), v4.b(audio, "audioDataSize"), v4.b(audio, "audio_data_size")});
                            String codec = null;
                            if (!urls.isEmpty()) {
                                int urlCount = urls.size();
                                for (int i = 0; i < urlCount; i++) {
                                    if (StringsKt.contains$default((String) urls.get(i), "mp4a", false, 2, (Object) null)) {
                                        codec = "aac";
                                        break;
                                    }
                                }
                            }
                            String format = v4.b(new String[]{v4.c(audio, "AudioFormat"), v4.c(audio, "Format")});
                            int bitrate = v4.a(new int[]{v4.a(audio, "Bitrate"), v4.a(audio, "bitrate")});
                            track = new DownloadMediaStoreHooks(audioUrl, fileId, codec, format, bitrate, requestHeaders);
                        }
                    }
                }
                if (track != null) {
                    tracks.add(track);
                }
            }
            audioTracks = tracks;
        }
        // log: "web bitrate inventory count=%d audio=%d"
        r4.a(new Object[]{Integer.valueOf(bitrateInfo.size()), Integer.valueOf(audioTracks.size())});
        ArrayList choices = new ArrayList();
        int entryCount = bitrateInfo.size();
        for (int index = 0; index < entryCount; index++) {
            JsonElement entryElement = bitrateInfo.get(index);
            JsonObject entry = entryElement instanceof JsonObject ? (JsonObject) entryElement : null;
            if (entry == null) {
                continue;
            }
            String[] addrKeys = {"PlayAddr", "playAddr", "play_addr"};
            JsonObject playAddr = null;
            for (int i = 0; i < 3; i++) {
                Object value = entry.get(addrKeys[i]);
                playAddr = value instanceof JsonObject ? (JsonObject) value : null;
                if (playAddr != null) {
                    break;
                }
            }
            if (playAddr == null) {
                continue;
            }
            ArrayList urls = new ArrayList();
            String[] listKeys = {"UrlList", "urlList", "url_list"};
            JsonElement urlList = null;
            for (int i = 0; i < 3; i++) {
                JsonElement value = (JsonElement) playAddr.get(listKeys[i]);
                if (value == null || value == JsonNull.INSTANCE) {
                    value = null;
                }
                urlList = value;
                if (urlList != null) {
                    break;
                }
            }
            v4.a(urlList, (List) urls);
            String urlKey = v4.b(new String[]{v4.c(playAddr, "UrlKey"), v4.c(playAddr, "urlKey"), v4.c(playAddr, "url_key")});
            UrlModel url = v4.b(urlKey, urls);
            if (url == null) {
                continue;
            }
            url.uri = v4.b(new String[]{v4.c(playAddr, "Uri"), v4.c(playAddr, "uri"), urlKey});
            url.size = v4.a(new long[]{v4.b(playAddr, "DataSize"), v4.b(playAddr, "dataSize"), v4.b(playAddr, "data_size")});
            url.width = v4.a(new int[]{v4.a(playAddr, "Width"), v4.a(playAddr, "width")});
            url.height = v4.a(new int[]{v4.a(playAddr, "Height"), v4.a(playAddr, "height")});
            String gearName = v4.b(new String[]{v4.c(entry, "GearName"), v4.c(entry, "gearName"), v4.c(entry, "gear_name")});
            String codec = v4.c(url);
            if (codec == null) {
                codec = v4.b(new String[]{v4.c(entry, "CodecType"), v4.c(entry, "codecType"), v4.c(entry, "codec_type")});
            }
            String label = io.a("vHyvkL8uSdfNIcoE6/cCopnctQp+Y4v7cW08H0d0j72pLILziAFueIFQY2uyKNRa", "zn34dbfyVHauodZO", "aes", new StringBuilder(), gearName).append("]").toString();
            String extraJson = v4.c(entry, "VideoExtra");
            JsonElement extraElement = extraJson != null ? e7.b(extraJson) : null;
            JsonObject extra = extraElement instanceof JsonObject ? (JsonObject) extraElement : null;
            String format = v4.b(new String[]{v4.c(entry, "Format"), v4.c(entry, "format"), extra != null ? v4.c(extra, "format") : null});
            int bitrate = v4.a(new int[]{v4.a(entry, "Bitrate"), v4.a(entry, "bitrate"), v4.a(entry, "bit_rate")});
            int qualityType = v4.a(new int[]{v4.a(entry, "QualityType"), v4.a(entry, "qualityType"), v4.a(entry, "quality_type")});
            o3 choice;
            if (StringsKt.equals(format, "dash", true)) {
                String audioFileId = null;
                if (extra != null) {
                    String id = v4.c(extra, "audio_file_id");
                    if (id != null && !StringsKt.isBlank(id)) {
                        audioFileId = id;
                    }
                }
                DownloadMediaStoreHooks matchedAudio = null;
                Iterator matchIterator = audioTracks.iterator();
                while (matchIterator.hasNext()) {
                    DownloadMediaStoreHooks candidate = (DownloadMediaStoreHooks) matchIterator.next();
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
                                int candidateBitrate = ((DownloadMediaStoreHooks) next).e;
                                if (bestBitrate < candidateBitrate) {
                                    best = next;
                                    bestBitrate = candidateBitrate;
                                }
                            } while (bestIterator.hasNext());
                        }
                        matchedAudio = (DownloadMediaStoreHooks) best;
                    }
                }
                if (matchedAudio == null) {
                    v4.a(label, url, "web_dash_without_audio");
                    continue;
                }
                String fileId = null;
                if (extra != null) {
                    JsonElement fileIdValue = (JsonElement) extra.get("file_id");
                    String text;
                    if (fileIdValue == null || Intrinsics.areEqual(fileIdValue, JsonNull.INSTANCE)) {
                        text = null;
                    } else if (fileIdValue instanceof JsonPrimitive) {
                        text = JsonElementKt.getContentOrNull((JsonPrimitive) fileIdValue);
                    } else {
                        text = fileIdValue.toString();
                    }
                    if (text != null && !StringsKt.isBlank(text)) {
                        fileId = text;
                    }
                }
                DownloadMediaStoreHooks videoTrack = new DownloadMediaStoreHooks(url, fileId, codec, format, bitrate, requestHeaders);
                choice = v4.a(v4.a, video, url, label, s4.i, dk.a, zc.c, ci.c, bitrate, qualityType, url.width, url.height, gearName, codec, format, 760, null, null, new l3(videoTrack, matchedAudio), requestHeaders, 360448);
            } else {
                choice = v4.a(v4.a, video, url, label, s4.g, dk.a, zc.c, ci.a, bitrate, qualityType, url.width, url.height, gearName, codec, format, 760, null, null, null, requestHeaders, 491520);
            }
            if (choice != null && !choice.d()) {
                choices.add(choice);
            }
        }
        return v4.a.a(choices);
    }
}
