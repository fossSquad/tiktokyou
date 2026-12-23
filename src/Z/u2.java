package Z;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.experiment.CommentTimeSortFeatExp;
import com.ss.android.ugc.aweme.favorites.business.comment.CommentCollectViewHolder;
import com.windukk.hook.HookBridge;
import com.windukk.hook.ReplaceMethod;
import com.windukk.mod.hooks.ConfigHooks;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public abstract class u2 {
    public static boolean a(Object obj) {
        Object a;
        Object a2;
        if (obj == null) {
            return false;
        }
        try {
            Object invoke = se.a(obj.getClass(), "isLandscapeMode", new Class[0]).invoke(obj, null);
            if ((invoke instanceof Boolean) && ((Boolean) invoke).booleanValue()) {
                return false;
            }
            Object invoke2 = se.a(obj.getClass(), "isFriendsSimpleDetail", new Class[0]).invoke(obj, null);
            if ((invoke2 instanceof Boolean) && ((Boolean) invoke2).booleanValue()) {
                return false;
            }
            String decrypt = "getBlockSortFeatInFriendsV3";
            String decrypt2 = "blockSortFeatInFriendsV3";
            try {
                a = se.a(obj.getClass(), decrypt, new Class[0]).invoke(obj, null);
            } catch (NoSuchMethodException e) {
                a = se.a(Object.class, obj, decrypt2);
            }
            if ((a instanceof Boolean) && ((Boolean) a).booleanValue()) {
                return false;
            }
            String decrypt3 = "getAweme";
            String decrypt4 = "aweme";
            try {
                a2 = se.a(obj.getClass(), decrypt3, new Class[0]).invoke(obj, null);
            } catch (NoSuchMethodException e2) {
                a2 = se.a(Object.class, obj, decrypt4);
            }
            if (a2 == null) {
                return false;
            }
            Object invoke3 = se.a(a2.getClass(), "getStatistics", new Class[0]).invoke(a2, null);
            if (invoke3 == null) {
                return false;
            }
            Object invoke4 = se.a(invoke3.getClass(), "getCommentCount", new Class[0]).invoke(invoke3, null);
            if (invoke4 instanceof Number) {
                if (((Number) invoke4).longValue() > 0) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            return false;
        }
    }

    public static Method a(Class cls) {
        Class<?> returnType;
        for (Method method : cls.getDeclaredMethods()) {
            if (Modifier.isStatic(method.getModifiers()) && method.getParameterCount() == 0 && ((returnType = method.getReturnType()) == Context.class || Context.class.isAssignableFrom(returnType))) {
                method.setAccessible(true);
                return method;
            }
        }
        return null;
    }

    public static void a(Context context, String str) {
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText("comment", str));
        }
    }

    public static void a(Fragment fragment, Context context) {
        String decrypt;
        try {
            v9 v9Var = pb.a;
            Class<?> cls = Class.forName("X.12UJ");
            Object newInstance = cls.getDeclaredConstructor(Fragment.class).newInstance(fragment);
            try {
                decrypt = context.getString(2131830579);
            } catch (Throwable th) {
                decrypt = "Скопировано";
            }
            pb.a.a(cls, CharSequence.class).invoke(newInstance, decrypt);
            new Handler(Looper.getMainLooper()).post(new q2(cls, newInstance));
        } catch (Throwable th2) {
            String decrypt2 = "Toast (Fragment) error";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt2), th2);
        }
    }

    public static void a(View view, Context context) {
        String decrypt;
        try {
            v9 v9Var = pb.a;
            Class<?> cls = Class.forName("X.12UJ");
            Object newInstance = cls.getDeclaredConstructor(View.class).newInstance(view);
            try {
                decrypt = context.getString(2131830579);
            } catch (Throwable th) {
                decrypt = "Скопировано";
            }
            pb.a.a(cls, CharSequence.class).invoke(newInstance, decrypt);
            new Handler(Looper.getMainLooper()).post(new r2(cls, newInstance));
        } catch (Throwable th2) {
            String decrypt2 = "Toast (View) error";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt2), th2);
        }
    }

    public static void a() throws ReflectiveOperationException {
        Method a;
        Class<?> cls;
        Method a2;
        try {
            Class<?> cls2 = Class.forName("X.0Puy");
            e9 e9Var = com.windukk.mod.t0.a;
            Class<?> cls3 = Class.forName("X.0dca");
            Object newInstance = cls2.getDeclaredConstructor(cls3, String.class, String.class, Integer.class, Integer.TYPE).newInstance(com.windukk.mod.t0.a.a(cls3).get(null), null, null, null, 14);
            v9 v9Var = com.windukk.mod.u0.a;
            HookBridge.hookMethod(v9Var.a(Class.forName(v9Var.a.b), Boolean.class, cls2), new n2(newInstance));
        } catch (Throwable th) {
            String decrypt = "Comment translation toggle write hook error";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
        try {
            v9 v9Var2 = h8.b;
            a = v9Var2.a(Class.forName(v9Var2.a.b), new Class[0]);
            v9 v9Var3 = h8.a;
            cls = Boolean.TYPE;
            a2 = v9Var3.a(Class.forName(v9Var3.a.b), cls);
        } catch (Throwable th2) {
            String decrypt2 = "Comment translation availability hook error";
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(decrypt2), th2);
        }
        if (a.getReturnType() == cls && a2.getReturnType() == cls) {
            Boolean bool = Boolean.TRUE;
            HookBridge.hookMethod(a, ReplaceMethod.returnConstant(bool));
            HookBridge.hookMethod(a2, ReplaceMethod.returnConstant(bool));
            try {
                HookBridge.hookAllMethods(CommentTimeSortFeatExp.class, e8.a.c[0], new o2());
            } catch (Throwable th3) {
                String decrypt3 = "Second style sort hook error";
                Object obj3 = g7.a;
                g7.a(6, String.valueOf(decrypt3), th3);
            }
            try {
                v9 v9Var4 = z7.a;
                HookBridge.hookAllMethods(Class.forName("X.0Nrl"), z7.a.c[0], new ConfigHooks());
            } catch (Throwable th4) {
                String decrypt4 = "CommentHooks inline sort placement hook error";
                Object obj4 = g7.a;
                g7.a(6, String.valueOf(decrypt4), th4);
            }
            try {
                String decrypt5 = "getAllowDownloadPhoto";
                Boolean bool2 = Boolean.TRUE;
                HookBridge.hookAllMethods(Comment.class, decrypt5, ReplaceMethod.returnConstant(bool2));
                HookBridge.hookAllMethods(Comment.class, "getForbidVideoReply", ReplaceMethod.returnConstant(bool2));
            } catch (Throwable th5) {
                String decrypt6 = "Exception during init";
                Object obj5 = g7.a;
                g7.a(6, String.valueOf(decrypt6), th5);
            }
            try {
                e9 e9Var2 = x7.a;
                Class<?> cls4 = Class.forName("X.1Mwd");
                l2 l2Var = new l2();
                int i = 0;
                for (String str : (String[]) x7.c.c.clone()) {
                    for (Method method : cls4.getDeclaredMethods()) {
                        if (str.equals(method.getName()) && method.getParameterCount() == 0 && method.getReturnType() == Void.TYPE) {
                            HookBridge.hookMethod(method, l2Var);
                            i++;
                        }
                    }
                    if (i > 0) {
                        break;
                    }
                }
                if (i > 0) {
                } else {
                }
            } catch (Throwable th6) {
                String decrypt7 = "CommentHooks mGv hook error";
                Object obj6 = g7.a;
                g7.a(6, String.valueOf(decrypt7), th6);
            }
            try {
                HookBridge.hookAllMethods(CommentCollectViewHolder.class, "copy", new m2());
                return;
            } catch (Throwable th7) {
                String decrypt8 = "Collect hook error";
                Object obj7 = g7.a;
                g7.a(6, String.valueOf(decrypt8), th7);
                return;
            }
        }
        throw new NoSuchMethodException("Unexpected comment translation gate signature");
    }
}
