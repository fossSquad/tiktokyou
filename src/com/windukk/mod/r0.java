package com.windukk.mod;

import Z.e9;
import Z.v9;
import Z.w7;

public abstract class r0 {
    public static final v9 a = new v9(new w7("COMMENT_REPOST_ELIGIBILITY", "X.1MwV"), "CAN_REPOST", new String[]{"LIZ"});
    public static final v9 b;
    public static final e9 c;
    public static final v9 d;

    static {
        w7 w7Var = new w7("COMMENT_LONG_PRESS_ACTIONS", "X.1MxY");
        b = new v9(w7Var, "TOGGLE_REPOST", new String[]{"LIZ"});
        d = new v9(w7Var, "SHARE_COMMENT", new String[]{"LJIIJJI"});
        c = new e9(new w7("COMMENT_REPOST_STATE", "X.0Y4N"), "IS_REPOSTED", new String[]{"LIZ"});
    }
}
