package Z;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Method;

public class rh extends HookMethod {
    final  Class a;
    final  Class b;
    final  String c;
    final  boolean d;
    final  Class e;
    final  Class f;

    public rh(Class cls, Class cls2, String str, boolean z, Class cls3, Class cls4) {
        this.a = cls;
        this.b = cls2;
        this.c = str;
        this.d = z;
        this.e = cls3;
        this.f = cls4;
    }

    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        Class cls;
        if (ac.a().g()) {
            try {
                Object obj = hookMethodParam.thisObject;
                int a = zh.a();
                Object newInstance = this.a.getConstructor(String[].class).newInstance(new String[]{"**"});
                Method method = null;
                Object obj2 = se.a(this.b, this.c).get(null);
                Object newInstance2 = (!this.d || (cls = this.e) == null) ? this.f.getConstructor(Object.class).newInstance(new PorterDuffColorFilter(a, PorterDuff.Mode.SRC_IN)) : this.f.getConstructor(this.e).newInstance(cls.getConstructor(Integer.TYPE).newInstance(Integer.valueOf(a)));
                Method[] methods = obj.getClass().getMethods();
                int length = methods.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Method method2 = methods[i];
                    if (method2.getName().equals("addValueCallback") && method2.getParameterCount() == 3 && method2.getParameterTypes()[0].isAssignableFrom(this.a)) {
                        method = method2;
                        break;
                    }
                    i++;
                }
                if (method != null) {
                    method.invoke(obj, newInstance, obj2, newInstance2);
                }
            } catch (Exception e) {
            }
        }
    }
}
