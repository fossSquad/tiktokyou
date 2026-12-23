package Z;
import java.util.concurrent.ConcurrentHashMap;
import ni.shikatu.kotlinx.serialization.json.JsonElementKt;
import ni.shikatu.kotlinx.serialization.json.JsonObject;
import ni.shikatu.kotlinx.serialization.json.JsonPrimitive;

public final class hm {
    public static final hm a;
    public static final ConcurrentHashMap b;
    public static final ConcurrentHashMap c;

    static {
        a = new hm();
        b = new ConcurrentHashMap();
        c = new ConcurrentHashMap();
    }

    public static Z.im a(java.lang.String r27) {

        throw new UnsupportedOperationException("Method not decompiled: Z.hm.a(java.lang.String):Z.im");
    }

    public static String a(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get(str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            if (!jsonPrimitive.isString()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null) {
                return JsonElementKt.getContentOrNull(jsonPrimitive);
            }
        }
        return null;
    }
}
