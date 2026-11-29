package Z;
import com.windukk.mod.hooks.SearchHooks;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class xd implements Runnable {
    public final Object a;
    public final float b;

    public xd(Object obj, float f, String str) {
        this.a = obj;
        this.b = f;
    }

    @Override
    public final void run() {
        if (Math.abs(SearchHooks.f - this.b) > 0.001f || SearchHooks.a(SearchHooks.f) || SearchHooks.h != null) {
            return;
        }
        long j = SearchHooks.j;
        if (j <= 0 || System.currentTimeMillis() - j >= 1200) {
            SearchHooks.a(this.a, this.b);
        }
    }
}
