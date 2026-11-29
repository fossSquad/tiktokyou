package Z;

import ni.shikatu.kotlin.enums.EnumEntriesKt;

public enum xn {
    b("offline"),
    c("dns"),
    d("timeout"),
    e("tls"),
    f("refused"),
    g("reset"),
    h("http429"),
    i("http5xx"),
    j("http4xx"),
    k("bad_data"),
    l("other");

    public static final xn[] m = values();
    public final String a;

    xn(String value) {
        this.a = value;
    }

    static {
        EnumEntriesKt.enumEntries(m);
    }
}
