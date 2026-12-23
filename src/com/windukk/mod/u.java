package com.windukk.mod;

import Z.v9;
import Z.w7;

public abstract class u {
    public static final v9 a;
    public static final v9 b;
    public static final v9 c;
    public static final v9 d;

    static {
        w7 w7Var = new w7("HOST_RX_OBSERVABLE", "X.03D3");
        a = new v9(w7Var, "BLOCKING_FIRST", new String[]{"LIZLLL"});
        b = new v9(w7Var, "OBSERVABLE_TIMEOUT", new String[]{"LJLJJLL"});
        w7 w7Var2 = new w7("HOST_RX_SINGLE", "X.06pK");
        c = new v9(w7Var2, "BLOCKING_GET", new String[]{"LJ"});
        d = new v9(w7Var2, "SINGLE_TIMEOUT", new String[]{"LJJIJL"});
    }
}
