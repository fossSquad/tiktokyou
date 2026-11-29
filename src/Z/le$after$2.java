package Z;

import android.widget.TextView;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import ni.shikatu.kotlin.Metadata;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$after$1", "Lcom/windukk/hook/HookMethod;", "afterHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class le$after$2 extends HookMethod {
    final  Method a;
    final  Field b;
    final  le c;

    public le$after$2(Method method, Field field, le leVar) {
        this.a = method;
        this.b = field;
        this.c = leVar;
    }

    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        try {
            this.a.invoke(hookMethodParam.thisObject, null);
            Object obj = this.b.get(hookMethodParam.thisObject);
            if (obj == null) {
                return;
            }
            Object invoke = qa.a.a(obj.getClass(), new Class[0]).invoke(obj, null);
            TextView textView = invoke instanceof TextView ? (TextView) invoke : null;
            if (textView != null) {
                le.a(this.c, textView);
            }
        } catch (Throwable th) {
            g7.a(6, g7.a(dm.a("HzEU5pRr+y6fch/8ISbxU86KKNu7qDCKCm7gcvwceQH2JfcUuwxfUzNvjSBfOrJz", "vRiP1psTO73kBoyh", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th);
        }
    }
}
