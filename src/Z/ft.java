package Z;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.ArrayDeque;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.collections.MapsKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.ranges.RangesKt;
import ni.shikatu.kotlin.sequences.Sequence;

public final class ft {
    public final String a;
    public final Set b;
    public final zr c;
    public final Function1 d;
    public final Iterator e;
    public final HashSet f;
    public final ArrayDeque g;
    public boolean h;
    public boolean i;

    public ft(String str, Sequence sequence, Set set, zr zrVar, Function1 function1) {
        this.a = str;
        this.b = set;
        this.c = zrVar;
        this.d = function1;
        this.e = sequence.iterator();
        this.f = new HashSet();
        this.g = new ArrayDeque();
        this.i = true;
    }

    public static final Unit a(List list) {
        return Unit.INSTANCE;
    }

    public final as a(Function0 function0) {
        LinkedHashMap linkedHashMap;
        LinkedHashSet linkedHashSet;
        int i;
        int i2;
        int i3;
        Map map;
        LinkedHashMap linkedHashMap2;
        int i4;
        int i5;
        boolean z = this.i;
        int i6 = 12;
        int i7 = z ? 4 : 12;
        boolean z2 = true;
        int i8 = z ? 1 : 4;
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int i9 = 0;
        while (true) {
            if (this.h && this.g.isEmpty()) {
                break;
            }
            int i10 = 0;
            while (true) {
                if (this.h || this.g.size() >= i7 || (!this.g.isEmpty() && i10 >= i8)) {
                    break;
                }
                if (!((Boolean) function0.invoke()).booleanValue()) {
                    return null;
                }
                if (!this.e.hasNext()) {
                    this.h = z2;
                    this.f.clear();
                    break;
                }
                Iterable iterable = (Iterable) this.e.next();
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterable) {
                    if (this.f.add(((vr) obj).a())) {
                        arrayList.add(obj);
                    }
                }
                i10++;
                if (!arrayList.isEmpty()) {
                    this.d.invoke(arrayList);
                    ArrayDeque arrayDeque = this.g;
                    List list = br.a;
                    Set set = this.b;
                    if (!set.isEmpty()) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i11 = 0;
                        while (i11 < size) {
                            Object obj2 = arrayList.get(i11);
                            i11++;
                            if (set.contains(((vr) obj2).b())) {
                                arrayList2.add(obj2);
                            }
                        }
                        arrayList = arrayList2;
                    }
                    arrayDeque.addAll(arrayList);
                }
                z2 = true;
            }
            if (!((Boolean) function0.invoke()).booleanValue()) {
                return null;
            }
            if (this.g.isEmpty()) {
                break;
            }
            zr zrVar = this.c;
            String str = this.a;
            List take = CollectionsKt.take(this.g, i7);
            synchronized (zrVar) {
                linkedHashMap = new LinkedHashMap();
                linkedHashSet = new LinkedHashSet();
                i = 0;
                while (i < take.size() && linkedHashMap.isEmpty()) {
                    if (Intrinsics.areEqual(zrVar.b.invoke(), str)) {
                        List list2 = br.a;
                        List subList = take.subList(i, take.size());
                        HashSet hashSet = new HashSet();
                        List take2 = CollectionsKt.take(subList, i6);
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : take2) {
                            if (!hashSet.add(((vr) obj3).d)) {
                                break;
                            }
                            arrayList3.add(obj3);
                        }
                        long longValue = ((Number) zrVar.a.invoke()).longValue();
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList3, 10)), 16));
                        int size2 = arrayList3.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            Object obj4 = arrayList3.get(i12);
                            int i13 = i12 + 1;
                            int i14 = i8;
                            vr vrVar = (vr) obj4;
                            int i15 = i7;
                            int i16 = size2;
                            List list3 = take;
                            xr xrVar = (xr) zrVar.d.get(new yr(str, vrVar.a(), vrVar.d));
                            if (xrVar == null) {
                                i5 = i13;
                            } else {
                                i5 = i13;
                                if (longValue - xrVar.b < 300000) {
                                    linkedHashMap3.put(obj4, xrVar);
                                    i12 = i5;
                                    i8 = i14;
                                    i7 = i15;
                                    size2 = i16;
                                    take = list3;
                                }
                            }
                            xrVar = null;
                            linkedHashMap3.put(obj4, xrVar);
                            i12 = i5;
                            i8 = i14;
                            i7 = i15;
                            size2 = i16;
                            take = list3;
                        }
                        int i17 = i8;
                        int i18 = i7;
                        List list4 = take;
                        ArrayList arrayList4 = new ArrayList();
                        int size3 = arrayList3.size();
                        int i19 = 0;
                        while (i19 < size3) {
                            Object obj5 = arrayList3.get(i19);
                            i19++;
                            if (linkedHashMap3.get((vr) obj5) == null) {
                                arrayList4.add(obj5);
                            }
                        }
                        Map emptyMap = arrayList4.isEmpty() ? MapsKt.emptyMap() : zrVar.a(arrayList4, str);
                        if (Intrinsics.areEqual(zrVar.b.invoke(), str)) {
                            int size4 = arrayList3.size();
                            int i20 = 0;
                            while (i20 < size4) {
                                Object obj6 = arrayList3.get(i20);
                                i20++;
                                vr vrVar2 = (vr) obj6;
                                xr xrVar2 = (xr) linkedHashMap3.get(vrVar2);
                                if (xrVar2 != null) {
                                    map = emptyMap;
                                    linkedHashMap2 = linkedHashMap3;
                                    i4 = size4;
                                } else {
                                    map = emptyMap;
                                    linkedHashMap2 = linkedHashMap3;
                                    xrVar2 = new xr(emptyMap.get(vrVar2.d), ((Number) zrVar.a.invoke()).longValue());
                                    i4 = size4;
                                    zrVar.d.put(new yr(str, vrVar2.a(), vrVar2.d), xrVar2);
                                    if (zrVar.d.size() > 48) {
                                        LinkedHashMap linkedHashMap4 = zrVar.d;
                                        Set keySet = linkedHashMap4.keySet();
                                        linkedHashMap4.remove(CollectionsKt.first(keySet));
                                    }
                                }
                                Object obj7 = xrVar2.a;
                                if (obj7 == null) {
                                    linkedHashSet.add(vrVar2.a());
                                } else {
                                    linkedHashMap.put(vrVar2, obj7);
                                }
                                emptyMap = map;
                                linkedHashMap3 = linkedHashMap2;
                                size4 = i4;
                            }
                            i += arrayList3.size();
                            i8 = i17;
                            i7 = i18;
                            take = list4;
                            i6 = 12;
                        } else {
                            throw new IllegalStateException("Check failed.");
                        }
                    } else {
                        throw new IllegalStateException("Check failed.");
                    }
                }
                i2 = i8;
                i3 = i7;
            }
            for (int i21 = 0; i21 < i; i21++) {
                this.g.removeFirst();
            }
            i9 += i;
            linkedHashSet2.addAll(linkedHashSet);
            if (!linkedHashMap.isEmpty()) {
                this.i = false;
                return new as(linkedHashMap, linkedHashSet2, i9);
            }
            i8 = i2;
            i7 = i3;
            i6 = 12;
            z2 = true;
        }
        return new as(MapsKt.emptyMap(), linkedHashSet2, i9);
    }

    public  ft(String str, Sequence sequence, Set set, zr zrVar) {
        this(str, sequence, set, zrVar, new Function1() {
            public final Object invoke(Object obj) {
                return ft.a((List) obj);
            }
        });
    }
}
