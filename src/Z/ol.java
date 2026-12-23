package Z;

import com.windukk.hook.HookBridge;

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
