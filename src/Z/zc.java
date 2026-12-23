package Z;
import ni.shikatu.kotlin.enums.EnumEntriesKt;

public final class zc {
    public static final zc a;
    public static final zc b;
    public static final zc c;
    public static final zc d;
    public static final  zc[] e;

    static {
        zc zcVar = new zc(0, "VERIFIED_ORIGINAL");
        a = zcVar;
        zc zcVar2 = new zc(1, "SERVER_DOWNLOAD");
        b = zcVar2;
        zc zcVar3 = new zc(2, "TRANSCODED_PLAYBACK");
        c = zcVar3;
        zc zcVar4 = new zc(3, "UNKNOWN");
        d = zcVar4;
        zc[] zcVarArr = {zcVar, zcVar2, zcVar3, zcVar4};
        e = zcVarArr;
        EnumEntriesKt.enumEntries(zcVarArr);
    }

    public zc(int i, String str) {
    }

    public static zc valueOf(String str) {
        return (zc) Enum.valueOf(zc.class, str);
    }

    public static zc[] values() {
        return (zc[]) e.clone();
    }
}
