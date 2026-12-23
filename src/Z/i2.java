package Z;

import com.ss.android.ugc.aweme.im.contacts.api.model.IMUser;

public interface i2 {
    public static final i2 a = new i2() {
        @Override
        public final String a(Object obj) {
            return i2.b(obj);
        }
    };

    static  String b(Object obj) {
        Object invoke;
        try {
            invoke = se.a(obj.getClass(), "getExtra", new Class[0]).invoke(obj, null);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        if (invoke == null) {
            return null;
        }
        Object invoke2;
        try {
            invoke2 = se.a(invoke.getClass(), "getImUser", new Class[0]).invoke(invoke, null);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        if (invoke2 instanceof IMUser) {
            return ((IMUser) invoke2).getUid();
        }
        return null;
    }

    String a(Object obj);
}
