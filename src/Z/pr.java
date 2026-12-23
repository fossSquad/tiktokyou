package Z;

import com.ss.android.ugc.aweme.profile.model.User;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class pr {
    public final String a;
    public final User b;
    public final String c;
    public final int d;
    public final String e;

    public  pr(String str, User user, String str2, int i, int i2) {
        this(str, user, str2, (i2 & 8) != 0 ? 0 : i, (String) null);
    }

    public static pr a(pr prVar, String str, String str2, int i) {
        String str3 = prVar.a;
        User user = prVar.b;
        if ((i & 4) != 0) {
            str = prVar.c;
        }
        String str4 = str;
        int i2 = prVar.d;
        if ((i & 16) != 0) {
            str2 = prVar.e;
        }
        return new pr(str3, user, str4, i2, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pr)) {
            return false;
        }
        pr prVar = (pr) obj;
        return Intrinsics.areEqual(this.a, prVar.a) && Intrinsics.areEqual(this.b, prVar.b) && Intrinsics.areEqual(this.c, prVar.c) && this.d == prVar.d && Intrinsics.areEqual(this.e, prVar.e);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        User user = this.b;
        int hashCode2 = (hashCode + (user == null ? 0 : user.hashCode())) * 31;
        String str = this.c;
        int hashCode3 = (Integer.hashCode(this.d) + ((hashCode2 + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.e;
        return hashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.a;
        User user = this.b;
        String str2 = this.c;
        int i = this.d;
        return qp.a("/qY3d4rq2rLb0rOP0KqhbldjXcmmdvHbsc4Flef/RNA=", "QPIc2W3Islr7td36", "aes", qp.a("0x3r3OhzJ50hQtUTqba0h5TuExk9E/61kKeoKQjiSr4=", "ohEFZwAm65JPhek1", "aes", qp.a("fXiUHLNL8+o6nkfYs7M7+VlzNNJgt+iGP6gCIs8wY2o=", "doBgTem4kHqPDean", "aes", new StringBuilder(), str).append(", user=").append(user), str2).append(", memberCount=").append(i), this.e).append(")").toString();
    }

    public pr(String str, User user, String str2, int i, String str3) {
        this.a = str;
        this.b = user;
        this.c = str2;
        this.d = i;
        this.e = str3;
    }
}
