package Z;
import com.windukk.hook.HookMethod;
import ni.shikatu.kotlin.Metadata;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$before$1", "Lcom/windukk/hook/HookMethod;", "beforeHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class sn$before$1 extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object[] objArr;
        Object obj;
        try {
            ac.a().getClass();
            if (ac.e().A && (obj = (objArr = hookMethodParam.args)[0]) != null) {
                sn snVar = sn.a;
                Object obj2 = objArr[1];
                if (sn.a(snVar, obj, obj2 instanceof String ? (String) obj2 : null)) {
                    sn.a(snVar, obj);
                    hookMethodParam.setResult((Object) null);
                    g7.a(4, g7.a("Kept unsent message from recall", new Object[0]), null);
                }
            }
        } catch (Throwable th) {
            g7.a(6, g7.a(dm.a("0R3WMnsNG7+M50EDhPZ/Irzodf4QkzWtLyK2q4VCfqVEnCPXt3C0TA+Sd4R/o4Km", "SHzKs64VH4iNxI7A", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th);
        }
    }
}
