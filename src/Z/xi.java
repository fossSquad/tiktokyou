package Z;

import android.os.Handler;
import android.widget.TextView;
import java.util.Arrays;
import ni.shikatu.kotlin.jvm.internal.Ref;
import ni.shikatu.kotlin.jvm.internal.StringCompanionObject;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class xi implements Runnable {
    public final  Ref.IntRef a;
    public final  TextView b;
    public final  String c;
    public final  fc d;
    public final  String e;
    public final  Handler f;

    public xi(Ref.IntRef intRef, TextView textView, String str, fc fcVar, String str2, Handler handler) {
        this.a = intRef;
        this.b = textView;
        this.c = str;
        this.d = fcVar;
        this.e = str2;
        this.f = handler;
    }

    @Override
    public final void run() {
        int i = this.a.element;
        if (i <= 0) {
            this.b.setText(this.c);
            this.b.setEnabled(true);
            this.b.animate().alpha(1.0f).setDuration(200L).start();
            fc fcVar = this.d;
            fcVar.v = true;
            fcVar.b.setCancelable(true);
            return;
        }
        TextView textView = this.b;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        textView.setText(String.format(this.e, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1)));
        TextView textView2 = this.b;
        textView2.setEnabled(false);
        textView2.setAlpha(0.5f);
        Ref.IntRef intRef = this.a;
        intRef.element--;
        this.f.postDelayed(this, 1000L);
    }
}
