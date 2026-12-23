package Z;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.ImageView;
import com.windukk.hook.HookMethod;
import com.windukk.mod.Main;

public class g extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object[] objArr;
        if (n.n || n.j == -1 || (objArr = hookMethodParam.args) == null || objArr.length == 0) {
            return;
        }
        Object obj = hookMethodParam.thisObject;
        if (obj instanceof ImageView) {
            ImageView imageView = (ImageView) obj;
            if (imageView.getId() == n.j && y5.a().g) {
                if (n.a((View) imageView, n.b(imageView.getContext()), true) == null) {
                    return;
                }
                Bitmap a = n.a(imageView.getContext(), ac.a() != null && ac.e().f);
                if (a == null) {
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
