package Z;

import android.app.Activity;
import android.graphics.Bitmap;
import com.windukk.hook.HookMethod;
import com.windukk.hook.ReplaceMethod;
import ni.shikatu.kotlin.jvm.functions.Function1;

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
            (a2 ? "without" : "failed,");
            if (!a2) {
            }
            return null;
        }
        df.a(a, false);
        return null;
    }
}
