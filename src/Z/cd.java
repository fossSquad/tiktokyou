package Z;

import ni.shikatu.kotlin.enums.EnumEntriesKt;

public enum cd {
    a,b,c,d,f;

    public static final cd[] e = values();

    static {
        EnumEntriesKt.enumEntries(e);
    }
}
