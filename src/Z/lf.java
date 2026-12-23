package Z;

import com.ss.android.ugc.aweme.discover.model.Banner;
import com.windukk.hook.HookMethod;
import java.util.ArrayList;
import java.util.List;

class lf extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        if (ve.a()) {
            List list = (List) hookMethodParam.getResult();
            if (ve.a() && list != null && !list.isEmpty()) {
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
}
