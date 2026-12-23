package Z;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.windukk.hook.HookMethod;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;

public class dl extends HookMethod {
    final  Field a;
    final  Field b;
    final  Field c;
    final  boolean d;
    final  Field e;

    public dl(Field field, boolean z, Field field2, Field field3, Field field4) {
        this.a = field;
        this.d = z;
        this.b = field2;
        this.e = field3;
        this.c = field4;
    }

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object obj;
        Object obj2;
        try {
            Object obj3 = hookMethodParam.thisObject;
            if (obj3 instanceof Fragment) {
                Fragment fragment = (Fragment) obj3;
                Field field = this.a;
                if (field == null) {
                    obj = null;
                } else {
                    obj = field.get(this.d ? null : fragment);
                }
                Object obj4 = this.d ? obj : fragment;
                Object obj5 = obj4 == null ? null : this.b.get(obj4);
                if (obj5 instanceof Comment) {
                    Field field2 = this.e;
                    if (field2 == null) {
                        obj2 = null;
                    } else {
                        obj2 = field2.get(this.d ? null : fragment);
                    }
                    Field field3 = this.c;
                    Object obj6 = field3 == null ? null : field3.get(fragment);
                    ArrayList a = el.a(fragment, hookMethodParam.args[0], (Comment) obj5, obj, obj2, obj6 instanceof WeakReference ? (WeakReference) obj6 : null, this.d);
                    if (a != null) {
                        hookMethodParam.args[0] = a;
                    }
                }
            }
        } catch (Throwable th) {
            String decrypt = "Comment image menu inject error";
            Object obj7 = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }
}
