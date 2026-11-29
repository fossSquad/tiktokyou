package Z;

import android.content.Intent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.Objects;
import java.util.function.Consumer;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class u extends sf {
    public x i;

    @Override
    public final boolean a() {
        this.i = new x(this, this.d);
        ag agVar = new ag(this, this.d, this.b, this.c, new Consumer() {
            @Override
            public final void accept(Object obj) {
                u.this.a((FrameLayout) obj);
            }
        });
        String a = k7.a("section_appearance");
        final x xVar = this.i;
        Objects.requireNonNull(xVar);
        setContentView(agVar.a(a, new Consumer() {
            @Override
            public final void accept(Object obj) {
                xVar.a((LinearLayout) obj);
            }
        }));
        return true;
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        x xVar = this.i;
        if (xVar != null) {
            xVar.a(i, i2, intent);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        x xVar = this.i;
        if (xVar != null) {
            xVar.l();
            xVar.j();
        }
    }
}
