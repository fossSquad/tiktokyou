package Z;

import android.os.Handler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import ni.shikatu.kotlin.Metadata;
import ni.shikatu.kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$after$1", "Lcom/windukk/hook/HookMethod;", "afterHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)

public final class or$after$6 extends HookMethod {
    final  Function1 a;
    final  Handler b;
    final  WeakHashMap c;
    final  Method d;
    final  Method e;
    final  Method f;
    final  Method g;
    final  Method h;
    final  Method i;

    public or$after$6(Function1 function1, Handler handler, WeakHashMap weakHashMap, Method method, Method method2, Method method3, Method method4, Method method5, Method method6) {
        this.a = function1;
        this.b = handler;
        this.c = weakHashMap;
        this.d = method;
        this.e = method2;
        this.f = method3;
        this.g = method4;
        this.h = method5;
        this.i = method6;
    }

    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Aweme aweme;
        try {
            Object obj = hookMethodParam.args[0];
            VideoItemParams videoItemParams = obj instanceof VideoItemParams ? (VideoItemParams) obj : null;
            if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || !((Boolean) this.a.invoke(aweme)).booleanValue()) {
                return;
            }
            Handler handler = this.b;
            WeakHashMap weakHashMap = this.c;
            Method method = this.d;
            Method method2 = this.e;
            Method method3 = this.f;
            Method method4 = this.g;
            Method method5 = this.h;
            Function1 function1 = this.a;
            Method method6 = this.i;
            Object obj2 = hookMethodParam.thisObject;
            or.a(handler, weakHashMap, method, method2, method3, method4, method5, function1, method6, obj2, aweme);
        } catch (Throwable th) {
            g7.a(6, g7.a(dm.a("iyTfiV95S7tNR4ZA1e5qFaAr3Eqk1oAq9IqE00ZtvvDWhNSnuObjkLBIL/3ZPbSq", "r0Z8ILi0YgjkhyJl", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th);
        }
    }
}
