package Z;

import android.content.Intent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.Objects;
import java.util.function.Consumer;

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
                x.this.a((LinearLayout) obj);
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
