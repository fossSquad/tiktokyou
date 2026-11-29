package Z;

import ni.shikatu.kotlin.enums.EnumEntriesKt;

public enum dk {
    a,b,c;

    public static final dk[] d = values();

    static {
        EnumEntriesKt.enumEntries(d);
    }
}
