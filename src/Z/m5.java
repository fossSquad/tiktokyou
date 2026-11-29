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

    public static boolean a(com.ss.android.ugc.aweme.feed.model.Aweme r20, boolean r21) {

        throw new UnsupportedOperationException("Method not decompiled: Z.m5.a(com.ss.android.ugc.aweme.feed.model.Aweme, boolean):boolean");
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
