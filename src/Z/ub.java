package Z;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class ub {
    public static final v9 a;
    public static final v9 b;
    public static final v9 c;

    static {
        w7 w7Var = new w7("WATERMARK_LISTENER", "com.ss.android.ugc.aweme.services.watermark.WaterMarkListener");
        a = new v9(w7Var, "ON_START", new String[]{"onStart"});
        b = new v9(w7Var, "ON_PROGRESS", new String[]{"onProgress"});
        c = new v9(w7Var, "ON_SUCCESS", new String[]{"onSuccess"});
        wb.a("method", "ON_ERROR", (String[]) new String[]{"onError"}.clone());
    }
}
