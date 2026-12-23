package Z;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.text.StringsKt;

public abstract class z {
    public static String a() throws ReflectiveOperationException {
        Object invoke;
        e9 e9Var = l9.a;
        Class<?> cls = Class.forName("X.09UP");
        v9 v9Var = l9.b;
        Method a = v9Var.a(cls, new Class[0]);
        if (Modifier.isStatic(a.getModifiers())) {
            invoke = a.invoke(null, null);
        } else {
            Field a2 = l9.a.a(cls);
            a2.setAccessible(true);
            Object obj = a2.get(null);
            if (obj == null) {
                return null;
            }
            invoke = v9Var.a(obj.getClass(), new Class[0]).invoke(obj, null);
        }
        if (invoke == null || !Intrinsics.areEqual(se.a(invoke.getClass(), "isLogin", new Class[0]).invoke(invoke, null), Boolean.TRUE)) {
            return null;
        }
        Object invoke2 = se.a(invoke.getClass(), "getCurUserId", new Class[0]).invoke(invoke, null);
        String str = invoke2 instanceof String ? (String) invoke2 : null;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }

    public static List b() throws ReflectiveOperationException {
        Object obj;
        e9 e9Var = mb.a;
        Field a = mb.a.a(Class.forName("X.0FxP"));
        a.setAccessible(true);
        Object obj2 = a.get(null);
        if (obj2 == null) {
            return null;
        }
        Class<?> cls = Class.forName("X.0Ffy");
        ArrayList arrayList = new ArrayList(2);
        String[] strArr = {"USER", "CONVERSATION"};
        int i = 0;
        for (int i2 = 2; i < i2; i2 = 2) {
            String str = strArr[i];
            Object[] enumConstants = cls.getEnumConstants();
            if (enumConstants != null) {
                int length = enumConstants.length;
                for (int i3 = 0; i3 < length; i3++) {
                    obj = enumConstants[i3];
                    if (Intrinsics.areEqual(((Enum) obj).name(), str)) {
                        break;
                    }
                }
            }
            obj = null;
            if (obj == null) {
                g7.a(6, g7.a("Target type unavailable: %s", new Object[]{str}), null);
            } else {
                arrayList.add(obj);
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        Object invoke = lb.a.a(obj2.getClass(), List.class).invoke(obj2, arrayList);
        if (invoke instanceof List) {
            return (List) invoke;
        }
        return null;
    }

    public static l0 c() {
        Object obj;
        Object j0Var;
        String str;
        String str2;
        try {
            Result.Companion companion = Result.Companion;
            String a = a();
            if (a == null) {
                j0Var = new k0("current user is unavailable");
            } else {
                List b = b();
                if (b == null) {
                    j0Var = new k0("streak list is null");
                } else {
                    ArrayList arrayList = new ArrayList(b.size());
                    HashSet hashSet = new HashSet(b.size());
                    for (Object obj2 : b) {
                        if (obj2 != null && a(obj2)) {
                            Object obj3 = se.a((Class) obj2.getClass(), "convId").get(obj2);
                            String str3 = obj3 instanceof String ? (String) obj3 : null;
                            if (str3 != null) {
                                String str4 = !StringsKt.isBlank(str3) ? str3 : null;
                                if (str4 != null) {
                                    boolean b2 = b(obj2);
                                    String a2 = a(obj2, a);
                                    if (b2) {
                                        str = str4;
                                    } else if (a2 != null) {
                                        str = a2;
                                    }
                                    if (hashSet.add(str4)) {
                                        if (a2 != null) {
                                            str2 = a2;
                                        } else {
                                            str2 = "";
                                        }
                                        arrayList.add(new d0(str, str4, obj2, b2, str2));
                                    }
                                }
                            }
                        }
                    }
                    j0Var = new j0(arrayList);
                }
            }
            obj = ResultCompat.constructor(j0Var);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Streak snapshot failed", new Object[0]), th2);
            String message = th2.getMessage();
            if (message == null) {
                message = "snapshot failed";
            }
            obj = new k0(message);
        }
        return (l0) obj;
    }

    public static boolean a(Object obj) {
        Object obj2;
        try {
            Result.Companion companion = Result.Companion;
            obj2 = ResultCompat.constructor(Boolean.valueOf(Intrinsics.areEqual(nb.a.a(Class.forName("X.0GJw"), obj.getClass()).invoke(null, obj), Boolean.TRUE)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (ResultCompat.isFailure(obj2)) {
            obj2 = bool;
        }
        return ((Boolean) obj2).booleanValue();
    }

    public static String a(Object obj, String str) {
        Object obj2;
        Object obj3;
        try {
            obj3 = se.a((Class) obj.getClass(), "userStreak").get(obj);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        List list = obj3 instanceof List ? (List) obj3 : null;
        if (list == null) {
            return null;
        }
        String str2 = null;
        for (Object obj4 : list) {
            if (obj4 != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    obj2 = ResultCompat.constructor(String.valueOf(se.a((Class) obj4.getClass(), "uid").getLong(obj4)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = ResultCompat.constructor(ResultKt.createFailure(th));
                }
                if (ResultCompat.isFailure(obj2)) {
                    obj2 = null;
                }
                String str3 = (String) obj2;
                if (str3 != null && !Intrinsics.areEqual(str3, "0")) {
                    if (str2 == null) {
                        str2 = str3;
                    }
                    if (!Intrinsics.areEqual(str3, str)) {
                        return str3;
                    }
                }
            }
        }
        if (str2 == null || Intrinsics.areEqual(str2, str)) {
            return null;
        }
        return str2;
    }

    public static boolean b(Object obj) {
        Object obj2;
        try {
            Result.Companion companion = Result.Companion;
            Object obj3 = se.a((Class) obj.getClass(), "convType").get(obj);
            Integer num = obj3 instanceof Integer ? (Integer) obj3 : null;
            obj2 = ResultCompat.constructor(Boolean.valueOf(num != null && num.intValue() == 2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (ResultCompat.isFailure(obj2)) {
            obj2 = bool;
        }
        return ((Boolean) obj2).booleanValue();
    }
}
