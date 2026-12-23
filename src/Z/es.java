package Z;

import android.view.View;
import com.windukk.stable.RemoteConfig;
import ni.shikatu.kotlin.jvm.functions.Function1;

public final class es implements View.OnAttachStateChangeListener {
    public final  Function1 a;

    public es(Function1 function1) {
        this.a = function1;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        gs.a.add(this.a);
        Function1 function1 = this.a;
        rs rsVar = ss.c;
        ds dsVar = new ds(RemoteConfig.INSTANCE);
        rsVar.getClass();
        function1.invoke(rs.a(dsVar));
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        gs.a.remove(this.a);
    }
}
