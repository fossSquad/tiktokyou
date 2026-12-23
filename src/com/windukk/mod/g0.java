package com.windukk.mod;

import Z.v9;
import Z.w7;

public abstract class g0 {
    public static final w7 a;
    public static final v9 b;

    static {
        w7 w7Var = new w7("PLAYER_LISTENER_DISPATCHER", "X.03nt");
        a = w7Var;
        b = new v9(w7Var, "PLAYER_LISTENER_DISPATCHER_PROGRESS", new String[]{"onPlayProgressChange"});
    }
}
