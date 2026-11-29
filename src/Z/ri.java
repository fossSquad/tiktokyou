package Z;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class ri extends ViewOutlineProvider {
    public final  LinearLayout a;
    public final  int b;
    public final  int c;

    public ri(LinearLayout linearLayout, int i, int i2) {
        this.a = linearLayout;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        int i = ((FrameLayout.LayoutParams) this.a.getLayoutParams()).topMargin;
        int i2 = this.b;
        int i3 = this.c;
        outline.setRoundRect(0, i, i2, i + i3, i3 / 2.0f);
    }
}
