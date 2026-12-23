package Z;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class pm {
    public final int a;
    public final String b;

    public pm(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pm)) {
            return false;
        }
        pm pmVar = (pm) obj;
        return this.a == pmVar.a && Intrinsics.areEqual(this.b, pmVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        int i = this.a;
        return qp.a("DFZPQOi6b5Rgk8TeAv4gITdh2NKE2921ZtZOv8FqlQo=", "vSSWBmkekDoeJnCR", "aes", new StringBuilder().append("Tab(index=").append(i), this.b).append(")").toString();
    }
}
