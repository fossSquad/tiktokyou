package Z;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Method;
import ni.shikatu.kotlin.Metadata;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$after$1", "Lcom/windukk/hook/HookMethod;", "afterHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)

public final class or$after$5 extends HookMethod {
    final  Class a;
    final  Method b;
    final  Function1 c;
    final  Method d;

    public or$after$5(Class cls, Method method, Function1 function1, Method method2) {
        this.a = cls;
        this.b = method;
        this.c = function1;
        this.d = method2;
    }

    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        try {
            if (Intrinsics.areEqual(hookMethodParam.getResult(), Boolean.TRUE) && this.a.isInstance(hookMethodParam.thisObject)) {
                Method method = this.b;
                Object obj = hookMethodParam.thisObject;
                Aweme a = or.a(method, obj);
                if (a != null && or.a(this.c, this.d, a)) {
                    hookMethodParam.setResult(Boolean.FALSE);
                }
            }
        } catch (Throwable th) {
            g7.a(6, g7.a(dm.a("g8OTOLo/eSWbSkWsFhNmUheTMqNclU5jKtZBtnyjDDr7mZ0K9UqfmtQeAf5nONwC", "b7QwAriDhmdKVen0", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th);
        }
    }
}
