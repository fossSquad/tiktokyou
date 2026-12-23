package Z;
import ni.shikatu.kotlin.enums.EnumEntriesKt;

public final class cd {
    public static final cd a;
    public static final cd b;
    public static final cd c;
    public static final cd d;
    public static final  cd[] e;
    public static final cd f;

    static {
        cd cdVar = new cd(0, "UP_TO_DATE");
        a = cdVar;
        cd cdVar2 = new cd(1, "OTA_AVAILABLE");
        f = cdVar2;
        cd cdVar3 = new cd(2, "OTA_INSTALLED");
        b = cdVar3;
        cd cdVar4 = new cd(3, "APK_AVAILABLE");
        c = cdVar4;
        cd cdVar5 = new cd(4, "FAILED");
        d = cdVar5;
        cd[] cdVarArr = {cdVar, cdVar2, cdVar3, cdVar4, cdVar5};
        e = cdVarArr;
        EnumEntriesKt.enumEntries(cdVarArr);
    }

    public cd(int i, String str) {
    }

    public static cd valueOf(String str) {
        return (cd) Enum.valueOf(cd.class, str);
    }

    public static cd[] values() {
        return (cd[]) e.clone();
    }
}
