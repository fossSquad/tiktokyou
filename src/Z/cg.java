package Z;

import android.widget.TextView;
import ni.shikatu.kotlin.jvm.internal.Ref;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class cg implements Runnable {
    public final  fc a;
    public final  Ref.IntRef b;
    public final  TextView c;

    public cg(fc fcVar, Ref.IntRef intRef, TextView textView) {
        this.a = fcVar;
        this.b = intRef;
        this.c = textView;
    }

    @Override
    public final void run() {
        Ref.IntRef intRef;
        int i;
        if (this.a.b.isShowing() && (i = (intRef = this.b).element) > 0) {
            intRef.element = i - 1;
            dg.a(intRef, this.c);
            if (this.b.element > 0) {
                dg.b.postDelayed(this, 1000L);
            }
        }
    }
}
