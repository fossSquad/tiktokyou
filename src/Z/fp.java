package Z;

import android.app.Dialog;
import android.view.Window;
import com.windukk.hook.HookMethod;
import com.windukk.mod.hooks.CommentSelectionHooks;

public class fp extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        lp lpVar;
        Object obj = hookMethodParam.thisObject;
        if (obj instanceof Dialog) {
            Window window = ((Dialog) obj).getWindow();
            lp lpVar2 = CommentSelectionHooks.a;
            if (lpVar2 == null || lpVar2.t || !lpVar2.b.isAttachedToWindow() || !lpVar2.b.isShown() || window == null || (lpVar = CommentSelectionHooks.a) == null || lpVar.i != window.getDecorView()) {
                return;
            }
            hookMethodParam.setResult((Object) null);
        }
    }
}
