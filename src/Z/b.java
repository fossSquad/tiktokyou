package Z;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class b implements Runnable {
    public final  m a;
    public final  long b;

    public b(m mVar, long j) {
        this.a = mVar;
        this.b = j;
    }

    @Override
    public final void run() {
        if (n.b()) {
            m mVar = this.a;
            if (mVar.e && mVar.k == this.b) {
                mVar.e = false;
                n.a(mVar, true);
            }
        }
    }
}
