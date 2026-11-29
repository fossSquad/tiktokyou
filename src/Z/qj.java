package Z;

import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.Objects;
import java.util.function.Consumer;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class qj extends sf {
    public rj i;

    @Override
    public final boolean a() {
        hi hiVar = this.d;
        this.i = new rj(this, hiVar);
        ag agVar = new ag(this, hiVar, this.b, this.c, new Consumer() {
            @Override
            public final void accept(Object obj) {
                qj.this.a((FrameLayout) obj);
            }
        });
        String decrypt = "ic_restart";
        String a = k7.a("ui_hide_clear_all");
        final rj rjVar = this.i;
        Objects.requireNonNull(rjVar);
        Runnable runnable = new Runnable() {
            @Override
            public final void run() {
                rjVar.a();
            }
        };
        agVar.f = decrypt;
        agVar.g = a;
        agVar.h = runnable;
        String a2 = k7.a("ui_hide_section");
        final rj rjVar2 = this.i;
        Objects.requireNonNull(rjVar2);
        setContentView(agVar.a(a2, new Consumer() {
            @Override
            public final void accept(Object obj) {
                rjVar2.a((LinearLayout) obj);
            }
        }));
        rj rjVar3 = this.i;
        ImageView imageView = agVar.i;
        rjVar3.d = imageView;
        if (imageView == null) {
            return true;
        }
        imageView.setVisibility(xj.a().isEmpty() ? 8 : 0);
        return true;
    }

    @Override
    public final void onResume() {
        super.onResume();
        rj rjVar = this.i;
        if (rjVar != null) {
            rjVar.b();
        }
    }
}
