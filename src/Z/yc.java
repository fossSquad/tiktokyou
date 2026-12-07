package Z;
import com.windukk.hook.HookBridge;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class yc {
    public static final LinkedHashMap a;
    public static Method b;
    public static Method c;
    public static Method d;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a = linkedHashMap;
        linkedHashMap.put("DOWNLOAD_50_VIDEOS", new xc(200, 120, 600));
        linkedHashMap.put("DOWNLOAD_60_VIDEOS", new xc(400, 240, 1200));
        linkedHashMap.put("DOWNLOAD_100_VIDEOS", new xc(600, 360, 1800));
        linkedHashMap.put("DOWNLOAD_120_VIDEOS", new xc(800, 480, 2400));
        linkedHashMap.put("DOWNLOAD_150_VIDEOS", new xc(1000, 600, 3000));
        linkedHashMap.put("DOWNLOAD_200_VIDEOS", new xc(1200, 720, 3600));
        linkedHashMap.put("DOWNLOAD_240_VIDEOS", new xc(1600, 960, 4800));
        linkedHashMap.put("DOWNLOAD_480_VIDEOS", new xc(2000, 1200, 6000));
    }

    public static void a() {
        try {
            Method a2 = z9.b.a(z9.a.a(), new Class[0]);
            if (!List.class.isAssignableFrom(a2.getReturnType())) {
                throw new NoSuchMethodException("Unexpected offline count-options return type: " + a2);
            }
            HookBridge.hookMethod(a2, new sc());
            a2.getName();
        } catch (Throwable th) {
            String decrypt = "Count-options error";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
        {
            try {
                Class a3 = y9.a.a();
                Method a4 = y9.b.a(a3, new Class[0]);
                Method a5 = y9.c.a(a3, new Class[0]);
                Method a6 = y9.d.a(a3, new Class[0]);
                HookBridge.hookMethod(a4, new tc());
                HookBridge.hookMethod(a5, new uc());
                HookBridge.hookMethod(a6, new vc());
            } catch (Throwable th2) {
                String decrypt2 = "Count-metadata error";
                Object obj2 = g7.a;
                g7.a(6, String.valueOf(decrypt2), th2);
            }
            try {
                Class a7 = x9.a.a();
                Method a8 = x9.b.a(a7, new Class[0]);
                b = x9.c.a(a7, new Class[0]);
                d = z9.c.a(z9.a.a(), new Class[0]);
                HookBridge.hookMethod(a8, new qc());
                a8.getName();
            } catch (Throwable th3) {
                String decrypt3 = "Cache-count restore error: ";
                Object obj3 = g7.a;
                g7.a(6, String.valueOf(decrypt3), th3);
            }
            try {
                Method a9 = aa.b.a(aa.a.a(), Boolean.TYPE);
                HookBridge.hookMethod(a9, new rc());
                a9.getName();
                return;
            } catch (Throwable th4) {
                String decrypt4 = "Cleanup-disable error";
                Object obj4 = g7.a;
                g7.a(6, String.valueOf(decrypt4), th4);
                return;
            }
        }
    }
}
