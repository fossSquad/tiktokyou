package com.windukk.mod;

import Z.v9;
import Z.w7;

public abstract class f0 {
    public static final w7 a;
    public static final v9 b;
    public static final v9 c;

    static {
        w7 w7Var = new w7("MENTION_STICKER_PARAM", "com.ss.android.ugc.aweme.creative.model.stickers.MentionStickerParam");
        a = w7Var;
        b = new v9(w7Var, "MENTION_STICKER_SET_NICKNAME", new String[]{"setNickname"});
        c = new v9(w7Var, "MENTION_STICKER_SET_USER_NAME", new String[]{"setUserName"});
    }
}
