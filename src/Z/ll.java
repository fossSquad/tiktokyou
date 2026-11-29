package Z;
import com.windukk.hook.HookBridge;
import com.windukk.hook.HookMethod;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class ll extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object obj = hookMethodParam.args[0];
        if (obj instanceof List) {
            List list = (List) obj;
            try {
                hookMethodParam.setResult(HookBridge.invokeOriginalMethod(hookMethodParam.method, hookMethodParam.thisObject, new Object[]{new ArrayList(list)}));
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InvocationTargetException e2) {
                if (e2.getCause() instanceof IndexOutOfBoundsException) {
                    String str = "FavoriteListReorderGuard: reorder failed, keeping original order: " + e2.getCause();
                    Object obj2 = g7.a;
                    g7.a(4, String.valueOf(str), null);
                    hookMethodParam.setResult(list);
                    return;
                }
                throw new RuntimeException(e2);
            }
        }
    }
}
