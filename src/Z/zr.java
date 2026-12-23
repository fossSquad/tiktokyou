package Z;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.collections.MapsKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public final class zr {
    public final Function0 a;
    public final rr b;
    public final sr c;
    public final LinkedHashMap d;

    public zr(Function0 function0, rr rrVar, sr srVar) {
        this.a = function0;
        this.b = rrVar;
        this.c = srVar;
        this.d = new LinkedHashMap(48, 0.75f, true);
    }

    public final Map a(List list, String str) {
        if (Intrinsics.areEqual(this.b.invoke(), str)) {
            Map map = (Map) this.c.invoke(list);
            if (map != null) {
                return map;
            }
            if (list.size() == 1) {
                return MapsKt.emptyMap();
            }
            int size = list.size() / 2;
            return MapsKt.plus(a(CollectionsKt.take(list, size), str), a(CollectionsKt.drop(list, size), str));
        }
        throw new IllegalStateException("Check failed.");
    }

    public final synchronized LinkedHashSet b(List list, String str) {
        LinkedHashSet linkedHashSet;
        long longValue = ((Number) this.a.invoke()).longValue();
        linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vr vrVar = (vr) it.next();
            xr xrVar = (xr) this.d.get(new yr(str, vrVar.a(), vrVar.d));
            String str2 = null;
            if (xrVar == null || longValue - xrVar.b >= 300000) {
                xrVar = null;
            }
            if (xrVar != null && xrVar.a == null) {
                str2 = vrVar.a();
            }
            if (str2 != null) {
                linkedHashSet.add(str2);
            }
        }
        return linkedHashSet;
    }
}
