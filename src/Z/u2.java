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
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class u2 {
    public static void a() {
        int i;
        int i2;
        int i3 = 0;
        w7[] w7VarArr = {h8.a, g8.a};
        int i4 = 0;
        try {
            for (int i5 = 2; i4 < i5; i5 = 2) {
                w7 w7Var = w7VarArr[i4];
                try {
                    Method[] declaredMethods = Class.forName(w7Var.b).getDeclaredMethods();
                    int length = declaredMethods.length;
                    int i6 = i3;
                    i2 = i6;
                    while (i6 < length) {
                        Method method = declaredMethods[i6];
                        String name = method.getName();
                        String[] strArr = (String[]) h8.b.c.clone();
                        int length2 = strArr.length;
                        int i7 = i3;
                        while (true) {
                            if (i7 >= length2) {
                                i = i3;
                                break;
                            }
                            i = i3;
                            try {
                                if (strArr[i7].equals(name)) {
                                    Class<?> returnType = method.getReturnType();
                                    Class<?> cls = Boolean.TYPE;
                                    if (returnType == cls) {
                                        Class<?>[] parameterTypes = method.getParameterTypes();
                                        if (parameterTypes.length == 0 || (parameterTypes.length == 1 && parameterTypes[i] == cls)) {
                                            HookBridge.hookMethod(method, ReplaceMethod.returnConstant(Boolean.TRUE));
                                            i2++;
                                        }
                                    }
                                } else {
                                    i7++;
                                    i3 = i;
                                }
                            } catch (Throwable th) {
                                th = th;
                                g7.a(6, g7.a("Direct gate hook error (%s)", new Object[]{w7Var.b}), th);
                                i4++;
                                i3 = i;
                            }
                        }
                        i6++;
                        i3 = i;
                    }
                    i = i3;
                } catch (Throwable th2) {
                    th = th2;
                    i = i3;
                }
                if (i2 <= 0) {
                    i4++;
                    i3 = i;
                }
            }
            HookBridge.hookAllMethods(CommentTimeSortFeatExp.class, e8.a.c[i], new p2());
        } catch (Throwable th3) {
            String decrypt = "Second style sort hook error";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th3);
        }
        i = i3;
        try {
            v9 v9Var = z7.a;
            HookBridge.hookAllMethods(Class.forName("X.0H9Z"), z7.a.c[i], new ConfigHooks());
        } catch (Throwable th4) {
            String decrypt2 = "CommentHooks inline sort placement hook error";
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(decrypt2), th4);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(i8.a, i8.b);
        linkedHashMap.put(j8.a, j8.b);
        linkedHashMap.put(f8.a, f8.b);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            w7 w7Var2 = (w7) entry.getKey();
            String[] strArr2 = (String[]) ((v9) entry.getValue()).c.clone();
            try {
                a(Class.forName(w7Var2.b), strArr2);
                String.join(",", strArr2);
            } catch (Throwable th5) {
                g7.a(6, g7.a("Translation gate hook error (%s)", new Object[]{w7Var2.b}), th5);
            }
        }
        try {
            w7 w7Var3 = f8.a;
            a(Class.forName("X.08TO"), (String[]) f8.b.c.clone());
        } catch (Throwable th6) {
            String decrypt3 = "Translation canShow hook error";
            Object obj3 = g7.a;
            g7.a(6, String.valueOf(decrypt3), th6);
        }
        try {
            String decrypt4 = "getAllowDownloadPhoto";
            Boolean bool = Boolean.TRUE;
            HookBridge.hookAllMethods(Comment.class, decrypt4, ReplaceMethod.returnConstant(bool));
            HookBridge.hookAllMethods(Comment.class, "getForbidVideoReply", ReplaceMethod.returnConstant(bool));
        } catch (Throwable th7) {
            String decrypt5 = "Exception during init";
            Object obj4 = g7.a;
            g7.a(6, String.valueOf(decrypt5), th7);
        }
        try {
            e9 e9Var = x7.a;
            Class<?> cls2 = Class.forName("X.17lx");
            l2 l2Var = new l2();
            String[] strArr3 = (String[]) x7.c.c.clone();
            int length3 = strArr3.length;
            int i8 = i;
            int i9 = i8;
            while (i8 < length3) {
                String str = strArr3[i8];
                Method[] declaredMethods2 = cls2.getDeclaredMethods();
                int length4 = declaredMethods2.length;
                for (int i10 = i; i10 < length4; i10++) {
                    Method method2 = declaredMethods2[i10];
                    if (str.equals(method2.getName()) && method2.getParameterCount() == 0 && method2.getReturnType() == Void.TYPE) {
                        HookBridge.hookMethod(method2, l2Var);
                        i9++;
                    }
                }
                if (i9 > 0) {
                    break;
                } else {
                    i8++;
                }
            }
            if (i9 > 0) {
            } else {
            }
        } catch (Throwable th8) {
            String decrypt6 = "CommentHooks mGv hook error";
            Object obj5 = g7.a;
            g7.a(6, String.valueOf(decrypt6), th8);
        }
        try {
            HookBridge.hookAllMethods(CommentCollectViewHolder.class, "copy", new m2());
        } catch (Throwable th9) {
            String decrypt7 = "Collect hook error";
            Object obj6 = g7.a;
            g7.a(6, String.valueOf(decrypt7), th9);
        }
    }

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

    public static void a(Class cls, String[] strArr) {
        for (Method method : cls.getDeclaredMethods()) {
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (strArr[i].equals(method.getName())) {
                    Class<?> returnType = method.getReturnType();
                    if (returnType == Boolean.TYPE || returnType == Boolean.class) {
                        HookBridge.hookMethod(method, ReplaceMethod.returnConstant(Boolean.TRUE));
                    }
                } else {
                    i++;
                }
            }
        }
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
            Class<?> cls = Class.forName("X.1DVA");
            Object newInstance = cls.getDeclaredConstructor(Fragment.class).newInstance(fragment);
            try {
                decrypt = context.getString(2131830469);
            } catch (Throwable th) {
                decrypt = "Скопировано";
            }
            pb.a.a(cls, CharSequence.class).invoke(newInstance, decrypt);
            new Handler(Looper.getMainLooper()).post(new s2(cls, newInstance));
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
            Class<?> cls = Class.forName("X.1DVA");
            Object newInstance = cls.getDeclaredConstructor(View.class).newInstance(view);
            try {
                decrypt = context.getString(2131830469);
            } catch (Throwable th) {
                decrypt = "Скопировано";
            }
            pb.a.a(cls, CharSequence.class).invoke(newInstance, decrypt);
            new Handler(Looper.getMainLooper()).post(new t2(cls, newInstance));
        } catch (Throwable th2) {
            String decrypt2 = "Toast (View) error";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt2), th2);
        }
    }
}
