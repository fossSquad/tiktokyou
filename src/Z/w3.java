package Z;

import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import java.util.Locale;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.text.StringsKt;

import android.provider.MediaStore;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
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

    public static final Uri a(Uri uri) {
        String str;
        String strDecrypt;
        Object obj;
        if (Build.VERSION.SDK_INT < 29 || uri == null) {
            str = null;
        } else {
            try {
                Result.Companion companion = Result.Companion;
                obj = ResultCompat.constructor(MediaStore.getVolumeName(uri));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            if (ResultCompat.isFailure(obj)) {
                obj = null;
            }
            str = (String) obj;
        }
        if (str == null) {
            strDecrypt = "external_primary";
        } else {
            strDecrypt = StringsKt.isBlank(str) ? null : str;
            if (strDecrypt == null) {
                strDecrypt = "external_primary";
            }
        }
        Uri contentUri = MediaStore.Downloads.getContentUri(strDecrypt);
        return contentUri;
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
