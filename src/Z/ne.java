package Z;

import android.widget.ImageView;
import com.windukk.hook.HookMethod;
import java.util.Map;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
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
