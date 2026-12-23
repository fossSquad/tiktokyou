package com.windukk.mod;

import Z.v9;
import Z.w7;

public abstract class e {
    public static final w7 a;
    public static final v9 b;
    public static final v9 c;

    static {
        w7 w7Var = new w7("AWEME_CACHE", "X.07pc");
        a = w7Var;
        b = new v9(w7Var, "AWEME_CACHE_INSTANCE", new String[]{"LIZ"});
        c = new v9(new w7("AWEME_CACHE_STORE", "X.07pe"), "AWEME_CACHE_STORE_GET", new String[]{"LIZ"});
    }
}
