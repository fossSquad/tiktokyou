package Z;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.windukk.mod.Main;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.io.IOException;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class f3 implements Thread.UncaughtExceptionHandler {
    public static final AtomicBoolean c;
    public static final AtomicBoolean d;
    public static final AtomicBoolean e;
    public static volatile WeakReference f;
    public static final Set g;
    public final Context a;
    public final Thread.UncaughtExceptionHandler b;

    static {
        c = new AtomicBoolean(false);
        d = new AtomicBoolean(false);
        e = new AtomicBoolean(false);
        f = new WeakReference(null);
        g = Collections.newSetFromMap(new WeakHashMap());
    }

    public f3(Context context, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.a = context;
        this.b = uncaughtExceptionHandler;
    }

    public static LinearLayout a(final Activity activity, final String str, final File file, final Dialog dialog) {
        String str2;
        String str3;
        String str4;
        String str5;
        int a = (int) c3.a(activity, 1, 20.0f);
        boolean z = (activity.getResources().getConfiguration().uiMode & 48) == 32;
        int parseColor = z ? Color.parseColor("#161616") : -1;
        int i = z ? -1 : -16777216;
        int parseColor2 = Color.parseColor((z ? "#B0B0B0" : "#666666"));
        int i2 = z ? -1 : -16777216;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(a, a, a, a);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(parseColor);
        gradientDrawable.setCornerRadius((int) TypedValue.applyDimension(1, 18.0f, activity.getResources().getDisplayMetrics()));
        linearLayout.setBackground(gradientDrawable);
        TextView textView = new TextView(activity);
        textView.setText("TikTok You crash report");
        textView.setTextColor(i);
        textView.setTextSize(2, 22.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(activity);
        textView2.setText("Прошлый запуск упал. Лог сохранен ниже, его можно выделить вручную или скопировать кнопкой.");
        textView2.setTextColor(parseColor2);
        textView2.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = (int) c3.a(activity, 1, 8.0f);
        linearLayout.addView(textView2, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(str);
        textView3.setTextColor(i);
        textView3.setTextSize(2, 12.0f);
        textView3.setTypeface(Typeface.MONOSPACE);
        textView3.setTextIsSelectable(true);
        textView3.setPadding((int) TypedValue.applyDimension(1, 12.0f, activity.getResources().getDisplayMetrics()), (int) c3.a(activity, 1, 12.0f), (int) c3.a(activity, 1, 12.0f), (int) c3.a(activity, 1, 12.0f));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(Color.parseColor((z ? "#0B0B0B" : "#F2F2F2")));
        gradientDrawable2.setCornerRadius((int) TypedValue.applyDimension(1, 12.0f, activity.getResources().getDisplayMetrics()));
        textView3.setBackground(gradientDrawable2);
        ScrollView scrollView = new ScrollView(activity);
        scrollView.addView(textView3, new FrameLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, (int) c3.a(activity, 1, 320.0f));
        layoutParams2.topMargin = (int) c3.a(activity, 1, 14.0f);
        linearLayout.addView(scrollView, layoutParams2);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(21);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = (int) c3.a(activity, 1, 16.0f);
        linearLayout.addView(linearLayout2, layoutParams3);
        int i3 = i2;
        linearLayout2.addView(a(activity, "ic_close", R.drawable.ic_menu_close_clear_cancel, i3, z, 6, "Закрыть", new Runnable() {
            @Override
            public final void run() {
                f3.a(file, dialog);
            }
        }));
        linearLayout2.addView(a(activity, "ic_copy", R.drawable.ic_menu_save, i3, z, 10, "Скопировать", new Runnable() {
            @Override
            public final void run() {
                f3.b(activity, str, file, dialog);
            }
        }));
        return linearLayout;
    }

    public final void b(String str) throws IOException {
        File file = new File(this.a.getFilesDir(), "tty_crash");
        if (file.exists() || file.mkdirs()) {
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            FileOutputStream fileOutputStream = new FileOutputStream(new File(file, "last_java_crash.txt"), false);
            try {
                fileOutputStream.write(bytes);
                fileOutputStream.close();
                fileOutputStream = new FileOutputStream(new File(file, d3.a("B/SO1g6O/3lzNkhhu37kzNaS98gDcNt+8wBRTxzGXP4=", "0veoaJJqwUI0f1lx", "aes", new StringBuilder().append("java_crash_").append(System.currentTimeMillis()))), false);
                try {
                    fileOutputStream.write(bytes);
                    fileOutputStream.close();
                } finally {
                }
            } finally {
            }
        }
    }

    @Override
    public final void uncaughtException(Thread thread, Throwable th) {
        try {
            if (c.compareAndSet(false, true)) {
                ao.a();
                String a = a(thread, th);
                b(a);
                g7.a(6, g7.a("Uncaught exception in thread: %s", new Object[]{thread.getName()}), th);
                b();
                a(a);
            }
        } catch (Throwable th2) {
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        } else {
            Process.killProcess(Process.myPid());
            System.exit(10);
        }
    }

    public final void b() {
        try {
            File file = new File(this.a.getFilesDir(), "tty_crash");
            if (file.exists() || file.mkdirs()) {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(file, "pending_clipboard_copy"), false);
                try {
                    fileOutputStream.write(Long.toString(System.currentTimeMillis()).getBytes(StandardCharsets.UTF_8));
                    fileOutputStream.close();
                } finally {
                }
            }
        } catch (Throwable th) {
            Log.w("TikTokYou-CrashHandler", "Failed to mark crash report for clipboard copy", th);
        }
    }

    public static  void b(Activity activity, String str, File file, Dialog dialog) {
        if (a(activity, str)) {
            a(file);
            Toast.makeText(activity, "Crash report скопирован", 0).show();
            dialog.dismiss();
        }
    }

    public static String b(File file) throws IOException {
        long length = file.length();
        if (length > 0 && length <= 2147483647L) {
            int i = (int) length;
            byte[] bArr = new byte[i];
            FileInputStream fileInputStream = new FileInputStream(file);
            int i2 = 0;
            while (i2 < i) {
                try {
                    int read = fileInputStream.read(bArr, i2, i - i2);
                    if (read < 0) {
                        break;
                    }
                    i2 += read;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            fileInputStream.close();
            return new String(bArr, 0, i2, StandardCharsets.UTF_8);
        }
        return "";
    }

    public static void a(ContextWrapper contextWrapper) {
        if (contextWrapper == null) {
            return;
        }
        synchronized (f3.class) {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (!(defaultUncaughtExceptionHandler instanceof f3)) {
                Context applicationContext = contextWrapper.getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = contextWrapper;
                }
                Thread.setDefaultUncaughtExceptionHandler(new f3(applicationContext, defaultUncaughtExceptionHandler));
            }
        }
        a((Context) contextWrapper);
    }

    public static ArrayList a() {
        ArrayList arrayList;
        Set<Activity> set = g;
        synchronized (set) {
            arrayList = new ArrayList(set.size());
            for (Activity activity : set) {
                if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                    arrayList.add(activity);
                }
            }
        }
        return arrayList;
    }

    public static void a(Context context) {
        Application application;
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        if (applicationContext instanceof Application) {
            application = (Application) applicationContext;
        } else if (context instanceof Application) {
            application = (Application) context;
        } else {
            application = Main.mainApplication;
            if (application == null) {
                application = null;
            }
        }
        if (application == null) {
            Log.w("TikTokYou-CrashHandler", "Cannot register crash report dialog: Application context is unavailable");
        } else if (d.compareAndSet(false, true)) {
            application.registerActivityLifecycleCallbacks(new e3());
        }
    }

    public static String a(Thread thread, Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        StringBuilder sb = new StringBuilder(2048);
        sb.append("time=").append(ZonedDateTime.now()).append('\n');
        sb.append("thread=").append(thread != null ? thread.getName() : "unknown").append('\n');
        sb.append("pid=").append(Process.myPid()).append('\n');
        sb.append("version=").append(Main.MOD_VERSION).append(" (").append(Main.versionCode).append(")\n");
        sb.append("android=").append(Build.VERSION.RELEASE).append(" sdk=").append(Build.VERSION.SDK_INT).append('\n');
        sb.append("device=").append(Build.MANUFACTURER).append(' ').append(Build.MODEL).append("\n\n");
        sb.append(stringWriter);
        return sb.toString();
    }

    public final void a(String str) {
        ClipboardManager clipboardManager = (ClipboardManager) this.a.getSystemService("clipboard");
        if (clipboardManager == null) {
            return;
        }
        try {
            clipboardManager.setPrimaryClip(ClipData.newPlainText("tiktok_you_java_crash", str));
        } catch (Throwable th) {
            Log.w("TikTokYou-CrashHandler", "Failed to copy crash report to clipboard", th);
        }
    }

    public static void a(Activity activity) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        AtomicBoolean atomicBoolean = e;
        if (atomicBoolean.compareAndSet(false, true)) {
            Context applicationContext = activity.getApplicationContext();
            if (applicationContext == null) {
                applicationContext = activity;
            }
            File file = new File(new File(applicationContext.getFilesDir(), "tty_crash"), "pending_clipboard_copy");
            if (!file.isFile()) {
                if (fm.a(activity, new Runnable() {
                    @Override
                    public final void run() {
                        f3.e.set(false);
                    }
                })) {
                    return;
                }
                atomicBoolean.set(false);
                return;
            }
            File file2 = new File(new File(applicationContext.getFilesDir(), "tty_crash"), "last_java_crash.txt");
            if (!file2.isFile()) {
                a(file);
                atomicBoolean.set(false);
                return;
            }
            try {
                String b = b(file2);
                Dialog dialog = new Dialog(activity);
                dialog.requestWindowFeature(1);
                dialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public final void onDismiss(DialogInterface dialogInterface) {
                        f3.e.set(false);
                    }
                });
                dialog.setContentView(a(activity, b, file, dialog));
                dialog.show();
                Window window = dialog.getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(new ColorDrawable(0));
                    window.setLayout(-1, -2);
                }
            } catch (Throwable th) {
                e.set(false);
                Log.w("TikTokYou-CrashHandler", "Failed to show pending crash report dialog", th);
            }
        }
    }

    public static  void a(File file, Dialog dialog) {
        a(file);
        dialog.dismiss();
    }

    public static ImageButton a(Activity activity, String str, int i, int i2, boolean z, int i3, String str2, final Runnable runnable) {
        Bitmap bitmap;
        String str3;
        String str4;
        ImageButton imageButton = new ImageButton(activity);
        if (str != null) {
            boolean z2 = sf.j;
            bitmap = hi.a(activity, str);
        } else {
            bitmap = null;
        }
        if (bitmap != null) {
            imageButton.setImageBitmap(bitmap);
        } else {
            imageButton.setImageResource(i);
        }
        imageButton.setColorFilter(i2);
        imageButton.setScaleType(ImageView.ScaleType.CENTER);
        imageButton.setMinimumWidth(0);
        imageButton.setMinimumHeight(0);
        int a = (int) c3.a(activity, 1, i3);
        imageButton.setPadding(a, a, a, a);
        imageButton.setContentDescription(str2);
        imageButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                runnable.run();
            }
        });
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor((z ? "#2A2A2A" : "#EFEFEF")));
        gradientDrawable.setCornerRadius((int) TypedValue.applyDimension(1, 14.0f, activity.getResources().getDisplayMetrics()));
        imageButton.setBackground(gradientDrawable);
        float f2 = 44;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) c3.a(activity, 1, f2), (int) c3.a(activity, 1, f2));
        layoutParams.leftMargin = (int) c3.a(activity, 1, 8.0f);
        imageButton.setLayoutParams(layoutParams);
        return imageButton;
    }

    public static boolean a(Activity activity, String str) {
        try {
            ClipboardManager clipboardManager = (ClipboardManager) activity.getSystemService("clipboard");
            if (clipboardManager == null) {
                return false;
            }
            clipboardManager.setPrimaryClip(ClipData.newPlainText("tiktok_you_java_crash", str));
            return true;
        } catch (Throwable th) {
            Log.w("TikTokYou-CrashHandler", "Failed to copy crash report from dialog", th);
            Toast.makeText(activity, "Не удалось скопировать crash report", 0).show();
            return false;
        }
    }

    public static void a(File file) {
        if (file != null) {
            try {
                if (!file.exists() || file.delete()) {
                    return;
                }
                Log.w("TikTokYou-CrashHandler", "Failed to delete " + file.getAbsolutePath());
            } catch (Throwable th) {
            }
        }
    }
}
