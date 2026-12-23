package a;

import android.content.Context;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f20a;

    public static synchronized void a(Context context, ClassLoader classLoader, List list) throws ReflectiveOperationException {
        Method declaredMethod;
        Object[] objArr;
        synchronized (l.class) {
            if (!f20a) {
                if (list != null && !list.isEmpty()) {
                    if (classLoader instanceof BaseDexClassLoader) {
                        File file = new File(context.getCodeCacheDir(), "tty_dynamic_oat");
                        if (!file.isDirectory() && !file.mkdirs()) {
                            throw new IllegalStateException("Cannot create dynamic oat directory");
                        }
                        String decrypt = "pathList";
                        for (Class cls = BaseDexClassLoader.class; cls != null; cls = cls.getSuperclass()) {
                            try {
                                Field declaredField = cls.getDeclaredField(decrypt);
                                declaredField.setAccessible(true);
                                Object obj = declaredField.get(classLoader);
                                Class<?> cls2 = obj.getClass();
                                String decrypt2 = "dexElements";
                                for (Class<?> cls3 = cls2; cls3 != null; cls3 = cls3.getSuperclass()) {
                                    try {
                                        Field declaredField2 = cls3.getDeclaredField(decrypt2);
                                        declaredField2.setAccessible(true);
                                        ArrayList arrayList = new ArrayList();
                                        int i = 0;
                                        try {
                                            declaredMethod = obj.getClass().getDeclaredMethod("makeDexElements", List.class, File.class, List.class, ClassLoader.class, Boolean.TYPE);
                                            objArr = new Object[]{new ArrayList(list), file, arrayList, classLoader, Boolean.FALSE};
                                        } catch (NoSuchMethodException e) {
                                            declaredMethod = obj.getClass().getDeclaredMethod("makeDexElements", List.class, File.class, List.class, ClassLoader.class);
                                            objArr = new Object[]{new ArrayList(list), file, arrayList, classLoader};
                                        }
                                        declaredMethod.setAccessible(true);
                                        Object[] objArr2 = (Object[]) declaredMethod.invoke(null, objArr);
                                        if (!arrayList.isEmpty()) {
                                            IllegalStateException illegalStateException = new IllegalStateException("Cannot create dynamic dex elements");
                                            int size = arrayList.size();
                                            while (i < size) {
                                                Object obj2 = arrayList.get(i);
                                                i++;
                                                illegalStateException.addSuppressed((IOException) obj2);
                                            }
                                            throw illegalStateException;
                                        }
                                        Object[] objArr3 = (Object[]) declaredField2.get(obj);
                                        if (objArr2.length == list.size()) {
                                            Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length + objArr3.length);
                                            System.arraycopy(objArr3, 0, copyOf, objArr2.length, objArr3.length);
                                            declaredField2.set(obj, copyOf);
                                            f20a = true;
                                        } else {
                                            throw new IllegalStateException("Expected " + list.size() + " dynamic dex elements, got " + objArr2.length);
                                        }
                                    } catch (NoSuchFieldException e2) {
                                    }
                                }
                                throw new NoSuchFieldException(cls2.getName() + "." + decrypt2);
                            } catch (NoSuchFieldException e3) {
                            }
                        }
                        throw new NoSuchFieldException(BaseDexClassLoader.class.getName() + "." + decrypt);
                    }
                    throw new IllegalStateException("Application classloader is not BaseDexClassLoader: " + classLoader);
                }
                throw new IllegalStateException("Dynamic dex set is empty");
            }
            throw new IllegalStateException("Dynamic dex was already prepended");
        }
    }
}
