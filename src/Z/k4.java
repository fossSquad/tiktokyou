package Z;
import ni.shikatu.kotlin.enums.EnumEntriesKt;

public final class k4 {
    public static final k4 a;
    public static final k4 b;
    public static final k4 c;
    public static final  k4[] d;

    static {
        k4 k4Var = new k4(0, "SHOWN");
        a = k4Var;
        k4 k4Var2 = new k4(1, "SCHEDULED");
        b = k4Var2;
        k4 k4Var3 = new k4(2, "UNAVAILABLE");
        c = k4Var3;
        k4[] k4VarArr = {k4Var, k4Var2, k4Var3};
        d = k4VarArr;
        EnumEntriesKt.enumEntries(k4VarArr);
    }

    public k4(int i, String str) {
    }

    public static k4 valueOf(String str) {
        return (k4) Enum.valueOf(k4.class, str);
    }

    public static k4[] values() {
        return (k4[]) d.clone();
    }
}
