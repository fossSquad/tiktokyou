package Z;

import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.feed.model.ACLCommonShare;
import com.ss.android.ugc.aweme.feed.model.AnchorCommonStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.PaidContentInfo;
import com.ss.android.ugc.aweme.feed.model.banner.BannerCommonStruct;
import com.ss.android.ugc.aweme.feed.model.cardinsert.CardInsertInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.windukk.hook.HookBridge;
import com.windukk.mod.hooks.FeedHooks;
import com.windukk.mod.hooks.FlagSecureHooks;
import com.windukk.mod.hooks.FontHooks;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public abstract class m5 {
    public static volatile String a;
    public static final List b;
    public static volatile List c;
    public static volatile Field d;
    public static volatile boolean e;
    public static volatile HashSet f;

    static {
        b = Arrays.asList("save", "save_photo", "now_save", "save_no_watermark");
        c = Collections.EMPTY_LIST;
    }

    public static void a() {

        throw new UnsupportedOperationException("Method not decompiled: Z.m5.a():void");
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
        } catch (Exception e2) {
            String decrypt = "Exception during init";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), e2);
        }
    }

    public static void a(java.lang.Object r10, java.lang.reflect.Field r11, java.lang.reflect.Field r12, java.lang.reflect.Field r13, java.lang.reflect.Field r14, java.lang.Class r15, java.lang.reflect.Method r16, java.lang.reflect.Method r17) {

        throw new UnsupportedOperationException("Method not decompiled: Z.m5.a(java.lang.Object, java.lang.reflect.Field, java.lang.reflect.Field, java.lang.reflect.Field, java.lang.reflect.Field, java.lang.Class, java.lang.reflect.Method, java.lang.reflect.Method):void");
    }

    public static java.util.List a(java.util.List r28, java.util.List r29, java.lang.Object r30, java.lang.reflect.Field r31, java.lang.Class r32, java.lang.reflect.Method r33, java.lang.reflect.Method r34, java.lang.Object r35, boolean r36) {

        throw new UnsupportedOperationException("Method not decompiled: Z.m5.a(java.util.List, java.util.List, java.lang.Object, java.lang.reflect.Field, java.lang.Class, java.lang.reflect.Method, java.lang.reflect.Method, java.lang.Object, boolean):java.util.List");
    }

    public static boolean a(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            Field a2 = a((Class) obj.getClass());
            if (a2 == null) {
                return false;
            }
            Object obj2 = a2.get(obj);
            if (!(obj2 instanceof Bundle)) {
                return false;
            }
            Bundle bundle = (Bundle) obj2;
            if ("long_press".equals(bundle.getString("panel_source"))) {
                return true;
            }
            return "long_press".equals(bundle.getString("style_control_entrance"));
        } catch (Throwable th) {
            return false;
        }
    }

    public static Field a(Class cls) {
        Field declaredField;
        if (e) {
            return d;
        }
        while (cls != null && cls != Object.class) {
            try {
                declaredField = cls.getDeclaredField("extras");
            } catch (NoSuchFieldException e2) {
            }
            if (Bundle.class.isAssignableFrom(declaredField.getType())) {
                declaredField.setAccessible(true);
                d = declaredField;
                e = true;
                return declaredField;
            }
            continue;
            cls = cls.getSuperclass();
        }
        return null;
    }

    public static boolean a(Aweme aweme, boolean filterContent) {
        if (aweme == null) {
            return false;
        }
        ac.a();
        if (Z.a.a(aweme) && ac.i()) {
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
        if (live && ac.e().c) {
            return true;
        }
        if (photo && ac.e().e) {
            return true;
        }
        if (story && ac.e().j) {
            return true;
        }
        if (ac.e().R) {
            try {
                if (aweme.getAwemeType() == 110) {
                    return true;
                }
            } catch (Throwable th) {
            }
            try {
                CardInsertInfo cardInsertInfo = aweme.getCardInsertInfo();
                if (cardInsertInfo != null && cardInsertInfo.getCardType() == 92) {
                    return true;
                }
            } catch (Throwable th) {
            }
            try {
                if (aweme.isPaidContent()) {
                    return true;
                }
            } catch (Throwable th) {
            }
            try {
                if (a(aweme.getMPaidContentInfo())) {
                    return true;
                }
            } catch (Throwable th) {
            }
            try {
                List banners = aweme.getBanners();
                if (banners != null) {
                    for (int i = 0; i < banners.size(); i++) {
                        BannerCommonStruct banner = (BannerCommonStruct) banners.get(i);
                        if (banner != null && banner.bannerKey != null && "bottom_banner_series_mini_drama".equals(banner.bannerKey.componentKey)) {
                            return true;
                        }
                    }
                }
            } catch (Throwable th) {
            }
            try {
                List anchors = aweme.getAnchors();
                if (anchors != null) {
                    for (int i = 0; i < anchors.size(); i++) {
                        AnchorCommonStruct anchor = (AnchorCommonStruct) anchors.get(i);
                        if (anchor != null) {
                            int type = anchor.getType();
                            if (type == 55 || type == 117 || type == 126 || type == 136 || type == 138) {
                                return true;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
            }
        }
        long minLikes = ac.e().B;
        long minPlays = ac.e().C;
        long minCreateTime = ac.e().D;
        bc settings = ac.e();
        if (settings.T == null) {
            settings.T = new LinkedHashSet();
        }
        LinkedHashSet filterWords = settings.T;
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
                        Class<?> accountClass = Class.forName("X.09UP");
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
            f = null;
            c = Collections.EMPTY_LIST;
            patterns = c;
        } else if (f != null && f.equals(filterWords)) {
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
            f = new HashSet(filterWords);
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

    public static boolean a(PaidContentInfo paidContentInfo) {
        String episodeNumber;
        if (paidContentInfo == null) {
            return false;
        }
        if (paidContentInfo.getPaidCollectionId() > 0 || paidContentInfo.getCategory() == 1) {
            return true;
        }
        String miniDramaInfo = paidContentInfo.getMiniDramaInfo();
        if ((miniDramaInfo != null && !miniDramaInfo.isEmpty()) || paidContentInfo.getPaidContentMiniDramaInfo() != null || paidContentInfo.getMiniDramaCardInfo() != null || paidContentInfo.isLimitedFreeShortDrama() || paidContentInfo.isPaidCollectionIntro() || paidContentInfo.getShowSeriesPurchaseLabel() || Boolean.TRUE.equals(paidContentInfo.getShouldShowBottomButton())) {
            return true;
        }
        String collectionName = paidContentInfo.getCollectionName();
        return ((collectionName == null || collectionName.isEmpty()) && ((episodeNumber = paidContentInfo.getEpisodeNumber()) == null || episodeNumber.isEmpty())) ? false : true;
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
