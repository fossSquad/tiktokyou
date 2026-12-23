package Z;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.windukk.hook.HookMethod;

public class lk extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object[] objArr = hookMethodParam.args;
        if (objArr == null) {
            return;
        }
        for (Object obj : objArr) {
            if (obj instanceof Video) {
                pk.a((Video) obj, (String) null);
            } else if (obj instanceof Aweme) {
                Aweme aweme = (Aweme) obj;
                pk.a(aweme.getVideo(), aweme.getAid());
            }
        }
    }
}
