package Z;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class y6 implements Runnable {
    public final  z6 a;

    public y6(z6 z6Var) {
        this.a = z6Var;
    }

    @Override
    public final void run() {
        z6 z6Var = this.a;
        if (z6Var.i) {
            z6Var.invalidate();
            this.a.postOnAnimation(this);
        }
    }
}
