package com.windukk.mod.hooks;
import Z.*;

import android.view.View;
import com.ss.android.ugc.profile.platform.business.header.assemble.ProfileHeaderBaseComponent;
import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class SeekBarHooks extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object[] objArr;
        try {
            if (!(hookMethodParam.thisObject instanceof ProfileHeaderBaseComponent) || (objArr = hookMethodParam.args) == null || objArr.length == 0) {
                return;
            }
            Object obj = objArr[0];
            if (obj instanceof View) {
                fe.b((View) obj);
            }
        } catch (Throwable th) {
            String decrypt = "Attach failed";
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }
}
