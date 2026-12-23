package Z;

import com.windukk.mod.hooks.FeedHooks;

import android.os.Bundle;
import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.feed.model.ACLCommonShare;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.PaidContentInfo;
import com.windukk.hook.HookBridge;
import com.windukk.mod.hooks.FlagSecureHooks;
import com.windukk.mod.hooks.FontHooks;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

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

    public static boolean a(com.ss.android.ugc.aweme.feed.model.Aweme r20, boolean r21) {

        throw new UnsupportedOperationException("Method not decompiled: Z.m5.a(com.ss.android.ugc.aweme.feed.model.Aweme, boolean):boolean");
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
