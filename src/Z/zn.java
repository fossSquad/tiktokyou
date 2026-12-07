package Z;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import ni.shikatu.kotlin.jvm.internal.Ref;
import ni.shikatu.kotlin.ranges.RangesKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class zn implements Application.ActivityLifecycleCallbacks {
    public final  Ref.IntRef a;
    public final  Handler b;
    public final  Runnable c;
    public final  Ref.BooleanRef d;
    public final  boolean e;

    public zn(Ref.IntRef intRef, Handler handler, Runnable runnable, Ref.BooleanRef booleanRef, boolean z) {
        this.a = intRef;
        this.b = handler;
        this.c = runnable;
        this.d = booleanRef;
        this.e = z;
    }

    @Override
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override
    public final void onActivityPaused(Activity activity) {
    }

    @Override
    public final void onActivityResumed(Activity activity) {
    }

    @Override
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override
    public final void onActivityStarted(Activity activity) {
        this.a.element++;
        this.b.removeCallbacks(this.c);
        Ref.BooleanRef booleanRef = this.d;
        if (booleanRef.element) {
            return;
        }
        booleanRef.element = true;
        cn.a(this.e);
        ao.a.d();
    }

    @Override
    public final void onActivityStopped(Activity activity) {
        Ref.IntRef intRef = this.a;
        intRef.element = RangesKt.coerceAtLeast(intRef.element - 1, 0);
        if (this.a.element == 0) {
            this.b.postDelayed(this.c, 700L);
        }
    }
}
