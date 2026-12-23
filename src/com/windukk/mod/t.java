package com.windukk.mod;

import Z.v9;
import Z.w7;

public abstract class t {
    public static final w7 a;
    public static final v9 b;
    public static final v9 c;
    public static final v9 d;
    public static final v9 e;
    public static final v9 f;
    public static final v9 g;
    public static final v9 h;

    static {
        w7 w7Var = new w7("FEED_PLAYER_MANAGER", "X.03Pu");
        a = w7Var;
        b = new v9(w7Var, "FEED_PLAYER_MANAGER_CURRENT", new String[]{"LJJIIZI"});
        c = new v9(w7Var, "FEED_PLAYER_MANAGER_SEEK", new String[]{"seek"});
        d = new v9(w7Var, "FEED_PLAYER_MANAGER_DURATION", new String[]{"getDuration"});
        e = new v9(w7Var, "FEED_PLAYER_MANAGER_POSITION", new String[]{"getCurrentPosition"});
        f = new v9(w7Var, "FEED_PLAYER_MANAGER_SOURCE_ID", new String[]{"LJLLI"});
        g = new v9(w7Var, "FEED_PLAYER_MANAGER_IS_PLAYING", new String[]{"isPlaying"});
        h = new v9(w7Var, "FEED_PLAYER_MANAGER_PAUSE", new String[]{"LJJLIIIJILLIZJL"});
    }
}
