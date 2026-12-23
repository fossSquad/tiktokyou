package Z;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import ni.shikatu.kotlin.NoWhenBranchMatchedException;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.text.StringsKt;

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

    public final List a(List list, Set set, Function0 function0, Function1 function1, Function1 function12) {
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
            for (tm tmVar : vmVar.a(function0, false, function1)) {
                if (!set.contains(tmVar.a)) {
                    String str = tmVar.a;
                    linkedHashMap.putIfAbsent(str, new wm(str, tmVar.f));
                }
            }
            function12.invoke(Integer.valueOf(linkedHashMap.size()));
        }
        function0.invoke();
        Collection values = linkedHashMap.values();
        return CollectionsKt.toList(values);
    }

    public final List a(Function0 function0, final boolean z, Function1 function1) throws InterruptedException {
        ArrayList arrayList;
        int i;
        do {
            Long l = this.g;
            if (l != null) {
                final long longValue = l.longValue();
                if (!this.c.contains(l)) {
                    xm xmVar = xm.a;
                    Function0 function02 = new Function0() {
                        public final Object invoke() {
                            try {
                                try {
                                    return vm.a(vm.this, longValue, z);
                                } catch (IOException sneaky) {
                                    throw SneakyThrow.sneakyThrow(sneaky);
                                }
                            } catch (ReflectiveOperationException sneaky) {
                                throw SneakyThrow.sneakyThrow(sneaky);
                            }
                        }
                    };
                    xmVar.getClass();
                    um umVar = (um) xm.a(500L, function0, function1, function02);
                    function0.invoke();
                    ArrayList arrayList2 = umVar.a;
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        if (hashSet.add(((tm) obj).a)) {
                            arrayList3.add(obj);
                        }
                    }
                    arrayList = new ArrayList();
                    int size2 = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj2 = arrayList3.get(i3);
                        i3++;
                        if (!this.d.contains(((tm) obj2).a)) {
                            arrayList.add(obj2);
                        }
                    }
                    int i4 = arrayList.isEmpty() ? this.e + 1 : 0;
                    Long l2 = umVar.b;
                    if (l2 != null && i4 >= 6) {
                        throw new IllegalStateException("Profile pagination stopped returning new items".toString());
                    }
                    if (l2 != null && (l2.longValue() == longValue || this.c.contains(umVar.b))) {
                        throw new IllegalStateException("Profile pagination repeated a cursor".toString());
                    }
                    Long l3 = umVar.b;
                    this.g = l3;
                    if (l3 != null) {
                        i = 0;
                    } else if (this.a != ym.d || this.f) {
                        i = 0;
                    } else {
                        this.f = true;
                        this.g = 0L;
                        this.c.clear();
                        this.d.clear();
                        this.e = 0;
                    }
                    this.c.add(l);
                    int size3 = arrayList.size();
                    int i5 = i;
                    while (i5 < size3) {
                        Object obj3 = arrayList.get(i5);
                        i5++;
                        this.d.add(((tm) obj3).a);
                    }
                    this.e = i4;
                } else {
                    throw new IllegalStateException("Profile pagination repeated a cursor".toString());
                }
            } else {
                return CollectionsKt.emptyList();
            }
        } while (arrayList.isEmpty());
        return arrayList;
    }

    public static final um a(vm vmVar, long j, boolean z) throws IOException, ReflectiveOperationException {
        int i;
        Object a;
        switch (vmVar.a.ordinal()) {
            case 0:
            case 1:
                xm xmVar = xm.a;
                ym ymVar = vmVar.a;
                sm smVar = vmVar.b;
                boolean z2 = vmVar.f;
                xmVar.getClass();
                if (z2) {
                    Class a2 = com.windukk.mod.h0.e.a();
                    v9 v9Var = com.windukk.mod.h0.f;
                    Class cls = xm.d;
                    Class cls2 = xm.f;
                    Class cls3 = xm.b;
                    i = 10;
                    a = v9Var.a(Class.forName(v9Var.a.b), cls, cls2, cls2, cls3, xm.c, cls3, cls2, cls3, cls3, xm.e, a2, cls2, cls, cls2, cls2, cls3).invoke(null, Boolean.FALSE, smVar.a, smVar.b, 14, Long.valueOf(j), 20, null, 0, 0, 1000, a2.getConstructor(null).newInstance(null), "", Boolean.TRUE, "personal_homepage", "", 0);
                } else {
                    i = 10;
                    if (ymVar == ym.d) {
                        e9 e9Var = com.windukk.mod.h0.a;
                        Object obj = e9Var.a(Class.forName(e9Var.a.b)).get(null);
                        v9 v9Var2 = com.windukk.mod.h0.c;
                        Class cls4 = xm.b;
                        Class cls5 = xm.f;
                        Method a3 = v9Var2.a(Class.forName(v9Var2.a.b), cls4, cls5, cls5, cls4, xm.c, cls5, cls4, Boolean.class);
                        Long valueOf = Long.valueOf(j);
                        String str = smVar.b;
                        if (str == null || StringsKt.isBlank(str)) {
                            str = null;
                        }
                        if (str == null) {
                            throw new IllegalStateException("Required value was null.".toString());
                        }
                        Object invoke = a3.invoke(obj, 0, null, null, 1, valueOf, str, 20, null);
                        if (invoke != null) {
                            a = xm.a(invoke);
                        }
                        a = null;
                    } else {
                        e9 e9Var2 = com.windukk.mod.h0.a;
                        Object obj2 = e9Var2.a(Class.forName(e9Var2.a.b)).get(null);
                        v9 v9Var3 = com.windukk.mod.h0.d;
                        Class cls6 = xm.b;
                        Method a4 = v9Var3.a(Class.forName(v9Var3.a.b), cls6, cls6, xm.c, xm.f, cls6);
                        Long valueOf2 = Long.valueOf(j);
                        String str2 = smVar.b;
                        if (str2 == null || StringsKt.isBlank(str2)) {
                            str2 = null;
                        }
                        if (str2 == null) {
                            throw new IllegalStateException("Required value was null.".toString());
                        }
                        Object invoke2 = a4.invoke(obj2, 0, 0, valueOf2, str2, 20);
                        if (invoke2 != null) {
                            a = xm.a(invoke2);
                        }
                        a = null;
                    }
                }
                Object c = xm.c(a);
                Object a5 = xm.a(c, "getItems");
                List list = a5 instanceof List ? (List) a5 : null;
                if (list == null) {
                    list = CollectionsKt.emptyList();
                }
                List filterNotNull = CollectionsKt.filterNotNull(list);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(filterNotNull, i));
                for (Object obj3 : filterNotNull) {
                    xm xmVar2 = xm.a;
                    String str3 = smVar.a;
                    if (ymVar != ym.d) {
                        str3 = null;
                    }
                    xmVar2.getClass();
                    arrayList.add(xm.a(obj3, z, z2, str3));
                }
                if (Intrinsics.areEqual(xm.a(c, "isHasMore"), Boolean.TRUE)) {
                    Object a6 = xm.a(c, "getMaxCursor");
                    r7 = (Long) a6;
                }
                return new um(arrayList, r7);
            case 2:
                xm xmVar3 = xm.a;
                sm smVar2 = vmVar.b;
                xmVar3.getClass();
                v9 v9Var4 = com.windukk.mod.o0.g;
                Method a7 = v9Var4.a(Class.forName(v9Var4.a.b), new Class[0]);
                e9 e9Var3 = com.windukk.mod.o0.f;
                Object invoke3 = a7.invoke(e9Var3.a(Class.forName(e9Var3.a.b)).get(null), null);
                e9 e9Var4 = com.windukk.mod.o0.a;
                Object obj4 = e9Var4.a(Class.forName(e9Var4.a.b)).get(null);
                v9 v9Var5 = com.windukk.mod.o0.b;
                Class cls7 = xm.f;
                Class cls8 = xm.e;
                Method a8 = v9Var5.a(Class.forName(v9Var5.a.b), cls7, xm.c, xm.b, cls8, cls7, Object.class, List.class, cls8, xm.d, cls7);
                String str4 = smVar2.a;
                Long valueOf3 = Long.valueOf(j);
                v9 v9Var6 = com.windukk.mod.o0.d;
                Object invoke4 = v9Var6.a(Class.forName(v9Var6.a.b), new Class[0]).invoke(null, null);
                v9 v9Var7 = com.windukk.mod.o0.e;
                Object invoke5 = a8.invoke(obj4, str4, valueOf3, 12, 0, invoke4, null, null, invoke3, Boolean.FALSE, v9Var7.a(Class.forName(v9Var7.a.b), new Class[0]).invoke(null, null));
                if (invoke5 == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                Object c2 = xm.c(xm.a(invoke5));
                Object obj5 = c2.getClass().getField("repostList").get(c2);
                List list2 = obj5 instanceof List ? (List) obj5 : null;
                Object obj6 = c2.getClass().getField("upvoteLists").get(c2);
                List list3 = obj6 instanceof List ? (List) obj6 : null;
                if (list3 == null) {
                    list3 = CollectionsKt.emptyList();
                }
                List filterNotNull2 = CollectionsKt.filterNotNull(list3);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj7 : filterNotNull2) {
                    Object obj8 = obj7.getClass().getField("itemId").get(obj7);
                    String str5 = obj8 instanceof String ? (String) obj8 : null;
                    if (str5 != null) {
                        Object obj9 = obj7.getClass().getField("upvotes").get(obj7);
                        List list4 = obj9 instanceof List ? (List) obj9 : null;
                        if (list4 != null) {
                            for (Object obj10 : CollectionsKt.filterNotNull(list4)) {
                                Object obj11 = obj10.getClass().getField("user").get(obj10);
                                if (obj11 != null && Intrinsics.areEqual(xm.a(obj11, "getUid"), smVar2.a)) {
                                    Object obj12 = obj10.getClass().getField("upvoteId").get(obj10);
                                    String str6 = obj12 instanceof String ? (String) obj12 : null;
                                    if (str6 != null) {
                                        if (!StringsKt.isBlank(str6)) {
                                            linkedHashMap.put(str5, str6);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (list2 == null) {
                    list2 = CollectionsKt.emptyList();
                }
                List filterNotNull3 = CollectionsKt.filterNotNull(list2);
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(filterNotNull3, 10));
                for (Object obj13 : filterNotNull3) {
                    xm.a.getClass();
                    tm a9 = xm.a(obj13, z, false, (String) null);
                    arrayList2.add(new tm(a9.a, a9.b, a9.c, a9.d, a9.e, (String) linkedHashMap.get(a9.a), a9.g));
                }
                return new um(arrayList2, Intrinsics.areEqual(c2.getClass().getField("hasMore").get(c2), Boolean.TRUE) ? Long.valueOf(j + 12) : null);
            case 3:
                xm.a.getClass();
                e9 e9Var5 = com.windukk.mod.h0.a;
                Object obj14 = e9Var5.a(Class.forName(e9Var5.a.b)).get(null);
                v9 v9Var8 = com.windukk.mod.h0.b;
                Object invoke6 = v9Var8.a(Class.forName(v9Var8.a.b), xm.c, xm.b).invoke(obj14, Long.valueOf(j), 20);
                if (invoke6 == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                Object c3 = xm.c(xm.a(invoke6));
                Object obj15 = c3.getClass().getField("items").get(c3);
                List list5 = obj15 instanceof List ? (List) obj15 : null;
                if (list5 == null) {
                    list5 = CollectionsKt.emptyList();
                }
                List filterNotNull4 = CollectionsKt.filterNotNull(list5);
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(filterNotNull4, 10));
                for (Object obj16 : filterNotNull4) {
                    xm.a.getClass();
                    arrayList3.add(xm.a(obj16, z, false, (String) null));
                }
                if (Intrinsics.areEqual(c3.getClass().getField("hasMore").get(c3), 1)) {
                    Object obj17 = c3.getClass().getField("maxCursor").get(c3);
                    r7 = obj17 instanceof Long ? (Long) obj17 : null;
                    if (r7 == null) {
                        throw new IllegalStateException("Favorites response is missing the next cursor".toString());
                    }
                }
                return new um(arrayList3, r7);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
