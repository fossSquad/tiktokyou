package Z;

import com.ss.android.ugc.aweme.discover.model.Banner;
import com.windukk.hook.HookMethod;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
class lf extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        ac.a().getClass();
        ac.e();
        List list = (List) hookMethodParam.getResult();
        ac.a().getClass();
        ac.e();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            ArrayList arrayList = null;
            for (int i = 0; i < size; i++) {
                Banner banner = (Banner) list.get(i);
                if (banner != null) {
                    if (banner.adData != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList(Math.max(0, size - 1));
                            for (int i2 = 0; i2 < i; i2++) {
                                arrayList.add((Banner) list.get(i2));
                            }
                        }
                    }
                }
                if (arrayList != null) {
                    arrayList.add(banner);
                }
            }
            if (arrayList != null) {
                list = arrayList;
            }
        }
        hookMethodParam.setResult(list);
    }
}
