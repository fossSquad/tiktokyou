package Z;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class yk implements Runnable {
    public final  al a;

    public yk(al alVar) {
        this.a = alVar;
    }

    @Override
    public final void run() {
        al alVar = this.a;
        alVar.a(alVar.Q == 0 ? 1 : 0);
        this.a.i.postDelayed(this, 6320L);
    }
}
