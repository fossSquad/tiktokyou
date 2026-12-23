package Z;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class wr {
    public final String a;
    public final boolean b;

    public wr(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wr)) {
            return false;
        }
        wr wrVar = (wr) obj;
        return Intrinsics.areEqual(this.a, wrVar.a) && this.b == wrVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str = this.a;
        return qp.a("g6gP/72chRr3689Jf3FLbcfBcZRU+crU5UaUXcO1p14=", "FFDa8dJ0eSsJiIBV", "aes", new StringBuilder(), str).append(", group=").append(this.b).append(")").toString();
    }
}
