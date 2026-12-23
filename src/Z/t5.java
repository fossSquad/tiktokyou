package Z;

import android.content.Intent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public final class t5 extends sf {
    public u5 i;

    static {
    }

    @Override
    public final boolean a() {
        String stringExtra = getIntent().getStringExtra("ttmod_section");
        if ("caption_ad_skip".equals(stringExtra)) {
            final rk rkVar = new rk(this, this.d, this.c);
            ag agVar = new ag(this, this.d, this.b, this.c, new Consumer() {
                @Override
                public final void accept(Object obj) {
                    t5.this.a((FrameLayout) obj);
                }
            });
            agVar.j = new BiConsumer() {
                @Override
                public final void accept(Object obj, Object obj2) {
                    rk.this.a((FrameLayout) obj, (ScrollView) obj2);
                }
            };
            setContentView(agVar.a(k7.a("caption_ad_skip"), new Consumer() {
                @Override
                public final void accept(Object obj) {
                    rk.this.a((LinearLayout) obj);
                }
            }));
            return true;
        }
        if ("ghost_mode".equals(stringExtra)) {
            final yl ylVar = new yl(this, this.d);
            setContentView(new ag(this, this.d, this.b, this.c, new Consumer() {
                @Override
                public final void accept(Object obj) {
                    t5.this.a((FrameLayout) obj);
                }
            }).a(k7.a("ghost_mode"), new Consumer() {
                @Override
                public final void accept(Object obj) {
                    yl.this.a((LinearLayout) obj);
                }
            }));
            return true;
        }
        if ("deleted_messages".equals(stringExtra)) {
            final jl jlVar = new jl(this, this.d);
            setContentView(new ag(this, this.d, this.b, this.c, new Consumer() {
                @Override
                public final void accept(Object obj) {
                    t5.this.a((FrameLayout) obj);
                }
            }).a(k7.a("deleted_messages"), new Consumer() {
                @Override
                public final void accept(Object obj) {
                    jl.this.a((LinearLayout) obj);
                }
            }));
            return true;
        }
        if ("anti_burnout".equals(stringExtra)) {
            final p pVar = new p(this, this.d);
            setContentView(new ag(this, this.d, this.b, this.c, new Consumer() {
                @Override
                public final void accept(Object obj) {
                    t5.this.a((FrameLayout) obj);
                }
            }).a(k7.a("anti_burnout"), new Consumer() {
                @Override
                public final void accept(Object obj) {
                    p.this.a((LinearLayout) obj);
                }
            }));
            return true;
        }
        this.i = new u5(this, this.d);
        ag agVar2 = new ag(this, this.d, this.b, this.c, new Consumer() {
            @Override
            public final void accept(Object obj) {
                t5.this.a((FrameLayout) obj);
            }
        });
        String a = k7.a("settings_feed");
        final u5 u5Var = this.i;
        Objects.requireNonNull(u5Var);
        setContentView(agVar2.a(a, new Consumer() {
            @Override
            public final void accept(Object obj) {
                u5.this.a((LinearLayout) obj);
            }
        }));
        return true;
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        Runnable runnable;
        super.onActivityResult(i, i2, intent);
        u5 u5Var = this.i;
        if (u5Var == null || i != 1004) {
            return;
        }
        u5Var.g();
        if (i2 != -1 || (runnable = u5Var.b.c) == null) {
            return;
        }
        runnable.run();
    }
}
