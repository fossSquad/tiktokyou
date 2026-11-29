package Z;

import android.content.Context;
import android.os.Handler;
import com.windukk.mod.Main;
import java.util.concurrent.atomic.AtomicBoolean;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class a0 implements Runnable {
    @Override
    public final void run() {
        Object obj;
        boolean z;
        try {
            try {
                Result.Companion companion = Result.Companion;
                obj = ResultCompat.constructor(Main.getApplicationContext());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            if (ResultCompat.isFailure(obj)) {
                obj = null;
            }
            Context context = (Context) obj;
            if (context == null) {
                if (z) {
                    return;
                } else {
                    return;
                }
            }
            b0.a.getClass();
            if (ac.b == null) {
                Context applicationContext = context.getApplicationContext();
                ac.a(applicationContext);
            }
            ac.a.getClass();
            if (!ac.e().t) {
                b0.a(context);
                AtomicBoolean atomicBoolean = b0.c;
                atomicBoolean.set(false);
                Handler handler = b0.b;
                handler.removeCallbacks(b0.g);
                if (atomicBoolean.get()) {
                    handler.postDelayed(this, 300000L);
                    return;
                }
                return;
            }
            b0.a(context, "heartbeat");
            b0.b(context);
            if (b0.c.get()) {
                b0.b.postDelayed(this, 300000L);
            }
        } catch (Throwable th2) {
            try {
                g7.a(6, g7.a("Heartbeat failed", new Object[0]), th2);
                if (b0.c.get()) {
                    b0.b.postDelayed(this, 300000L);
                }
            } finally {
                if (b0.c.get()) {
                    b0.b.postDelayed(this, 300000L);
                }
            }
        }
    }
}
