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
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlinx.serialization.json.Json;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class y0 {
    public static final String a(String str, String str2, String str3) {
        String contentOrNull;
        if (str == null || StringsKt.isBlank(str) || str2 == null || StringsKt.isBlank(str2)) {
            return null;
        }
        JsonElement b = e7.b(StringsKt.trim(str2).toString());
        JsonObject jsonObject = b instanceof JsonObject ? (JsonObject) b : null;
        if (jsonObject == null) {
            return null;
        }
        Object obj = jsonObject.get("base");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (!Intrinsics.areEqual(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null, str3)) {
            return null;
        }
        JsonElement b2 = e7.b(StringsKt.trim(str).toString());
        JsonArray jsonArray = b2 instanceof JsonArray ? (JsonArray) b2 : null;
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
        JsonArray jsonArray2 = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (jsonArray2 != null) {
            for (JsonElement jsonPrimitive2 : jsonArray2) {
                JsonPrimitive jsonPrimitive3 = jsonPrimitive2 instanceof JsonPrimitive ? (JsonPrimitive) jsonPrimitive2 : null;
                if (jsonPrimitive3 != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive3)) != null) {
                    linkedHashMap.remove(contentOrNull);
                }
            }
        }
        Object obj3 = jsonObject.get("upsert");
        JsonArray jsonArray3 = obj3 instanceof JsonArray ? (JsonArray) obj3 : null;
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

    public static final LinkedHashMap b(String str) {
        LinkedHashMap result = new LinkedHashMap();
        if (str == null || StringsKt.isBlank(str)) {
            return result;
        }
        JsonElement root = e7.b(StringsKt.trim(str).toString());
        JsonArray array = root instanceof JsonArray ? (JsonArray) root : null;
        if (array == null) {
            return result;
        }
        for (Object element : array) {
            Object decoded;
            try {
                Json json = e7.a;
                json.getSerializersModule();
                decoded = ResultCompat.constructor((z1) json.decodeFromJsonElement(com.windukk.mod.hooks.BrowserHooks.a, (JsonElement) element));
            } catch (Throwable th) {
                decoded = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            z1 entry = (z1) (ResultCompat.isFailure(decoded) ? null : decoded);
            if (entry == null) {
                continue;
            }
            String uid = StringsKt.trim(entry.a).toString();
            boolean numeric = uid.length() != 0;
            for (int i = 0; numeric && i < uid.length(); i++) {
                char ch = uid.charAt(i);
                if (ch < '0' || ch > '9') {
                    numeric = false;
                }
            }
            if (!numeric) {
                continue;
            }
            boolean developer = entry.b || StringsKt.equals("developer", entry.c != null ? StringsKt.trim(entry.c).toString() : null, true);
            String badgeRaw = entry.d != null ? entry.d : "";
            String badge = StringsKt.trim(badgeRaw).toString();
            if (badge.length() == 0) {
                badge = developer ? "asset:developer.png" : "asset:supporter.png";
            } else if (StringsKt.equals("supporter", badge, true)) {
                badge = "asset:supporter.png";
            } else if (StringsKt.equals("developer", badge, true)) {
                badge = "asset:developer.png";
            } else {
                badge = a2.b(badge);
            }
            boolean official;
            if (entry.e != null) {
                official = entry.e.booleanValue();
            } else {
                boolean noBadge = badgeRaw.length() == 0;
                String normalized = a2.b(badge);
                if (noBadge || Intrinsics.areEqual(normalized, "asset:supporter.png") || Intrinsics.areEqual(normalized, "asset:developer.png")) {
                    official = true;
                } else {
                    String name = StringsKt.substringAfterLast$default(normalized, '/', (String) null, 2, (Object) null);
                    if (StringsKt.startsWith$default(name, "asset:", false, 2, (Object) null)) {
                        name = StringsKt.removePrefix(name, "asset:");
                    }
                    name = StringsKt.substringBeforeLast(name, '.', name);
                    official = StringsKt.equals(name, "hz", true)
                            || StringsKt.equals(name, "designer", true)
                            || StringsKt.equals(name, "dev", true)
                            || StringsKt.equals(name, "supporter", true)
                            || StringsKt.equals(name, "developer", true);
                }
            }
            String extra1 = entry.f != null ? StringsKt.trim(entry.f).toString() : "";
            String extra2 = entry.g != null ? StringsKt.trim(entry.g).toString() : "";
            x1 supporter = new x1(uid, badge, official, developer, extra1, extra2);
            result.put(supporter.a, supporter);
        }
        return result;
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
