package Z;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class vr {
    public final String a;
    public final long b;
    public final String c;
    public final String d;
    public final long e;
    public final long f;
    public final long g;
    public final String h;
    public final String i;
    public final String j;
    public final int k;

    public vr(String str, long j, String str2, String str3, long j2, long j3, long j4, String str4, String str5, String str6, int i) {
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = str3;
        this.e = j2;
        this.f = j3;
        this.g = j4;
        this.h = str4;
        this.i = str5;
        this.j = str6;
        this.k = i;
    }

    public final String a() {
        return this.a + "/" + this.b;
    }

    public final wr b() {
        return new wr(c() ? this.a : this.c, c());
    }

    public final boolean c() {
        return this.h != null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vr)) {
            return false;
        }
        vr vrVar = (vr) obj;
        return Intrinsics.areEqual(this.a, vrVar.a) && this.b == vrVar.b && Intrinsics.areEqual(this.c, vrVar.c) && Intrinsics.areEqual(this.d, vrVar.d) && this.e == vrVar.e && this.f == vrVar.f && this.g == vrVar.g && Intrinsics.areEqual(this.h, vrVar.h) && Intrinsics.areEqual(this.i, vrVar.i) && Intrinsics.areEqual(this.j, vrVar.j) && this.k == vrVar.k;
    }

    public final int hashCode() {
        int hashCode = (Long.hashCode(this.g) + ((Long.hashCode(this.f) + ((Long.hashCode(this.e) + ((this.d.hashCode() + ((this.c.hashCode() + ((Long.hashCode(this.b) + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.h;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.i;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        return Integer.hashCode(this.k) + ((hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.a;
        long j = this.b;
        String str2 = this.c;
        String str3 = this.d;
        long j2 = this.e;
        long j3 = this.f;
        long j4 = this.g;
        String str4 = this.h;
        String str5 = this.i;
        String str6 = this.j;
        return new StringBuilder().append("DmShare(chat=").append(str).append(", message=").append(j).append(", sender=").append(str2).append(", video=").append(str3).append(", created=").append(j2).append(", index=").append(j3).append(", contentIndex=").append(j4).append(", groupName=").append(str4).append(", groupIcon=").append(str5).append(", senderName=").append(str6).append(", memberCount=").append(this.k).append(")").toString();
    }
}
