package Z;
import java.util.List;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class et {
    public final List a;
    public final String b;
    public final int c;

    public et(List list, String str, int i) {
        this.a = list;
        this.b = str;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof et)) {
            return false;
        }
        et etVar = (et) obj;
        return Intrinsics.areEqual(this.a, etVar.a) && Intrinsics.areEqual(this.b, etVar.b) && this.c == etVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        List list = this.a;
        String str = this.b;
        return qp.a("T6i3w/EPfEOebgsm0eQOmgZeUl41qGYQ3PDv/gn5+Rk=", "gb4f3mBlYTdn7Je4", "aes", new StringBuilder().append("DmSenderTitle(names=").append(list), str).append(", maxNameDp=").append(this.c).append(")").toString();
    }
}
