package Z;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class ad {
    public final long a;
    public final long b;
    public final String c;

    public ad(long j, long j2, String str) {
        this.a = j;
        this.b = j2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ad)) {
            return false;
        }
        ad adVar = (ad) obj;
        return this.a == adVar.a && this.b == adVar.b && Intrinsics.areEqual(this.c, adVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((Long.hashCode(this.b) + (Long.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        long j = this.a;
        long j2 = this.b;
        return io.a("0DtuC6+ELoFvLoHDFPcotlyhWd4Jv3aFk5GDafTFItg=", "Mne0zpxqRMOm7ey1", "aes", new StringBuilder().append("OtaCatalogEntry(stable=").append(j).append(", dynamic=").append(j2), this.c).append(")").toString();
    }
}
