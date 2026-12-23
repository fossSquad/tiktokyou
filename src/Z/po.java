package Z;

import java.util.LinkedHashSet;

public final class po {
    public final long a;
    public long b;
    public final LinkedHashSet c;

    public po(long j, long j2, String str) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.c = linkedHashSet;
        this.a = j;
        this.b = j2;
        linkedHashSet.add(str);
    }

    public final po a() {
        po poVar = new po(this.a, this.b, "");
        poVar.c.clear();
        poVar.c.addAll(this.c);
        return poVar;
    }
}
