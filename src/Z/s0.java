package Z;

import android.content.res.Resources;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class s0 extends Resources {
    public final Resources a;

    public s0(Resources resources) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.a = resources;
    }

    @Override
    public final String getString(int i) {
        try {
            return this.a.getString(i);
        } catch (Resources.NotFoundException e) {
            g7.a(6, g7.a("Missing string resource 0x%s", new Object[]{Integer.toHexString(i)}), null);
            return "";
        }
    }

    @Override
    public final CharSequence getText(int i) {
        try {
            return this.a.getText(i);
        } catch (Resources.NotFoundException e) {
            g7.a(6, g7.a("Missing text resource 0x%s", new Object[]{Integer.toHexString(i)}), null);
            return "";
        }
    }

    @Override
    public final CharSequence getText(int i, CharSequence charSequence) {
        try {
            CharSequence text = this.a.getText(i, charSequence);
            return text == null ? charSequence == null ? "" : charSequence : text;
        } catch (Resources.NotFoundException e) {
            return charSequence == null ? "" : charSequence;
        }
    }
}
