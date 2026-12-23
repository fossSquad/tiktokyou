package Z;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import com.windukk.mod.hooks.DmFeedHooks;
import com.windukk.stable.RemoteConfig;
import ni.shikatu.kotlin.jvm.internal.Ref;
import ni.shikatu.kotlin.ranges.RangesKt;

public final class js implements Application.ActivityLifecycleCallbacks {
    public final  Ref.IntRef a;
    public final  Handler b;
    public final  Runnable c;
    public final  Ref.BooleanRef d;
    public final  Ref.BooleanRef e;
    public final  boolean f;
    public final  Runnable g;

    public js(Ref.IntRef intRef, Handler handler, Runnable runnable, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, boolean z, Runnable runnable2) {
        this.a = intRef;
        this.b = handler;
        this.c = runnable;
        this.d = booleanRef;
        this.e = booleanRef2;
        this.f = z;
        this.g = runnable2;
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
        this.b.removeCallbacks(this.g);
        this.b.post(this.g);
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
        if (this.e.element && RemoteConfig.isFeatureEnabled("dm_feed")) {
            this.e.element = false;
            DmFeedHooks.a.getClass();
            DmFeedHooks.h();
        }
        cn.a(this.f);
        ao.a.d();
    }

    @Override
    public final void onActivityStopped(Activity activity) {
        this.a.element = RangesKt.coerceAtLeast(r4.element - 1, 0);
        if (this.a.element == 0) {
            this.b.postDelayed(this.c, 700L);
        }
    }
}
