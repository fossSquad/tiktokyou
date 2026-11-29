package Z;
import com.windukk.hook.HookBridge;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class df {
    public static void a() {
        try {
            v9 v9Var = sa.a;
            HookBridge.hookAllMethods(Class.forName("X.0gy1"), sa.a.c[0], new cf());
        } catch (Exception e) {
            String decrypt = "Exception during init";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), e);
        }
    }

    public static void a(Object obj, boolean z) {
        if (obj == null) {
            return;
        }
        try {
            se.a(obj.getClass(), "invoke", Object.class).invoke(obj, Boolean.valueOf(z));
        } catch (Exception e) {
            String decrypt = "Failed to invoke callback";
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(decrypt), e);
        }
    }

    public static Object a(Class cls, Object obj) {
        if (obj == null) {
            return null;
        }
        for (Class<?> cls2 = obj.getClass(); cls2 != null && cls2 != Object.class; cls2 = cls2.getSuperclass()) {
            for (Field field : cls2.getDeclaredFields()) {
                if (cls.isAssignableFrom(field.getType())) {
                    try {
                        field.setAccessible(true);
                        Object obj2 = field.get(obj);
                        if (obj2 != null) {
                            return obj2;
                        }
                    } catch (IllegalAccessException e) {
                    }
                }
            }
        }
        return null;
    }

    public static boolean a(android.app.Activity r11, android.graphics.Bitmap r12) {
        /*
            java.lang.String r0 = "aes"
            r1 = 0
            r2 = 0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            r3.<init>()     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            java.lang.String r4 = "60QQ9rOZl13ycEOA0QQnmFpkmDpBKD2RpWH7qG0mJlE="
            java.lang.String r5 = "yz9ElZFrj1PC3Jp5"
            java.lang.String r4 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r4, r5, r0)     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            android.content.ContentResolver r11 = r11.getContentResolver()     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            android.content.ContentValues r4 = new android.content.ContentValues     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            r4.<init>()     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            java.lang.String r5 = "L16Rnacb3oL9+Q6Tcvjz5CPBm8TzFdHR0TRsIUJ659w="
            java.lang.String r6 = "mAdZfWMgnTTMSHra"
            java.lang.String r5 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r5, r6, r0)     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            r4.put(r5, r3)     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            java.lang.String r3 = "ZvdigOBwrncssvIBt5GYr7h027s+uyGS5t9wXKMrf5M="
            java.lang.String r5 = "WxnfPAwJQzNTl1u7"
            java.lang.String r3 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r3, r5, r0)     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            java.lang.String r5 = "ZoHPYLSimNFAeEmKBKjJQXCWjFKUA/iS7Ng/aKwHJuM="
            java.lang.String r6 = "OAoHh8YQw1QREaJe"
            java.lang.String r5 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r5, r6, r0)     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            r4.put(r3, r5)     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            r5 = 1
            r6 = 29
            if (r3 < r6) goto L6d
            java.lang.String r7 = "vxgUYy1iS5bGNEPKyjjXpbUbbH3PqnOShcRd3TPXQKw="
            java.lang.String r8 = "8qnLSJObieVMeU5W"
            java.lang.String r7 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r7, r8, r0)     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            java.lang.String r8 = Z.w3.b()     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            r4.put(r7, r8)     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            java.lang.String r7 = "jIPVM684LlpGHshz0wPvhBv4sxWTEvH7Szxn1K3aJ5Q="
            java.lang.String r8 = "SI8bgsfTKay8Bp4z"
            java.lang.String r7 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r7, r8, r0)     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            r4.put(r7, r8)     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
        L6d:
            android.net.Uri r7 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            android.net.Uri r7 = r11.insert(r7, r4)     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            if (r7 != 0) goto L76
            return r1
        L76:
            java.io.OutputStream r8 = r11.openOutputStream(r7)     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Laf
            if (r8 == 0) goto Laa
            android.graphics.Bitmap$CompressFormat r9 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Throwable -> La4 java.lang.Exception -> La7
            r10 = 100
            r12.compress(r9, r10, r8)     // Catch: java.lang.Throwable -> La4 java.lang.Exception -> La7
            r8.close()     // Catch: java.lang.Throwable -> La4 java.lang.Exception -> La7
            if (r3 < r6) goto L9d
            r4.clear()     // Catch: java.lang.Throwable -> La4 java.lang.Exception -> La7
            java.lang.String r12 = "WILN0o4YN4HWTccSNGYO87/zSo6ZwxE45m5IomZ/xWw="
            java.lang.String r3 = "yLtPiSbWuvpDRMIq"
            java.lang.String r12 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r12, r3, r0)     // Catch: java.lang.Throwable -> La4 java.lang.Exception -> La7
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> La4 java.lang.Exception -> La7
            r4.put(r12, r3)     // Catch: java.lang.Throwable -> La4 java.lang.Exception -> La7
            r11.update(r7, r4, r2, r2)     // Catch: java.lang.Throwable -> La4 java.lang.Exception -> La7
        L9d:
            r8.close()     // Catch: java.lang.Exception -> La2
            return r5
        La2:
            r11 = move-exception
            return r5
        La4:
            r11 = move-exception
            r2 = r8
            goto Lcb
        La7:
            r11 = move-exception
            r2 = r8
            goto Lb0
        Laa:
            if (r8 == 0) goto Lca
            goto Lc5
        Lad:
            r11 = move-exception
            goto Lcb
        Laf:
            r11 = move-exception
        Lb0:
            java.lang.String r12 = "vteMCNk7NB+88mS87G+J/ew8HuznVWfn8iiWMGIyLRWqQ6wQSNvjkBKqIbrSglmm"
            java.lang.String r3 = "0m5QsdqmPJUzszfX"
            java.lang.String r12 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r12, r3, r0)     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r0 = Z.g7.a     // Catch: java.lang.Throwable -> Lad
            java.lang.String r12 = java.lang.String.valueOf(r12)     // Catch: java.lang.Throwable -> Lad
            r0 = 6
            Z.g7.a(r0, r12, r11)     // Catch: java.lang.Throwable -> Lad
            if (r2 == 0) goto Lca
            r8 = r2
        Lc5:
            r8.close()     // Catch: java.lang.Exception -> Lc9
            goto Lca
        Lc9:
            r11 = move-exception
        Lca:
            return r1
        Lcb:
            if (r2 == 0) goto Ld2
            r2.close()     // Catch: java.lang.Exception -> Ld1
            goto Ld2
        Ld1:
            r12 = move-exception
        Ld2:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.df.a(android.app.Activity, android.graphics.Bitmap):boolean");
    }
}
