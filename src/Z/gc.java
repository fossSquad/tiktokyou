package Z;

import android.app.Dialog;
import android.view.View;
import com.windukk.mod.hooks.EdgeSpeedupHooks;

public final class gc implements View.OnAttachStateChangeListener {
    public final  Dialog a;
    public final  int b;
    public final  float c;
    public final  int d;

    public gc(Dialog dialog, int i, int i2, float f) {
        this.a = dialog;
        this.b = i;
        this.d = i2;
        this.c = f;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        EdgeSpeedupHooks.a(this.a.getWindow(), this.b, this.d, this.c);
        view.requestApplyInsets();
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
    }
}
