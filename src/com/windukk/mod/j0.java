package com.windukk.mod;

import Z.v9;
import Z.w7;

public abstract class j0 {
    public static final w7 a;
    public static final v9 b;
    public static final w7 c;
    public static final v9 d;
    public static final w7 e;
    public static final v9 f;

    static {
        w7 w7Var = new w7("PROFILE_POST_LIST", "com.ss.android.ugc.profile.business.profile.tab.AwemeListFragmentImpl");
        a = w7Var;
        b = new v9(w7Var, "REFRESH_POSTS", new String[]{"M1"});
        w7 w7Var2 = new w7("PROFILE_GRID_LIST", "com.ss.android.ugc.profile.platform.framework.aweme.profile.tab.profiletab.ProfileBaseAwemeListFragment");
        c = w7Var2;
        d = new v9(w7Var2, "REFRESH_GRID", new String[]{"o00"});
        w7 w7Var3 = new w7("PROFILE_REPOST_LIST", "com.ss.android.ugc.aweme.upvote.detail.reposttab.RepostProfileListFragment");
        e = w7Var3;
        f = new v9(w7Var3, "REPOST_VIEW_MODEL", new String[]{"yZ"});
    }
}
