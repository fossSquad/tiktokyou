package com.windukk.mod.hooks;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Method;
import ni.shikatu.kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$after$1", "Lcom/windukk/hook/HookMethod;", "afterHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)

public final class DmFeedHooks$after$4 extends HookMethod {
    final  Method a;
    final  Method b;
    final  Method c;

    public DmFeedHooks$after$4(Method method, Method method2, Method method3) {
        this.a = method;
        this.b = method2;
        this.c = method3;
    }

    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        try {
            Method method = this.a;
            Method method2 = this.b;
            Method method3 = this.c;
            Object obj = hookMethodParam.thisObject;
            DmFeedHooks.a(method, method2, method3, obj);
        } catch (Throwable th) {
            g7.a(6, g7.a(dm.a("UN/Hul65J65NzlVTqP8jLnTVUza/XYn+akGzb7/IrxHgTU7hT7QtFspPz38VL5fA", "HB4aXmm4A4Wm3AZ6", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th);
        }
    }
}
