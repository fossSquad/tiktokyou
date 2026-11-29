package Z;

import android.app.Activity;
import android.graphics.Bitmap;
import com.windukk.hook.HookMethod;
import com.windukk.hook.ReplaceMethod;
import ni.shikatu.kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class cf extends ReplaceMethod {
    public Object replaceHookedMethod(HookMethod.HookMethodParam hookMethodParam) throws Throwable {
        String str;
        String str2;
        Bitmap bitmap = (Bitmap) hookMethodParam.args[0];
        Object obj = hookMethodParam.thisObject;
        Object a = df.a(Function1.class, obj);
        Activity activity = (Activity) df.a(Activity.class, obj);
        if (bitmap != null && activity != null) {
            boolean a2 = df.a(activity, bitmap);
            df.a(a, a2);
            if (!a2) {
            }
            return null;
        }
        df.a(a, false);
        return null;
    }
}
