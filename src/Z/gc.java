package Z;

import android.app.Dialog;
import android.view.View;
import com.windukk.mod.hooks.EdgeSpeedupHooks;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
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
