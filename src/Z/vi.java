package Z;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class vi implements Application.ActivityLifecycleCallbacks {
    @Override
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override
    public final void onActivityPaused(Activity activity) {
        ImageView imageView;
        WeakReference weakReference = wi.b;
        if (((weakReference == null || (imageView = (ImageView) weakReference.get()) == null) ? null : imageView.getContext()) == activity) {
            pj pjVar = pj.a;
            pj.o();
            wi.d();
        }
    }

    @Override
    public final void onActivityResumed(Activity activity) {
        if (pj.f) {
            wi.f(activity);
        }
    }

    @Override
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override
    public final void onActivityStarted(Activity activity) {
    }

    @Override
    public final void onActivityStopped(Activity activity) {
    }
}
