package Z;

import ni.shikatu.kotlin.enums.EnumEntriesKt;

public enum ui {
    PENCIL,
    CROSS,
    CONFIRM,
    RESET;

    public static final ui a = PENCIL;
    public static final ui b = CROSS;
    public static final ui c = CONFIRM;
    public static final ui d = RESET;
    public static final ui[] e = values();

    static {
        EnumEntriesKt.enumEntries(e);
    }
}
