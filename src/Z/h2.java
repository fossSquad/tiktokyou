package Z;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.ss.android.ugc.profile.business.ur.platform.business.BioUserWebSiteComponent;
import com.windukk.hook.HookBridge;
import com.windukk.mod.Main;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class h2 {
    public static final ConcurrentHashMap a;
    public static final String[] b;

    static {
        a = new ConcurrentHashMap();
        b = new String[]{"target_url", "redirect_url", "origin_url", "original_url", "web_url", "url", "target"};
    }

    public static void a() {
        try {
            HookBridge.hookAllMethods(BioUserWebSiteComponent.class, t7.a.c[0], new f2());
        } catch (Throwable th) {
            String decrypt = "Failed to hook profile bio links: %s";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    public static void b() {
        try {
            v9 v9Var = gb.a;
            HookBridge.hookAllMethods(Class.forName("X.03uD"), gb.a.c[0], new g2());
        } catch (Throwable th) {
            String decrypt = "Failed to hook SparkThird bio routes";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    public static void c() {
        try {
            a();
            b();
            String decrypt = "Initialized";
            Object obj = g7.a;
            g7.a(4, String.valueOf(decrypt), null);
        } catch (Throwable th) {
            String decrypt2 = "Init failed: %s";
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(decrypt2), th);
        }
    }

    public static Uri c(Uri uri) {
        if (uri == null) {
            return null;
        }
        String scheme = uri.getScheme();
        if (TextUtils.isEmpty(scheme)) {
            return null;
        }
        String lowerCase = scheme.toLowerCase(Locale.US);
        if (!"aweme".equals(lowerCase) && !"sslocal".equals(lowerCase) && !lowerCase.startsWith("snssdk")) {
            return null;
        }
        String host = uri.getHost();
        String path = uri.getPath();
        if (a(host) || a(path)) {
            return a(uri);
        }
        return null;
    }

    public static boolean a(Context context, String str, boolean z) {
        if (context == null) {
            context = Main.getApplicationContext();
        }
        Uri a2 = a(str, z);
        if (a2 == null) {
            return false;
        }
        String uri = a2.toString();
        long currentTimeMillis = System.currentTimeMillis();
        ConcurrentHashMap concurrentHashMap = a;
        Long l = (Long) concurrentHashMap.put(uri, Long.valueOf(currentTimeMillis));
        if (l != null && currentTimeMillis - l.longValue() < 1500) {
            return true;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", a2);
            intent.addCategory("android.intent.category.BROWSABLE");
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            a(context, intent);
            context.startActivity(intent);
            if (concurrentHashMap.size() >= 32) {
                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                    if (currentTimeMillis - ((Long) entry.getValue()).longValue() > 1500) {
                        a.remove(entry.getKey(), entry.getValue());
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            g7.a(6, g7.a("Failed to open external url: %s", new Object[]{uri}), th);
            return false;
        }
    }

    public static Uri b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String trim = str.trim();
            Uri parse = Uri.parse(trim);
            String scheme = parse.getScheme();
            if (TextUtils.isEmpty(scheme)) {
                if ((TextUtils.isEmpty(trim) || trim.contains(" ") || trim.indexOf(46) <= 0 || trim.startsWith("/") || trim.startsWith("#")) ? false : true) {
                    parse = Uri.parse("https://" + trim);
                    scheme = parse.getScheme();
                }
            }
            if (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme)) {
                return null;
            }
            if (parse.getHost() != null) {
                return parse;
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    public static boolean b(Uri uri) {
        String host = uri.getHost();
        if (TextUtils.isEmpty(host)) {
            return false;
        }
        String lowerCase = host.toLowerCase(Locale.US);
        return !(a(lowerCase, "tiktok.com") || a(lowerCase, "tiktokv.com") || a(lowerCase, "tiktokcdn.com") || a(lowerCase, "tiktokcdn-us.com") || a(lowerCase, "tiktokcdn-eu.com") || a(lowerCase, "musical.ly") || a(lowerCase, "muscdn.com") || a(lowerCase, "byteoversea.com") || a(lowerCase, "ibytedtos.com") || a(lowerCase, "ibyteimg.com"));
    }

    public static void a(Context context, Intent intent) {
        try {
            String packageName = context.getPackageName();
            for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(intent, 0)) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (activityInfo != null && !TextUtils.equals(activityInfo.packageName, packageName)) {
                    ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                    intent.setComponent(new ComponentName(activityInfo2.packageName, activityInfo2.name));
                    return;
                }
            }
        } catch (Throwable th) {
        }
    }

    public static android.net.Uri a(java.lang.String r4, boolean r5) {
        /*
            android.net.Uri r0 = b(r4)
            r1 = 0
            if (r0 != 0) goto L12
            android.net.Uri r4 = android.net.Uri.parse(r4)     // Catch: java.lang.Throwable -> L10
            android.net.Uri r4 = c(r4)     // Catch: java.lang.Throwable -> L10
            return r4
        L10:
            r4 = move-exception
            return r1
        L12:
            if (r5 == 0) goto L47
            java.lang.String r4 = r0.getHost()
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 != 0) goto L47
            java.util.Locale r5 = java.util.Locale.US
            java.lang.String r4 = r4.toLowerCase(r5)
            java.lang.String r5 = "3lQ2rdmZ8Os/TUzCVkf5wThitp76v6shDiNYxXnGVD8RczlIc7EcDc6XVmt6Z7IK"
            java.lang.String r2 = "EIx58DbcS5XTAuQG"
            java.lang.String r3 = "aes"
            java.lang.String r5 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r5, r2, r3)
            boolean r4 = a(r4, r5)
            if (r4 != 0) goto L35
            goto L47
        L35:
            java.lang.String r4 = "qnQZeAoC1OW3W53zDVfqTOnxuZ6OnQ9ohEC7jdBg8Ng="
            java.lang.String r5 = "dJoA35LGOXxyHqAk"
            java.lang.String r4 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r4, r5, r3)     // Catch: java.lang.Throwable -> L46
            java.lang.String r4 = r0.getQueryParameter(r4)     // Catch: java.lang.Throwable -> L46
            android.net.Uri r4 = b(r4)     // Catch: java.lang.Throwable -> L46
            goto L48
        L46:
            r4 = move-exception
        L47:
            r4 = r1
        L48:
            if (r4 == 0) goto L51
            boolean r5 = b(r4)
            if (r5 == 0) goto L51
            return r4
        L51:
            boolean r4 = b(r0)
            if (r4 == 0) goto L58
            return r0
        L58:
            android.net.Uri r4 = a(r0)
            if (r4 == 0) goto L66
            boolean r5 = b(r4)
            if (r5 == 0) goto L66
            r1 = r4
            goto L67
        L66:
        L67:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.h2.a(java.lang.String, boolean):android.net.Uri");
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        return lowerCase.contains("webview") || lowerCase.contains("web_view") || lowerCase.contains("browser") || lowerCase.contains("spark");
    }

    public static Uri a(Uri uri) {
        for (String str : b) {
            try {
                Uri b2 = b(uri.getQueryParameter(str));
                if (b2 != null && b(b2)) {
                    return b2;
                }
            } catch (Throwable th) {
            }
        }
        return null;
    }

    public static boolean a(String str, String str2) {
        return TextUtils.equals(str, str2) || str.endsWith(new StringBuilder(".").append(str2).toString());
    }
}
