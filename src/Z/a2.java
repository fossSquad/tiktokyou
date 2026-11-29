package Z;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class a2 {
    static {
    }

    public static boolean a(String str) {
        if (str != null) {
            return str.startsWith("https://") || str.startsWith("http://");
        }
        return false;
    }

    public static String b(String str) {
        if (str != null && !str.isEmpty()) {
            String trim = str.trim();
            if (trim.isEmpty()) {
                return "asset:supporter.png";
            }
            return (a(trim) || trim.startsWith("asset:")) ? trim : dm.a("HZbG8m5/o9HRVPP+m7aJrIDhjv33hKMejMrc/Wxi/PY=", "LpjD3pEldUY9LdKE", "aes", new StringBuilder(), trim);
        }
        return "asset:supporter.png";
    }
}
