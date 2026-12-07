package Z;

import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.List;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.text.StringsKt;
import org.json.JSONObject;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.RecReasonsStruct;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import java.util.ArrayList;
import ni.shikatu.kotlin.Pair;
import ni.shikatu.kotlin.TuplesKt;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class fk {
    public final Long a;
    public final Long b;
    public final Double c;
    public final Double d;
    public final Video e;
    public final Double f;
    public final Long g;
    public final List h;
    public final Long i;
    public final JSONObject j;
    public final List k;
    public final boolean l;
    public final Boolean m;
    public final List n;
    public final String o;
    public final String p;
    public final List q;
    public final List r;
    public final Music s;
    public final Double t;
    public final Double u;
    public final List v;

// Video insight snapshot: age (s), plays, plays per hour, engagement rate, duration, fps, recommendation
    // reasons, batch index, recommendation model scores from video.meta, visibility/moderation flags,
    // duet/react/sound/wallpaper/download permissions, sound length, loudness and music/singing/speech ratios.
    // Comparisons of the form !(x >= 0.0) keep the bytecode's NaN handling (optDouble returns NaN when missing).
    public fk(Aweme aweme) {
        long nowSeconds = System.currentTimeMillis() / ((long) 1000);
        long age = nowSeconds - aweme.createTime;
        Long ageValue = Long.valueOf(age);
        if (aweme.createTime <= 0 || age <= 0) {
            ageValue = null;
        }
        this.a = ageValue;
        AwemeStatistics statistics = aweme.statistics;
        Long plays = null;
        if (statistics != null) {
            long playCount = statistics.playCount;
            plays = Long.valueOf(playCount);
            if (playCount < 0) {
                plays = null;
            }
        }
        this.b = plays;
        this.c = (plays == null || ageValue == null) ? null : Double.valueOf((((double) plays.longValue()) * 3600.0d) / ((double) ageValue.longValue()));
        AwemeStatistics counters = aweme.statistics;
        Double engagement = null;
        if (counters != null && plays != null) {
            Long positivePlays = plays.longValue() > 0 ? plays : null;
            if (positivePlays != null) {
                long playCount = positivePlays.longValue();
                double rate = (((((double) counters.diggCount) + ((double) counters.commentCount)) + ((double) counters.shareCount)) + ((double) counters.collectCount) + ((double) counters.repostCount)) / ((double) playCount);
                engagement = Double.valueOf(rate);
                if (!(rate >= 0.0d)) {
                    engagement = null;
                }
            }
        }
        this.d = engagement;
        Video video = aweme.getVideo();
        this.e = video;
        Double durationSeconds = null;
        if (video != null) {
            int duration = video.getDuration();
            Integer positiveDuration = duration > 0 ? Integer.valueOf(duration) : null;
            if (positiveDuration != null) {
                durationSeconds = Double.valueOf(((double) positiveDuration.intValue()) / 1000.0d);
            }
        }
        this.f = durationSeconds;
        Long fps = null;
        if (video != null) {
            List bitRates = video.getBitRate();
            if (bitRates == null) {
                bitRates = CollectionsKt.emptyList();
            }
            ArrayList withFps = new ArrayList();
            for (Object item : bitRates) {
                if (((BitRate) item).getFps() > 0) {
                    withFps.add(item);
                }
            }
            BitRate matching = null;
            int count = withFps.size();
            for (int i = 0; i < count; i++) {
                BitRate candidate = (BitRate) withFps.get(i);
                UrlModel playAddr = candidate.playAddr;
                if (playAddr != null && playAddr.width == video.getWidth() && playAddr.height == video.height) {
                    matching = candidate;
                    break;
                }
            }
            if (matching != null) {
                fps = Long.valueOf(matching.getFps());
            } else {
                ArrayList rates = new ArrayList(CollectionsKt.collectionSizeOrDefault(withFps, 10));
                int size = withFps.size();
                for (int i = 0; i < size; i++) {
                    rates.add(Long.valueOf(((BitRate) withFps.get(i)).getFps()));
                }
                fps = (Long) CollectionsKt.singleOrNull(CollectionsKt.distinct(rates));
            }
        }
        this.g = fps;
        RecReasonsStruct recReasons = aweme.recReasonsStruct;
        List reasons = recReasons != null ? recReasons.reasons : null;
        if (reasons == null) {
            reasons = CollectionsKt.emptyList();
        }
        if (reasons.isEmpty()) {
            reasons = CollectionsKt.listOfNotNull(aweme.recReasonTag);
        }
        this.h = reasons;
        int batchIndex = aweme.batchIndex;
        Integer positiveBatch = batchIndex > 0 ? Integer.valueOf(batchIndex) : null;
        this.i = positiveBatch != null ? Long.valueOf(((long) positiveBatch.intValue()) + 1) : null;
        Video ownVideo = this.e;
        JSONObject meta = a(ownVideo != null ? ownVideo.meta : null);
        this.j = meta;
        dj finish = a("finish", "rec_finish");
        dj comments = a("open_comments", "rec_click_comment_model_score");
        dj skip = a("skip", "rec_skip");
        dj like = a("like", "rec_like_model_score");
        dj follow = a("follow", "rec_follow");
        dj watchTime = null;
        if (meta != null) {
            double stay = meta.optDouble("rec_staytime");
            Double stayValue = Double.valueOf(stay);
            if (Math.abs(stay) > Double.MAX_VALUE) {
                stayValue = null;
            }
            if (stayValue != null && !(stayValue.doubleValue() >= 0.0d)) {
                stayValue = null;
            }
            if (stayValue != null) {
                double seconds = stayValue.doubleValue();
                Double videoSeconds = this.f;
                watchTime = new dj("watch_time", seconds, videoSeconds != null ? Double.valueOf(seconds / videoSeconds.doubleValue()) : null, true);
            }
        }
        this.k = CollectionsKt.listOfNotNull(new dj[]{finish, comments, skip, like, follow, watchTime});
        boolean recommendable = !aweme.isNrNff;
        this.l = recommendable;
        AwemeStatus status = aweme.status;
        Boolean allowRecommend = status != null ? Boolean.valueOf(status.allowRecommend == 0) : null;
        this.m = allowRecommend;
        List regions = aweme.geofencingRegions;
        this.n = regions;
        String visibility;
        if ((status != null && status.isSelfSee) || (status != null && status.privateStatus == 1)) {
            visibility = "only_me";
        } else if (aweme.isInnerCircle) {
            visibility = "close_friends";
        } else if (status != null && status.privateStatus == 2) {
            visibility = "friends";
        } else if (status != null && status.privateStatus == 0) {
            visibility = "everyone";
        } else {
            visibility = null;
        }
        this.o = visibility;
        String moderation;
        if (status != null && status.isDelete) {
            moderation = "removed";
        } else if (status != null && status.isProhibited) {
            moderation = "prohibited";
        } else if (status != null && status.isInReviewing) {
            moderation = "reviewing";
        } else if (status != null) {
            moderation = "not_reviewing";
        } else {
            moderation = null;
        }
        this.p = moderation;
        Boolean recommendableValue = Boolean.valueOf(recommendable);
        Boolean publicPost = status != null ? Boolean.valueOf(status.privateStatus == 0 && !aweme.isInnerCircle) : null;
        Boolean noGeofence = regions != null ? Boolean.valueOf(regions.isEmpty()) : null;
        Boolean notReviewing = status != null ? Boolean.valueOf(!status.isInReviewing) : null;
        Boolean notProhibited = status != null ? Boolean.valueOf(!status.isProhibited) : null;
        Boolean notDeleted = status != null ? Boolean.valueOf(!status.isDelete) : null;
        Boolean notSelfSee = status != null ? Boolean.valueOf(!status.isSelfSee) : null;
        this.q = CollectionsKt.listOfNotNull(new Boolean[]{recommendableValue, allowRecommend, publicPost, noGeofence, notReviewing, notProhibited, notDeleted, notSelfSee});
        VideoControl control = aweme.videoControl;
        List permissions = null;
        if (control != null) {
            permissions = CollectionsKt.listOfNotNull(new String[]{
                    control.isAllowDuet ? "duet" : null,
                    control.isAllowReact ? "react" : null,
                    control.isAllowMusic ? "use_sound" : null,
                    control.isAllowDynamicWallpaper ? "wallpaper" : null,
                    Intrinsics.areEqual(control.allowDownload, Boolean.TRUE) ? "download" : null});
        }
        this.r = permissions;
        this.s = aweme.music;
        long soundLength = ((long) aweme.musicEndTime) - ((long) aweme.musicBeginTime);
        Long positiveLength = soundLength > 0 ? Long.valueOf(soundLength) : null;
        this.t = positiveLength != null ? Double.valueOf(((double) positiveLength.longValue()) / 1000.0d) : this.f;
        JSONObject volume = a(meta != null ? meta.optString("VolumeInfoJson") : null);
        Double loudness = null;
        if (meta != null) {
            double value = meta.optDouble("loudness");
            loudness = Double.valueOf(value);
            if (Math.abs(value) > Double.MAX_VALUE) {
                loudness = null;
            }
        }
        if (loudness == null && volume != null) {
            double value = volume.optDouble("Loudness");
            loudness = Double.valueOf(value);
            if (Math.abs(value) > Double.MAX_VALUE) {
                loudness = null;
            }
        }
        this.u = loudness;
        JSONObject aed = null;
        if (volume != null) {
            JSONObject metrics = volume.optJSONObject("Metrics");
            if (metrics != null) {
                aed = metrics.optJSONObject("AEDInfo");
            }
        }
        Pair musicShare = null;
        if (aed != null) {
            Double ratio = a(aed, "MusicRatio");
            if (ratio != null && ratio.doubleValue() > 0.0d) {
                musicShare = TuplesKt.to("music", Double.valueOf(ratio.doubleValue()));
            }
        }
        Pair singingShare = null;
        if (aed != null) {
            Double ratio = a(aed, "SingingRatio");
            if (ratio != null && ratio.doubleValue() > 0.0d) {
                singingShare = TuplesKt.to("singing", Double.valueOf(ratio.doubleValue()));
            }
        }
        Pair speechShare = null;
        if (aed != null) {
            Double ratio = a(aed, "SpeechRatio");
            if (ratio != null && ratio.doubleValue() > 0.0d) {
                speechShare = TuplesKt.to("speech", Double.valueOf(ratio.doubleValue()));
            }
        }
        this.v = CollectionsKt.listOfNotNull(new Pair[]{musicShare, singingShare, speechShare});
    }

    public final dj a(String str, String str2) {
        Double a;
        JSONObject jSONObject = this.j;
        if (jSONObject == null || (a = a(jSONObject, str2)) == null) {
            return null;
        }
        double doubleValue = a.doubleValue();
        return new dj(str, doubleValue, Double.valueOf(doubleValue), false);
    }

    public static Double a(JSONObject jSONObject, String str) {
        double optDouble = jSONObject.optDouble(str);
        Double valueOf = Double.valueOf(optDouble);
        if (Math.abs(optDouble) > Double.MAX_VALUE) {
            valueOf = null;
        }
        if (valueOf != null) {
            double doubleValue = valueOf.doubleValue();
            if (0.0d <= doubleValue && doubleValue <= 1.0d) {
                return valueOf;
            }
        }
        return null;
    }

    public static JSONObject a(String str) {
        Object obj;
        if (str == null) {
            return null;
        }
        if (StringsKt.isBlank(str)) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor(new JSONObject(str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        return (JSONObject) (ResultCompat.isFailure(obj) ? null : obj);
    }
}
