package Z;

import android.app.Activity;
import android.content.Context;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Toast;
import com.vapro.vae.stringfog.StringFogRuntime;
import com.windukk.mod.Main;
import com.windukk.stable.NativeCrashGuard;
import com.windukk.stable.RemoteConfig;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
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
        String str;
        String str2;
        String str3;
        String str4;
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
            if (isRecovering) {
                str = "VZ6IZJczroujUVFTU3ST9mfeT9H3hGIjfuXxU/MbVicWg3W4i06XTTJSS45iCkDb";
                str2 = "Gy4Ehae64Qf5viIT";
            } else if (startsWith) {
                str = "6DROX3bBD0MsBnRliNPlysb5LLs9DhhbaoSDSw8uUfwKMXFUGBmeGksbeeKU58vH";
                str2 = "YIYJRDZyVnxwYP89";
            } else {
                str = "7MXCsY+d0m3emvW7igrJ3Ruaav2jBUUsAYPK9CH2m997e1gvRhXTsu9zP25qKZQ1";
                str2 = "BBE1hqOEHVbZ1FtE";
            }
            String decrypt = StringFogRuntime.decrypt(str, str2, "aes");
            if (isRecovering) {
                str3 = "pdYNZ5iOtn2XGtZaB9qpN3H0IFzPlht1D8SXVwXru+iUkT2WmaW0xRd24za/KxB0";
                str4 = "iYyvJQTMvQ9GXZPa";
            } else if (startsWith) {
                str3 = "3VHG09PgE7f8uGvBTo5CvDK0hJ4Z/+w6Yhd0r8EqZRlFJpansvUPNj1AshyE+WOS";
                str4 = "Uc3aAJu8enIKWLmu";
            } else {
                str3 = "kJsOzdb4WXlDfCWdzm4qLm3BJGyPdGAYgLZSJ3wVm5kuBhx+2buF8wkIFKRC1xKk";
                str4 = "AordQLOsxnj4rJwO";
            }
            fc a3 = new fc(activity).b(k7.a(decrypt)).a((CharSequence) k7.a(StringFogRuntime.decrypt(str3, str4, "aes")));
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
            throw th;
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

    public static android.widget.LinearLayout a(Z.fc r16, java.io.File r17, java.lang.String r18) {

        throw new UnsupportedOperationException("Method not decompiled: Z.fm.a(Z.fc, java.io.File, java.lang.String):android.widget.LinearLayout");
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
        final File file = new File(jn.a(applicationContext), a());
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
        ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(file));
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
            throw th;
        }
    }

    public static String a(File file) {
        StringBuilder sb = new StringBuilder();
        File file2 = new File(file, NativeCrashGuard.REPORT_FILE);
        if (file2.isFile()) {
            sb.append(f3.b(file2).trim()).append('\n');
        }
        File file3 = new File(file, "meta.txt");
        if (file3.isFile()) {
            sb.append('\n').append(f3.b(file3).trim()).append('\n');
        }
        if (sb.length() > 65536) {
            sb.setLength(65536);
        }
        return sb.toString();
    }

    public static String a() {
        return ks.a("qjUKmOesMW5juQkvIeySvC6IRAZiCeK8F87We6l/1n4=", "DpSvbsUxFLMmwHtP", "aes", new StringBuilder().append("ttmod_crash_").append(new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss", Locale.US).format(new Date())).append("_").append(Main.MOD_VERSION));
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
