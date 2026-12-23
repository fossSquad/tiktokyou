package Z;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.windukk.mod.Main;
import com.windukk.mod.hooks.PhotoHooks;
import com.windukk.stable.NativeCrashGuard;
import com.windukk.stable.RemoteConfig;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public abstract class fm {
    public static final AtomicBoolean a = new AtomicBoolean(false);
    public static boolean b;

    public static boolean a(Activity activity, Runnable runnable) {
        String a2;
        final List pendingReports = NativeCrashGuard.pendingReports(activity.getApplicationContext());
        boolean isRecovering = RemoteConfig.isRecovering();
        if (pendingReports.isEmpty() && (!isRecovering || b)) {
            return false;
        }
        try {
            File file = pendingReports.isEmpty() ? null : (File) pendingReports.get(0);
            if (file == null) {
                a2 = "";
            } else {
                a2 = a(file);
            }
            boolean startsWith = a2.startsWith("kind=java\n");
            String decrypt = isRecovering ? "native_crash_title_safe" : startsWith ? "java_crash_title" : "native_crash_title";
            String decrypt2 = isRecovering ? "native_crash_subtitle_safe" : startsWith ? "java_crash_subtitle" : "native_crash_subtitle";
            fc a3 = new fc(activity).b(k7.a(decrypt)).a((CharSequence) k7.a(decrypt2));
            a3.x = runnable;
            if (file != null) {
                a3.a().addView(a(a3, file, a2));
                a3.a().addView(a(a3, activity, pendingReports, a2));
            }
            if (isRecovering) {
                a3.b(k7.a("crash_retry"), new Runnable() {
                    @Override
                    public final void run() {
                        fm.a(pendingReports);
                    }
                });
            }
            a3.d(k7.a("ui_hide_close"), new Runnable() {
                @Override
                public final void run() {
                    fm.b(pendingReports);
                }
            });
            boolean g = a3.g();
            if (g && isRecovering) {
                b = true;
            }
            return g;
        } catch (Throwable th) {
            String decrypt2 = "Failed to show crash dialog";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt2), th);
            return false;
        }
    }

    public static void b(final Activity activity, List list) {
        Context applicationContext = activity.getApplicationContext();
        File file = new File(applicationContext.getCacheDir(), a());
        try {
            a(applicationContext, list, file);
            final String a2 = g7.a(applicationContext, file, file.getName(), "application/zip");
            activity.runOnUiThread(new Runnable() {
                @Override
                public final void run() {
                    Toast.makeText(activity, String.format(k7.a("native_crash_saved"), a2), 1).show();
                }
            });
            if (!file.exists() || file.delete()) {
                return;
            }
            g7.a(6, g7.a("Failed to delete temporary crash archive: %s", new Object[]{file.getAbsolutePath()}), null);
        } catch (Throwable th) {
            if (file.exists() && !file.delete()) {
                g7.a(6, g7.a("Failed to delete temporary crash archive: %s", new Object[]{file.getAbsolutePath()}), null);
            }
            throw SneakyThrow.sneakyThrow(th);
        }
    }

    public static void c(final Activity activity, final List list) {
        b(new em() {
            @Override
            public final void run() {
                fm.b(activity, list);
            }
        }, activity);
    }

    public static void b(final Activity activity, final fc fcVar, final List list) {
        b(new em() {
            @Override
            public final void run() {
                fm.a(activity, list, fcVar);
            }
        }, activity);
    }

    public static void b(final em emVar, final Activity activity) {
        if (a.compareAndSet(false, true)) {
            new Thread(new Runnable() {
                @Override
                public final void run() {
                    fm.a(em.this, activity);
                }
            }, "TTModCrashArchive").start();
        }
    }

    public static void b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            NativeCrashGuard.markSeen((File) it.next());
        }
    }

    public static void a(List list) {
        RemoteConfig.retryNextLaunch();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            NativeCrashGuard.markSeen((File) it.next());
        }
    }

    public static LinearLayout a(fc fcVar, File directory, String report) {
        File reportFile = new File(directory, NativeCrashGuard.REPORT_FILE);
        HashMap header = new HashMap();
        try {
            for (String line : f3.b(reportFile).split("\n")) {
                if (line.isEmpty()) {
                    break;
                }
                int separator = line.indexOf(61);
                if (separator > 0) {
                    header.put(line.substring(0, separator), line.substring(separator + 1));
                }
            }
        } catch (Throwable th) {
            Object obj = g7.a;
            g7.a(6, String.valueOf("Failed to read crash header"), th);
        }
        LinearLayout card = fcVar.a(4);
        String signal = (String) header.get("signal_name");
        String code = (String) header.get("code_name");
        if (signal == null || "?".equals(signal)) {
            signal = (String) header.getOrDefault("exception", "Native crash");
        }
        String title = (code == null || "?".equals(code)) ? signal : new StringBuilder().append(signal).append(" · ").append(code).toString();
        StringBuilder meta = new StringBuilder();
        String thread = (String) header.get("thread");
        if (thread != null && !thread.isEmpty()) {
            meta.append(String.format(k7.a("native_crash_thread"), thread));
        }
        String timeText = (String) header.get("time_ms");
        long time = 0;
        if (timeText != null) {
            try {
                time = Long.parseLong(timeText.trim());
            } catch (NumberFormatException e) {
                time = 0;
            }
        }
        if (time > 0) {
            if (meta.length() > 0) {
                meta.append(" · ");
            }
            meta.append(new SimpleDateFormat("dd.MM HH:mm:ss", Locale.US).format(new Date(time)));
        }
        card.addView(fcVar.a((String) null, title, meta.length() > 0 ? meta.toString() : null, (ImageView) null, (Runnable) null));
        String where = null;
        for (String rawLine : report.split("\n")) {
            String line = rawLine.trim();
            if (line.startsWith("at ")) {
                where = line.substring(3);
                break;
            }
            if (line.startsWith("#00 pc ")) {
                String[] parts = line.split("\\s+");
                if (parts.length >= 4) {
                    String library = parts[3].substring(parts[3].lastIndexOf(47) + 1);
                    String offset = parts[2].replaceFirst("^0x0*", "0x");
                    StringBuilder frame = new StringBuilder().append(library).append(" +");
                    if ("0x".equals(offset)) {
                        offset = "0x0";
                    }
                    where = frame.append(offset).toString();
                }
                break;
            }
        }
        if (where != null) {
            card.addView(fcVar.a((String) null, k7.a("native_crash_where"), where, (ImageView) null, (Runnable) null));
        }
        String context = (String) header.get("context");
        if (context != null && !context.isEmpty()) {
            card.addView(fcVar.a((String) null, k7.a("native_crash_context"), context, (ImageView) null, (Runnable) null));
        }
        TextView details = fcVar.a(11.0f, false, fcVar.h);
        details.setTypeface(Typeface.MONOSPACE);
        details.setTextIsSelectable(true);
        details.setLineSpacing((float) Main.dp(2.0f), 1.0f);
        details.setText(report);
        details.setPadding(Main.dp(16.0f), Main.dp(14.0f), Main.dp(16.0f), Main.dp(14.0f));
        details.setBackground(fcVar.a((float) Main.dp(16.0f), false));
        final PhotoHooks panel = fcVar.a(details, 0.35f);
        panel.setVisibility(8);
        final ImageView chevron = fcVar.i();
        chevron.setRotation(90.0f);
        card.addView(fcVar.a((String) null, k7.a("native_crash_details"), (String) null, chevron, new Runnable() {
            @Override
            public final void run() {
                fm.a(panel, chevron);
            }
        }));
        card.addView(panel);
        return card;
    }

    public static  void a(ScrollView scrollView, ImageView imageView) {
        boolean z = scrollView.getVisibility() != 0;
        scrollView.setVisibility(z ? 0 : 8);
        imageView.animate().rotation(z ? -90.0f : 90.0f).setDuration(150L).start();
    }

    public static  void a(Activity activity, String str) {
        if (f3.a(activity, str)) {
            Toast.makeText(activity, k7.a("native_crash_copied"), 0).show();
        }
    }

    public static  void a(final Activity activity, final List list, final fc fcVar) {
        Context applicationContext = activity.getApplicationContext();
        final File file;
        try {
            file = new File(jn.a(applicationContext), a());
        } catch (IOException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        a(applicationContext, list, file);
        activity.runOnUiThread(new Runnable() {
            @Override
            public final void run() {
                fm.a(activity, file, list, fcVar);
            }
        });
    }

    public static void a(Activity activity, File file, List list, fc fcVar) {
        try {
            jn.a(activity, file, "application/zip", k7.a("native_crash_share_title"));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                NativeCrashGuard.markSeen((File) it.next());
            }
            fcVar.c((Runnable) null);
        } catch (Throwable th) {
            String decrypt = "Crash report share failed";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
            Toast.makeText(activity, String.format(k7.a("native_crash_failed"), th.getMessage()), 1).show();
        }
    }

    public static void a(em emVar, final Activity activity) {
        try {
            emVar.run();
        } catch (Throwable th) {
            try {
                String decrypt = "Crash archive failed";
                Object obj = g7.a;
                g7.a(6, String.valueOf(decrypt), th);
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public final void run() {
                        Toast.makeText(activity, String.format(k7.a("native_crash_failed"), th.getMessage()), 1).show();
                    }
                });
            } finally {
                a.set(false);
            }
        }
    }

    public static void a(Context context, List list, File file) {
        byte[] bArr = new byte[65536];
        ZipOutputStream zipOutputStream;
        try {
            zipOutputStream = new ZipOutputStream(new FileOutputStream(file));
        } catch (FileNotFoundException e) {
            throw SneakyThrow.sneakyThrow(e);
        }
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                File file2 = (File) it.next();
                NativeCrashGuard.attachTombstone(context, file2);
                File[] listFiles = file2.listFiles(new FileFilter() {
                    @Override
                    public final boolean accept(File file3) {
                        boolean isFile;
                        isFile = file3.isFile();
                        return isFile;
                    }
                });
                if (listFiles != null) {
                    for (File file3 : listFiles) {
                        ZipEntry zipEntry = new ZipEntry(file2.getName() + "/" + file3.getName());
                        zipEntry.setTime(file3.lastModified());
                        zipOutputStream.putNextEntry(zipEntry);
                        FileInputStream fileInputStream = new FileInputStream(file3);
                        while (true) {
                            try {
                                int read = fileInputStream.read(bArr);
                                if (read == -1) {
                                    break;
                                } else {
                                    zipOutputStream.write(bArr, 0, read);
                                }
                            } finally {
                            }
                        }
                        fileInputStream.close();
                        zipOutputStream.closeEntry();
                    }
                }
            }
            zipOutputStream.close();
        } catch (Throwable th) {
            try {
                zipOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw SneakyThrow.sneakyThrow(th);
        }
    }

    public static String a(File file) {
        StringBuilder sb = new StringBuilder();
        File file2 = new File(file, NativeCrashGuard.REPORT_FILE);
        if (file2.isFile()) {
            try {
                sb.append(f3.b(file2).trim()).append('\n');
            } catch (IOException e) {
                throw SneakyThrow.sneakyThrow(e);
            }
        }
        File file3 = new File(file, "meta.txt");
        if (file3.isFile()) {
            try {
                sb.append('\n').append(f3.b(file3).trim()).append('\n');
            } catch (IOException e) {
                throw SneakyThrow.sneakyThrow(e);
            }
        }
        if (sb.length() > 65536) {
            sb.setLength(65536);
        }
        return sb.toString();
    }

    public static String a() {
        return new StringBuilder().append("ttmod_crash_").append(new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss", Locale.US).format(new Date())).append("_").append(Main.MOD_VERSION).append(".zip").toString();
    }

    public static LinearLayout a(final fc fcVar, final Activity activity, final List list, final String str) {
        LinearLayout a2 = fcVar.a(4);
        a2.addView(fcVar.a("ic_share", k7.a("native_crash_share"), k7.a("native_crash_share_hint"), null, new Runnable() {
            @Override
            public final void run() {
                fm.b(activity, fcVar, list);
            }
        }));
        a2.addView(fcVar.a("ic_download", k7.a("native_crash_save"), null, null, new Runnable() {
            @Override
            public final void run() {
                fm.c(activity, list);
            }
        }));
        a2.addView(fcVar.a("ic_copy", k7.a("native_crash_copy"), null, null, new Runnable() {
            @Override
            public final void run() {
                fm.a(activity, str);
            }
        }));
        return a2;
    }
}
