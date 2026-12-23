package Z;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Method;
import ni.shikatu.kotlin.Metadata;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$after$1", "Lcom/windukk/hook/HookMethod;", "afterHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)

public final class or$after$2 extends HookMethod {
    final  Function1 a;
    final  Method b;

    public or$after$2(Function1 function1, Method method) {
        this.a = function1;
        this.b = method;
    }

    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Aweme aweme;
        try {
            Object obj = hookMethodParam.args[0];
            VideoItemParams videoItemParams = obj instanceof VideoItemParams ? (VideoItemParams) obj : null;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                Object result = hookMethodParam.getResult();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(result, bool) || !or.a(this.a, this.b, aweme)) {
                    return;
                }
                hookMethodParam.setResult(bool);
            }
        } catch (Throwable th) {
            g7.a(6, g7.a(dm.a("HsxmHp1P9H6VVO93YE1ZvTcbXtC+iiw8toIlsGy5IvxIi+0Xs9VSaktniMbsVKXr", "cJnpIWOFmQiVYBoc", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th);
        }
    }
}
