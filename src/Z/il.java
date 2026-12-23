package Z;

import android.widget.TextView;
import com.windukk.hook.HookBridge;
import java.lang.reflect.Method;
import java.util.regex.Pattern;

public abstract class il {
    public static final Pattern a = Pattern.compile("(?<![\\d:])(?:(\\d{1,2}):)?(\\d{1,2}):([0-5]\\d)(?![\\d:])");
    public static Method b;
    public static Method c;

    public static void a() {
        Method method;
        try {
            Class a2 = com.windukk.mod.p.a.a();
            v9 v9Var = com.windukk.mod.p.b;
            Class[] clsArr = new Class[0];
            v9Var.getClass();
            try {
                method = v9Var.a(a2, clsArr);
            } catch (NoSuchMethodException e) {
                method = null;
            }
            b = method;
            c = com.windukk.mod.t.b.a(com.windukk.mod.t.a.a(), new Class[0]);
            HookBridge.hookMethod(a2.getDeclaredMethod("setText", CharSequence.class, TextView.BufferType.class), new gl());
        } catch (Throwable th) {
            String decrypt = "Comment timestamp hook error";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }
}
