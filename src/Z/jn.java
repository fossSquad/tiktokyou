package Z;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class jn {
    static {
    }

    public static File a(Context context) throws IOException {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            File file = new File(externalCacheDir, "tty_share");
            if (!file.isDirectory() && !file.mkdirs()) {
                throw new IOException("Cannot create " + file.getAbsolutePath());
            }
            File[] listFiles = file.listFiles();
            long currentTimeMillis = System.currentTimeMillis() - 86400000;
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (file2.lastModified() < currentTimeMillis && !file2.delete()) {
                        g7.a(6, g7.a("Failed to delete old shared file: %s", new Object[]{file2.getAbsolutePath()}), null);
                    }
                }
            }
            return file;
        }
        throw new IOException("External cache directory is unavailable");
    }

    public static void a(Activity activity, File file, String str, String str2) {
        String a;
        String str3;
        try {
            ProviderInfo[] providerInfoArr = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 8).providers;
            if (providerInfoArr != null) {
                for (ProviderInfo providerInfo : providerInfoArr) {
                    if ("androidx.core.content.FileProvider".equals(providerInfo.name) && (str3 = providerInfo.authority) != null) {
                        a = str3.split(";")[0];
                        break;
                    }
                }
            }
        } catch (Throwable th) {
            String decrypt = "FileProvider lookup failed";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
        a = d3.a("xPOE/FkUQaMbThohAaTPQB2QNlG1Mq1O9HQEp3PpIjc=", "o0ja7wuF9QsEKPiG", "aes", new StringBuilder().append(activity.getPackageName()));
        Uri uriForFile = FileProvider.getUriForFile(activity, a, file);
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(str);
        intent.putExtra("android.intent.extra.STREAM", uriForFile);
        intent.putExtra("android.intent.extra.SUBJECT", file.getName());
        intent.setClipData(ClipData.newRawUri(file.getName(), uriForFile));
        intent.addFlags(1);
        Intent createChooser = Intent.createChooser(intent, str2);
        createChooser.addFlags(1);
        activity.startActivity(createChooser);
    }
}
