package Z;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicBoolean;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class cr {
    public final String a;
    public final vr b;
    public final long c;
    public final long d;
    public final long e;
    public final AtomicBoolean f;

    public cr(String str, vr vrVar, long j, long j2) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.a = str;
        this.b = vrVar;
        this.c = j;
        this.d = j2;
        this.e = elapsedRealtime;
        this.f = new AtomicBoolean();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cr)) {
            return false;
        }
        cr crVar = (cr) obj;
        return Intrinsics.areEqual(this.a, crVar.a) && Intrinsics.areEqual(this.b, crVar.b) && this.c == crVar.c && this.d == crVar.d && this.e == crVar.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + ((Long.hashCode(this.d) + ((Long.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str = this.a;
        vr vrVar = this.b;
        long j = this.c;
        long j2 = this.d;
        return qp.a("45xu2j6kLq+xPLq1qaft6WR6fIuj8Vvk4pX5o4KbBsI=", "3cMXgpNAQCkLTg47", "aes", new StringBuilder(), str).append(", share=").append(vrVar).append(", content=").append(j).append(", previousBadge=").append(j2).append(", started=").append(this.e).append(")").toString();
    }
}
