package Z;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.windukk.hook.HookMethod;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class l2 extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Context context;
        Object obj;
        String text;
        try {
            Object obj2 = hookMethodParam.thisObject;
            WeakReference weakReference = (WeakReference) x7.a.a(obj2.getClass()).get(obj2);
            Fragment fragment = weakReference != null ? (Fragment) weakReference.get() : null;
            if (fragment != null && (context = fragment.getContext()) != null && (obj = x7.b.a(obj2.getClass()).get(obj2)) != null) {
                Object invoke = y7.a.a(obj.getClass(), new Class[0]).invoke(obj, null);
                if ((invoke instanceof Comment) && (text = ((Comment) invoke).getText()) != null) {
                    u2.a(context, text);
                    u2.a(fragment, context);
                    hookMethodParam.setResult((Object) null);
                }
            }
        } catch (Throwable th) {
            String decrypt = "CommentHooks copy (mGv) error";
            Object obj3 = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }
}
