package Z;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class p1 extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object result = hookMethodParam.getResult();
        if (result instanceof User) {
            User user = (User) result;
            String uid = user.getUid();
            if (TextUtils.isEmpty(uid)) {
                return;
            }
            boolean equals = uid.equals(v1.w);
            v1.w = uid;
            v1.x = v1.a((CharSequence) user.getNickname());
            if (equals || v1.c.containsKey(uid) || !uid.equals(v1.k())) {
                return;
            }
            cn.b();
        }
    }
}
