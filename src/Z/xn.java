package Z;
import ni.shikatu.kotlin.enums.EnumEntriesKt;

public final class xn {
    public static final xn b;
    public static final xn c;
    public static final xn d;
    public static final xn e;
    public static final xn f;
    public static final xn g;
    public static final xn h;
    public static final xn i;
    public static final xn j;
    public static final xn k;
    public static final xn l;
    public static final  xn[] m;
    public final String a;

    static {
        xn xnVar = new xn(0, "OFFLINE", "offline");
        b = xnVar;
        xn xnVar2 = new xn(1, "DNS", "dns");
        c = xnVar2;
        xn xnVar3 = new xn(2, "TIMEOUT", "timeout");
        d = xnVar3;
        xn xnVar4 = new xn(3, "TLS", "tls");
        e = xnVar4;
        xn xnVar5 = new xn(4, "REFUSED", "refused");
        f = xnVar5;
        xn xnVar6 = new xn(5, "RESET", "reset");
        g = xnVar6;
        xn xnVar7 = new xn(6, "RATE_LIMIT", "http429");
        h = xnVar7;
        xn xnVar8 = new xn(7, "SERVER", "http5xx");
        i = xnVar8;
        xn xnVar9 = new xn(8, "HTTP", "http4xx");
        j = xnVar9;
        xn xnVar10 = new xn(9, "BAD_DATA", "bad_data");
        k = xnVar10;
        xn xnVar11 = new xn(10, "OTHER", "other");
        l = xnVar11;
        xn[] xnVarArr = {xnVar, xnVar2, xnVar3, xnVar4, xnVar5, xnVar6, xnVar7, xnVar8, xnVar9, xnVar10, xnVar11};
        m = xnVarArr;
        EnumEntriesKt.enumEntries(xnVarArr);
    }

    public xn(int i2, String str, String str2) {
        this.a = str2;
    }

    public static xn valueOf(String str) {
        return (xn) Enum.valueOf(xn.class, str);
    }

    public static xn[] values() {
        return (xn[]) m.clone();
    }
}
