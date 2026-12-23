package Z;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class sm {
    public final String a;
    public final String b;

    public sm(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sm)) {
            return false;
        }
        sm smVar = (sm) obj;
        return Intrinsics.areEqual(this.a, smVar.a) && Intrinsics.areEqual(this.b, smVar.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str = this.a;
        return qp.a("eAaqIn8OJYzgHL5QYFa5sHmR7zVJhcW3vBd1Ko8zHgU=", "KbdsLBAFGQBkHSA9", "aes", qp.a("X5a4uLSPVS8I90xyEJ4cYguQcNKpvxXhGQuG8oomABQ=", "ANFRDHLm167CQzVP", "aes", new StringBuilder(), str), this.b).append(")").toString();
    }
}
