package Z;
import java.util.ArrayList;
import ni.shikatu.kotlin.text.StringsKt;
import ni.shikatu.kotlinx.serialization.json.JsonArray;
import ni.shikatu.kotlinx.serialization.json.JsonElement;
import ni.shikatu.kotlinx.serialization.json.JsonElementKt;
import ni.shikatu.kotlinx.serialization.json.JsonObject;
import ni.shikatu.kotlinx.serialization.json.JsonPrimitive;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class bo {

    public static ArrayList a(String str) {
        JsonElement root = e7.b(str);
        if (root == null) {
            throw new IllegalArgumentException("updates catalog is not JSON");
        }
        JsonArray array = root instanceof JsonArray ? (JsonArray) root : null;
        if (array == null) {
            throw new IllegalArgumentException("updates catalog must be an array");
        }
        ArrayList result = new ArrayList(array.size());
        for (Object item : array) {
            JsonObject object = item instanceof JsonObject ? (JsonObject) item : null;
            if (object == null) {
                continue;
            }
            Object stableValue = object.get("stable");
            JsonPrimitive stablePrimitive = stableValue instanceof JsonPrimitive ? (JsonPrimitive) stableValue : null;
            Long stable = null;
            if (stablePrimitive != null) {
                stable = JsonElementKt.getLongOrNull(stablePrimitive);
                if (stable == null) {
                    String content = JsonElementKt.getContentOrNull(stablePrimitive);
                    stable = content != null ? StringsKt.toLongOrNull(content) : null;
                }
            }
            if (stable == null) {
                continue;
            }
            Object dynamicValue = object.get("dynamic");
            JsonPrimitive dynamicPrimitive = dynamicValue instanceof JsonPrimitive ? (JsonPrimitive) dynamicValue : null;
            Long dynamic = null;
            if (dynamicPrimitive != null) {
                dynamic = JsonElementKt.getLongOrNull(dynamicPrimitive);
                if (dynamic == null) {
                    String content = JsonElementKt.getContentOrNull(dynamicPrimitive);
                    dynamic = content != null ? StringsKt.toLongOrNull(content) : null;
                }
            }
            if (dynamic == null) {
                continue;
            }
            Object urlValue = object.get("url");
            JsonPrimitive urlPrimitive = urlValue instanceof JsonPrimitive ? (JsonPrimitive) urlValue : null;
            String url = urlPrimitive != null ? JsonElementKt.getContentOrNull(urlPrimitive) : null;
            if (url != null && url.length() > 0) {
                url = StringsKt.trim(url).toString();
            } else {
                url = "";
            }
            if (stable.longValue() >= 0 && dynamic.longValue() >= 0 && url.length() != 0) {
                result.add(new ad(stable.longValue(), dynamic.longValue(), url));
            }
        }
        return result;
    }
}
