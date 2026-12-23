package Z;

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
