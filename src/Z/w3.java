package Z;

import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import java.util.Locale;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.text.StringsKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class w3 {
    public static final w3 a;

    static {
        a = new w3();
    }

    public static final String a() {
        w3 w3Var = a;
        String decrypt = "Videos";
        w3Var.getClass();
        return b(decrypt);
    }

    public static final String b() {
        w3 w3Var = a;
        String decrypt = "Photos";
        w3Var.getClass();
        return b(decrypt);
    }

    public static final String a(String str, boolean z, Uri uri, String str2) {
        if (z) {
            w3 w3Var = a;
            String decrypt = "Audio";
            w3Var.getClass();
            return b(decrypt);
        }
        if (str == null) {
            str = "";
        }
        Locale locale = Locale.US;
        String lowerCase = str.toLowerCase(locale);
        if (StringsKt.startsWith$default(lowerCase, "image/", false, 2, (Object) null)) {
            return b();
        }
        if (StringsKt.startsWith$default(lowerCase, "video/", false, 2, (Object) null)) {
            return a();
        }
        if (StringsKt.startsWith$default(lowerCase, "audio/", false, 2, (Object) null)) {
            w3 w3Var2 = a;
            String decrypt2 = "Audio";
            w3Var2.getClass();
            return b(decrypt2);
        }
        String uri2 = uri != null ? uri.toString() : null;
        if (uri2 == null) {
            uri2 = "";
        }
        String lowerCase2 = uri2.toLowerCase(locale);
        if (StringsKt.contains$default(lowerCase2, "/images", false, 2, (Object) null)) {
            return b();
        }
        if (StringsKt.contains$default(lowerCase2, "/video", false, 2, (Object) null)) {
            return a();
        }
        if (StringsKt.contains$default(lowerCase2, "/audio", false, 2, (Object) null)) {
            w3 w3Var3 = a;
            String decrypt3 = "Audio";
            w3Var3.getClass();
            return b(decrypt3);
        }
        if (str2 == null) {
            str2 = "";
        }
        String lowerCase3 = str2.toLowerCase(locale);
        if (!StringsKt.contains$default(lowerCase3, "picture", false, 2, (Object) null) && !StringsKt.contains$default(lowerCase3, "dcim", false, 2, (Object) null)) {
            if (StringsKt.contains$default(lowerCase3, "movie", false, 2, (Object) null)) {
                return a();
            }
            if (StringsKt.contains$default(lowerCase3, "music", false, 2, (Object) null)) {
                w3 w3Var4 = a;
                String decrypt4 = "Audio";
                w3Var4.getClass();
                return b(decrypt4);
            }
            return a();
        }
        return b();
    }

    public static String b(String str) {
        return d3.a("tPQxpe4f/hzQKW+3Hlv2tjiDXSjHzoAuQDutxgTayoM=", "zwwZsGrrzmWUkH7E", "aes", new StringBuilder().append(Environment.DIRECTORY_DOWNLOADS)) + "/" + str + "/";
    }

    public static final void a(ContentValues contentValues, Uri uri, boolean z) {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        contentValues.put("relative_path", a(contentValues.getAsString("mime_type"), z, uri, contentValues.getAsString("relative_path")));
    }

    public static final boolean a(String str) {
        String str2;
        a.getClass();
        if (str != null) {
            str2 = str;
        } else {
            str2 = "";
        }
        String trim = StringsKt.trim(StringsKt.trim(StringsKt.replace$default(str2, '\\', '/', false, 4, (Object) null)).toString(), new char[]{'/'});
        Locale locale = Locale.US;
        String lowerCase = trim.toLowerCase(locale);
        if (lowerCase.length() == 0) {
            return false;
        }
        String lowerCase2 = (Environment.DIRECTORY_DOWNLOADS + "/TikTokYou").toLowerCase(locale);
        return Intrinsics.areEqual(lowerCase, lowerCase2) || StringsKt.startsWith$default(lowerCase, new StringBuilder().append(lowerCase2).append("/").toString(), false, 2, (Object) null);
    }

    public static final android.net.Uri a(android.net.Uri r3) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            r2 = 0
            if (r0 < r1) goto L29
            if (r3 == 0) goto L29
            ni.shikatu.kotlin.Result$Companion r0 = ni.shikatu.kotlin.Result.Companion     // Catch: java.lang.Throwable -> L14
            java.lang.String r3 = android.provider.MediaStore.getVolumeName(r3)     // Catch: java.lang.Throwable -> L14
            java.lang.Object r3 = ni.shikatu.kotlin.Result.constructor-impl(r3)     // Catch: java.lang.Throwable -> L14
            goto L1f
        L14:
            r3 = move-exception
            ni.shikatu.kotlin.Result$Companion r0 = ni.shikatu.kotlin.Result.Companion
            java.lang.Object r3 = ni.shikatu.kotlin.ResultKt.createFailure(r3)
            java.lang.Object r3 = ni.shikatu.kotlin.Result.constructor-impl(r3)
        L1f:
            boolean r0 = ni.shikatu.kotlin.Result.isFailure-impl(r3)
            if (r0 == 0) goto L26
            r3 = r2
        L26:
            java.lang.String r3 = (java.lang.String) r3
            goto L2a
        L29:
            r3 = r2
        L2a:
            java.lang.String r0 = "aes"
            if (r3 == 0) goto L37
            boolean r1 = ni.shikatu.kotlin.text.StringsKt.isBlank(r3)
            if (r1 != 0) goto L35
            r2 = r3
        L35:
            if (r2 != 0) goto L3f
        L37:
            java.lang.String r3 = "b16NtE4kUwbtdI0C3Pi1t4hhKwvwowUuKIgnDpwnL3oLgwkTl3B3m0/n5/bOpoC+"
            java.lang.String r1 = "Jk3RNiECcV0REVqt"
            java.lang.String r2 = com.vapro.vae.stringfog.StringFogRuntime.decrypt(r3, r1, r0)
        L3f:
            android.net.Uri r3 = android.provider.MediaStore.Downloads.getContentUri(r2)
            java.lang.String r1 = "XjBAPJSo/h1qAHJtKURhM2py91q1wXXN0HRC0+SZbaHjjaVtGlXLbAdYQrUTfhGj"
            java.lang.String r2 = "DVuOISBb9vis0O6Y"
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r1, r2, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.w3.a(android.net.Uri):android.net.Uri");
    }

    public static final boolean a(String str, String str2) {
        String str3;
        int i;
        a.getClass();
        if (str != null) {
            str3 = str;
        } else {
            str3 = "";
        }
        String trim = StringsKt.trim(StringsKt.trim(StringsKt.replace$default(str3, '\\', '/', false, 4, (Object) null)).toString(), new char[]{'/'});
        Locale locale = Locale.US;
        String lowerCase = trim.toLowerCase(locale);
        String lowerCase2 = (Environment.DIRECTORY_DOWNLOADS + "/TikTokYou").toLowerCase(locale);
        if (!Intrinsics.areEqual(lowerCase, lowerCase2) && !StringsKt.startsWith$default(lowerCase, lowerCase2 + "/", false, 2, (Object) null)) {
            if (StringsKt.contains$default(lowerCase, "tiktok", false, 2, (Object) null)) {
                return true;
            }
            if (StringsKt.startsWith(str2 == null ? "" : str2, "TikTok_", true)) {
                return true;
            }
            if (Intrinsics.areEqual(lowerCase, "dcim/camera") || StringsKt.startsWith$default(lowerCase, "dcim/camera/", false, 2, (Object) null)) {
                if (str2 == null) {
                    str2 = "";
                }
                String substringBeforeLast$default = StringsKt.substringBeforeLast$default(str2, '.', (String) null, 2, (Object) null);
                if (substringBeforeLast$default.length() == 32) {
                    for (i = 0; i < substringBeforeLast$default.length(); i++) {
                        char charAt = substringBeforeLast$default.charAt(i);
                        i = (Character.isDigit(charAt) || ('a' <= charAt && charAt < 'g') || ('A' <= charAt && charAt < 'G')) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
