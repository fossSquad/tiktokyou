package Z;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class r2 implements InvocationHandler {
    public final  LinkedHashMap a;
    public final  Object b;

    public r2(LinkedHashMap linkedHashMap, Object obj) {
        this.a = linkedHashMap;
        this.b = obj;
    }

    @Override
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        if (this.a.containsKey(method.getName())) {
            return this.a.get(method.getName());
        }
        Object obj2 = this.b;
        if (objArr == null) {
            objArr = new Object[0];
        }
        try {
            return method.invoke(obj2, objArr);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }
}
