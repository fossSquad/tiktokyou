package c;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.jvm.internal.Ref;
import ni.shikatu.kotlin.text.Charsets;
import ni.shikatu.kotlin.text.Regex;
import ni.shikatu.kotlin.text.StringsKt;
import ni.shikatu.kotlinx.serialization.json.internal.AbstractJsonLexerKt;

public abstract class a {

    public static c.b a(java.lang.String r11, c.c r12) {

        throw new UnsupportedOperationException("Method not decompiled: c.a.a(java.lang.String, c.c):c.b");
    }

    public static b b(String str, final c cVar) throws IOException {
        Intrinsics.checkNotNullParameter(str, "body");
        Intrinsics.checkNotNullParameter(cVar, "target");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        int length = bytes.length;
        if (1 <= length && length < 65537) {
            if (!StringsKt.startsWith$default((CharSequence) StringsKt.trimStart((CharSequence) str).toString(), AbstractJsonLexerKt.BEGIN_LIST, false, 2, (Object) null)) {
                f fVar = new f(str);
                Serializable b2 = fVar.b(32);
                fVar.a();
                b a2 = a(str, b2, cVar);
                if (a2 != null) {
                    return a2;
                }
                throw new IllegalArgumentException("Invalid or incompatible config".toString());
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            f.a(str, new BiConsumer() {
                @Override
                public final void accept(Object obj, Object obj2) {
                    a.a(c.this, objectRef, booleanRef, (String) obj, obj2);
                }
            });
            if (!booleanRef.element) {
                return (b) objectRef.element;
            }
            b bVar = (b) objectRef.element;
            throw new IllegalArgumentException(("Conflicting configs for revision " + (bVar != null ? Long.valueOf(bVar.f25b) : null)).toString());
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public static final void a(c cVar, Ref.ObjectRef objectRef, Ref.BooleanRef booleanRef, String str, Object obj) {
        Regex regex = b.e;
        Intrinsics.checkNotNull(str);
        ?? a2 = a(str, obj, cVar);
        if (a2 == 0) {
            return;
        }
        b bVar = (b) objectRef.element;
        if (bVar != null) {
            long j = a2.f25b;
            long j2 = bVar.f25b;
            if (j <= j2) {
                if (j != j2 || Intrinsics.areEqual(a2.f24a, bVar.f24a)) {
                    return;
                }
                booleanRef.element = true;
                return;
            }
        }
        objectRef.element = a2;
        booleanRef.element = false;
    }

    public static b a(String str, Object obj, c cVar) {
        boolean areEqual;
        boolean areEqual2;
        boolean areEqual3;
        boolean z;
        boolean z2;
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null && Intrinsics.areEqual(map.get("schema"), (Object) 1L)) {
            Object obj2 = map.get("stable_api");
            Long valueOf = Long.valueOf(cVar.f27a);
            boolean z3 = true;
            if (obj2 instanceof List) {
                Iterable iterable = (Iterable) obj2;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (!(it.next() instanceof Long)) {
                            break;
                        }
                    }
                }
                if (((List) obj2).contains(valueOf)) {
                    areEqual = true;
                }
                areEqual = false;
            } else {
                areEqual = Intrinsics.areEqual(obj2, valueOf);
            }
            if (areEqual) {
                Object obj3 = map.get("variant");
                String str2 = cVar.d;
                if (obj3 instanceof List) {
                    Iterable iterable2 = (Iterable) obj3;
                    if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                        Iterator it2 = iterable2.iterator();
                        while (it2.hasNext()) {
                            if (!(it2.next() instanceof String)) {
                                z2 = false;
                                break;
                            }
                        }
                    }
                    z2 = true;
                    areEqual2 = z2 && ((List) obj3).contains(str2);
                } else {
                    areEqual2 = Intrinsics.areEqual(obj3, str2);
                }
                if (areEqual2) {
                    Object obj4 = map.get("tiktok_version");
                    String str3 = cVar.f29c;
                    if (obj4 instanceof List) {
                        Iterable iterable3 = (Iterable) obj4;
                        if (!(iterable3 instanceof Collection) || !((Collection) iterable3).isEmpty()) {
                            Iterator it3 = iterable3.iterator();
                            while (it3.hasNext()) {
                                if (!(it3.next() instanceof String)) {
                                    z = false;
                                    break;
                                }
                            }
                        }
                        z = true;
                        areEqual3 = z && ((List) obj4).contains(str3);
                    } else {
                        areEqual3 = Intrinsics.areEqual(obj4, str3);
                    }
                    if (areEqual3) {
                        Object obj5 = map.get("min_dynamic");
                        Long l = obj5 instanceof Long ? (Long) obj5 : null;
                        if (l != null) {
                            long longValue = l.longValue();
                            Object obj6 = map.get("max_dynamic");
                            Long l2 = obj6 instanceof Long ? (Long) obj6 : null;
                            if (l2 != null) {
                                long longValue2 = l2.longValue();
                                long j = cVar.f28b;
                                if (!(longValue <= j && j <= longValue2)) {
                                    return null;
                                }
                                Object obj7 = map.get("revision");
                                Long l3 = obj7 instanceof Long ? (Long) obj7 : null;
                                if (l3 != null) {
                                    long longValue3 = l3.longValue();
                                    if (longValue3 <= 0) {
                                        return null;
                                    }
                                    Object obj8 = map.get("disabled_features");
                                    List list = obj8 instanceof List ? (List) obj8 : null;
                                    if (list != null && list.size() <= 128) {
                                        if (!list.isEmpty()) {
                                            for (Object obj9 : list) {
                                                if (((obj9 instanceof String) && b.e.matches((CharSequence) obj9)) ? false : true) {
                                                    break;
                                                }
                                            }
                                        }
                                        z3 = false;
                                        if (!z3) {
                                            Object obj10 = map.get("overrides");
                                            Map map2 = obj10 instanceof Map ? (Map) obj10 : null;
                                            if (map.containsKey("overrides") && map2 == null) {
                                                return null;
                                            }
                                            ArrayList arrayList = new ArrayList();
                                            for (Object obj11 : list) {
                                                if (obj11 instanceof String) {
                                                    arrayList.add(obj11);
                                                }
                                            }
                                            return new b(str, longValue3, CollectionsKt.toSet(arrayList), map2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }
}
