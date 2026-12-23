package Z;

import com.windukk.hook.HookMethod;
import com.windukk.mod.hooks.CommentSelectionHooks;

public class gp extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        lp lpVar = CommentSelectionHooks.a;
        if (lpVar == null || lpVar.t || !lpVar.b.isAttachedToWindow() || !lpVar.b.isShown()) {
            return;
        }
        hookMethodParam.setResult((Object) null);
    }
}
