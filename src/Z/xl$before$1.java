package Z;

import com.windukk.hook.HookMethod;
import ni.shikatu.kotlin.Metadata;
import ni.shikatu.kotlin.text.StringsKt;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$before$1", "Lcom/windukk/hook/HookMethod;", "beforeHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)

public final class xl$before$1 extends HookMethod {

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        boolean z;
        try {
            xl xlVar = xl.a;
            Object obj = hookMethodParam.args[0];
            String str = obj instanceof String ? (String) obj : null;
            if (str != null) {
                ac.a.getClass();
                if (ac.h()) {
                    z = true;
                    if (!StringsKt.startsWith$default(str, "story_", false, 2, (Object) null)) {
                        String strDecrypt = "is_story";
                        Object obj2 = hookMethodParam.args[1];
                        JSONObject jSONObject = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                        if (!xl.b(xlVar, jSONObject != null ? jSONObject.opt(strDecrypt) : null)) {
                            z = false;
                        }
                    }
                    if (z && xl.h.add(str)) {
                        g7.a(4, g7.a("Ghost mode dropped story AppLog event %s", new Object[]{str}), null);
                    }
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                hookMethodParam.setResult((Object) null);
            }
        } catch (Throwable th) {
            g7.a(6, g7.a(new StringBuilder().append("Unhandled hook exception on ").append(hookMethodParam.method.getName()).toString(), new Object[0]), th);
        }
    }
}
