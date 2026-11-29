package Z;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.windukk.hook.HookMethod;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class dl extends HookMethod {
    final  Field a;
    final  Field b;
    final  Field c;

    public dl(Field field, Field field2, Field field3) {
        this.a = field;
        this.b = field2;
        this.c = field3;
    }

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        try {
            Object obj = hookMethodParam.thisObject;
            if (obj instanceof Fragment) {
                Fragment fragment = (Fragment) obj;
                Field field = this.a;
                Object obj2 = field == null ? fragment : field.get(null);
                Object obj3 = obj2 == null ? null : this.b.get(obj2);
                if (obj3 instanceof Comment) {
                    Field field2 = this.c;
                    Object obj4 = field2 == null ? null : field2.get(fragment);
                    ArrayList a = el.a(fragment, hookMethodParam.args[0], (Comment) obj3, obj4 instanceof WeakReference ? (WeakReference) obj4 : null);
                    if (a != null) {
                        hookMethodParam.args[0] = a;
                    }
                    if (this.a != null) {
                        try {
                            ArrayList a2 = el.a(fragment, hookMethodParam.args[0], (Comment) obj3, obj2);
                            if (a2 != null) {
                                hookMethodParam.args[0] = a2;
                            }
                        } catch (Throwable th) {
                            String decrypt = "Comment repost menu inject error";
                            Object obj5 = g7.a;
                            g7.a(6, String.valueOf(decrypt), th);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            String decrypt2 = "Comment image menu inject error";
            Object obj6 = g7.a;
            g7.a(6, String.valueOf(decrypt2), th2);
        }
    }
}
