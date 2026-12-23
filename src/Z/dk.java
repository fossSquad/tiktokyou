package Z;
import ni.shikatu.kotlin.enums.EnumEntriesKt;

public final class dk {
    public static final dk a;
    public static final dk b;
    public static final dk c;
    public static final  dk[] d;

    static {
        dk dkVar = new dk(0, "CONFIRMED_CLEAN");
        a = dkVar;
        dk dkVar2 = new dk(1, "KNOWN_WATERMARKED");
        b = dkVar2;
        dk dkVar3 = new dk(2, "POST_PROCESS_REQUIRED");
        dk dkVar4 = new dk(3, "UNKNOWN");
        c = dkVar4;
        dk[] dkVarArr = {dkVar, dkVar2, dkVar3, dkVar4};
        d = dkVarArr;
        EnumEntriesKt.enumEntries(dkVarArr);
    }

    public dk(int i, String str) {
    }

    public static dk valueOf(String str) {
        return (dk) Enum.valueOf(dk.class, str);
    }

    public static dk[] values() {
        return (dk[]) d.clone();
    }
}
