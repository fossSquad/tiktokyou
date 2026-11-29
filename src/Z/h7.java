package Z;

import java.util.Comparator;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class h7 implements Comparator {
    @Override
    public final int compare(Object obj, Object obj2) {
        i7 i7Var = (i7) obj;
        i7 i7Var2 = (i7) obj2;
        if ("default".equals(i7Var.a) != "default".equals(i7Var2.a)) {
            return "default".equals(i7Var.a) ? -1 : 1;
        }
        return i7Var.a().compareToIgnoreCase(i7Var2.a());
    }
}
