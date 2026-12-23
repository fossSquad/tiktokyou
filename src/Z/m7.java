package Z;

import com.ss.android.ugc.aweme.services.MandatoryLoginService;
import com.windukk.hook.HookBridge;
import com.windukk.hook.ReplaceMethod;
import java.lang.reflect.Method;

public abstract class m7 {
    public static void a() {
        try {
            String decrypt = "checkDynamicMandatoryLoginRegionSettings";
            Class cls = Long.TYPE;
            Method declaredMethod = MandatoryLoginService.class.getDeclaredMethod(decrypt, String.class, String.class, cls);
            Boolean bool = Boolean.FALSE;
            HookBridge.hookMethod(declaredMethod, ReplaceMethod.returnConstant(bool));
            HookBridge.hookMethod(MandatoryLoginService.class.getDeclaredMethod("checkForceLoginForBR", String.class, cls), ReplaceMethod.returnConstant(bool));
            String decrypt2 = "enableForcedLogin";
            Class cls2 = Boolean.TYPE;
            HookBridge.hookMethod(MandatoryLoginService.class.getDeclaredMethod(decrypt2, cls2), ReplaceMethod.returnConstant(bool));
            HookBridge.hookMethod(MandatoryLoginService.class.getDeclaredMethod("shouldShowForcedLogin", cls2), ReplaceMethod.returnConstant(bool));
            HookBridge.hookMethod(MandatoryLoginService.class.getDeclaredMethod("shouldShowLoginTabFirst", null), ReplaceMethod.returnConstant(bool));
        } catch (Exception e) {
            String decrypt3 = "MandatoryHooks init exception";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt3), e);
        }
    }
}
