package Z;

/* compiled from: D8$$SyntheticClass */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final  class i7$$ExternalSyntheticRecord1 {
    public static  String m(Object[] objArr, Class cls, String str) {
        String[] split = str.length() == 0 ? new String[0] : str.split(";");
        StringBuilder sb = new StringBuilder();
        sb.append(cls.getSimpleName()).append("[");
        for (int i = 0; i < split.length; i++) {
            sb.append(split[i]).append("=").append(objArr[i]);
            if (i != split.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
