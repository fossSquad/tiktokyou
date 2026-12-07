package Z;
import com.windukk.mod.hooks.FeedHooks;

import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.feed.model.ACLCommonShare;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.windukk.hook.HookBridge;
import com.windukk.hook.ReplaceMethod;
import com.windukk.mod.hooks.FlagSecureHooks;
import com.windukk.mod.hooks.FontHooks;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.PlayListInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import java.lang.reflect.Modifier;
import java.util.LinkedHashSet;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class m5 {
    public static volatile String a;
    public static final List b;
    public static volatile List c;
    public static volatile HashSet d;

    static {
        b = Arrays.asList("save", "save_photo");
        c = Collections.EMPTY_LIST;
    }

    public static void a() {
        try {
            HookBridge.hookMethod(db.b.a(db.a.a(), String.class), new c5());
        } catch (Throwable th) {
            String decrypt = "Panel_download_bar feature-gate hook failed: %s";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
        try {
            HookBridge.hookMethod(cb.b.a(cb.a.a(), new Class[0]), ReplaceMethod.returnConstant(Boolean.FALSE));
        } catch (Throwable th2) {
            String decrypt2 = "Share-download account-gate hook failed";
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(decrypt2), th2);
        }
        try {
            HookBridge.hookMethod(Class.forName("com.ss.android.ugc.aweme.feed.model.AwemeExtKt").getMethod("isSharedStoryVisible", Aweme.class), ReplaceMethod.returnConstant(Boolean.TRUE));
        } catch (Throwable th3) {
            String decrypt3 = "isSharedStoryVisible hook failed";
            Object obj3 = g7.a;
            g7.a(6, String.valueOf(decrypt3), th3);
        }
        try {
            Class a2 = com.windukk.mod.l0.a.a();
            Method a3 = com.windukk.mod.l0.b.a(a2, new Class[0]);
            v9 v9Var = com.windukk.mod.m0.a;
            Method a4 = v9Var.a(Class.forName(v9Var.a.b), List.class);
            e9 e9Var = com.windukk.mod.m0.b;
            HookBridge.hookMethod(a4, new com.windukk.mod.hooks.c(a2, a3, e9Var.a(Class.forName(e9Var.a.b))));
        } catch (Throwable th4) {
            String decrypt4 = "Share-panel download order hook failed";
            Object obj4 = g7.a;
            g7.a(6, String.valueOf(decrypt4), th4);
        }
    }

    public static void b() {
        try {
            HookBridge.hookAllMethods(FeedItemList.class, "getAwemeList", new d5());
            HookBridge.hookAllMethods(FeedItemList.class, "setItems", new e5());
            HookBridge.hookAllMethods(FeedItemList.class, "getItems", new f5());
            HookBridge.hookAllMethods(FeedItemList.class, "setPreloadAds", new g5());
            HookBridge.hookAllMethods(FeedItemList.class, "getPreloadAds", new h5());
            HookBridge.hookAllMethods(FeedItemList.class, "setHasAd", new i5());
            HookBridge.hookAllMethods(FeedItemList.class, "isHasAd", new j5());
            HookBridge.hookAllMethods(AwemeRawAd.class, "getRollType", new k5());
            FlagSecureHooks l5Var = new FlagSecureHooks();
            x4 x4Var = new x4();
            HookBridge.hookAllMethods(AwemeCommerceStruct.class, "getMidRollType", l5Var);
            HookBridge.hookAllMethods(AwemeCommerceStruct.class, "isEnableMidRoll", x4Var);
            String[] strArr = {"getAdInfo", "getAdExtInfo", "getCommercialInfo"};
            for (int i = 0; i < 3; i++) {
                try {
                    HookBridge.hookAllMethods(Aweme.class, strArr[i], new y4());
                } catch (Throwable th) {
                }
            }
            HookBridge.hookMethod(ACLCommonShare.class.getMethod("getCode", null), new z4());
            HookBridge.hookMethod(ACLCommonShare.class.getMethod("getShowType", null), new FeedHooks());
            HookBridge.hookMethod(ACLCommonShare.class.getMethod("getTranscode", null), new b5());
            a();
            FontHooks.a();
        } catch (Exception e) {
            String decrypt = "Exception during init";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), e);
        }
    }

    public static boolean a(Aweme aweme, boolean filterContent) {
        if (aweme == null) {
            return false;
        }
        if (Z.a.a(aweme)) {
            ac acVar = ac.a();
            acVar.getClass();
            ac.e();
            return true;
        }
        if (!filterContent) {
            return false;
        }
        try {
            int type = aweme.getAwemeType();
            if (type == 104 || type == 105) {
                return true;
            }
        } catch (Throwable th) {
        }
        boolean live;
        try {
            live = aweme.getLiveId() != 0 || aweme.newLiveRoomData != null || aweme.getRoomFeedCellStruct() != null || (aweme.getAuthorLive() != null && aweme.getAuthorLive().booleanValue()) || aweme.isLiveReplay() || aweme.getLiveExtraInfoStruct() != null;
        } catch (Throwable th) {
            live = false;
        }
        boolean photo;
        try {
            photo = aweme.getPhotoModeImageInfo() != null;
        } catch (Throwable th) {
            photo = false;
        }
        boolean story;
        try {
            story = aweme.getIsTikTokStory() || aweme.getUserStory() != null || aweme.getStory() != null;
        } catch (Throwable th) {
            story = false;
        }
        MixStruct mixInfo;
        try {
            mixInfo = aweme.getMixInfo();
        } catch (Throwable th) {
            mixInfo = null;
        }
        boolean mix;
        if (mixInfo == null || TextUtils.isEmpty(mixInfo.mixId)) {
            mix = false;
        } else if (mixInfo.mixType != 0) {
            mix = true;
        } else {
            MixStatisStruct statis = mixInfo.statis;
            if (statis != null && (statis.currentEpisode > 0 || statis.updatedToEpisode > 0 || statis.hasUpdatedEpisode > 0 || statis.lastReadEpisode > 0)) {
                mix = true;
            } else {
                boolean notPlaylist;
                try {
                    PlayListInfo playlist = aweme.getPlaylist_info();
                    notPlaylist = playlist == null || TextUtils.isEmpty(playlist.getMixId());
                } catch (Throwable th) {
                    notPlaylist = true;
                }
                mix = notPlaylist;
            }
        }
        boolean paid;
        try {
            paid = aweme.isPaidContent() || aweme.getMPaidContentInfo() != null;
        } catch (Throwable th) {
            paid = false;
        }
        if (live && y5.a().c) {
            return true;
        }
        if (photo && y5.a().e) {
            return true;
        }
        if (story && y5.a().j) {
            return true;
        }
        if (mix) {
            ac acVar2 = ac.a();
            acVar2.getClass();
        }
        if (paid) {
            ac acVar3 = ac.a();
            acVar3.getClass();
            ac.e();
        }
        long minLikes = y5.a().B;
        long minPlays = ac.e().C;
        long minCreateTime = ac.e().D;
        bc settings = ac.e();
        if (settings.R == null) {
            settings.R = new LinkedHashSet();
        }
        LinkedHashSet filterWords = settings.R;
        AwemeStatistics statistics = aweme.getStatistics();
        User author = aweme.getAuthor();
        if (author != null) {
            if (author.getFollowStatus() != 0) {
                return false;
            }
            String authorUid = author.getUid();
            if (!TextUtils.isEmpty(authorUid)) {
                String currentUid = a;
                if (TextUtils.isEmpty(currentUid)) {
                    currentUid = null;
                    try {
                        e9 e9Var = l9.a;
                        Class<?> accountClass = Class.forName("X.03sH");
                        v9 getter = l9.b;
                        Method instanceGetter = getter.a(accountClass, new Class[0]);
                        Object account;
                        boolean resolved = true;
                        if (Modifier.isStatic(instanceGetter.getModifiers())) {
                            account = instanceGetter.invoke(null, (Object[]) null);
                        } else {
                            Object holder = l9.a.a(accountClass).get(null);
                            if (holder == null) {
                                a = null;
                                account = null;
                                resolved = false;
                            } else {
                                account = getter.a(holder.getClass(), new Class[0]).invoke(holder, (Object[]) null);
                            }
                        }
                        if (resolved) {
                            if (account == null) {
                                a = null;
                            } else if (!Boolean.TRUE.equals(se.a(account.getClass(), "isLogin", new Class[0]).invoke(account, (Object[]) null))) {
                                a = null;
                            } else {
                                Object id = se.a(account.getClass(), "getCurUserId", new Class[0]).invoke(account, (Object[]) null);
                                if (id instanceof String && !((String) id).trim().isEmpty()) {
                                    currentUid = ((String) id).trim();
                                    a = currentUid;
                                } else {
                                    a = null;
                                }
                            }
                        }
                    } catch (Throwable th) {
                        Object obj = g7.a;
                        g7.a(6, String.valueOf("Failed to resolve current user uid"), th);
                    }
                }
                if (!TextUtils.isEmpty(currentUid) && TextUtils.equals(authorUid, currentUid)) {
                    return false;
                }
            }
        }
        if (statistics != null) {
            if (minLikes != 0 && minLikes > statistics.getDiggCount()) {
                return true;
            }
            if (minPlays != 0 && minPlays > statistics.getPlayCount()) {
                return true;
            }
        }
        if (minCreateTime != 0 && minCreateTime > aweme.getCreateTime()) {
            return true;
        }
        List patterns;
        if (filterWords == null || filterWords.isEmpty()) {
            d = null;
            c = Collections.EMPTY_LIST;
            patterns = c;
        } else if (d != null && d.equals(filterWords)) {
            patterns = c;
        } else {
            ArrayList compiled = new ArrayList(filterWords.size());
            for (Object wordObject : filterWords) {
                String word = (String) wordObject;
                if (word == null || word.isEmpty()) {
                    continue;
                }
                try {
                    compiled.add(Pattern.compile(word, 66));
                } catch (PatternSyntaxException e) {
                    compiled.add(Pattern.compile(Pattern.quote(word), 66));
                }
            }
            c = compiled;
            d = new HashSet(filterWords);
            patterns = compiled;
        }
        if (patterns.isEmpty()) {
            return false;
        }
        String desc;
        try {
            desc = aweme.getDesc();
        } catch (Throwable th) {
            desc = null;
        }
        String title = null;
        try {
            title = aweme.getTitle();
        } catch (Throwable th) {
        }
        if ((desc == null || desc.isEmpty()) && (title == null || title.isEmpty())) {
            return false;
        }
        for (int i = 0; i < patterns.size(); i++) {
            Pattern pattern = (Pattern) patterns.get(i);
            if (desc != null && !desc.isEmpty() && pattern.matcher(desc).find()) {
                return true;
            }
            if (title != null && !title.isEmpty() && pattern.matcher(title).find()) {
                return true;
            }
        }
        return false;
    }

    public static List a(List list, boolean z) {
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            ArrayList arrayList = null;
            for (int i = 0; i < size; i++) {
                Aweme aweme = (Aweme) list.get(i);
                if (a(aweme, z)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList(Math.max(0, size - 1));
                        for (int i2 = 0; i2 < i; i2++) {
                            arrayList.add((Aweme) list.get(i2));
                        }
                    }
                } else if (arrayList != null) {
                    arrayList.add(aweme);
                }
            }
            if (arrayList != null) {
                return arrayList;
            }
        }
        return list;
    }
}
