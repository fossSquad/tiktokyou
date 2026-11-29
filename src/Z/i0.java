package Z;

import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.function.Consumer;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class i0 extends sf {

    @Override
    public final boolean a() {
        final ng ngVar = new ng(this, this.d);
        setContentView(new ag(this, this.d, this.b, this.c, new Consumer() {
            @Override
            public final void accept(Object obj) {
                i0.this.a((FrameLayout) obj);
            }
        }).a(k7.a("settings_streak"), new Consumer() {
            @Override
            public final void accept(Object obj) {
                ngVar.a((LinearLayout) obj);
            }
        }));
        return true;
    }
}
