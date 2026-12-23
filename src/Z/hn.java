package Z;
import com.windukk.hook.HookMethod;
import java.util.Map;
import ni.shikatu.kotlin.Metadata;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.jvm.internal.TypeIntrinsics;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$after$1", "Lcom/windukk/hook/HookMethod;", "afterHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)

public final class hn extends HookMethod {
    final  in a;

    public hn(in inVar) {
        this.a = inVar;
    }

    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object obj;
        try {
            Object result = hookMethodParam.getResult();
            if ((TypeIntrinsics.isMutableMap(result) ? (Map) result : null) == null) {
                return;
            }
            try {
                Result.Companion companion = Result.Companion;
                in inVar = this.a;
                int i = in.a;
                inVar.getClass();
                obj = ResultCompat.constructor(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            Throwable th2 = ResultCompat.exceptionOrNull(obj);
            if (th2 != null) {
                g7.a(6, g7.a("Publish overrides failed", new Object[0]), th2);
            }
        } catch (Throwable th3) {
            g7.a(6, g7.a(dm.a("bHFElXaXN5E7qYMwgqXLmLzK4pmpy1+pQGw4QKJ/oNkli6jZvr6EKwFYwpLg/fyX", "0KhDaVsjwJcMO21f", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th3);
        }
    }
}
