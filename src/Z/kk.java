package Z;

import android.os.Handler;
import com.windukk.hook.HookMethod;
import com.windukk.stable.RemoteConfig;

public class kk extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object[] objArr = hookMethodParam.args;
        if (objArr == null || objArr.length < 3) {
            return;
        }
        Object obj = objArr[0];
        if (obj instanceof String) {
            kt ktVar = kt.l;
            jt.a((String) obj);
            try {
                if (RemoteConfig.isFeatureEnabled("audio_banner_skip")) {
                    Object[] objArr2 = hookMethodParam.args;
                    qo.a(((Long) objArr2[1]).longValue(), ((Long) hookMethodParam.args[2]).longValue(), (String) objArr2[0]);
                }
            } catch (Throwable th) {
                String decrypt = "Audio banner progress error";
                Object obj2 = g7.a;
                g7.a(6, String.valueOf(decrypt), th);
            }
            if (RemoteConfig.isFeatureEnabled("caption_ad_skip")) {
                Handler handler = pk.a;
                if (ac.a() == null || !ac.e().d) {
                    return;
                }
                pk.d();
                if (pk.p.length > 0) {
                    Object[] objArr3 = hookMethodParam.args;
                    pk.a(((Long) objArr3[1]).longValue(), ((Long) hookMethodParam.args[2]).longValue(), (String) objArr3[0]);
                }
            }
        }
    }
}
