package Z;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.windukk.mod.Main;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.jvm.internal.Ref;
import ni.shikatu.kotlin.jvm.internal.StringCompanionObject;

public final class dg {
    public static final dg a = new dg();
    public static final Handler b = new Handler(Looper.getMainLooper());
    public static final AtomicBoolean c = new AtomicBoolean(false);

    public static void a(final int i) {
        b.postDelayed(new Runnable() {
            @Override
            public final void run() {
                dg.b(i);
            }
        }, i == 0 ? 1500L : 1000L);
    }

    public static final void b(int i) {
        ac.a.getClass();
        if (ac.e().H) {
            return;
        }
        Activity activity = (Activity) f3.f.get();
        dg dgVar = a;
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            dgVar.a(activity);
        } else if (i < 20) {
            a(i + 1);
        }
    }

    public static final void c(dg dgVar, Activity activity) {
        dgVar.getClass();
        try {
            Result.Companion companion = Result.Companion;
            activity.finishAffinity();
            ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Process.killProcess(Process.myPid());
    }

    public final void a(final Activity activity) {
        Object obj;
        final fc a2;
        final cg cgVar;
        ac.a.getClass();
        if (!ac.e().H && c.compareAndSet(false, true)) {
            try {
                Result.Companion companion = Result.Companion;
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = true;
                final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                final Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = 4;
                fc fcVar = new fc(activity);
                String decrypt = "ic_startup_logo";
                if (fcVar.p == null) {
                    ImageView imageView = new ImageView(fcVar.a);
                    fcVar.p = imageView;
                    imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(Main.dp(86.0f), Main.dp(86.0f));
                    layoutParams.topMargin = Main.dp(24.0f);
                    fcVar.o.addView(fcVar.p, 0, layoutParams);
                }
                fcVar.p.setImageDrawable(fcVar.a(decrypt));
                fcVar.o.setVisibility(0);
                fcVar.d();
                a2 = fcVar.b(k7.a("startup_title", "TikTok You")).a((CharSequence) k7.a("startup_subtitle", "Прежде чем продолжить"));
                a2.v = false;
                a2.b.setCancelable(false);
                LinearLayout a3 = a2.a(12);
                LinearLayout a4 = a2.a(4);
                a4.addView(a2.a("ic_startup_faq", k7.a("startup_faq", "Ознакомьтесь с нашим FAQ"), null, a2.i(), new Runnable() {
                    @Override
                    public final void run() {
                        dg.a(dg.this, activity);
                    }
                }));
                a4.addView(a2.a("ic_startup_legal", k7.a("privacy_information", "Правовая информация"), null, a2.i(), new Runnable() {
                    @Override
                    public final void run() {
                        dg.b(dg.this, activity);
                    }
                }));
                a3.addView(a4);
                LinearLayout a5 = a2.a(4);
                final ImageView a6 = a2.a(booleanRef.element);
                final ImageView a7 = a2.a(booleanRef2.element);
                a5.addView(a2.a("ic_download", k7.a("startup_auto_updates", "Автоматические обновления"), k7.a("startup_auto_updates_desc", "Получать и устанавливать их"), a6, new Runnable() {
                    @Override
                    public final void run() {
                        dg.a(booleanRef, a2, a6);
                    }
                }));
                a5.addView(a2.a("ic_startup_stats", k7.a("startup_statistics", "Делиться анонимной статистикой"), k7.a("startup_statistics_desc", "Время загрузки и результаты проверок, без идентификаторов"), a7, new Runnable() {
                    @Override
                    public final void run() {
                        dg.b(booleanRef2, a2, a7);
                    }
                }));
                a3.addView(a5);
                a2.a().addView(a2.a((View) a3, 0.45f));
                TextView a8 = a2.a("", new Runnable() {
                    @Override
                    public final void run() {
                        dg.a(intRef, this, booleanRef, booleanRef2, a2);
                    }
                });
                a2.c(k7.a("startup_close", "Закрыть приложение"), new Runnable() {
                    @Override
                    public final void run() {
                        dg.c(dg.this, activity);
                    }
                });
                a(intRef, a8);
                cgVar = new cg(a2, intRef, a8);
                a2.b.setCanceledOnTouchOutside(false);
                a2.b.setOnKeyListener(new DialogInterface.OnKeyListener() {
                    @Override
                    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                        return dg.a(dialogInterface, i, keyEvent);
                    }
                });
                a2.x = new Runnable() {
                    @Override
                    public final void run() {
                        dg.a(cg.this);
                    }
                };
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            if (a2.g()) {
                b.postDelayed(cgVar, 1000L);
                g7.a(4, g7.a("Shown", new Object[0]), null);
                obj = ResultCompat.constructor(Boolean.TRUE);
                Throwable th2 = ResultCompat.exceptionOrNull(obj);
                if (th2 != null) {
                    c.set(false);
                    g7.a(6, g7.a("Show failed", new Object[0]), th2);
                }
                Boolean bool = Boolean.FALSE;
                if (ResultCompat.isFailure(obj)) {
                    obj = bool;
                }
                ((Boolean) obj).getClass();
                return;
            }
            throw new IllegalStateException("sheet not shown".toString());
        }
    }

    public static final void b(Ref.BooleanRef booleanRef, fc fcVar, ImageView imageView) {
        boolean z = !booleanRef.element;
        booleanRef.element = z;
        fcVar.a(imageView, z);
    }

    public static final void b(dg dgVar, Activity activity) {
        String a2 = qs.a.a().a("legal", "https://ttyou.app/legal.html");
        dgVar.getClass();
        a(activity, a2);
    }

    public static final void a(Ref.BooleanRef booleanRef, fc fcVar, ImageView imageView) {
        boolean z = !booleanRef.element;
        booleanRef.element = z;
        fcVar.a(imageView, z);
    }

    public static final void a(Ref.IntRef intRef, dg dgVar, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, fc fcVar) {
        if (intRef.element > 0) {
            return;
        }
        boolean z = booleanRef.element;
        boolean z2 = booleanRef2.element;
        dgVar.getClass();
        ac.a.getClass();
        ac.e().e(z);
        ac.e().m(z2);
        ac.e().b();
        fcVar.c(new Runnable() {
            @Override
            public final void run() {
                dg.a();
            }
        });
    }

    public static final void a() {
        dd.a();
        qs.a();
    }

    public static final void a(Ref.IntRef intRef, TextView textView) {
        if (intRef.element > 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.getDefault(), k7.a("startup_accept_countdown", "Принять через %d..."), Arrays.copyOf(new Object[]{Integer.valueOf(intRef.element)}, 1));
            textView.setText(format);
            fc.a((View) textView, false);
            return;
        }
        textView.setText(k7.a("startup_accept", "Принимаю"));
        fc.a((View) textView, true);
    }

    public static final boolean a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == 4) {
            return keyEvent.getAction() == 0 || keyEvent.getAction() == 1;
        }
        return false;
    }

    public static final void a(cg cgVar) {
        b.removeCallbacks(cgVar);
        c.set(false);
    }

    public static final void a(dg dgVar, Activity activity) {
        String a2 = qs.a.a().a("faq", "https://ttyou.app/kb");
        dgVar.getClass();
        a(activity, a2);
    }

    public static void a(Activity activity, String str) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            obj = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Open url failed", new Object[0]), th2);
        }
    }
}
