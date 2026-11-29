package Z;

import android.view.View;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import ni.shikatu.kotlin.Metadata;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$after$1", "Lcom/windukk/hook/HookMethod;", "afterHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class sn$after$1 extends HookMethod {
    final  Class a;
    final  sn b;

    public sn$after$1(Class cls, sn snVar) {
        this.a = cls;
        this.b = snVar;
    }

    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object obj;
        try {
            Object obj2 = hookMethodParam.args[0];
            if (obj2 != null && this.a.isInstance(obj2)) {
                Field field = sn.g;
                if (field == null) {
                    field = null;
                }
                Method method = sn.f;
                if (method == null) {
                    method = null;
                }
                Object invoke = method.invoke(obj2, null);
                if (invoke != null && (obj = field.get(invoke)) != null) {
                    Field field2 = sn.h;
                    if (field2 == null) {
                        field2 = null;
                    }
                    Object obj3 = field2.get(obj);
                    if (obj3 == null) {
                        return;
                    }
                    sn snVar = this.b;
                    Object obj4 = hookMethodParam.thisObject;
                    snVar.getClass();
                    Method method2 = sn.i;
                    if (method2 == null) {
                        method2 = se.a(obj4.getClass(), "getContainerView", new Class[0]);
                        sn.i = method2;
                    }
                    Object invoke2 = method2.invoke(obj4, null);
                    View view = invoke2 instanceof View ? (View) invoke2 : null;
                    if (view == null) {
                        return;
                    }
                    sn snVar2 = this.b;
                    snVar2.getClass();
                    Method method3 = sn.e;
                    if (method3 == null) {
                        method3 = null;
                    }
                    Object invoke3 = method3.invoke(obj3, null);
                    Map map = invoke3 instanceof Map ? (Map) invoke3 : null;
                    sn.a(snVar2, view, (map != null ? map.get("ttmod_unsent") : null) != null);
                }
            }
        } catch (Throwable th) {
            g7.a(6, g7.a(dm.a("nVBvdAOPUENUllx0z4XRHPlq1TY2mZdFkQV4Uxvcm0XffuWTa9NjzVmva3ERW9qT", "2HG5gNqI9OXuKagN", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th);
        }
    }
}
