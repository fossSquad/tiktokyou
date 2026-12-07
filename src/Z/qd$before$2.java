package Z;

import com.windukk.hook.HookMethod;
import ni.shikatu.kotlin.Metadata;

import java.lang.reflect.Field;
import ni.shikatu.kotlin.collections.ArraysKt;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$before$2", "Lcom/windukk/hook/HookMethod;", "beforeHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class qd$before$2 extends HookMethod {

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        try {
            Object[] objArr = hookMethodParam.args;
            Object orNull = ArraysKt.getOrNull(objArr, 0);
            String str = orNull instanceof String ? (String) orNull : null;
            Object[] objArr2 = hookMethodParam.args;
            Object orNull2 = ArraysKt.getOrNull(objArr2, 1);
            String str2 = orNull2 instanceof String ? (String) orNull2 : null;
            Field field = qd.n;
            if (field == null) {
                field = null;
            }
            Object obj = field.get(hookMethodParam.thisObject);
            if (obj != null) {
                if (str != null && str.length() != 0) {
                    Field field2 = qd.o;
                    if (field2 == null) {
                        field2 = null;
                    }
                    field2.set(obj, str);
                }
                if (str2 != null && str2.length() != 0) {
                    Field field3 = qd.p;
                    if (field3 == null) {
                        field3 = null;
                    }
                    field3.set(obj, str2);
                }
                if (qd.a(obj, str, str2)) {
                    hookMethodParam.setResult((Object) null);
                    return;
                }
            }
            if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
                qd qdVar = qd.a;
                if (qd.a(str, str2)) {
                    hookMethodParam.setResult((Object) null);
                }
            }
        } catch (Throwable th) {
            g7.a(6, g7.a(dm.a("dM+cXWaymUEPFApFGlW78kJUCydC8PyWgqXaRQzMnop7NKpiARW1Cmp6cJhFZSKh", "fABRudL3K9Figp3W", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th);
        }
    }
}
