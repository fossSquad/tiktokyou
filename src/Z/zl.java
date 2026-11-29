package Z;

import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class zl extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        int i = 0;
        while (true) {
            Object[] objArr = hookMethodParam.args;
            if (i >= objArr.length) {
                return;
            }
            Object obj = objArr[i];
            if (obj instanceof String) {
                String str = (String) obj;
                CharSequence b = v1.b((CharSequence) str);
                String obj2 = b != null ? b.toString() : null;
                if (obj2 != null && !obj2.equals(str)) {
                    hookMethodParam.args[i] = obj2;
                }
            }
            i++;
        }
    }
}
