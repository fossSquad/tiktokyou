package Z;

import android.view.View;
import com.windukk.hook.HookMethod;
import ni.shikatu.kotlin.Metadata;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$before$1", "Lcom/windukk/hook/HookMethod;", "beforeHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class pj$before$3 extends HookMethod {
    final  pj a;

    public pj$before$3(pj pjVar) {
        this.a = pjVar;
    }

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        View view;
        wj b;
        try {
            if (!Intrinsics.areEqual(pj.b.get(), Boolean.TRUE) && (((Integer) hookMethodParam.args[1]).intValue() & 12) != 0 && (b = pj.b(this.a, (view = (View) hookMethodParam.thisObject))) != null) {
                this.a.getClass();
                if (pj.a(view) || !b.a()) {
                    return;
                }
                Object[] objArr = hookMethodParam.args;
                objArr[0] = Integer.valueOf((((Integer) objArr[0]).intValue() & (-13)) | 8);
            }
        } catch (Throwable th) {
            g7.a(6, g7.a("Unhandled hook exception on " + hookMethodParam.method.getName(), new Object[0]), th);
        }
    }
}
