package Z;

import android.content.SharedPreferences;
import com.vapro.vae.stringfog.StringFogRuntime;

public abstract  class cm {
    public static void a(String str, String str2, String str3, SharedPreferences.Editor editor, boolean z) {
        editor.putBoolean(StringFogRuntime.decrypt(str, str2, str3), z).apply();
    }
}
