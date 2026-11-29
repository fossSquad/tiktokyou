package Z;
import com.windukk.hook.HookMethod;
import java.io.IOException;
import ni.shikatu.kotlin.Metadata;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$before$1", "Lcom/windukk/hook/HookMethod;", "beforeHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class xl$before$7 extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        boolean z;
        Object obj;
        xl xlVar;
        String c;
        try {
            ac.a.getClass();
            bc bcVar = ac.c;
            if (bcVar != null) {
                z = true;
                if (bcVar.K) {
                    if (z || (obj = hookMethodParam.args[0]) == null || (c = xl.c((xlVar = xl.a), obj)) == null || !xl.a(xlVar, c)) {
                        return;
                    }
                    g7.a(4, g7.a("Ghost mode blocked request %s", new Object[]{c}), null);
                    hookMethodParam.setThrowable(new IOException("ttmod ghost mode: blocked " + c));
                    return;
                }
            }
            z = false;
            if (z) {
            }
        } catch (Throwable th) {
            g7.a(6, g7.a(dm.a("JDTYcXVrpFUgr05t/M9rtScoDRMwXX3JJRFcIqKZZ4H/TZhb2cZ4a9dQ5ZPN+Sv8", "5sbDM6pyQHoj8PSg", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th);
        }
    }
}
