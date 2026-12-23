package Z;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.windukk.hook.HookMethod;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import ni.shikatu.kotlin.Metadata;
import ni.shikatu.kotlin.Pair;
import ni.shikatu.kotlin.TuplesKt;
import ni.shikatu.kotlin.collections.MapsKt;
import ni.shikatu.kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$after$1", "Lcom/windukk/hook/HookMethod;", "afterHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)

public final class or$after$4 extends HookMethod {
    final  Field a;
    final  Class b;
    final  WeakHashMap c;
    final  Method d;
    final  Function1 e;
    final  Method f;

    public or$after$4(Field field, Class cls, WeakHashMap weakHashMap, Method method, Function1 function1, Method method2) {
        this.a = field;
        this.b = cls;
        this.c = weakHashMap;
        this.d = method;
        this.e = function1;
        this.f = method2;
    }

    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Aweme a;
        Object obj;
        try {
            Object obj2 = this.a.get(hookMethodParam.thisObject);
            if (obj2 != null && this.b.isInstance(obj2) && (a = or.a(this.d, obj2)) != null && or.a(this.e, this.f, a)) {
                synchronized (this.c) {
                    WeakReference weakReference = (WeakReference) this.c.get(obj2);
                    obj = weakReference != null ? weakReference.get() : null;
                }
                if (obj == null) {
                    return;
                }
                hookMethodParam.setResult(MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("bottom_button_dm_box_unread_video", obj)}));
            }
        } catch (Throwable th) {
            g7.a(6, g7.a(dm.a("YJxeQqPgE1gmxCpdLwFRoHYRcipNhWGCWSsmyqPvGiOzMEF/9zyJKoM+HC2GWwIW", "67rhmeS9bAS5RmJt", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th);
        }
    }
}
