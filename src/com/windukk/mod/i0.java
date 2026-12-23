package com.windukk.mod;

import Z.v9;
import Z.w7;

public abstract class i0 {
    public static final w7 a;
    public static final w7 b;
    public static final v9 c;
    public static final v9 d;
    public static final v9 e;
    public static final v9 f;

    static {
        w7 w7Var = new w7("PROFILE_PAGER", "com.ss.android.ugc.profile.platform.business.tabs.container.AwemePagerAssem");
        a = w7Var;
        b = new w7("OWN_PROFILE_PAGER", "com.ss.android.ugc.profile.platform.business.tabs.container.MineAwemePagerAssem");
        c = new v9(w7Var, "BIND_TABS", new String[]{"pv"});
        d = new v9(w7Var, "TAB_BAR", new String[]{"Bu"});
        e = new v9(w7Var, "FRAGMENT_AT", new String[]{"eu"});
        f = new v9(w7Var, "USER", new String[]{"getUser"});
    }
}
