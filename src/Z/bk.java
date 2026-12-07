package Z;

import android.app.Activity;
import android.os.BaseBundle;
import com.windukk.hook.HookBridge;
import com.windukk.hook.ReplaceMethod;
import java.lang.reflect.Method;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class bk {
    public static final bk a;

    static {
        a = new bk();
    }

    public static void a() {
        v9 v9Var = f9.a;
        Class<?> cls;
        try {
            cls = Class.forName("com.ss.android.ugc.aweme.im.sharepanel.api.experiment.ForwardLimitSetting");
        } catch (ClassNotFoundException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        v9 v9Var2 = f9.a;
        Class cls2 = Integer.TYPE;
        Method a2;
        try {
            a2 = v9Var2.a(cls, cls2);
        } catch (NoSuchMethodException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        if (Intrinsics.areEqual(a2.getReturnType(), cls2)) {
            HookBridge.hookMethod(a2, ReplaceMethod.returnConstant(1000));
            a2.getName();
            return;
        }
        throw new IllegalStateException(("Unexpected category share-recipient limit return type: " + a2).toString());
    }

    public static void b() {
        v9 v9Var = j9.a;
        Class<?> cls;
        try {
            cls = Class.forName("com.ss.android.ugc.aweme.im.chatlist.impl.IMChatListImpl");
        } catch (ClassNotFoundException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        Method a2;
        try {
            a2 = j9.a.a(cls, Class.forName("X.0CYl"), Activity.class, Class.forName("X.02wj"));
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        if (Intrinsics.areEqual(a2.getReturnType(), Object.class)) {
            HookBridge.hookMethod(a2, ReplaceMethod.returnConstant(Boolean.FALSE));
            g7.a(4, g7.a(io.a("rIzdgbutZeYxLrAFiC6DN/hgipQBumEqZ/mUZKeGzBGdBEH4xq0tjDmw80jBQtYj", "9KOl9vYRCYnQ6OhM", "aes", new StringBuilder(), cls.getName()).append("#").append(a2.getName()).toString(), new Object[0]), null);
            return;
        }
        throw new IllegalStateException(("Unexpected pinned-chat guard return type: " + a2).toString());
    }

    public static void c() {
        try {
            HookBridge.hookMethod(BaseBundle.class.getMethod("getInt", String.class, Integer.TYPE), new bk$after$1());
        } catch (NoSuchMethodException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static final void d() {
        Object obj;
        Object obj2;
        Object obj3;
        bk bkVar = a;
        try {
            Result.Companion companion = Result.Companion;
            bkVar.getClass();
            b();
            obj = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Pinned-chat limit hook failed", new Object[0]), th2);
        }
        bk bkVar2 = a;
        try {
            Result.Companion companion3 = Result.Companion;
            bkVar2.getClass();
            c();
            obj2 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            obj2 = ResultCompat.constructor(ResultKt.createFailure(th3));
        }
        Throwable th4 = ResultCompat.exceptionOrNull(obj2);
        if (th4 != null) {
            g7.a(6, g7.a("Share-recipient bundle limit hook failed", new Object[0]), th4);
        }
        bk bkVar3 = a;
        try {
            Result.Companion companion5 = Result.Companion;
            bkVar3.getClass();
            a();
            obj3 = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th5) {
            Result.Companion companion6 = Result.Companion;
            obj3 = ResultCompat.constructor(ResultKt.createFailure(th5));
        }
        Throwable th6 = ResultCompat.exceptionOrNull(obj3);
        if (th6 != null) {
            g7.a(6, g7.a("Category share-recipient limit hook failed", new Object[0]), th6);
        }
    }
}
