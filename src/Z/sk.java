package Z;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import java.util.function.Supplier;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class sk implements View.OnTouchListener {
    public final Supplier a;
    public final Runnable b = new Runnable() {
        @Override
        public final void run() {
            sk.this.a();
        }
    };
    public View c;
    public float d;
    public float e;
    public boolean f;

    public sk(View view, Supplier supplier) {
        this.a = supplier;
        this.c = view;
    }

    public final void a() {
        Activity activity;
        View view = this.c;
        if (view == null || !view.isAttachedToWindow()) {
            return;
        }
        this.f = true;
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activity = null;
                break;
            } else {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        try {
            if (activity != null) {
                activity.dispatchTouchEvent(obtain);
            } else {
                view.getRootView().dispatchTouchEvent(obtain);
            }
            obtain.recycle();
            uk.a((String) this.a.get(), view);
        } catch (Throwable th) {
            obtain.recycle();
            throw th;
        }
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.f = false;
                if (ac.a() != null && ac.e().d) {
                    this.c = view;
                    this.d = motionEvent.getRawX();
                    this.e = motionEvent.getRawY();
                    ViewParent parent = view.getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                    view.postDelayed(this.b, (long) (ViewConfiguration.getLongPressTimeout() * 0.7f));
                }
                return false;
            case 1:
            case 3:
                view.removeCallbacks(this.b);
                boolean z = this.f;
                this.f = false;
                return z;
            case 2:
                float scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
                if (Math.abs(motionEvent.getRawX() - this.d) > scaledTouchSlop || Math.abs(motionEvent.getRawY() - this.e) > scaledTouchSlop) {
                    view.removeCallbacks(this.b);
                }
                return this.f;
            default:
                return this.f;
        }
    }
}
