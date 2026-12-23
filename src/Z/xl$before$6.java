package Z;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Field;
import ni.shikatu.kotlin.Metadata;
import java.lang.reflect.Field;
import java.util.List;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$before$1", "Lcom/windukk/hook/HookMethod;", "beforeHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)

public final class xl$before$6 extends HookMethod {
    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Object obj;
        try {
            ac.a.getClass();
            bc bcVar = ac.c;
            boolean z = true;
            if ((bcVar != null && bcVar.K) && (obj = hookMethodParam.args[0]) != null) {
                Field field = xl.e;
                Field field2 = null;
                if (field == null) {
                    field = null;
                }
                Object obj2 = field.get(obj);
                if (obj2 == null) {
                    return;
                }
                Field field3 = xl.g;
                if (field3 == null) {
                    field3 = null;
                }
                Object obj3 = field3.get(obj2);
                Field field4 = xl.f;
                if (field4 == null) {
                    field4 = null;
                }
                if (field4.get(obj2) != null) {
                    bc bcVar2 = ac.c;
                    if (bcVar2 == null || !bcVar2.K || !bcVar2.M) {
                        return;
                    }
                } else {
                    Field field5 = xl.i;
                    if (field5 != null) {
                        field2 = field5;
                    } else {
                    }
                    if (field2.get(obj2) != null) {
                        bc bcVar3 = ac.c;
                        if (bcVar3 == null || !bcVar3.K || !bcVar3.N) {
                            return;
                        }
                    } else {
                        if (obj3 == null) {
                            return;
                        }
                        bc bcVar4 = ac.c;
                        if (bcVar4 == null || !bcVar4.K || !bcVar4.N) {
                            z = false;
                        }
                        if (!z || fr.a(obj3)) {
                            return;
                        }
                    }
                }
                hookMethodParam.setResult(0L);
            }
        } catch (Throwable th) {
            g7.a(6, g7.a(new StringBuilder().append("Unhandled hook exception on ").append(hookMethodParam.method.getName()).toString(), new Object[0]), th);
        }
    }
}
