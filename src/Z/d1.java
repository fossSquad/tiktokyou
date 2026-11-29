package Z;
import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class d1 extends HookMethod {
    final  i2 a;

    public d1(i2 i2Var) {
        this.a = i2Var;
    }

    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        if (hookMethodParam.getResult() instanceof String) {
            try {
                hookMethodParam.setResult(v1.a(this.a.a(hookMethodParam.thisObject), (String) hookMethodParam.getResult()));
            } catch (Exception e) {
                String decrypt = "Failed to resolve uid for ChatListNameModel#getName";
                Object obj = g7.a;
                g7.a(6, String.valueOf(decrypt), e);
            }
        }
    }
}
