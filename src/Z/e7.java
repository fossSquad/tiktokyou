package Z;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import ni.shikatu.kotlin.Pair;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.TuplesKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.collections.IntIterator;
import ni.shikatu.kotlin.collections.MapsKt;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.ranges.IntRange;
import ni.shikatu.kotlin.ranges.RangesKt;
import ni.shikatu.kotlin.text.StringsKt;
import ni.shikatu.kotlinx.serialization.json.Json;
import ni.shikatu.kotlinx.serialization.json.JsonArray;
import ni.shikatu.kotlinx.serialization.json.JsonBuilder;
import ni.shikatu.kotlinx.serialization.json.JsonElement;
import ni.shikatu.kotlinx.serialization.json.JsonElementKt;
import ni.shikatu.kotlinx.serialization.json.JsonKt;
import ni.shikatu.kotlinx.serialization.json.JsonNull;
import ni.shikatu.kotlinx.serialization.json.JsonObject;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class e7 {
    public static final Json a = JsonKt.Json$default((Json) null, new Function1() {
        public final Object invoke(Object obj) {
            return e7.a((JsonBuilder) obj);
        }
    }, 1, (Object) null);

    public static final Unit a(JsonBuilder jsonBuilder) {
        jsonBuilder.setIgnoreUnknownKeys(true);
        jsonBuilder.setLenient(true);
        jsonBuilder.setAllowSpecialFloatingPointValues(true);
        return Unit.INSTANCE;
    }

    public static final JsonElement b(String str) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor(a.parseToJsonElement(str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(obj)) {
            obj = null;
        }
        return (JsonElement) obj;
    }

    public static final JsonElement a(Object obj) {
        Pair pair;
        if (obj == null) {
            return JsonNull.INSTANCE;
        }
        if (obj instanceof JsonElement) {
            return (JsonElement) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            String obj2 = StringsKt.trim(str).toString();
            if (!StringsKt.startsWith$default(obj2, '{', false, 2, (Object) null) && !StringsKt.startsWith$default(obj2, '[', false, 2, (Object) null)) {
                return JsonElementKt.JsonPrimitive(str);
            }
            return b(obj2);
        }
        if (obj instanceof Boolean) {
            return JsonElementKt.JsonPrimitive((Boolean) obj);
        }
        if (obj instanceof Number) {
            return JsonElementKt.JsonPrimitive((Number) obj);
        }
        if (obj instanceof Map) {
            Set<Map.Entry> entrySet = ((Map) obj).entrySet();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : entrySet) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                String str2 = key instanceof String ? (String) key : null;
                if (str2 != null) {
                    JsonElement a2 = a(value);
                    if (a2 == null) {
                        a2 = JsonNull.INSTANCE;
                    }
                    pair = TuplesKt.to(str2, a2);
                } else {
                    pair = null;
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            return new JsonObject(MapsKt.toMap(arrayList, new LinkedHashMap()));
        }
        if (obj instanceof Iterable) {
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                JsonElement a3 = a(it.next());
                if (a3 == null) {
                    a3 = JsonNull.INSTANCE;
                }
                arrayList2.add(a3);
            }
            return new JsonArray(arrayList2);
        }
        if (obj.getClass().isArray()) {
            IntRange until = RangesKt.until(0, Array.getLength(obj));
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
            IntIterator it2 = until.iterator();
            while (it2.hasNext()) {
                JsonElement a4 = a(Array.get(obj, it2.nextInt()));
                if (a4 == null) {
                    a4 = JsonNull.INSTANCE;
                }
                arrayList3.add(a4);
            }
            return new JsonArray(arrayList3);
        }
        String obj3 = StringsKt.trim(obj.toString()).toString();
        if (!StringsKt.startsWith$default(obj3, '{', false, 2, (Object) null) && !StringsKt.startsWith$default(obj3, '[', false, 2, (Object) null)) {
            obj3 = null;
        }
        if (obj3 != null) {
            return b(obj3);
        }
        return null;
    }
}
