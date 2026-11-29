package com.windukk.mod;

import Z.e9;
import Z.v9;
import Z.w7;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class o0 {
    public static final e9 a;
    public static final v9 b;
    public static final v9 c;
    public static final v9 d;
    public static final v9 e;
    public static final e9 f;
    public static final v9 g;
    public static final v9 h;

    static {
        w7 w7Var = new w7("UPVOTE_API", "com.ss.android.ugc.aweme.upvote.api.UpvoteApi");
        a = new e9(w7Var, "INSTANCE", new String[]{"LIZIZ"});
        b = new v9(w7Var, "LIST_REPOSTS", new String[]{"getRepostVideoListMerged"});
        c = new v9(w7Var, "REMOVE_REPOST", new String[]{"deleteUpvote"});
        w7 w7Var2 = new w7("UPVOTE_LIST_PARAMS", "X.07if");
        d = new v9(w7Var2, "CARRIER_TYPES", new String[]{"LIZIZ"});
        e = new v9(w7Var2, "LIST_EXPERIMENTS", new String[]{"LIZJ"});
        w7 w7Var3 = new w7("UPVOTE_SCENE", "X.07hu");
        f = new e9(w7Var3, "OWN_PROFILE_SCENE", new String[]{"MY_UPVOTE_TAB"});
        g = new v9(w7Var3, "SCENE_VALUE", new String[]{"getValue"});
        h = new v9(new w7("UPVOTE_OPERATOR", "X.186f"), "REMOVE_EXPERIMENTS", new String[]{"LJLI"});
    }
}
