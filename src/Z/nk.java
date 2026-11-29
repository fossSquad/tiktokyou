package Z;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class nk extends LinkedHashMap {
    public nk() {
        super(16, 0.75f, true);
    }

    @Override
    public final boolean removeEldestEntry(Map.Entry entry) {
        return size() > 64;
    }
}
