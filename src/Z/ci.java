package Z;

import ni.shikatu.kotlin.enums.EnumEntriesKt;

public enum ci {
    a,b,c;

    public static final ci[] d = values();

    static {
        EnumEntriesKt.enumEntries(d);
    }
}
