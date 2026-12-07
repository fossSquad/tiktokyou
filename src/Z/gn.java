package Z;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.windukk.mod.Main;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import ni.shikatu.kotlin.Lazy;
import ni.shikatu.kotlin.LazyKt;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class gn extends FrameLayout {
    public static final Lazy c = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return gn.j();
        }
    });
    public static final Lazy d = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return gn.g();
        }
    });
    public static final Lazy e = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return gn.c();
        }
    });
    public static final Lazy f = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return gn.h();
        }
    });
    public static final Lazy g = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return gn.d();
        }
    });
    public static final Lazy h = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return gn.b();
        }
    });
    public static final Lazy i = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return gn.f();
        }
    });
    public static final Lazy j = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return gn.a();
        }
    });
    public static final Lazy k = LazyKt.lazy(new Function0() {
        public final Object invoke() {
            return gn.i();
        }
    });
    public View a;
    public UrlModel b;

    public gn(fc fcVar) {
        super(fcVar.a);
        Object obj;
        Activity activity = fcVar.a;
        try {
            Result.Companion companion = Result.Companion;
            Object newInstance = ((Constructor) c.getValue()).newInstance(activity);
            View view = (View) newInstance;
            ((Method) d.getValue()).invoke(view, e.getValue());
            view.setFocusable(false);
            view.setClickable(false);
            obj = ResultCompat.constructor(view);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Could not create profile cover view", new Object[0]), th2);
        }
        this.a = (View) (ResultCompat.isFailure(obj) ? null : obj);
        setImportantForAccessibility(4);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TL_BR;
        boolean z = fcVar.d;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{z ? -13290177 : -3552299, z ? -15198178 : -6446415});
        gradientDrawable.setCornerRadius(Main.dp(12.0f));
        setBackground(gradientDrawable);
        setClipToOutline(true);
        addView(fcVar.a(fcVar.d ? -4737088 : -1, "photo"), new FrameLayout.LayoutParams(Main.dp(26.0f), Main.dp(26.0f), 17));
        View view2 = this.a;
        if (view2 != null) {
            addView(view2, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public static final Method a() {
        v9 v9Var = com.windukk.mod.e0.i;
        try {
            return v9Var.a(Class.forName(v9Var.a.b), com.windukk.mod.e0.h.a());
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static final Method b() {
        v9 v9Var = com.windukk.mod.e0.g;
        try {
            return v9Var.a(Class.forName(v9Var.a.b), Object.class);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static final Object c() {
        e9 e9Var = com.windukk.mod.e0.b;
        try {
            return e9Var.a(Class.forName(e9Var.a.b)).get(null);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static final Method d() {
        v9 v9Var = com.windukk.mod.e0.f;
        try {
            return v9Var.a(Class.forName(v9Var.a.b), UrlModel.class);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static final Method f() {
        v9 v9Var = com.windukk.mod.e0.j;
        try {
            return v9Var.a(Class.forName(v9Var.a.b), int[].class);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static final Method g() {
        v9 v9Var = com.windukk.mod.e0.c;
        try {
            return v9Var.a(Class.forName(v9Var.a.b), com.windukk.mod.e0.a.a());
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static final Method h() {
        v9 v9Var = com.windukk.mod.e0.e;
        try {
            return v9Var.a(Class.forName(v9Var.a.b), com.windukk.mod.e0.d.a());
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static final Method i() {
        v9 v9Var = com.windukk.mod.e0.k;
        try {
            return v9Var.a(Class.forName(v9Var.a.b), new Class[0]);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public static final Constructor j() {
        w7 w7Var = com.windukk.mod.e0.a;
        try {
            return Class.forName("com.bytedance.lighten.loader.SmartImageView").getConstructor(Context.class);
        } catch (ReflectiveOperationException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
    }

    public final void e() {
        Object obj;
        View view = this.a;
        if (view == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            ((Method) f.getValue()).invoke(view, new Object[]{null});
            UrlModel urlModel = this.b;
            if (urlModel == null || getWidth() <= 0 || getHeight() <= 0) {
                return;
            }
            Object invoke = ((Method) h.getValue()).invoke(null, ((Method) g.getValue()).invoke(null, urlModel));
            ((Method) i.getValue()).invoke(invoke, new int[]{getWidth(), getHeight()});
            ((Method) j.getValue()).invoke(invoke, view);
            obj = ResultCompat.constructor(((Method) k.getValue()).invoke(invoke, (Object[]) null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Could not load profile cover", new Object[0]), th2);
            view.setVisibility(4);
            this.a = null;
        }
    }

    @Override
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        e();
    }
}
