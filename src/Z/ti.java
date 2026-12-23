package Z;

import ni.shikatu.kotlin.enums.EnumEntriesKt;

public enum ti {
    IDLE,
    MENU,
    SELECTING;

    public static final ti a = IDLE;
    public static final ti b = MENU;
    public static final ti c = SELECTING;
    public static final ti[] d = values();

    static {
        EnumEntriesKt.enumEntries(d);
    }
}
