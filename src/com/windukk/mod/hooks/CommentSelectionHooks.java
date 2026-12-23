package com.windukk.mod.hooks;

import android.app.Activity;
import android.app.Dialog;
import androidx.recyclerview.widget.RecyclerView;
import com.windukk.hook.HookBridge;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public abstract class CommentSelectionHooks {
    public static lp a;
    public static boolean b;
    public static Method c;
    public static Method d;
    public static Class e;
    public static boolean f;
    public static Class g;
    public static Field[] h;

    static {
        b = false;
        f = false;
    }

    public static synchronized void a() {
        synchronized (CommentSelectionHooks.class) {
            if (!b) {
                b = true;
                fp fpVar = new fp();
                try {
                    HookBridge.hookMethod(Dialog.class.getDeclaredMethod("onBackPressed", null), fpVar);
                } catch (Throwable th) {
                    String decrypt = "Comment selection Dialog#onBackPressed hook failed";
                    Object obj = g7.a;
                    g7.a(6, String.valueOf(decrypt), th);
                }
                try {
                    HookBridge.hookMethod(Dialog.class.getDeclaredMethod("cancel", null), fpVar);
                } catch (Throwable th2) {
                    String decrypt2 = "Comment selection Dialog#cancel hook failed";
                    Object obj2 = g7.a;
                    g7.a(6, String.valueOf(decrypt2), th2);
                }
                gp gpVar = new gp();
                try {
                    HookBridge.hookMethod(Activity.class.getDeclaredMethod("onBackPressed", null), gpVar);
                } catch (Throwable th3) {
                    String decrypt3 = "Comment selection Activity#onBackPressed hook failed";
                    Object obj3 = g7.a;
                    g7.a(6, String.valueOf(decrypt3), th3);
                }
                try {
                    v9 v9Var = com.windukk.mod.a1.a;
                    HookBridge.hookMethod(v9Var.a(Class.forName(v9Var.a.b), new Class[0]), gpVar);
                } catch (Throwable th4) {
                    String decrypt4 = "Comment selection OnBackPressedDispatcher hook failed";
                    Object obj4 = g7.a;
                    g7.a(6, String.valueOf(decrypt4), th4);
                }
            }
        }
    }

    public static synchronized void b() throws ReflectiveOperationException {
        synchronized (CommentSelectionHooks.class) {
            if (e != null) {
                return;
            }
            Method method = null;
            Method method2 = null;
            for (Method method3 : RecyclerView.class.getMethods()) {
                if ("addOnItemTouchListener".equals(method3.getName()) && method3.getParameterTypes().length == 1) {
                    method = method3;
                } else if ("removeOnItemTouchListener".equals(method3.getName()) && method3.getParameterTypes().length == 1) {
                    method2 = method3;
                }
            }
            if (method != null && method2 != null) {
                Class<?> cls = method.getParameterTypes()[0];
                if (cls.isInterface()) {
                    c = method;
                    d = method2;
                    e = cls;
                    return;
                }
                throw new IllegalStateException("OnItemTouchListener is not an interface: " + cls.getName());
            }
            throw new NoSuchMethodException("RecyclerView item touch listener methods not found");
        }
    }
}
