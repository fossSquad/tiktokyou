package com.windukk.mod;

import Z.e9;
import Z.v9;
import Z.w7;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class s {
    public static final e9 a = new e9(new w7("FEED_ACTION_API", "com.ss.android.ugc.aweme.feed.api.FeedActionApi"), "INSTANCE", new String[]{"LIZIZ"});
    public static final v9 b;
    public static final v9 c;

    static {
        w7 w7Var = new w7("FEED_ACTION_RETROFIT", "com.ss.android.ugc.aweme.feed.api.FeedActionApi$RetrofitApi");
        b = new v9(w7Var, "DELETE_POST", new String[]{"deleteItem"});
        c = new v9(w7Var, "DIGG_POST", new String[]{"LIZIZ"});
    }
}
