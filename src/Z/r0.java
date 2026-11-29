package Z;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Space;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import ni.shikatu.kotlin.Pair;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.TuplesKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.functions.Function2;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.text.StringsKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class r0 {
    public static final d2 a = new d2(2097152);
    public static final ExecutorService b = Executors.newFixedThreadPool(2, new ThreadFactory() {
        @Override
        public final Thread newThread(Runnable runnable) {
            return r0.a(runnable);
        }
    });

    public static final Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, "ttmod-streak-sticker-image");
        thread.setDaemon(true);
        return thread;
    }

    public static final void b(final i0 i0Var, Runnable runnable) {
        Object obj;
        if (i0Var.isFinishing() || i0Var.isDestroyed()) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            Pair c = c(i0Var, runnable);
            final Dialog dialog = (Dialog) c.component1();
            final o0 o0Var = (o0) c.component2();
            u0 u0Var = u0.a;
            Function1 function1 = new Function1() {
                public final Object invoke(Object obj2) {
                    return r0.a(i0Var, dialog, o0Var, (List) obj2);
                }
            };
            u0Var.getClass();
            u0.a(function1);
            obj = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Failed to show sticker sheet", new Object[0]), th2);
        }
    }

    public static Pair c(i0 i0Var, Runnable runnable) {
        fc a2 = new fc(i0Var).b((CharSequence) k7.a("auto_streak_sticker_title")).a((CharSequence) k7.a("auto_streak_sticker_desc"));
        LinearLayout linearLayout = new LinearLayout(i0Var);
        linearLayout.setOrientation(1);
        o0 o0Var = new o0(i0Var, linearLayout, new ArrayList(), a2.g, a2.e, a2.i, runnable);
        a2.a().addView(a2.a((View) linearLayout, 0.6f));
        a2.b(k7.a("filter_save"), (Runnable) null);
        u0 u0Var = u0.a;
        List list = u0.g;
        if (list == null) {
            u0Var.getClass();
            list = CollectionsKt.listOf(new m0("spark_v1", null, null, "https://p16-tiktokcdn-com.akamaized.net/obj/im-resource-tiktok/fire.webp", true));
        } else {
            u0Var.getClass();
        }
        u0Var.getClass();
        o0Var.a(list, !(u0.g != null));
        a2.g();
        return TuplesKt.to(a2.b, o0Var);
    }

    public static final Unit a(final Activity activity, final Dialog dialog, final o0 o0Var, final List list) {
        activity.runOnUiThread(new Runnable() {
            @Override
            public final void run() {
                r0.b(activity, dialog, o0Var, list);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void a(final i0 i0Var, final Runnable runnable) {
        u0 u0Var = u0.a;
        Function1 function1 = new Function1() {
            public final Object invoke(Object obj) {
                return r0.a(i0Var, runnable, (List) obj);
            }
        };
        u0Var.getClass();
        u0.a(function1);
    }

    public static final ni.shikatu.kotlin.Unit a(final android.app.Activity r9, final java.lang.Runnable r10, java.util.List r11) {

        throw new UnsupportedOperationException("Method not decompiled: Z.r0.a(android.app.Activity, java.lang.Runnable, java.util.List):ni.shikatu.kotlin.Unit");
    }

    public static final void b(Activity activity, Dialog dialog, o0 o0Var, List list) {
        if (activity.isFinishing() || activity.isDestroyed() || !dialog.isShowing()) {
            return;
        }
        o0Var.getClass();
        if (o0Var.j || !Intrinsics.areEqual(o0Var.h, list)) {
            o0Var.a(list, false);
        }
    }

    public static final void b(String str, final Activity activity, final ImageView imageView) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor(a(str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Sticker image decode failed", new Object[0]), th2);
        }
        if (ResultCompat.isFailure(obj)) {
            obj = null;
        }
        final Bitmap bitmap = (Bitmap) obj;
        if (bitmap == null) {
            return;
        }
        a.put(str, bitmap);
        activity.runOnUiThread(new Runnable() {
            @Override
            public final void run() {
                r0.a(activity, bitmap, imageView);
            }
        });
    }

    public static final void a(Activity activity, Runnable runnable) {
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        runnable.run();
    }

    public static final LinearLayout a(i0 i0Var, int i, int i2) {
        LinearLayout linearLayout = new LinearLayout(i0Var);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        float f = 8;
        linearLayout.setPadding(0, a((Context) i0Var, 18), 0, (int) (i0Var.getResources().getDisplayMetrics().density * f));
        ProgressBar progressBar = new ProgressBar(i0Var);
        progressBar.setIndeterminate(true);
        progressBar.setIndeterminateTintList(ColorStateList.valueOf(i));
        float f2 = 28;
        linearLayout.addView(progressBar, new LinearLayout.LayoutParams((int) (i0Var.getResources().getDisplayMetrics().density * f2), (int) (f2 * i0Var.getResources().getDisplayMetrics().density)));
        TextView textView = new TextView(i0Var);
        textView.setText(k7.a("auto_streak_sticker_loading"));
        textView.setGravity(17);
        textView.setTextSize(13.5f);
        textView.setTextColor(i2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = (int) (f * i0Var.getResources().getDisplayMetrics().density);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(textView, layoutParams);
        return linearLayout;
    }

    public static final void a(i0 i0Var, LinearLayout linearLayout, List list, String str, int i, int i2, Function2 function2) {
        int i3;
        String a2;
        int i4;
        int i5 = 4;
        int a3 = a((Context) i0Var, 4);
        int i6 = 0;
        int i7 = 0;
        while (i7 < list.size()) {
            LinearLayout linearLayout2 = new LinearLayout(i0Var);
            linearLayout2.setOrientation(i6);
            int i8 = 16;
            linearLayout2.setGravity(16);
            int i9 = i6;
            while (i9 < i5) {
                m0 m0Var = (m0) CollectionsKt.getOrNull(list, i7 + i9);
                if (m0Var == null) {
                    linearLayout2.addView(new Space(i0Var), new LinearLayout.LayoutParams(i6, i6, 1.0f));
                    i3 = i5;
                    i4 = i6;
                } else {
                    q0 q0Var = new q0(i0Var);
                    float f = (int) (i8 * i0Var.getResources().getDisplayMetrics().density);
                    q0Var.setClipToOutline(true);
                    q0Var.setOutlineProvider(new p0(f));
                    ImageView imageView = new ImageView(i0Var);
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    q0Var.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
                    a(m0Var.d, (Activity) i0Var, imageView);
                    ImageView imageView2 = new ImageView(i0Var);
                    String decrypt = "ic_check_active";
                    boolean z = sf.j;
                    Bitmap a4 = hi.a((Context) i0Var, decrypt);
                    if (a4 == null) {
                        i3 = i5;
                    } else {
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(i0Var.getResources(), a4);
                        bitmapDrawable.setColorFilter(i2, PorterDuff.Mode.SRC_IN);
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(1);
                        gradientDrawable.setColor(-1);
                        i3 = 4;
                        imageView2.setBackground(new InsetDrawable((Drawable) gradientDrawable, (int) (4 * i0Var.getResources().getDisplayMetrics().density)));
                        imageView2.setImageDrawable(bitmapDrawable);
                    }
                    if (m0Var.e) {
                        a2 = k7.a("auto_streak_sticker_default");
                    } else {
                        a2 = k7.a("auto_streak_sticker");
                    }
                    q0Var.setContentDescription(a2);
                    float f2 = 20;
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (i0Var.getResources().getDisplayMetrics().density * f2), (int) (f2 * i0Var.getResources().getDisplayMetrics().density));
                    layoutParams.gravity = 8388661;
                    float f3 = 6;
                    layoutParams.topMargin = (int) (i0Var.getResources().getDisplayMetrics().density * f3);
                    layoutParams.setMarginEnd((int) (f3 * i0Var.getResources().getDisplayMetrics().density));
                    Unit unit = Unit.INSTANCE;
                    q0Var.addView(imageView2, layoutParams);
                    q0Var.setTag(imageView2);
                    a(q0Var, i, i2, Intrinsics.areEqual(m0Var.a, str));
                    function2.invoke(q0Var, m0Var);
                    i4 = 0;
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    if (i9 > 0) {
                        layoutParams2.setMarginStart(a3);
                    }
                    linearLayout2.addView(q0Var, layoutParams2);
                }
                i9++;
                i5 = i3;
                i6 = i4;
                i8 = 16;
            }
            int i10 = i5;
            int i11 = i6;
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            if (i7 > 0) {
                layoutParams3.topMargin = a3;
            }
            Unit unit2 = Unit.INSTANCE;
            linearLayout.addView(linearLayout2, layoutParams3);
            i7 += 4;
            i5 = i10;
            i6 = i11;
        }
    }

    public static void a(View view, int i, int i2, boolean z) {
        GradientDrawable gradientDrawable;
        Context context = view.getContext();
        float a2 = a(context, 16);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(i);
        gradientDrawable2.setCornerRadius(a2);
        view.setBackground(gradientDrawable2);
        if (z) {
            gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(0);
            gradientDrawable.setCornerRadius(a2);
            Context context2 = view.getContext();
            gradientDrawable.setStroke(a(context2, 2), i2);
        } else {
            gradientDrawable = null;
        }
        view.setForeground(gradientDrawable);
        Object tag = view.getTag();
        ImageView imageView = tag instanceof ImageView ? (ImageView) tag : null;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    public static void a(final String str, final Activity activity, final ImageView imageView) {
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        Bitmap bitmap = (Bitmap) a.get(str);
        if (bitmap != null) {
            if (bitmap.isRecycled()) {
                return;
            }
            imageView.setImageBitmap(bitmap);
            return;
        }
        b.execute(new Runnable() {
            @Override
            public final void run() {
                r0.b(str, activity, imageView);
            }
        });
    }

    public static final void a(Activity activity, Bitmap bitmap, ImageView imageView) {
        if (activity.isFinishing() || activity.isDestroyed() || bitmap.isRecycled()) {
            return;
        }
        imageView.setImageBitmap(bitmap);
    }

    public static android.graphics.Bitmap a(java.lang.String r8) {
        /*
            java.net.URL r0 = new java.net.URL
            r0.<init>(r8)
            java.net.URLConnection r8 = r0.openConnection()
            java.lang.String r0 = "jmH79pZaXEmEkrTM"
            java.lang.String r1 = "aes"
            java.lang.String r2 = "i5ku4GdDG8/4k7mTggUNchbvWfOuCuJxZXwpavdBpxDI3m4NHzB6Z7bWa1rKnKzIx3tlj9dvRtY4NMuOOCIEBgtphf5fsPKUo8CkIfbz090="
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
        throw new UnsupportedOperationException("Method not decompiled: Z.r0.a(java.lang.String):android.graphics.Bitmap");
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
            while (i2 / i > 128 && i3 / i > 128) {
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

    public static int a(Context context, int i) {
        return (int) (i * context.getResources().getDisplayMetrics().density);
    }
}
