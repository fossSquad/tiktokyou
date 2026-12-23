package com.windukk.mod;

import Z.e9;
import Z.w7;

public abstract class d1 {
    public static final w7 a;
    public static final e9 b;
    public static final e9 c;
    public static final e9 d;
    public static final e9 e;

    static {
        w7 w7Var = new w7("SHARE_PANEL_CONFIG", "X.0QHO");
        a = w7Var;
        b = new e9(w7Var, "SHARE_PANEL_CONFIG_ACTIONS", new String[]{"LJFF"});
        c = new e9(w7Var, "SHARE_PANEL_CONFIG_ACTION_GROUP_INDICES", new String[]{"LJI"});
        d = new e9(w7Var, "SHARE_PANEL_CONFIG_ACTION_ORIENTATION", new String[]{"LJII"});
        e = new e9(w7Var, "SHARE_PANEL_CONFIG_SHARE_PACKAGE", new String[]{"LJIJJ"});
    }
}
