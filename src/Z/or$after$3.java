package Z;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Set;
import ni.shikatu.kotlin.Metadata;
import ni.shikatu.kotlin.collections.SetsKt;
import ni.shikatu.kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$after$1", "Lcom/windukk/hook/HookMethod;", "afterHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)

public final class or$after$3 extends HookMethod {
    final  Method a;
    final  Function1 b;
    final  Method c;

    public or$after$3(Method method, Function1 function1, Method method2) {
        this.a = method;
        this.b = function1;
        this.c = method2;
    }

    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        try {
            Method method = this.a;
            Object obj = hookMethodParam.thisObject;
            Aweme a = or.a(method, obj);
            if (a != null && or.a(this.b, this.c, a)) {
                Object result = hookMethodParam.getResult();
                Set set = result instanceof Set ? (Set) result : null;
                if (set == null) {
                    return;
                }
                LinkedHashSet linkedSetOf = SetsKt.linkedSetOf(new Object[]{"bottom_button_dm_box_unread_video"});
                linkedSetOf.addAll(set);
                hookMethodParam.setResult(linkedSetOf);
            }
        } catch (Throwable th) {
            g7.a(6, g7.a(dm.a("AA5BNmDBqhNy2GX/N7vphxBi2NB84Ud3TNZcoTtcfEyEMSSAsrn6ow8fpAQ/iwyD", "gIQcxW3PRC72msF4", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th);
        }
    }
}
