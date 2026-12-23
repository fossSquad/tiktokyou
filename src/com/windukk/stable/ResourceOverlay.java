package com.windukk.stable;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class ResourceOverlay {

    /* renamed from: a, reason: collision with root package name */
    public static volatile File f48a;

    public static boolean exists(Context context, String str) {
        try {
            InputStream open = open(context, str);
            if (open != null) {
                open.close();
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public static InputStream open(Context context, String str) throws IOException {
        if (str != null && !str.isEmpty() && !str.startsWith("/") && !str.contains("\\")) {
            for (String str2 : str.split("/", -1)) {
                if (str2.isEmpty() || str2.equals(".") || str2.equals("..")) {
                    throw new IOException("Unsafe resource path");
                }
            }
            File file = f48a;
            if (file != null) {
                File file2 = new File(file, str);
                if (file2.getCanonicalPath().startsWith(file.getCanonicalPath() + File.separator)) {
                    if (file2.isFile()) {
                        return new FileInputStream(file2);
                    }
                } else {
                    throw new IOException("Unsafe resource path");
                }
            }
            return context.getAssets().open(str);
        }
        throw new IOException("Unsafe resource path");
    }
}
