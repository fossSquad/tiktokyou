package com.windukk.mod.hooks;
import Z.*;

import android.view.View;
import com.windukk.hook.HookMethod;
import java.util.Map;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class ThemeHooks extends HookMethod {

    public static void a(Object obj, View view) {
        try {
            kg.b(obj, view);
        } catch (Throwable th) {
            String decrypt = "Story share count view failed";
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    public void afterHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        final View view;
        try {
            Object[] objArr = hookMethodParam.args;
            Map map = kg.a;
            if (objArr != null) {
                for (Object obj : objArr) {
                    if (obj instanceof View) {
                        view = (View) obj;
                        break;
                    }
                }
            }
            view = null;
            if (view == null) {
                return;
            }
            kg.b(view);
            final Object obj2 = hookMethodParam.thisObject;
            view.post(new Runnable() {
                @Override
                public final void run() {
                    ThemeHooks.a(obj2, view);
                }
            });
        } catch (Throwable th) {
            String decrypt = "Story share count scheduling failed";
            Object obj3 = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }
}
