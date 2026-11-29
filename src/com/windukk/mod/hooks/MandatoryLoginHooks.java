package com.windukk.mod.hooks;
import Z.*;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import com.windukk.hook.HookBridge;
import java.util.HashMap;
import java.util.function.Supplier;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class MandatoryLoginHooks {
    public static volatile Typeface a;
    public static volatile String b;
    public static final HashMap c;
    public static final ThreadLocal d;

    static {
        c = new HashMap();
        d = ThreadLocal.withInitial(new Supplier() {
            @Override
            public final Object get() {
                Boolean bool;
                bool = Boolean.FALSE;
                return bool;
            }
        });
    }

    public static void a() {
        try {
            HookBridge.hookAllMethods(Paint.class, "setTypeface", new h6());
            HookBridge.hookAllMethods(Typeface.class, "createFromAsset", new i6());
            String decrypt = "create";
            Class cls = Integer.TYPE;
            HookBridge.hookMethod(Typeface.class.getMethod(decrypt, String.class, cls), new j6());
            HookBridge.hookMethod(Typeface.class.getMethod("create", Typeface.class, cls), new k6());
            if (Build.VERSION.SDK_INT >= 28) {
                try {
                    HookBridge.hookMethod(Typeface.class.getMethod("create", Typeface.class, cls, Boolean.TYPE), new l6());
                } catch (NoSuchMethodException e) {
                }
            }
            HookBridge.hookAllMethods(TextView.class, "setTypeface", new m6());
        } catch (Exception e2) {
            String str = "FontHooks init exception: " + e2;
            Object obj = g7.a;
            g7.a(6, String.valueOf(str), null);
        }
    }

    public static android.graphics.Typeface a(java.lang.String r8) {
        /*
            java.lang.String r0 = "aes"
            java.lang.String r1 = Z.n6.b
            boolean r1 = r8.equals(r1)
            if (r1 == 0) goto L11
            android.graphics.Typeface r1 = Z.n6.a
            if (r1 == 0) goto L11
            android.graphics.Typeface r8 = Z.n6.a
            return r8
        L11:
            r1 = 0
            java.lang.String r2 = "OFr4Hp3PiT16FaRjhLhxWslSxbxGoLm8tfHexAtvwxs="
            java.lang.String r3 = "izbBM37oYo4V2Bjm"
            java.lang.String r2 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r2, r3, r0)     // Catch: java.lang.Exception -> Ld6
            boolean r2 = r2.equals(r8)     // Catch: java.lang.Exception -> Ld6
            if (r2 == 0) goto L25
            android.graphics.Typeface r0 = android.graphics.Typeface.DEFAULT     // Catch: java.lang.Exception -> Ld6
            r1 = r0
            goto L74
        L25:
            java.lang.String r2 = "E7DckkDYAufuUtEX/PQDZb9dSp+k5UN+JzEYVvfBmX0="
            java.lang.String r3 = "wN1X6mBezkv2xpsD"
            java.lang.String r2 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r2, r3, r0)     // Catch: java.lang.Exception -> Ld6
            boolean r2 = r8.startsWith(r2)     // Catch: java.lang.Exception -> Ld6
            if (r2 == 0) goto L75
            java.lang.String r2 = "fSK6m/W3yyoTkTxGpyzqRYc/LZ7OkiZvjb0uOmXwM7k="
            java.lang.String r3 = "wIlxNTFIQEiuVHex"
            java.lang.String r2 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r2, r3, r0)     // Catch: java.lang.Exception -> Ld6
            int r2 = r2.length()     // Catch: java.lang.Exception -> Ld6
            java.lang.String r2 = r8.substring(r2)     // Catch: java.lang.Exception -> Ld6
            java.io.File r3 = new java.io.File     // Catch: java.lang.Exception -> Ld6
            android.content.Context r4 = com.windukk.mod.Main.a()     // Catch: java.lang.Exception -> Ld6
            java.io.File r4 = r4.getFilesDir()     // Catch: java.lang.Exception -> Ld6
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ld6
            r5.<init>()     // Catch: java.lang.Exception -> Ld6
            java.lang.String r6 = "4qwdfezswAXLY3Yms8k5NOmTRrRy0aTCr3/2alvOt7o="
            java.lang.String r7 = "ddS3EO2o26CMjmVh"
            java.lang.String r6 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r6, r7, r0)     // Catch: java.lang.Exception -> Ld6
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Exception -> Ld6
            java.lang.StringBuilder r2 = r5.append(r2)     // Catch: java.lang.Exception -> Ld6
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> Ld6
            r3.<init>(r4, r2)     // Catch: java.lang.Exception -> Ld6
            boolean r2 = r3.exists()     // Catch: java.lang.Exception -> Ld6
            if (r2 == 0) goto Lcf
            android.graphics.Typeface r0 = android.graphics.Typeface.createFromFile(r3)     // Catch: java.lang.Exception -> Ld6
            r1 = r0
        L74:
            goto Lcf
        L75:
            java.lang.String r2 = "1dFRor/WAT5MvmoSwHF24fsWgRLIAg4K73v90h0VGHI="
            java.lang.String r3 = "Rze2XkgGHioFsioq"
            java.lang.String r2 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r2, r3, r0)     // Catch: java.lang.Exception -> Ld6
            boolean r2 = r8.startsWith(r2)     // Catch: java.lang.Exception -> Ld6
            if (r2 == 0) goto Lcf
            java.lang.String r2 = "kDHcAoJigrdcAFE0JCyR5A6a6PLihDrJQFUpFBhj8Tc="
            java.lang.String r3 = "NZvnPq4MKvXHSx8D"
            java.lang.String r2 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r2, r3, r0)     // Catch: java.lang.Exception -> Ld6
            int r2 = r2.length()     // Catch: java.lang.Exception -> Ld6
            java.lang.String r2 = r8.substring(r2)     // Catch: java.lang.Exception -> Ld6
            java.lang.ThreadLocal r3 = Z.n6.d     // Catch: java.lang.Exception -> Ld6
            java.lang.Boolean r4 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> Ld6
            r3.set(r4)     // Catch: java.lang.Exception -> Ld6
            android.content.Context r4 = com.windukk.mod.Main.a()     // Catch: java.lang.Throwable -> Lc6
            android.content.res.AssetManager r4 = r4.getAssets()     // Catch: java.lang.Throwable -> Lc6
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc6
            r5.<init>()     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r6 = "gwPNRHachdqkEqmaJsB67xpIUm9UL3N51/faY5gdRU8="
            java.lang.String r7 = "UR5cybX0bI6OAY7B"
            java.lang.String r6 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r6, r7, r0)     // Catch: java.lang.Throwable -> Lc6
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> Lc6
            java.lang.StringBuilder r2 = r5.append(r2)     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> Lc6
            android.graphics.Typeface r2 = android.graphics.Typeface.createFromAsset(r4, r2)     // Catch: java.lang.Throwable -> Lc6
            java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch: java.lang.Exception -> Ld6
            r3.set(r4)     // Catch: java.lang.Exception -> Ld6
            r1 = r2
            goto Lcf
        Lc6:
            r2 = move-exception
            java.lang.ThreadLocal r3 = Z.n6.d     // Catch: java.lang.Exception -> Ld6
            java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch: java.lang.Exception -> Ld6
            r3.set(r4)     // Catch: java.lang.Exception -> Ld6
            throw r2     // Catch: java.lang.Exception -> Ld6
        Lcf:
            if (r1 == 0) goto Ld5
            Z.n6.b = r8
            Z.n6.a = r1
        Ld5:
            return r1
        Ld6:
            r2 = move-exception
            java.lang.String r3 = "fg27onBk/dxrRlZdV3Ztbb41gqF1NnKtUNYBWEOm/Fb6fYiaxFzBi1NNN5H0fjR9QGXVDSaDvTV2+4G6vwT6Qw=="
            java.lang.String r4 = "g3X8iy1LLTabx9kl"
            java.lang.String r0 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r3, r4, r0)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            java.lang.String r8 = Z.g7.a(r0, r8)
            r0 = 6
            Z.g7.a(r0, r8, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.n6.a(java.lang.String):android.graphics.Typeface");
    }

    public static Typeface a(int i, String str) {
        Typeface a2 = a(str);
        if (a2 == null) {
            return null;
        }
        if (i == 0) {
            return a2;
        }
        HashMap hashMap = c;
        Typeface typeface = (Typeface) hashMap.get(Integer.valueOf(i));
        if (typeface != null) {
            return typeface;
        }
        ThreadLocal threadLocal = d;
        threadLocal.set(Boolean.TRUE);
        try {
            Typeface create = Typeface.create(a2, i);
            hashMap.put(Integer.valueOf(i), create);
            threadLocal.set(Boolean.FALSE);
            return create;
        } catch (Throwable th) {
            d.set(Boolean.FALSE);
            throw th;
        }
    }
}
