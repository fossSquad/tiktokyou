package Z;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class dj {
    public final String a;
    public final double b;
    public final Double c;
    public final boolean d;

    public dj(String str, double d, Double d2, boolean z) {
        this.a = str;
        this.b = d;
        this.c = d2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dj)) {
            return false;
        }
        dj djVar = (dj) obj;
        return Intrinsics.areEqual(this.a, djVar.a) && Double.compare(this.b, djVar.b) == 0 && Intrinsics.areEqual(this.c, djVar.c) && this.d == djVar.d;
    }

    public final int hashCode() {
        int hashCode = (Double.hashCode(this.b) + (this.a.hashCode() * 31)) * 31;
        Double d = this.c;
        return Boolean.hashCode(this.d) + ((hashCode + (d == null ? 0 : d.hashCode())) * 31);
    }

    public final String toString() {
        String str = this.a;
        double d = this.b;
        Double d2 = this.c;
        return qp.a("Q6vjH/rAJOkD2cjv/j/dIh8ROe0qRy+hjNyy3bwLahxEnx4SG7ctwHISewG9ymtl", "09qy6ceOdnyaS2IM", "aes", new StringBuilder(), str).append(", value=").append(d).append(", progress=").append(d2).append(", seconds=").append(this.d).append(")").toString();
    }
}
