package Z;

import com.ss.android.ugc.aweme.story.feed.immersive.digg.ImmersiveStoryDiggAssem;
import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class hg extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        try {
            Object[] objArr = hookMethodParam.args;
            if (objArr != null && objArr.length >= 3) {
                Object obj = objArr[1];
                if (obj instanceof ImmersiveStoryDiggAssem) {
                    kg.a((ImmersiveStoryDiggAssem) obj, objArr[2]);
                }
            }
        } catch (Throwable th) {
            String decrypt = "Story digg count update failed";
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }
}
