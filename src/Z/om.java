package Z;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class om {
    public final Activity a;
    public final WeakReference b;
    public final ym c;
    public final sm d;

    public om(Activity activity, WeakReference weakReference, ym ymVar, sm smVar) {
        this.a = activity;
        this.b = weakReference;
        this.c = ymVar;
        this.d = smVar;
    }

    public final void a(AtomicBoolean atomicBoolean) {
        if (!atomicBoolean.get()) {
            rm rmVar = rm.a;
            Activity activity = this.a;
            rmVar.getClass();
            if (rm.a(activity)) {
                xm.a.getClass();
                Object invoke;
                try {
                    invoke = ((Method) xm.g.getValue()).invoke(null, null);
                } catch (ReflectiveOperationException e) {
                    throw SneakyThrow.sneakyThrow(e);
                }
                if (!Intrinsics.areEqual(invoke != null ? xm.b(invoke) : null, this.d.a)) {
                    throw new mm();
                }
                return;
            }
        }
        throw new CancellationException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof om)) {
            return false;
        }
        om omVar = (om) obj;
        return Intrinsics.areEqual(this.a, omVar.a) && Intrinsics.areEqual(this.b, omVar.b) && this.c == omVar.c && Intrinsics.areEqual(this.d, omVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Session(activity=" + this.a + ", pager=" + this.b + ", section=" + this.c + ", account=" + this.d + ")";
    }
}
