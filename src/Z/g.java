package Z;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;
import com.windukk.hook.HookMethod;
import com.windukk.mod.Main;

public class g extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object[] objArr;
        Activity activity;
        Bitmap a;
        Context baseContext;
        if (n.n || n.j == -1 || (objArr = hookMethodParam.args) == null || objArr.length == 0) {
            return;
        }
        Object obj = hookMethodParam.thisObject;
        if (obj instanceof ImageView) {
            ImageView imageView = (ImageView) obj;
            if (imageView.getId() == n.j && y5.a().g) {
                Context context = imageView.getContext();
                int i = 0;
                while (i < 12 && context != null) {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    } else {
                        if (!(context instanceof ContextWrapper) || (baseContext = ((ContextWrapper) context).getBaseContext()) == context) {
                            break;
                        }
                        i++;
                        context = baseContext;
                    }
                }
                activity = null;
                if (n.a(imageView, activity, true) == null || (a = n.a(imageView.getContext(), n.d())) == null) {
                    return;
                }
                hookMethodParam.args[0] = new BitmapDrawable(imageView.getResources(), a);
                imageView.clearColorFilter();
                imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                int a2 = Main.dp(14.0f);
                imageView.setPadding(a2, a2, a2, a2);
            }
        }
    }
}
