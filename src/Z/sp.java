package Z;
import java.net.URI;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.collections.SetsKt;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.text.StringsKt;
import ni.shikatu.kotlinx.serialization.json.JsonElement;
import ni.shikatu.kotlinx.serialization.json.JsonElementKt;
import ni.shikatu.kotlinx.serialization.json.JsonObject;
import ni.shikatu.kotlinx.serialization.json.JsonPrimitive;

public final class sp {
    public final String a;
    public final JsonObject b;
    public final long c;
    public final long d;
    public final List e;

    public sp(java.lang.String r9) {

        throw new UnsupportedOperationException("Method not decompiled: Z.sp.<init>(java.lang.String):void");
    }

    public static Long a(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get(str) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            if (jsonPrimitive.isString()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null) {
                return JsonElementKt.getLongOrNull(jsonPrimitive);
            }
        }
        return null;
    }

    public static String a(JsonObject jsonObject, String str, int i) {
        String content;
        String obj;
        int length;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get(str) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            if (!jsonPrimitive.isString()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null && (content = jsonPrimitive.getContent()) != null && (obj = StringsKt.trim(content).toString()) != null && 1 <= (length = obj.length()) && length <= i) {
                return obj;
            }
        }
        return null;
    }

    public static String a(String str, Set set) {
        Object obj;
        if (str != null) {
            try {
                Result.Companion companion = Result.Companion;
                obj = ResultCompat.constructor(new URI(str));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            if (ResultCompat.isFailure(obj)) {
                obj = null;
            }
            URI uri = (URI) obj;
            if (uri != null) {
                if (Intrinsics.areEqual(uri.getScheme(), "https") && set.contains(uri.getHost()) && Intrinsics.areEqual(uri.getRawAuthority(), uri.getHost()) && uri.getPort() == -1) {
                    return str;
                }
                return null;
            }
        }
        return null;
    }

    public final String a(String str, String str2) {
        String str3;
        String str4;
        Set of = SetsKt.setOf((Intrinsics.areEqual(str, "telegram") ? "t.me" : "ttyou.app"));
        JsonObject jsonObject = this.b;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get("links") : null;
        String a = a(a(jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null, str, 512), of);
        return a == null ? str2 : a;
    }

    public static final String a(sp spVar, Locale locale, JsonObject jsonObject, String str, int i) {
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get(str) : null;
        JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        if (jsonObject2 == null) {
            return null;
        }
        String languageTag = locale.toLanguageTag();
        String a = a(jsonObject2, languageTag, i);
        if (a != null) {
            return a;
        }
        String language = locale.getLanguage();
        String a2 = a(jsonObject2, language, i);
        return a2 == null ? a(jsonObject2, "en", i) : a2;
    }
}
