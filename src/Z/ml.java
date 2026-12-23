package Z;
import com.windukk.hook.HookBridge;
import java.util.List;

public abstract class ml {
    static {
    }

    public static void a() {
        try {
            v9 v9Var = com.windukk.mod.q.a;
            HookBridge.hookMethod(v9Var.a(Class.forName(v9Var.a.b), List.class), new ll());
        } catch (Throwable th) {
            String decrypt = "FavoriteListReorderGuard init failed";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }
}
