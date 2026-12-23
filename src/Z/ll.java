package Z;
import com.windukk.hook.HookBridge;
import com.windukk.hook.HookMethod;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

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
