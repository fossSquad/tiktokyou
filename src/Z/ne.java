package Z;

import android.widget.ImageView;
import com.windukk.hook.HookMethod;
import java.util.Map;

public class ne extends HookMethod {
    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        if (re.c()) {
            Object obj = hookMethodParam.thisObject;
            if (obj instanceof ImageView) {
                ImageView imageView = (ImageView) obj;
                if (re.a(imageView)) {
                    Map map = re.c;
                    if (map.containsKey(imageView)) {
                        return;
                    }
                    map.put(imageView, Boolean.TRUE);
                    imageView.post(new pe(imageView));
                }
            }
        }
    }
}
