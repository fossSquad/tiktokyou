package Z;
import java.util.Collection;
import java.util.LinkedHashMap;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.text.StringsKt;
import ni.shikatu.kotlinx.serialization.json.JsonArray;
import ni.shikatu.kotlinx.serialization.json.JsonElement;
import ni.shikatu.kotlinx.serialization.json.JsonElementKt;
import ni.shikatu.kotlinx.serialization.json.JsonObject;
import ni.shikatu.kotlinx.serialization.json.JsonPrimitive;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class y0 {
    public static final String a(String str, String str2, String str3) {
        String contentOrNull;
        if (str == null || StringsKt.isBlank(str) || str2 == null || StringsKt.isBlank(str2)) {
            return null;
        }
        JsonObject b = e7.b(StringsKt.trim(str2).toString());
        JsonObject jsonObject = b instanceof JsonObject ? b : null;
        if (jsonObject == null) {
            return null;
        }
        Object obj = jsonObject.get("base");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (!Intrinsics.areEqual(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null, str3)) {
            return null;
        }
        JsonArray b2 = e7.b(StringsKt.trim(str).toString());
        JsonArray<JsonElement> jsonArray = b2 instanceof JsonArray ? b2 : null;
        if (jsonArray == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (JsonElement jsonElement : jsonArray) {
            String a = a(jsonElement);
            if (a != null) {
                linkedHashMap.put(a, jsonElement);
            }
        }
        Object obj2 = jsonObject.get("remove");
        JsonArray<JsonPrimitive> jsonArray2 = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (jsonArray2 != null) {
            for (JsonPrimitive jsonPrimitive2 : jsonArray2) {
                JsonPrimitive jsonPrimitive3 = jsonPrimitive2 instanceof JsonPrimitive ? jsonPrimitive2 : null;
                if (jsonPrimitive3 != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive3)) != null) {
                    linkedHashMap.remove(contentOrNull);
                }
            }
        }
        Object obj3 = jsonObject.get("upsert");
        JsonArray<JsonElement> jsonArray3 = obj3 instanceof JsonArray ? (JsonArray) obj3 : null;
        if (jsonArray3 != null) {
            for (JsonElement jsonElement2 : jsonArray3) {
                String a2 = a(jsonElement2);
                if (a2 != null) {
                    linkedHashMap.put(a2, jsonElement2);
                }
            }
        }
        Collection values = linkedHashMap.values();
        return new JsonArray(CollectionsKt.toList(values)).toString();
    }

    public static final java.util.LinkedHashMap b(java.lang.String r14) {

        throw new UnsupportedOperationException("Method not decompiled: Z.y0.b(java.lang.String):java.util.LinkedHashMap");
    }

    public static final String a(JsonElement jsonElement) {
        String contentOrNull;
        JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        JsonElement jsonElement2 = jsonObject != null ? (JsonElement) jsonObject.get("uid") : null;
        JsonPrimitive jsonPrimitive = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
        if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || contentOrNull.length() <= 0) {
            return null;
        }
        return contentOrNull;
    }
}
