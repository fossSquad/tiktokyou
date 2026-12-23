package a;

import android.content.Context;
import java.io.File;

public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static volatile Context f23a;

    public static String a() {
        Context context = f23a;
        if (context == null) {
            return null;
        }
        File file = new File(context.getFilesDir(), "tiktokyoulogs");
        if (file.isDirectory() || file.mkdirs()) {
            return new File(file, "ttmod-native.log").getAbsolutePath();
        }
        return null;
    }
}
