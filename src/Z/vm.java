package Z;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class vm {
    public final ym a;
    public final sm b;
    public final HashSet c;
    public final HashSet d;
    public int e;
    public boolean f;
    public Long g;

    public vm(ym ymVar, sm smVar) {
        this.a = ymVar;
        this.b = smVar;
        this.c = new HashSet();
        this.d = new HashSet();
        this.g = 0L;
    }

    public final List a(List list, Set set, Function0 function0, Function1 function1) {
        vm vmVar = new vm(this.a, this.b);
        vmVar.c.addAll(this.c);
        vmVar.d.addAll(this.d);
        vmVar.e = this.e;
        vmVar.f = this.f;
        vmVar.g = this.g;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wm wmVar = (wm) it.next();
            linkedHashMap.put(wmVar.a, wmVar);
        }
        while (vmVar.g != null) {
            for (tm tmVar : vmVar.a(function0, false)) {
                if (!set.contains(tmVar.a)) {
                    String str = tmVar.a;
                    linkedHashMap.putIfAbsent(str, new wm(str, tmVar.f));
                }
            }
            function1.invoke(Integer.valueOf(linkedHashMap.size()));
        }
        function0.invoke();
        Collection values = linkedHashMap.values();
        return CollectionsKt.toList(values);
    }

    public final java.util.List a(ni.shikatu.kotlin.jvm.functions.Function0 r17, boolean r18) {

        throw new UnsupportedOperationException("Method not decompiled: Z.vm.a(ni.shikatu.kotlin.jvm.functions.Function0, boolean):java.util.List");
    }
}
