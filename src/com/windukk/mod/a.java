package com.windukk.mod;

import Z.v9;
import Z.w7;
import Z.wb;

public abstract class a {
    public static final v9 b;
    public static final v9 c;
    public static final v9 d;

    static {
        w7 w7Var = new w7("ACCOUNT_USER_SERVICE", "com.ss.android.ugc.aweme.IAccountUserService");
        wb.a("method", "ACCOUNT_LIST", (String[]) new String[]{"LJJIIZI"}.clone());
        b = new v9(w7Var, "IS_LOGGED_IN", new String[]{"isLogin"});
        c = new v9(w7Var, "CURRENT_USER_ID", new String[]{"getCurUserId"});
        d = new v9(w7Var, "CURRENT_USER", new String[]{"getCurUser"});
    }
}
