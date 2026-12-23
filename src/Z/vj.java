package Z;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

public abstract class vj {
    public static Object a;
    public static Method b;
    public static Method c;
    public static boolean d;

    public static synchronized boolean a() {
        synchronized (vj.class) {
            boolean z = false;
            if (d) {
                return (a == null || b == null || c == null) ? false : true;
            }
            d = true;
            try {
                Class<?> cls = Class.forName("com.google.gson.Gson");
                for (Method method : cls.getDeclaredMethods()) {
                    if (!Modifier.isStatic(method.getModifiers())) {
                        Class<?>[] parameterTypes = method.getParameterTypes();
                        if (parameterTypes.length == 1 && parameterTypes[0] == Object.class && method.getReturnType() == String.class) {
                            b = method;
                        } else if (parameterTypes.length == 2 && parameterTypes[0] == String.class && parameterTypes[1] == Type.class) {
                            c = method;
                        }
                    }
                }
                a = cls.getConstructor(null).newInstance(null);
                Method method2 = b;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = c;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (Throwable th) {
                String decrypt = "GsonBridge init failed";
                Object obj = g7.a;
                g7.a(6, String.valueOf(decrypt), th);
            }
            if (a != null && b != null && c != null) {
                z = true;
            }
            return z;
        }
    }

    public static String a(Object obj) {
        if (a()) {
            try {
                try {
                    return (String) b.invoke(a, obj);
                } catch (IllegalAccessException e) {
                    throw SneakyThrow.sneakyThrow(e);
                }
            } catch (InvocationTargetException e) {
                Throwable cause = e.getCause();
                Throwable th = e;
                if (cause != null) {
                    th = e.getCause();
                }
                if (th instanceof Exception) {
                    throw SneakyThrow.sneakyThrow(((Exception) th));
                }
                throw new RuntimeException(th);
            }
        }
        throw new IllegalStateException("Gson is not available");
    }

    public static Object a(String str, Type type) {
        if (a()) {
            try {
                try {
                    return c.invoke(a, str, type);
                } catch (IllegalAccessException e) {
                    throw SneakyThrow.sneakyThrow(e);
                }
            } catch (InvocationTargetException e) {
                Throwable cause = e.getCause();
                Throwable th = e;
                if (cause != null) {
                    th = e.getCause();
                }
                if (th instanceof Exception) {
                    throw SneakyThrow.sneakyThrow(((Exception) th));
                }
                throw new RuntimeException(th);
            }
        }
        throw new IllegalStateException("Gson is not available");
    }

    public static String a(String str) throws JSONException {
        Object nextValue = new JSONTokener(str.trim()).nextValue();
        boolean z = nextValue instanceof JSONObject;
        if (z || (nextValue instanceof JSONArray)) {
            return z ? ((JSONObject) nextValue).toString(2) : ((JSONArray) nextValue).toString(2);
        }
        throw new JSONException("Expected JSON object or array");
    }

    public static boolean a(Class cls) {
        return cls == null || cls.isPrimitive() || cls == String.class || cls == Boolean.class || cls == Character.class || Number.class.isAssignableFrom(cls) || cls.isEnum();
    }
}
