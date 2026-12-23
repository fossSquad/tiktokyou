package Z;

import com.ss.android.ugc.aweme.im.contacts.api.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.windukk.hook.HookMethod;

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
