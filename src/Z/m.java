package Z;

import android.app.Activity;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

public final class m {
    public final WeakReference a;
    public final WeakReference d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean i;
    public boolean j;
    public long k;
    public long l;
    public k m;
    public WeakReference h = new WeakReference(null);
    public final ArrayList b = new ArrayList(12);
    public final WeakHashMap c = new WeakHashMap();
    public boolean n = false;

    public m(ViewGroup viewGroup, Activity activity) {
        this.a = new WeakReference(viewGroup);
        this.d = new WeakReference(activity);
    }
}
