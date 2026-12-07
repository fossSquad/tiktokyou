package Z;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class se {
    public static Field a(Class cls, String str) throws NoSuchFieldException {
        for (Class cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
            try {
                Field declaredField = cls2.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField;
            } catch (NoSuchFieldException e) {
            }
        }
        throw new NoSuchFieldException(cls.getName() + "#" + str);
    }

    public static Method b(Class cls, String str, Class cls2, int i, Class... clsArr) throws NoSuchMethodException {
        for (Class cls3 = cls; cls3 != null; cls3 = cls3.getSuperclass()) {
            Method a = a(cls3, str, cls2, i, clsArr);
            if (a != null) {
                return a;
            }
            Method c = c(cls3, str, cls2, i, clsArr);
            if (c != null) {
                return c;
            }
        }
        StringBuilder append = new StringBuilder().append(cls.getName()).append("#");
        StringBuilder sb = new StringBuilder();
        if (str != null) {
            sb.append(str);
        } else {
            sb.append("<any>");
        }
        sb.append(" return=");
        sb.append(cls2 != null ? cls2.getName() : "<any>");
        sb.append(" params=");
        sb.append(i);
        sb.append(" prefix=");
        for (int i2 = 0; i2 < clsArr.length; i2++) {
            if (i2 > 0) {
                sb.append(',');
            }
            Class cls4 = clsArr[i2];
            sb.append(cls4 != null ? cls4.getName() : "<any>");
        }
        throw new NoSuchMethodException(append.append(sb.toString()).toString());
    }

    public static Method c(Class cls, String str, Class cls2, int i, Class... clsArr) {
        for (Class<?> cls3 : cls.getInterfaces()) {
            Method a = a(cls3, str, cls2, i, clsArr);
            if (a != null) {
                return a;
            }
            Method c = c(cls3, str, cls2, i, clsArr);
            if (c != null) {
                return c;
            }
        }
        return null;
    }

    public static Method a(Class cls, String str, Class... clsArr) throws NoSuchMethodException {
        for (Class cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
            try {
                Method declaredMethod = cls2.getDeclaredMethod(str, clsArr);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (NoSuchMethodException e) {
                Method b = b(cls2, str, clsArr);
                if (b != null) {
                    return b;
                }
            }
        }
        throw new NoSuchMethodException(cls.getName() + "#" + str);
    }

    public static Method a(Class cls, String str, Class cls2, int i, Class... clsArr) {
        int i2;
        for (Method method : cls.getDeclaredMethods()) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            if ((str == null || method.getName().equals(str)) && ((cls2 == null || method.getReturnType().equals(cls2)) && parameterTypes.length == i && clsArr.length <= parameterTypes.length)) {
                for (i2 = 0; i2 < clsArr.length; i2++) {
                    Class cls3 = clsArr[i2];
                    i2 = (cls3 == null || cls3.isAssignableFrom(parameterTypes[i2])) ? i2 + 1 : 0;
                }
                method.setAccessible(true);
                return method;
            }
        }
        return null;
    }

    public static Object a(Class cls, Object obj, String str) {
        if (obj == null) {
            return null;
        }
        try {
            Object obj2 = a((Class) obj.getClass(), str).get(obj);
            if (cls.isInstance(obj2)) {
                return cls.cast(obj2);
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    public static List a(Object obj, String str) {
        Object b = b(obj, str);
        if (b instanceof List) {
            return (List) b;
        }
        return null;
    }

    public static Method b(Class cls, String str, Class... clsArr) {
        for (Class<?> cls2 : cls.getInterfaces()) {
            try {
                Method declaredMethod = cls2.getDeclaredMethod(str, clsArr);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (NoSuchMethodException e) {
                Method b = b(cls2, str, clsArr);
                if (b != null) {
                    return b;
                }
            }
        }
        return null;
    }

    public static Object b(Object obj, String str) {
        if (obj == null) {
            return null;
        }
        try {
            return a(obj.getClass(), str, new Class[0]).invoke(obj, null);
        } catch (Throwable th) {
            return null;
        }
    }
}
