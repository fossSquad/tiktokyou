package Z;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.windukk.mod.Main;
import com.windukk.stable.RemoteConfig;
import java.util.LinkedHashSet;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public abstract class qs {
    public static final pp a = new pp(new ps(RemoteConfig.INSTANCE));
    public static final LinkedHashSet b = new LinkedHashSet();
    public static boolean c;

    public static void a() {

        throw new UnsupportedOperationException("Method not decompiled: Z.qs.a():void");
    }

    public static final void b(Activity activity, sp spVar, rp rpVar, SharedPreferences sharedPreferences, Bitmap bitmap) {
        c = false;
        Activity activity2 = (Activity) f3.f.get();
        if (activity2 != null) {
            activity = activity2;
        }
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        a(activity, spVar, rpVar, sharedPreferences, bitmap);
    }

    public static void a(Activity activity, final sp spVar, final rp rpVar, final SharedPreferences sharedPreferences, Bitmap bitmap) {
        TextView a2;
        String str;
        if (c) {
            return;
        }
        LinkedHashSet linkedHashSet = b;
        if (linkedHashSet.contains(rpVar.a)) {
            return;
        }
        final gt gtVar = null;
        if (Intrinsics.areEqual(sharedPreferences.getString("dismissed", null), rpVar.a)) {
            return;
        }
        final Context a3 = Main.getApplicationContext();
        final Runnable runnable = new Runnable() {
            @Override
            public final void run() {
                qs.a(sharedPreferences, rpVar);
            }
        };
        final fc a4 = new fc(activity).b(rpVar.b).a((CharSequence) rpVar.c);
        if (bitmap != null) {
            if (a4.p == null) {
                ImageView imageView = new ImageView(a4.a);
                a4.p = imageView;
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(Main.dp(86.0f), Main.dp(86.0f));
                layoutParams.topMargin = Main.dp(24.0f);
                a4.o.addView(a4.p, 0, layoutParams);
            }
            a4.p.setImageBitmap(bitmap);
            a4.o.setVisibility(0);
            a4.d();
        }
        String a5 = k7.a("ui_hide_close");
        Runnable runnable2 = new Runnable() {
            @Override
            public final void run() {
                qs.a(fc.this, runnable);
            }
        };
        if (rpVar.e != null && (str = rpVar.d) != null) {
            a4.a(str, new Runnable() {
                @Override
                public final void run() {
                    qs.a(fc.this, runnable, a3, rpVar);
                }
            });
            a2 = a4.c(a5, runnable2);
        } else {
            a2 = a4.a(a5, runnable2);
        }
        if (rpVar.g > 0) {
            a4.v = false;
            a4.b.setCancelable(false);
            fc.a((View) a2, false);
            gtVar = new gt(a2, a5, a4, rpVar.g * 1000);
        }
        a4.x = new Runnable() {
            @Override
            public final void run() {
                qs.a(gt.this, spVar);
            }
        };
        if (a4.g()) {
            if (gtVar != null) {
                gtVar.start();
            }
            c = true;
            linkedHashSet.add(rpVar.a);
        }
    }

    public static final void a(SharedPreferences sharedPreferences, rp rpVar) {
        sharedPreferences.edit().putString("dismissed", rpVar.a).apply();
    }

    public static final void a(Context context, rp rpVar) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(rpVar.e)).addFlags(268435456));
            obj = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Cannot open notice", new Object[0]), th2);
        }
    }

    public static final void a(Runnable runnable, Context context, rp rpVar) {
        runnable.run();
        a(context, rpVar);
    }

    public static final void a(gt gtVar, sp spVar) {
        if (gtVar != null) {
            gtVar.cancel();
        }
        c = false;
        if (spVar != a.a() || spVar.d > RemoteConfig.dynamicVersion()) {
            a();
        }
    }

    public static final void a(fc fcVar, Runnable runnable) {
        if (fcVar.v) {
            fcVar.c(runnable);
        }
    }

    public static final void a(fc fcVar, final Runnable runnable, final Context context, final rp rpVar) {
        if (fcVar.v) {
            fcVar.c(new Runnable() {
                @Override
                public final void run() {
                    qs.a(runnable, context, rpVar);
                }
            });
        } else {
            a(context, rpVar);
        }
    }

    public static final void a(java.lang.String r10, final android.app.Activity r11, final Z.sp r12, final Z.rp r13, final android.content.SharedPreferences r14) {

        throw new UnsupportedOperationException("Method not decompiled: Z.qs.a(java.lang.String, android.app.Activity, Z.sp, Z.rp, android.content.SharedPreferences):void");
    }
}
