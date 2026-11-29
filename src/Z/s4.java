package Z;

import ni.shikatu.kotlin.enums.EnumEntriesKt;

public enum s4 {
    a,b,c,d,e,f,g,h,i,j;

    public static final s4[] k = values();

    static {
        EnumEntriesKt.enumEntries(k);
    }
}
