package Z;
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
            return (a(trim) || trim.startsWith("asset:")) ? trim : new StringBuilder().append("asset:").append(trim).toString();
        }
        return "asset:supporter.png";
    }
}
