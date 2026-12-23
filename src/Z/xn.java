package Z;

import ni.shikatu.kotlin.enums.EnumEntriesKt;

public enum xn {
    OFFLINE("offline"),
    DNS("dns"),
    TIMEOUT("timeout"),
    TLS("tls"),
    REFUSED("refused"),
    RESET("reset"),
    RATE_LIMIT("http429"),
    SERVER("http5xx"),
    HTTP("http4xx"),
    BAD_DATA("bad_data"),
    OTHER("other");

    public static final xn b = OFFLINE;
    public static final xn c = DNS;
    public static final xn d = TIMEOUT;
    public static final xn e = TLS;
    public static final xn f = REFUSED;
    public static final xn g = RESET;
    public static final xn h = RATE_LIMIT;
    public static final xn i = SERVER;
    public static final xn j = HTTP;
    public static final xn k = BAD_DATA;
    public static final xn l = OTHER;
    public static final xn[] m = values();
    public final String a;

    static {
        EnumEntriesKt.enumEntries(m);
    }

    xn(String str) {
        this.a = str;
    }
}
