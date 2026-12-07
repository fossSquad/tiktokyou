package Z;

import com.windukk.hook.HookMethod;
import ni.shikatu.kotlin.Metadata;
import java.lang.reflect.Field;
import java.util.List;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$before$1", "Lcom/windukk/hook/HookMethod;", "beforeHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class xl$before$6 extends HookMethod {

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        try {
            ac.a.getClass();
            bc settings = ac.c;
            if (settings == null || !settings.K) {
                return;
            }
            Object message = hookMethodParam.args[0];
            if (message == null) {
                return;
            }
            Object body = xl.e.get(message);
            if (body == null) {
                return;
            }
            boolean block = false;
            if (xl.f.get(body) != null) {
                bc current = ac.c;
                block = current != null && current.K && current.M;
            } else {
                List readFields = xl.g;
                for (Object field : readFields) {
                    if (((Field) field).get(body) != null) {
                        ac.a.getClass();
                        bc current = ac.c;
                        block = current != null && current.K && current.N;
                        break;
                    }
                }
            }
            if (block) {
                hookMethodParam.setResult(Long.valueOf(0L));
            }
        } catch (Throwable th) {
            g7.a(6, g7.a(dm.a("7T7MHMJDX6ezkUciyEA3A9xB0+Cr7/CEi/UYuzFEEl3aT7mW8edzGd5h27mHfBi3", "hIGT4cU6iivu0SQn", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th);
        }
    }
}
