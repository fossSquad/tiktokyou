package Z;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class rp {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final long g;

    public rp(String str, String str2, String str3, String str4, String str5, String str6, long j) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rp)) {
            return false;
        }
        rp rpVar = (rp) obj;
        return Intrinsics.areEqual(this.a, rpVar.a) && Intrinsics.areEqual(this.b, rpVar.b) && Intrinsics.areEqual(this.c, rpVar.c) && Intrinsics.areEqual(this.d, rpVar.d) && Intrinsics.areEqual(this.e, rpVar.e) && Intrinsics.areEqual(this.f, rpVar.f) && this.g == rpVar.g;
    }

    public final int hashCode() {
        int hashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        String str = this.d;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        return Long.hashCode(this.g) + ((hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        String str4 = this.d;
        String str5 = this.e;
        String str6 = this.f;
        return qp.a("WNUkhyFwsQjQBMhAZ5U+0A3LwgmENxEEPa/pVvTyVss=", "LPkstAPPGtzppoX5", "aes", qp.a("ZXH9NvFvS2J8mWTIaYhMnBYwa3x6Zyol8rus7SfrCxc=", "kKzrmXj6Xijy0KB9", "aes", qp.a("B6b+LARMcEzyAMmpDynk6ggElqfY0OJHgaTKw2MIocE=", "aOmaHxCnqUZQ5VJW", "aes", qp.a("E9G1Ka7cysqrYslCktJ5MDqDeRTP61h210tEHh74kPE=", "ldg1Nq3csZGEanha", "aes", qp.a("yfX/b0s9nDejUlap6A/p09k8LeWFz0Gvtdl3mhgucUc=", "rtggntsXgUZrpCV5", "aes", qp.a("iOgN1HauGyyxofdXDChYT8DfO1fxSKxUuvWu0nMFSzk=", "F8vYQOtc5SZSzrNQ", "aes", new StringBuilder(), str), str2), str3), str4), str5), str6).append(", attentionSeconds=").append(this.g).append(")").toString();
    }
}
