package Z;

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class qk implements TextWatcher {
    public final  rk a;

    public qk(rk rkVar) {
        this.a = rkVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z = editable.toString().trim().length() > 0;
        this.a.g.setVisibility(z ? 0 : 8);
        if (z) {
            return;
        }
        rk rkVar = this.a;
        if (rkVar.k != null) {
            rkVar.k = null;
            rkVar.c();
            this.a.b();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
