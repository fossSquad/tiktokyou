package Z;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import com.bytedance.ies.foundation.activity.BaseActivity;
import java.util.function.Consumer;
import java.util.function.Supplier;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public class sf extends BaseActivity {
    public static boolean j;
    public boolean a;
    public int b;
    public int c;
    public hi d;
    public tf e;
    public wf f;
    public FrameLayout g;
    public boolean h;

    public boolean a() {
        return false;
    }

    public final  FrameLayout b() {
        return this.g;
    }

    public final void c() {
        tf tfVar;
        j = true;
        if (this.f == null || (tfVar = this.e) == null) {
            return;
        }
        tfVar.b();
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        wf wfVar = this.f;
        if (wfVar != null) {
            wfVar.a(i, i2, intent);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ac.a((Context) this);
        this.a = hi.a((Context) this);
        this.b = hi.c(this);
        this.c = hi.b((Context) this);
        hi hiVar = new hi(this, this.a, new Runnable() {
            @Override
            public final void run() {
                sf.this.c();
            }
        });
        this.d = hiVar;
        this.e = new tf(this, hiVar, this.c, new Supplier() {
            @Override
            public final Object get() {
                return sf.this.b();
            }
        });
        hi.a((Activity) this, this.a);
        if (a()) {
            return;
        }
        wf wfVar = new wf(this, this.d, this.b, this.c, Math.max((int) (getResources().getDisplayMetrics().heightPixels * 0.34f), this.d.a(248.0f) + this.b), new Consumer() {
            @Override
            public final void accept(Object obj) {
                sf.this.a((FrameLayout) obj);
            }
        });
        this.f = wfVar;
        setContentView(wfVar.a());
    }

    public void onResume() {
        tf tfVar;
        super.onResume();
        if (j && ((this.h || this.f != null) && (tfVar = this.e) != null)) {
            tfVar.b();
        }
        this.h = true;
    }

    public final void a(FrameLayout frameLayout) {
        this.g = frameLayout;
    }
}
