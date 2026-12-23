package Z;

public final class kn implements Runnable {
    public final  ln a;

    public kn(ln lnVar) {
        this.a = lnVar;
    }

    @Override
    public final void run() {
        ln view = this.a;
        if (!view.i) {
            return;
        }
        if (!view.getGlobalVisibleRect(view.b)) {
            this.a.postDelayed(this, 400L);
            return;
        }
        ln target = this.a;
        target.t++;
        boolean animating = target.l >= 0;
        if (!animating) {
            for (int i = 0; i < 3; i++) {
                if (target.o[i] >= 0) {
                    animating = true;
                    break;
                }
            }
        }
        if (animating || this.a.t % this.a.s == 0) {
            this.a.invalidate();
        }
        this.a.postOnAnimation(this);
    }
}
