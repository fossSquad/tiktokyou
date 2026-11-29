package Z;

import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class uf extends LinearLayout {
    public final  wf b;

    public uf(wf wfVar, sf sfVar) {
        super(sfVar);
        this.b = wfVar;
    }

    @Override
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        view.setMinimumHeight(this.b.b.a(52.0f));
    }
}
