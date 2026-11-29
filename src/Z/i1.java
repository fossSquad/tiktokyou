package Z;

import android.view.MotionEvent;
import android.widget.TextView;
import com.windukk.hook.HookMethod;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class i1 extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object obj = hookMethodParam.thisObject;
        if (obj instanceof TextView) {
            TextView textView = (TextView) obj;
            Object[] objArr = hookMethodParam.args;
            if (objArr.length != 0) {
                Object obj2 = objArr[0];
                if ((obj2 instanceof MotionEvent) && v1.a(textView, (MotionEvent) obj2)) {
                    hookMethodParam.setResult(Boolean.TRUE);
                }
            }
        }
    }
}
