package Z;

import android.text.Spanned;
import android.widget.TextView;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class oe implements Runnable {
    public final  TextView a;

    public oe(TextView textView) {
        this.a = textView;
    }

    @Override
    public final void run() {
        if (re.c()) {
            CharSequence text = this.a.getText();
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                if (((qe[]) spanned.getSpans(0, spanned.length(), qe.class)).length > 0) {
                    this.a.invalidate();
                    this.a.postDelayed(this, 40L);
                    return;
                }
            }
        }
        re.b.remove(this.a);
    }
}
