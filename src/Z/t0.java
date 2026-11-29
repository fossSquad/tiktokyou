package Z;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class t0 extends ContextWrapper {
    public final s0 a;

    public t0(Context context) {
        super(context);
        Resources resources = context.getResources();
        this.a = new s0(resources);
    }

    @Override
    public final Resources getResources() {
        return this.a;
    }
}
