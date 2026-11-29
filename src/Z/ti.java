package Z;

import ni.shikatu.kotlin.enums.EnumEntriesKt;

public enum ti {
    a,b,c;

    public static final ti[] d = values();

    static {
        EnumEntriesKt.enumEntries(d);
    }
}
