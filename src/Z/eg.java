package Z;

import ni.shikatu.kotlin.enums.EnumEntriesKt;

public enum eg {
    a,b,c;

    public static final eg[] d = values();

    static {
        EnumEntriesKt.enumEntries(d);
    }
}
