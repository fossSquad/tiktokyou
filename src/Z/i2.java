package Z;

import com.ss.android.ugc.aweme.im.contacts.api.model.IMUser;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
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
