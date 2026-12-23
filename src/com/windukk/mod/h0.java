package com.windukk.mod;

import Z.e9;
import Z.v9;
import Z.w7;

public abstract class h0 {
    public static final e9 a;
    public static final v9 b;
    public static final v9 c;
    public static final v9 d;
    public static final w7 e;
    public static final v9 f;

    static {
        w7 w7Var = new w7("PROFILE_FEED_API", "X.1MNH");
        a = new e9(w7Var, "INSTANCE", new String[]{"LIZIZ"});
        b = new v9(w7Var, "LIST_FAVORITES", new String[]{"LIZ"});
        c = new v9(w7Var, "LIST_POSTS", new String[]{"LIZJ"});
        d = new v9(w7Var, "LIST_LIKES", new String[]{"LIZLLL"});
        w7 w7Var2 = new w7("PROFILE_LEGACY_FEED_API", "X.09a6");
        e = new w7("PROFILE_FEED_REQUEST_INFO", "X.0M1i");
        f = new v9(w7Var2, "LIST_PRIVATE_POSTS", new String[]{"LJI"});
    }
}
