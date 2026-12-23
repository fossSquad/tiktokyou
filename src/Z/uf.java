package Z;

import android.view.View;
import android.widget.LinearLayout;

public final class uf extends LinearLayout {
    public final  wf b;

    public uf(wf wfVar, sf sfVar) {
        super(sfVar);
        this.b = wfVar;
    }

    @Override
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        view.setMinimumHeight(hi.a(this.b.b.a, 52.0f));
    }
}
