package Z;

import com.ss.android.ugc.aweme.im.contacts.api.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class f1 extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        String str;
        Object result = hookMethodParam.getResult();
        if (result instanceof String) {
            String str2 = (String) result;
            Object[] objArr = hookMethodParam.args;
            if (objArr.length == 0) {
                return;
            }
            Object obj = objArr[0];
            if (obj instanceof User) {
                str = ((User) obj).getUid();
            } else if (obj instanceof IMUser) {
                str = ((IMUser) obj).getUid();
            } else {
                str = obj instanceof String ? (String) obj : null;
            }
            hookMethodParam.setResult(v1.a(str, str2));
        }
    }
}
