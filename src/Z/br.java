package Z;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.collections.GroupingKt;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.sequences.SequencesKt;
import ni.shikatu.kotlin.text.StringsKt;

public abstract class br {
    public static final List a = CollectionsKt.listOf(new Integer[]{8, 11, 1809});

    public static final boolean a(String str, vr vrVar) {
        return !Intrinsics.areEqual(vrVar.c, str) && vrVar.b > 0;
    }

    public static final boolean a(Map map, vr vrVar) {
        long j = vrVar.f;
        Long l = (Long) map.get(vrVar.a);
        return j > (l != null ? l.longValue() : 0L);
    }

    public static String a(String str, String... strArr) {
        String str2;
        String obj;
        int length = strArr.length;
        int i = 0;
        while (true) {
            str2 = null;
            if (i < length) {
                String str3 = strArr[i];
                if (str3 != null && (obj = StringsKt.trim(str3).toString()) != null && obj.length() > 0 && !Intrinsics.areEqual(obj, str)) {
                    str2 = obj;
                }
                if (str2 != null) {
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        return str2;
    }

    public static Map a(ArrayList arrayList, final LinkedHashMap linkedHashMap) {
        return GroupingKt.eachCount(new ar(SequencesKt.filter(CollectionsKt.asSequence(arrayList), new Function1() {
            public final Object invoke(Object obj) {
                return Boolean.valueOf(br.a(linkedHashMap, (vr) obj));
            }
        })));
    }

    public static List a(final String str, ArrayList arrayList) {
        return SequencesKt.toList(SequencesKt.sortedWith(SequencesKt.distinctBy(SequencesKt.filter(CollectionsKt.asSequence(arrayList), new Function1() {
            public final Object invoke(Object obj) {
                return Boolean.valueOf(br.a(str, (vr) obj));
            }
        }), new Function1() {
            public final Object invoke(Object obj) {
                return br.a((vr) obj);
            }
        }), new zq(new yq(new xq()))));
    }

    public static final String a(vr vrVar) {
        return vrVar.a();
    }
}
