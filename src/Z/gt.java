package Z;

import android.os.CountDownTimer;
import android.view.View;
import android.widget.TextView;

public final class gt extends CountDownTimer {
    public final  TextView a;
    public final  String b;
    public final  fc c;

    public gt(TextView textView, String str, fc fcVar, long j) {
        super(j, 1000L);
        this.a = textView;
        this.b = str;
        this.c = fcVar;
    }

    @Override
    public final void onFinish() {
        this.a.setText(this.b);
        fc.a((View) this.a, true);
        fc fcVar = this.c;
        fcVar.v = true;
        fcVar.b.setCancelable(true);
    }

    @Override
    public final void onTick(long j) {
        this.a.setText(this.b + " (" + ((j + 999) / 1000) + ")");
    }
}
