package Z;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.windukk.hook.HookBridge;
import java.lang.reflect.Method;

public abstract class rf {
    public static void a() {
        try {
            v9 v9Var = ta.a;
            Method a = ta.a.a(Class.forName("X.06kZ"), Aweme.class);
            if (a.getReturnType() == Boolean.TYPE) {
                HookBridge.hookMethod(a, new pf());
                v9 v9Var2 = ua.a;
                Method a2 = ua.a.a(Class.forName("X.06XM"), Integer.TYPE);
                if (a2.getReturnType() == Void.TYPE) {
                    HookBridge.hookMethod(a2, new qf());
                    a.getName();
                    a2.getName();
                    return;
                }
                throw new NoSuchMethodException("Unexpected SeekBar show-type return type: " + a2);
            }
            throw new NoSuchMethodException("Unexpected SeekBar should-show return type: " + a);
        } catch (Throwable th) {
            String decrypt = "Exception during init";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }
}
