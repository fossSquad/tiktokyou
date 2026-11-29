package Z;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import com.bytedance.ies.foundation.activity.BaseActivity;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class j7 {
    public static String a() {
        String str = y5.a().y;
        if (str == null) {
            str = "default";
        }
        return (str == null || str.isEmpty()) ? "default" : str;
    }

    public static ArrayList a(Context context) {
        ActivityInfo[] activityInfoArr;
        ArrayList arrayList = new ArrayList();
        if (context == null) {
            return arrayList;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            String packageName = context.getPackageName();
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 513);
            if (packageInfo != null && (activityInfoArr = packageInfo.activities) != null) {
                for (ActivityInfo activityInfo : activityInfoArr) {
                    String str = activityInfo.name;
                    if (str != null && str.startsWith("com.windukk.mod.icon.")) {
                        arrayList.add(new i7(activityInfo.name.substring(21), new ComponentName(packageName, activityInfo.name), activityInfo.icon));
                    }
                }
            }
        } catch (Throwable th) {
            g7.a(6, "Enumerate failed", th);
        }
        Collections.sort(arrayList, new h7());
        return arrayList;
    }

    public static void a(Context context, String str) {
        if (context == null || str == null) {
            return;
        }
        ArrayList a = a(context);
        if (a.isEmpty()) {
            return;
        }
        int size = a.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                Object obj = a.get(i2);
                i2++;
                if (((i7) obj).a.equals(str)) {
                    break;
                }
            } else {
                str = "default";
                break;
            }
        }
        PackageManager packageManager = context.getPackageManager();
        int size2 = a.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = a.get(i3);
            i3++;
            i7 i7Var = (i7) obj2;
            if (i7Var.a.equals(str)) {
                ComponentName componentName = i7Var.b;
                try {
                    packageManager.setComponentEnabledSetting(componentName, 1, 1);
                } catch (Throwable th) {
                    g7.a(6, g7.a("setState failed for %s", new Object[]{String.valueOf(componentName)}), th);
                }
            }
        }
        int size3 = a.size();
        while (i < size3) {
            Object obj3 = a.get(i);
            i++;
            i7 i7Var2 = (i7) obj3;
            if (!i7Var2.a.equals(str)) {
                ComponentName componentName2 = i7Var2.b;
                try {
                    packageManager.setComponentEnabledSetting(componentName2, 2, 1);
                } catch (Throwable th2) {
                    g7.a(6, g7.a("setState failed for %s", new Object[]{String.valueOf(componentName2)}), th2);
                }
            }
        }
        ac.a().getClass();
        ac.e().b(str);
    }

    public static Drawable a(BaseActivity baseActivity, i7 i7Var) {
        if (baseActivity != null && i7Var != null) {
            PackageManager packageManager = baseActivity.getPackageManager();
            try {
                return packageManager.getActivityInfo(i7Var.b, 512).loadIcon(packageManager);
            } catch (Throwable th) {
                try {
                    return packageManager.getApplicationIcon(baseActivity.getPackageName());
                } catch (Throwable th2) {
                }
            }
        }
        return null;
    }

    public static String a(String str) {
        String[] split = str.replace('-', '_').split("_");
        StringBuilder sb = new StringBuilder();
        for (String str2 : split) {
            if (!str2.isEmpty()) {
                if (sb.length() > 0) {
                    sb.append(' ');
                }
                sb.append(Character.toUpperCase(str2.charAt(0)));
                if (str2.length() > 1) {
                    sb.append(str2.substring(1));
                }
            }
        }
        return sb.length() == 0 ? str : sb.toString();
    }
}
