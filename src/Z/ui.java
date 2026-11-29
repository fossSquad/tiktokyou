package Z;

import ni.shikatu.kotlin.enums.EnumEntriesKt;

public enum ui {
    a,b,c,d;

    public static final ui[] e = values();

    static {
        EnumEntriesKt.enumEntries(e);
    }
}
