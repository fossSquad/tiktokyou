package Z;
import com.windukk.hook.HookBridge;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class ol {
    public static final  int a = 0;

    static {
    }

    public static void a() {
        ClassLoader classLoader = ol.class.getClassLoader();
        try {
            Class<?> cls = Class.forName("com.ss.android.ugc.aweme.friendstab.repo.FriendsV3RepostModel", false, classLoader);
            Class<?> cls2 = Class.forName("com.ss.android.ugc.aweme.friendstab.repo.RepostTextExtra", false, classLoader);
            try {
                HookBridge.hookAllConstructors(cls, new nl(cls2));
            } catch (Throwable th) {
                String decrypt = "Failed to hook FriendsV3RepostModel";
                Object obj = g7.a;
                g7.a(6, String.valueOf(decrypt), th);
            }
        } catch (ClassNotFoundException e) {
        }
    }

    public static boolean a(StringBuilder sb, int i) {
        if (i >= 0 && i < sb.length()) {
            if ("⁣⁤⁣⁤⁣".length() + i <= sb.length() && sb.indexOf("⁣⁤⁣⁤⁣", i) == i) {
                return true;
            }
            if (i + 1 <= sb.length() && sb.indexOf("\ufdd0", i) == i) {
                return true;
            }
            if ("⁣⁣⁤".length() + i <= sb.length() && sb.indexOf("⁣⁣⁤", i) == i) {
                return true;
            }
        }
        return false;
    }
}
