package Z;
import ni.shikatu.kotlin.enums.EnumEntriesKt;

public final class s4 {
    public static final s4 a;
    public static final s4 b;
    public static final s4 c;
    public static final s4 d;
    public static final s4 e;
    public static final s4 f;
    public static final s4 g;
    public static final s4 h;
    public static final s4 i;
    public static final s4 j;
    public static final  s4[] k;

    static {
        s4 s4Var = new s4(0, "OFFICIAL_SELECTED");
        a = s4Var;
        s4 s4Var2 = new s4(1, "NO_WATERMARK_ADDRESS");
        b = s4Var2;
        s4 s4Var3 = new s4(2, "DOWNLOAD_ADDRESS");
        c = s4Var3;
        s4 s4Var4 = new s4(3, "NEW_DOWNLOAD_ADDRESS");
        d = s4Var4;
        s4 s4Var5 = new s4(4, "MISC_SCENE");
        e = s4Var5;
        s4 s4Var6 = new s4(5, "PROGRESSIVE_BITRATE");
        f = s4Var6;
        s4 s4Var7 = new s4(6, "WEB_PROGRESSIVE");
        g = s4Var7;
        s4 s4Var8 = new s4(7, "PLAYBACK");
        h = s4Var8;
        s4 s4Var9 = new s4(8, "DASH");
        i = s4Var9;
        s4 s4Var10 = new s4(9, "AUDIO");
        j = s4Var10;
        s4[] s4VarArr = {s4Var, s4Var2, s4Var3, s4Var4, s4Var5, s4Var6, s4Var7, s4Var8, s4Var9, s4Var10};
        k = s4VarArr;
        EnumEntriesKt.enumEntries(s4VarArr);
    }

    public s4(int i2, String str) {
    }

    public static s4 valueOf(String str) {
        return (s4) Enum.valueOf(s4.class, str);
    }

    public static s4[] values() {
        return (s4[]) k.clone();
    }
}
