package Z;

import android.os.Handler;
import com.windukk.hook.HookMethod;
import java.util.Arrays;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class kk extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object[] objArr = hookMethodParam.args;
        if (objArr == null || objArr.length < 3 || !(objArr[0] instanceof String)) {
            return;
        }
        Handler handler = pk.a;
        if (ac.a() == null || !ac.e().d) {
            return;
        }
        ac a = ac.a();
        LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(o7.a));
        if (a != null) {
            bc e = ac.e();
            if (e.S == null) {
                e.S = new LinkedHashSet();
            }
            LinkedHashSet linkedHashSet2 = e.S;
            linkedHashSet.addAll(linkedHashSet2);
        }
        int hashCode = linkedHashSet.hashCode();
        if (hashCode != pk.q || pk.p.length != linkedHashSet.size()) {
            pk.p = (String[]) linkedHashSet.toArray(new String[0]);
            pk.q = hashCode;
        }
        if (pk.p.length > 0) {
            Object[] objArr2 = hookMethodParam.args;
            pk.a(((Long) objArr2[1]).longValue(), ((Long) hookMethodParam.args[2]).longValue(), (String) objArr2[0]);
        }
    }
}
