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

public abstract class jn {
    static {
    }

    public static File a(Context context) {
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
        a = ks.a("VbLj0BiKpG2nB+fHkUW8fIa9KhIStRrs2J3NyVeq9ZU=", "XSXpugZHN9RW06Dw", "aes", new StringBuilder().append(activity.getPackageName()));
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
