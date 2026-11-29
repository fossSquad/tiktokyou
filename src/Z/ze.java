package Z;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class ze implements TextWatcher {
    public final  EditText a;
    public final  af b;

    public ze(af afVar, EditText editText) {
        this.b = afVar;
        this.a = editText;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        af afVar = this.b;
        if (afVar.p) {
            return;
        }
        afVar.a(editable != null ? editable.toString() : "", this.a);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
