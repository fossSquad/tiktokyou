package Z;

import android.view.ScaleGestureDetector;

public final class ko extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final  pn a;
    public final  lo b;

    public ko(lo loVar, pn pnVar) {
        this.b = loVar;
        this.a = pnVar;
    }

    @Override
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        lo loVar = this.b;
        loVar.L = scaleGestureDetector.getScaleFactor() * loVar.L;
        lo loVar2 = this.b;
        float f = loVar2.L;
        if (f >= 1.35f) {
            loVar2.L = 1.0f;
            this.a.a.d(1);
        } else if (f <= 0.72f) {
            loVar2.L = 1.0f;
            this.a.a.d(-1);
        }
        return true;
    }

    @Override
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        this.b.L = 1.0f;
        return true;
    }
}
