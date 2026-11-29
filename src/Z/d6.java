package Z;

import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
class d6 extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) throws Throwable {
        int intValue = ((Integer) hookMethodParam.args[0]).intValue();
        int intValue2 = ((Integer) hookMethodParam.args[1]).intValue() & (-8193);
        hookMethodParam.args[0] = Integer.valueOf(intValue & (-8193));
        hookMethodParam.args[1] = Integer.valueOf(intValue2);
    }
}
