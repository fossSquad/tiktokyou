package Z;
import com.windukk.hook.HookBridge;
import java.lang.reflect.Field;

public abstract class df {
    public static void a() {
        try {
            v9 v9Var = sa.a;
            HookBridge.hookAllMethods(Class.forName("X.10aE"), sa.a.c[0], new cf());
        } catch (Exception e) {
            String decrypt = "Exception during init";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), e);
        }
    }

    public static void a(Object obj, boolean z) {
        if (obj == null) {
            return;
        }
        try {
            se.a(obj.getClass(), "invoke", Object.class).invoke(obj, Boolean.valueOf(z));
        } catch (Exception e) {
            String decrypt = "Failed to invoke callback";
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(decrypt), e);
        }
    }

    public static Object a(Class cls, Object obj) {
        if (obj == null) {
            return null;
        }
        for (Class<?> cls2 = obj.getClass(); cls2 != null && cls2 != Object.class; cls2 = cls2.getSuperclass()) {
            for (Field field : cls2.getDeclaredFields()) {
                if (cls.isAssignableFrom(field.getType())) {
                    try {
                        field.setAccessible(true);
                        Object obj2 = field.get(obj);
                        if (obj2 != null) {
                            return obj2;
                        }
                    } catch (IllegalAccessException e) {
                    }
                }
            }
        }
        return null;
    }

    public static boolean a(android.app.Activity r11, android.graphics.Bitmap r12) {

        throw new UnsupportedOperationException("Method not decompiled: Z.df.a(android.app.Activity, android.graphics.Bitmap):boolean");
    }
}
