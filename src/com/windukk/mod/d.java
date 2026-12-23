package com.windukk.mod;

import Z.v9;
import Z.w7;

public abstract class d {
    public static final w7 a;
    public static final v9 b;
    public static final v9 c;
    public static final v9 d;

    static {
        w7 w7Var = new w7("APPLOG_NEW_UTILS_CLASS", "com.ss.android.common.lib.AppLogNewUtils");
        a = w7Var;
        b = new v9(w7Var, "EVENT_JSON", new String[]{"LJFF"});
        c = new v9(w7Var, "EVENT_MAP", new String[]{"LJI"});
        d = new v9(w7Var, "EVENT_BUNDLE", new String[]{"LJ"});
    }
}
