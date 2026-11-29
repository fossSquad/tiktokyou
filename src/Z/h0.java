package Z;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.windukk.mod.Main;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.function.IntConsumer;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class h0 {
    public static final d2 a = new d2(2097152);
    public static final ExecutorService b = Executors.newFixedThreadPool(2, new ThreadFactory() {
        @Override
        public final Thread newThread(Runnable runnable) {
            return h0.a(runnable);
        }
    });

    public static final Unit a(Set set, e0 e0Var, Runnable runnable, boolean z) {
        if (z) {
            set.remove(e0Var.a);
        } else {
            set.add(e0Var.a);
        }
        ac.a.getClass();
        ac.a(set);
        runnable.run();
        return Unit.INSTANCE;
    }

    public static void b(Activity activity, List list, final Runnable runnable) {
        fc a2 = new fc(activity).b((CharSequence) k7.a("auto_streak_recipients_title")).a((CharSequence) k7.a("auto_streak_recipients_desc"));
        ac.a.getClass();
        final Set mutableSet = CollectionsKt.toMutableSet(ac.b());
        final ArrayList arrayList = new ArrayList();
        a2.a().addView(a2.a(new String[]{k7.a("auto_streak_recipients_mode_all"), k7.a("auto_streak_recipients_mode_selected")}, !ac.c() ? 1 : 0, new IntConsumer() {
            @Override
            public final void accept(int i) {
                h0.a(runnable, arrayList, i);
            }
        }));
        LinearLayout a3 = a2.a(4);
        if (list.isEmpty()) {
            CharSequence a4 = k7.a("auto_streak_recipients_empty");
            TextView a5 = a2.a(14.0f, false, a2.i);
            a5.setLineSpacing(Main.dp(2.0f), 1.0f);
            a5.setText(a4);
            a5.setGravity(17);
            a5.setPadding(Main.dp(8.0f), Main.dp(16.0f), Main.dp(8.0f), Main.dp(16.0f));
            a3.addView(a5);
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final e0 e0Var = (e0) it.next();
                LinearLayout a6 = a(a2, e0Var, !mutableSet.contains(e0Var.a), new Function1() {
                    public final Object invoke(Object obj) {
                        return h0.a(mutableSet, e0Var, runnable, ((Boolean) obj).booleanValue());
                    }
                });
                a3.addView(a6);
                arrayList.add(a6);
            }
        }
        ac.a.getClass();
        a(arrayList, ac.c());
        a2.a().addView(a2.a((View) a3, 0.55f));
        a2.b(k7.a("filter_save"), (Runnable) null);
        a2.x = new Runnable() {
            @Override
            public final void run() {
                h0.a();
            }
        };
        a2.g();
    }

    public static void a(final Activity activity, final e0 e0Var, final ImageView imageView) {
        final String str = e0Var.c;
        if (str == null) {
            return;
        }
        Bitmap bitmap = (Bitmap) a.get(str);
        if (bitmap != null) {
            if (bitmap.isRecycled()) {
                return;
            }
            imageView.setImageBitmap(bitmap);
            imageView.setBackground(null);
            return;
        }
        b.execute(new Runnable() {
            @Override
            public final void run() {
                h0.a(str, activity, e0Var, imageView);
            }
        });
    }

    public static final Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, "ttmod-recipient-avatar");
        thread.setDaemon(true);
        return thread;
    }

    public static final void a(final i0 i0Var, final Runnable runnable) {
        g0 g0Var = g0.a;
        Function0 function0 = new Function0() {
            public final Object invoke() {
                return h0.a(i0Var, runnable);
            }
        };
        g0Var.getClass();
        g0.b(function0);
    }

    public static final Unit a(final Activity activity, final Runnable runnable) {
        final List a2 = g0.a();
        activity.runOnUiThread(new Runnable() {
            @Override
            public final void run() {
                h0.a(activity, a2, runnable);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void a(Activity activity, List list, Runnable runnable) {
        Object obj;
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            b(activity, list, runnable);
            obj = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Failed to show recipients sheet", new Object[0]), th2);
        }
    }

    public static final void a(Runnable runnable, List list, int i) {
        boolean z = i == 0;
        ac.a.getClass();
        if (ac.c() != z) {
            ac.b(z);
            a(list, z);
            runnable.run();
        }
    }

    public static final void a() {
        Object obj;
        b0.a.getClass();
        ac.a.getClass();
        ac.e().a("");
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
            return;
        }
        b0.a(context, "recipients", 1000L);
    }

    public static LinearLayout a(final fc fcVar, e0 e0Var, boolean z, final Function1 function1) {
        CharSequence a2;
        Activity activity = fcVar.a;
        final LinearLayout e = fcVar.e();
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        int i = fcVar.d ? -12961220 : -1710619;
        float a3 = Main.dp(12.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(a3);
        imageView.setBackground(gradientDrawable);
        e.addView(imageView, new LinearLayout.LayoutParams(Main.dp(24.0f), Main.dp(24.0f)));
        String str = e0Var.b;
        if (str == null || (a2 = v1.a(e0Var.a, str)) == null) {
            a2 = e0Var.a();
        }
        TextView a4 = fcVar.a(14.0f, true, fcVar.h);
        a4.setText(a2);
        a4.setMaxLines(1);
        a4.setEllipsize(TextUtils.TruncateAt.END);
        e.addView(a4, fc.h());
        if (e0Var.d > 0) {
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            linearLayout.addView(fcVar.a(fcVar.k, "ic_fire"), new LinearLayout.LayoutParams(Main.dp(16.0f), Main.dp(16.0f)));
            TextView a5 = fcVar.a(12.0f, false, fcVar.k);
            a5.setText(String.valueOf(e0Var.d));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMarginStart(Main.dp(4.0f));
            Unit unit = Unit.INSTANCE;
            linearLayout.addView(a5, layoutParams);
            e.addView(linearLayout);
        }
        final ImageView a6 = fcVar.a(z);
        a6.setContentDescription(e0Var.a());
        e.addView(a6);
        fcVar.a(e, new Runnable() {
            @Override
            public final void run() {
                h0.a(e, a6, fcVar, function1);
            }
        });
        a(activity, e0Var, imageView);
        return e;
    }

    public static final void a(LinearLayout linearLayout, ImageView imageView, fc fcVar, Function1 function1) {
        if (linearLayout.isEnabled()) {
            boolean z = !imageView.isSelected();
            fcVar.a(imageView, z);
            function1.invoke(Boolean.valueOf(z));
        }
    }

    public static final void a(String str, final Activity activity, e0 e0Var, final ImageView imageView) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Bitmap a2 = a(str);
            obj = ResultCompat.constructor(a2 != null ? a(a2) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Avatar decode failed for uid=%s", new Object[]{e0Var.a}), th2);
        }
        final Bitmap bitmap = (Bitmap) (ResultCompat.isFailure(obj) ? null : obj);
        if (bitmap == null) {
            return;
        }
        a.put(str, bitmap);
        activity.runOnUiThread(new Runnable() {
            @Override
            public final void run() {
                h0.a(activity, bitmap, imageView);
            }
        });
    }

    public static final void a(Activity activity, Bitmap bitmap, ImageView imageView) {
        if (activity.isFinishing() || activity.isDestroyed() || bitmap.isRecycled()) {
            return;
        }
        imageView.setImageBitmap(bitmap);
        imageView.setBackground(null);
    }

    public static android.graphics.Bitmap a(java.lang.String r8) {
        /*
            java.net.URL r0 = new java.net.URL
            r0.<init>(r8)
            java.net.URLConnection r8 = r0.openConnection()
            java.lang.String r0 = "Zgiz5yoH8AyiKF3V"
            java.lang.String r1 = "aes"
            java.lang.String r2 = "ixozYfgRvncUrYzAjiNh3aNslTylhXTXN/OoF3WufkwpDiTFRsDtsqJDh+PQF/OH3E2ZXTzC0mbNpGshBwKB9cPwayGBr1wrMIIlpHeIzDo="
            com.vapro.vae.stringfog.StringFogRuntime.decrypt(r2, r0, r1)
            java.net.HttpURLConnection r8 = (java.net.HttpURLConnection) r8
            r0 = 8000(0x1f40, float:1.121E-41)
            r8.setConnectTimeout(r0)     // Catch: java.lang.Throwable -> L63
            r8.setReadTimeout(r0)     // Catch: java.lang.Throwable -> L63
            r0 = 1
            r8.setInstanceFollowRedirects(r0)     // Catch: java.lang.Throwable -> L63
            java.io.InputStream r0 = r8.getInputStream()     // Catch: java.lang.Throwable -> L63
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L5c
            r2 = 16384(0x4000, float:2.2959E-41)
            r3 = 524288(0x80000, float:7.34684E-40)
            int r2 = java.lang.Math.min(r3, r2)     // Catch: java.lang.Throwable -> L5c
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L5c
            r2 = 8192(0x2000, float:1.148E-41)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L5c
            r4 = 0
            r5 = r4
        L37:
            int r6 = r0.read(r2)     // Catch: java.lang.Throwable -> L5c
            r7 = 0
            if (r6 < 0) goto L47
            int r5 = r5 + r6
            if (r5 <= r3) goto L43
            r1 = r7
            goto L4b
        L43:
            r1.write(r2, r4, r6)     // Catch: java.lang.Throwable -> L5c
            goto L37
        L47:
            byte[] r1 = r1.toByteArray()     // Catch: java.lang.Throwable -> L5c
        L4b:
            ni.shikatu.kotlin.io.CloseableKt.closeFinally(r0, r7)     // Catch: java.lang.Throwable -> L63
            if (r1 != 0) goto L54
            r8.disconnect()
            return r7
        L54:
            android.graphics.Bitmap r0 = a(r1)     // Catch: java.lang.Throwable -> L63
            r8.disconnect()
            return r0
        L5c:
            r1 = move-exception
            throw r1     // Catch: java.lang.Throwable -> L5e
        L5e:
            r2 = move-exception
            ni.shikatu.kotlin.io.CloseableKt.closeFinally(r0, r1)     // Catch: java.lang.Throwable -> L63
            throw r2     // Catch: java.lang.Throwable -> L63
        L63:
            r0 = move-exception
            r8.disconnect()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Z.h0.a(java.lang.String):android.graphics.Bitmap");
    }

    public static Bitmap a(byte[] bArr) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        if (options.outWidth > 0 && options.outHeight > 0) {
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            int i2 = options.outWidth;
            int i3 = options.outHeight;
            while (i2 / i > 64 && i3 / i > 64) {
                i *= 2;
            }
            options2.inSampleSize = i;
            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options2);
            if (decodeByteArray != null && decodeByteArray.getWidth() > 0 && decodeByteArray.getHeight() > 0) {
                return decodeByteArray;
            }
        }
        return null;
    }

    public static Bitmap a(Bitmap bitmap) {
        int min = Math.min(bitmap.getWidth(), bitmap.getHeight());
        if (min <= 0) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(1);
        float f = min / 2.0f;
        canvas.drawCircle(f, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, (min - bitmap.getWidth()) / 2.0f, (min - bitmap.getHeight()) / 2.0f, paint);
        return createBitmap;
    }

    public static final void a(List list, boolean z) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            view.setAlpha(z ? 0.45f : 1.0f);
            boolean z2 = !z;
            view.setEnabled(z2);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    viewGroup.getChildAt(i).setEnabled(z2);
                }
            }
        }
    }
}
