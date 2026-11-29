package Z;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class m2 extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        String text;
        Object[] objArr = hookMethodParam.args;
        if (objArr == null || objArr.length < 2) {
            return;
        }
        try {
            Object obj = objArr[0];
            if ((obj instanceof Comment) && (text = ((Comment) obj).getText()) != null) {
                e9 e9Var = n8.a;
                Method a = u2.a((Class) Class.forName("X.02q9"));
                Object invoke = a != null ? a.invoke(null, null) : null;
                if (invoke instanceof Context) {
                    Context context = (Context) invoke;
                    Object obj2 = hookMethodParam.thisObject;
                    Object obj3 = se.a((Class) obj2.getClass(), "itemView").get(obj2);
                    View view = obj3 instanceof View ? (View) obj3 : null;
                    u2.a(context, text);
                    if (view != null) {
                        u2.a(view, context);
                    }
                    hookMethodParam.setResult((Object) null);
                }
            }
        } catch (Throwable th) {
            String decrypt = "Copy (Collect) error";
            Object obj4 = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }
}
