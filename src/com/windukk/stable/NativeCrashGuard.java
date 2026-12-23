package com.windukk.stable;

import a.g;
import a.i;
import a.j;
import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.windukk.hook.HookBridge;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NativeCrashGuard {
    public static final String REPORT_FILE = "report.txt";

    /* renamed from: a */
    public static volatile boolean f42a;

    /* renamed from: b */
    public static File f43b;

    /* renamed from: c */
    public static File f44c;
    public static boolean d;
    public static boolean e;
    public static volatile boolean f;

    static {
        f = true;
    }

    public static boolean areHooksDisabled() {
        return f42a;
    }

    public static void attachTombstone(Context context, File file) {
        int parseInt;
        int i;
        Object a2;
        if (Build.VERSION.SDK_INT < 30) {
            return;
        }
        File file2 = new File(file, "tombstone.pb");
        if (file2.isFile()) {
            return;
        }
        HashMap c2 = c(new File(file, "report.txt"));
        String str = (String) c2.get("pid");
        if (str != null) {
            try {
                parseInt = Integer.parseInt(str.trim());
            } catch (NumberFormatException e2) {
            }
            i = parseInt;
            String str2 = (String) c(new File(file, "meta.txt")).get("process");
            if (i > 0 || str2 == null || "java".equals(c2.get("kind")) || (a2 = a(context, str2, i, 0L, false)) == null) {
                return;
            }
            a((ApplicationExitInfo) a2, file2);
            return;
        }
        parseInt = -1;
        i = parseInt;
        String str22 = (String) c(new File(file, "meta.txt")).get("process");
        if (i > 0) {
        }
    }

    public static  void b(boolean z) {
        f = false;
        HookBridge.setCrashStartup(false);
        if (z) {
            RemoteConfig.confirmStartup();
        }
        File file = f43b;
        if (file == null || !file.exists() || file.delete()) {
            return;
        }
        Log.w("TTModCrashGuard", "Cannot delete " + file);
    }

    public static boolean disabledHooks(File file) {
        return "1".equals(c(new File(file, "meta.txt")).get("safe_mode"));
    }

    public static void ensureJavaHandler(Runnable runnable) {
        j.a((File) null, runnable);
    }

    public static void markSeen(File file) {
        try {
            a(new File(file, "seen"), Long.toString(System.currentTimeMillis()));
        } catch (IOException e2) {
            Log.w("TTModCrashGuard", "Cannot mark crash report as seen", e2);
        }
    }

    public static List<File> pendingReports(Context context) {
        File[] listFiles = reportsDir(context).listFiles(new FileFilter() {
            @Override
            public final boolean accept(File file2) {
                return file2.isDirectory();
            }
        });
        ArrayList arrayList = new ArrayList();
        if (listFiles != null) {
            Arrays.sort(listFiles, new Comparator() {
                @Override
                public final int compare(Object obj, Object obj2) {
                    int compareTo;
                    compareTo = ((File) obj2).getName().compareTo(((File) obj).getName());
                    return compareTo;
                }
            });
            for (File file : listFiles) {
                if (!new File(file, "seen").exists()) {
                    arrayList.add(file);
                }
            }
        }
        return arrayList;
    }

    public static File reportsDir(Context context) {
        return new File(new File(new File(context.getFilesDir(), "tty_crash"), "native"), "reports");
    }

    public static void a(android.content.Context r16, java.lang.String r17, java.lang.String r18, java.io.File r19, java.util.HashMap r20, boolean r21) {

        throw new UnsupportedOperationException("Method not decompiled: com.windukk.stable.NativeCrashGuard.a(android.content.Context, java.lang.String, java.lang.String, java.io.File, java.util.HashMap, boolean):void");
    }

    public static HashMap c(File file) {
        HashMap hashMap = new HashMap();
        if (!file.isFile()) {
            return hashMap;
        }
        int min = (int) Math.min(file.length(), 8192L);
        byte[] bArr = new byte[min];
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            int i = 0;
            while (i < min) {
                try {
                    int read = fileInputStream.read(bArr, i, min - i);
                    if (read == -1) {
                        break;
                    }
                    i += read;
                } finally {
                }
            }
            String[] split = new String(bArr, 0, i, StandardCharsets.UTF_8).split("\n");
            for (String str : split) {
                if (str.isEmpty()) {
                    break;
                }
                int indexOf = str.indexOf(61);
                if (indexOf > 0) {
                    hashMap.put(str.substring(0, indexOf), str.substring(indexOf + 1));
                }
            }
            fileInputStream.close();
            return hashMap;
        } catch (IOException e2) {
            Log.w("TTModCrashGuard", "Cannot read " + file, e2);
            return hashMap;
        }
    }

    public static void b(File file) {
        File[] listFiles = file.listFiles(new FileFilter() {
            @Override
            public final boolean accept(File file2) {
                return file2.isDirectory();
            }
        });
        if (listFiles != null) {
            if (listFiles.length <= 10) {
                return;
            }
            Arrays.sort(listFiles, new Comparator() {
                @Override
                public final int compare(Object obj, Object obj2) {
                    int compareTo;
                    compareTo = ((File) obj2).getName().compareTo(((File) obj).getName());
                    return compareTo;
                }
            });
            for (int i = 10; i < listFiles.length; i++) {
                a(listFiles[i]);
            }
        }
    }

    public static void a(Context context, i iVar, g gVar) {
        RemoteConfig.boot(context, iVar, gVar, f42a, e, d);
        f42a = RemoteConfig.i || !RemoteConfig.isFeatureEnabled("hooks");
        File file = f44c;
        if (file == null) {
            return;
        }
        try {
            HookBridge.installCrashGuard(file.getAbsolutePath(), true ^ f42a);
            a(f43b, "time_ms=" + System.currentTimeMillis() + "\ndynamic_version=" + RemoteConfig.dynamicVersion() + "\nconfig_revision=" + RemoteConfig.revision() + "\nhooks=" + (f42a ? "0" : "1") + "\n");
        } catch (Throwable th) {
            Log.e("TTModCrashGuard", "Cannot install native crash guard", th);
        }
    }

    public static void a(final boolean z) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public final void run() {
                NativeCrashGuard.b(z);
            }
        }, 15000L);
    }

    public static void a(android.content.Context r18, java.io.File r19, java.lang.String r20, java.lang.String r21, java.io.File r22, java.util.HashMap r23, java.util.Map r24, java.lang.Object r25) {

        throw new UnsupportedOperationException("Method not decompiled: com.windukk.stable.NativeCrashGuard.a(android.content.Context, java.io.File, java.lang.String, java.lang.String, java.io.File, java.util.HashMap, java.util.Map, java.lang.Object):void");
    }

    public static  boolean a(String str, File file, String str2) {
        return str2.startsWith("session_") && str2.endsWith(str);
    }

    public static boolean a(Map map, Map map2) {
        boolean z;
        if (map != null) {
            z = "1".equals(map.get("hooks"));
        } else {
            z = map2 != null && "1".equals(map2.get("hooks"));
        }
        return z && ((map == null || "1".equals(map.get("startup"))) || (map != null && "1".equals(map.get("ttmod_frame"))));
    }

    public static Object a(Context context, String str, int i, long j, boolean z) {
        ActivityManager activityManager;
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        try {
            activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
        } catch (Throwable th) {
            Log.w("TTModCrashGuard", "Cannot read process exit reasons", th);
        }
        if (activityManager == null) {
            return null;
        }
        for (ApplicationExitInfo applicationExitInfo : activityManager.getHistoricalProcessExitReasons(null, 0, 16)) {
            if (applicationExitInfo.getReason() == 5 || (z && applicationExitInfo.getReason() == 4)) {
                if (str.equals(applicationExitInfo.getProcessName()) && (i <= 0 || applicationExitInfo.getPid() == i)) {
                    if (applicationExitInfo.getTimestamp() >= j) {
                        return applicationExitInfo;
                    }
                }
            }
        }
        return null;
    }

    public static void a(ApplicationExitInfo applicationExitInfo, File file) {
        long j;
        InputStream traceInputStream;
        try {
            traceInputStream = applicationExitInfo.getTraceInputStream();
        } catch (Throwable th) {
            th = th;
            j = 0;
        }
        try {
            try {
            } catch (Throwable th2) {
                th = th2;
                Log.w("TTModCrashGuard", "Cannot save tombstone", th);
                if (j == 0) {
                    return;
                } else {
                    return;
                }
            }
            if (traceInputStream == null) {
                Log.w("TTModCrashGuard", "Tombstone is not available yet for pid " + applicationExitInfo.getPid());
                if (traceInputStream != null) {
                    traceInputStream.close();
                    return;
                }
                return;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                try {
                    byte[] bArr = new byte[65536];
                    j = 0;
                    while (j < 16777216) {
                        try {
                            int read = traceInputStream.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, read);
                            j += read;
                        } catch (Throwable th3) {
                            th = th3;
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th4) {
                                th.addSuppressed(th4);
                            }
                            throw th;
                        }
                    }
                    fileOutputStream.close();
                    traceInputStream.close();
                    if (j == 0 || !file.exists() || file.delete()) {
                        return;
                    }
                    Log.w("TTModCrashGuard", "Cannot delete " + file);
                } catch (Throwable th5) {
                    th = th5;
                    if (traceInputStream != null) {
                        try {
                            traceInputStream.close();
                        } catch (Throwable th6) {
                            th.addSuppressed(th6);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                j = 0;
            }
        } catch (Throwable th8) {
            th = th8;
            j = 0;
        }
    }

    public static void a(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                a(file2);
            }
        }
        if (!file.exists() || file.delete()) {
            return;
        }
        Log.w("TTModCrashGuard", "Cannot delete " + file);
    }

    public static String a(Application application) {
        FileInputStream fileInputStream;
        byte[] bArr;
        int i;
        String processName;
        if (Build.VERSION.SDK_INT >= 28 && (processName = Application.getProcessName()) != null && !processName.isEmpty()) {
            return processName;
        }
        try {
            fileInputStream = new FileInputStream("/proc/self/cmdline");
            try {
                bArr = new byte[256];
                int read = fileInputStream.read(bArr);
                i = 0;
                while (i < Math.max(read, 0) && bArr[i] != 0) {
                    i++;
                }
            } finally {
            }
        } catch (IOException e2) {
        }
        if (i > 0) {
            String str = new String(bArr, 0, i, StandardCharsets.UTF_8);
            fileInputStream.close();
            return str;
        }
        fileInputStream.close();
        return application.getPackageName();
    }

    public static void a(File file, File file2, long j) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                long length = randomAccessFile.length();
                if (length > j) {
                    randomAccessFile.seek(length - j);
                }
                byte[] bArr = new byte[65536];
                while (true) {
                    int read = randomAccessFile.read(bArr);
                    if (read == -1) {
                        fileOutputStream.close();
                        randomAccessFile.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void a(File file, String str) {
        FileOutputStream fileOutputStream = new FileOutputStream(file, false);
        try {
            fileOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
