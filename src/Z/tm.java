package Z;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class tm {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final boolean e;
    public final String f;
    public final UrlModel g;

    public tm(String str, String str2, String str3, long j, boolean z, String str4, UrlModel urlModel) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = z;
        this.f = str4;
        this.g = urlModel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tm)) {
            return false;
        }
        tm tmVar = (tm) obj;
        return Intrinsics.areEqual(this.a, tmVar.a) && Intrinsics.areEqual(this.b, tmVar.b) && Intrinsics.areEqual(this.c, tmVar.c) && this.d == tmVar.d && this.e == tmVar.e && Intrinsics.areEqual(this.f, tmVar.f) && Intrinsics.areEqual(this.g, tmVar.g);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int hashCode3 = (Boolean.hashCode(this.e) + ((Long.hashCode(this.d) + ((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31)) * 31;
        String str3 = this.f;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UrlModel urlModel = this.g;
        return hashCode4 + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        long j = this.d;
        boolean z = this.e;
        String str4 = this.f;
        return qp.a("9LNhJoSVFHfkdQ4rW0mg3P75bQdnGJGc7Kz6rgXhNfQ=", "ufG00W4GILCvO9Gn", "aes", qp.a("LKNX8pZPN6xZK6G+Hdj23ghpEIlmSB9pknESRjUB/xI=", "VGOtlCD6LjgGTafW", "aes", qp.a("GBEF+FD48I4vX+15XR1Tsy/Em6dLJ4vFhQaYMmNDvaI=", "ZCC4AetNH3fB4AYT", "aes", qp.a("07TT87z/Tnni5VufTDTOX3197IbkTcoVzCrkizKbtaY=", "YjfNyrHNRdSYbkXP", "aes", new StringBuilder(), str), str2), str3).append(", publishedAt=").append(j).append(", isPrivate=").append(z), str4).append(", cover=").append(this.g).append(")").toString();
    }
}
