package Z;
import ni.shikatu.kotlin.enums.EnumEntriesKt;

public final class ci {
    public static final ci a;
    public static final ci b;
    public static final ci c;
    public static final  ci[] d;

    static {
        ci ciVar = new ci(0, "MUXED");
        a = ciVar;
        ci ciVar2 = new ci(1, "VIDEO_ONLY");
        ci ciVar3 = new ci(2, "AUDIO_ONLY");
        b = ciVar3;
        ci ciVar4 = new ci(3, "DASH_VIDEO_AUDIO");
        c = ciVar4;
        ci[] ciVarArr = {ciVar, ciVar2, ciVar3, ciVar4};
        d = ciVarArr;
        EnumEntriesKt.enumEntries(ciVarArr);
    }

    public ci(int i, String str) {
    }

    public static ci valueOf(String str) {
        return (ci) Enum.valueOf(ci.class, str);
    }

    public static ci[] values() {
        return (ci[]) d.clone();
    }
}
