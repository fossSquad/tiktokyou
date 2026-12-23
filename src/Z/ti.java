package Z;

import ni.shikatu.kotlin.enums.EnumEntriesKt;

public final class ti {
    public static final ti a;
    public static final ti b;
    public static final ti c;
    public static final  ti[] d;

    static {
        ti tiVar = new ti(0, "IDLE");
        a = tiVar;
        ti tiVar2 = new ti(1, "MENU");
        b = tiVar2;
        ti tiVar3 = new ti(2, "SELECTING");
        c = tiVar3;
        ti[] tiVarArr = {tiVar, tiVar2, tiVar3};
        d = tiVarArr;
        EnumEntriesKt.enumEntries(tiVarArr);
    }

    public ti(int i, String str) {
    }

    public static ti valueOf(String str) {
        return (ti) Enum.valueOf(ti.class, str);
    }

    public static ti[] values() {
        return (ti[]) d.clone();
    }
}
