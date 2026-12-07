package Z;

import com.windukk.hook.HookMethod;

import android.content.Context;
import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
class g2 extends HookMethod {

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        String str = null;
        String str2 = null;
        Object[] objArr = hookMethodParam.args;
        if (objArr.length >= 2) {
            boolean zEquals = false;
            Object obj = objArr[0];
            if (obj instanceof Context) {
                Context context = (Context) obj;
                Object obj2 = objArr[1];
                ConcurrentHashMap concurrentHashMap = h2.a;
                if (obj2 == null || !TextUtils.equals(obj2.getClass().getName(), "com.bytedance.hybrid.spark.third.router.SparkThirdContext")) {
                    return;
                }
                Object obj3 = hookMethodParam.args[1];
                try {
                    Object obj4 = se.a((Class) obj3.getClass(), "url").get(obj3);
                    str = obj4 instanceof String ? (String) obj4 : null;
                } catch (Throwable th) {
                }
                Object obj5 = hookMethodParam.args[1];
                try {
                    Object obj6 = se.a((Class) obj5.getClass(), "seclinkConfig").get(obj5);
                    if (obj6 != null) {
                        try {
                            Object obj7 = se.a((Class) obj6.getClass(), "scene").get(obj6);
                            str2 = obj7 instanceof String ? (String) obj7 : null;
                        } catch (Throwable th2) {
                        }
                        zEquals = TextUtils.equals(str2, "bio_url");
                    }
                } catch (Throwable th3) {
                }
                if (zEquals && h2.a(context, str, true)) {
                    hookMethodParam.setResult((Object) null);
                }
            }
        }
    }
}
