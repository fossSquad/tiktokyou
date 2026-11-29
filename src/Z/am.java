package Z;

import android.text.Editable;
import android.text.TextWatcher;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class am implements TextWatcher {
    public boolean a;

    @Override
    public final void afterTextChanged(Editable editable) {
        if (this.a || !bm.a((CharSequence) editable)) {
            return;
        }
        this.a = true;
        try {
            bm.a(editable);
        } catch (Throwable th) {
            try {
                String decrypt = "Mention badge strip failed";
                Object obj = g7.a;
                g7.a(6, String.valueOf(decrypt), th);
            } finally {
                this.a = false;
            }
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
