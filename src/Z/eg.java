package Z;
import ni.shikatu.kotlin.enums.EnumEntriesKt;

public final class eg {
    public static final eg a;
    public static final eg b;
    public static final eg c;
    public static final  eg[] d;

    static {
        eg egVar = new eg(0, "SUCCESS");
        a = egVar;
        eg egVar2 = new eg(1, "FAILURE");
        b = egVar2;
        eg egVar3 = new eg(2, "CANCEL");
        c = egVar3;
        eg[] egVarArr = {egVar, egVar2, egVar3};
        d = egVarArr;
        EnumEntriesKt.enumEntries(egVarArr);
    }

    public eg(int i, String str) {
    }

    public static eg valueOf(String str) {
        return (eg) Enum.valueOf(eg.class, str);
    }

    public static eg[] values() {
        return (eg[]) d.clone();
    }
}
