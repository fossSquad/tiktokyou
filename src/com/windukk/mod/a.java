package com.windukk.mod;

import Z.v9;
import Z.w7;
import Z.wb;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class a {
    public static final v9 b;
    public static final v9 c;
    public static final v9 d;

    static {
        w7 w7Var = new w7("ACCOUNT_USER_SERVICE", "com.ss.android.ugc.aweme.IAccountUserService");
        wb.a("method", "ACCOUNT_LIST", (String[]) new String[]{"LJJII"}.clone());
        b = new v9(w7Var, "IS_LOGGED_IN", new String[]{"isLogin"});
        c = new v9(w7Var, "CURRENT_USER_ID", new String[]{"getCurUserId"});
        d = new v9(w7Var, "CURRENT_USER", new String[]{"getCurUser"});
    }
}
