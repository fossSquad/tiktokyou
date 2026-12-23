package com.windukk.mod;

import Z.e9;
import Z.v9;
import Z.w7;

public abstract class w0 {
    public static final e9 a;
    public static final v9 b;
    public static final v9 c;
    public static final v9 d;
    public static final e9 e;
    public static final v9 f;
    public static final v9 g;
    public static final w7 h;
    public static final v9 i;
    public static final e9 j;
    public static final v9 k;
    public static final w7 l;
    public static final w7 m;
    public static final v9 n;
    public static final v9 o;
    public static final v9 p;
    public static final v9 q;
    public static final v9 r;
    public static final v9 s;
    public static final v9 t;
    public static final e9 u;
    public static final v9 v;
    public static final w7 w;
    public static final v9 x;
    public static final v9 y;

    static {
        w7 w7Var = new w7("IM_CONVERSATIONS", "X.0Bqm");
        w7 w7Var2 = new w7("IM_CONVERSATIONS_COMPANION", "X.0FAb");
        a = new e9(w7Var, "INSTANCE", new String[]{"LIZ"});
        b = new v9(w7Var2, "GET", new String[]{"LIZIZ"});
        c = new v9(w7Var, "LIST", new String[]{"LIZJ"});
        d = new v9(w7Var, "CHAT", new String[]{"LIZ"});
        e = new e9(new w7("IM_CONVERSATIONS_IMPL", "X.0Brw"), "CLIENT", new String[]{"LIZIZ"});
        f = new v9(new w7("IM_CLIENT", "X.0Bqu"), "STORE", new String[]{"LIZ"});
        w7 w7Var3 = new w7("IM_CONVERSATION_MANAGER", "X.0CMQ");
        g = new v9(w7Var3, "ALL_CHATS", new String[]{"LJJJJZI"});
        w7 w7Var4 = new w7("IM_CONVERSATION_PROXY", "X.0ugQ");
        h = w7Var4;
        i = new v9(w7Var4, "UNWRAP", new String[]{"LIZJ"});
        j = new e9(new w7("IM_CONVERSATION_STORE", "X.0CMT"), "STORE_DB", new String[]{"LJIJJLI"});
        k = new v9(w7Var3, "READ_TO", new String[]{"LJJLIIIJLJLI"});
        l = new w7("IM_CONVERSATION", "com.bytedance.im.core.conversation.core.model.Conversation");
        w7 w7Var5 = new w7("IM_SESSION", "X.0C8m");
        m = w7Var5;
        n = new v9(new w7("IM_READ_COUNTERS", "X.0MkA"), "MARK", new String[]{"LIZJ"});
        o = new v9(w7Var5, "COMPONENTS", new String[]{"LJIILLIIL"});
        p = new v9(new w7("IM_COMPONENTS", "X.0CA0"), "DATA", new String[]{"LIZ"});
        q = new v9(new w7("IM_DATA", "X.0CCW"), "DATABASE", new String[]{"LIZIZ"});
        r = new v9(new w7("IM_DATABASE", "X.0CDD"), "DAO", new String[]{"LJ"});
        w7 w7Var6 = new w7("IM_MESSAGE_DAO", "X.0FoF");
        s = new v9(w7Var6, "COUNT_AFTER", new String[]{"LJIILJJIL"});
        t = new v9(w7Var6, "NEWER", new String[]{"LJLILLLLZI"});
        u = new e9(new w7("IM_QUERY_RESULT", "X.0HU4"), "ROWS", new String[]{"LIZ"});
        v = new v9(new w7("IM_SHARED_CONTENT", "X.0HpD"), "VIDEO_ID", new String[]{"LIZ"});
        w7 w7Var7 = new w7("DETAIL_FEED_SERVICE", "com.ss.android.ugc.aweme.DetailFeedServiceImpl");
        w = w7Var7;
        x = new v9(new w7("IM_API_EXCEPTION", "X.0Chr"), "ERROR_CODE", new String[]{"getErrorCode"});
        y = new v9(w7Var7, "BATCH", new String[]{"LIZIZ"});
    }
}
