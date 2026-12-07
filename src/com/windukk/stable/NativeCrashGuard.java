package com.windukk.stable;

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
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-69448eb6f2504119d311518b317409d872b3ae8e2f56c21957484f4f1da54b46 */
/* loaded from: classes58.dex of TikTok You 5.2 (47.9.3) */
public final class NativeCrashGuard {
    public static final String REPORT_FILE = "report.txt";

    /** Set at startup when the previous launch died in native code with hooks active: hooks stay off. */
    public static volatile boolean a;

    /** The startup marker file; deleted once the app has stayed up for 15 seconds. */
    public static File b;

    public static boolean $r8$lambda$phMJnUSDNE1oaCR8Amcd4RFLhw0(File file) {
        return file.isDirectory();
    }

    public static int a(File file, File file2) {
        return file2.getName().compareTo(file.getName());
    }

    public static Object a(Context context, String str, int i, long j) {
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
            if (activityManager == null) {
                return null;
            }
            for (ApplicationExitInfo applicationExitInfo : activityManager.getHistoricalProcessExitReasons(null, 0, 16)) {
                if (applicationExitInfo.getReason() == 5 && str.equals(applicationExitInfo.getProcessName())) {
                    if (i > 0) {
                        if (applicationExitInfo.getPid() == i) {
                            return applicationExitInfo;
                        }
                    } else if (applicationExitInfo.getTimestamp() >= j) {
                        return applicationExitInfo;
                    }
                }
            }
        } catch (Throwable th) {
            Log.w("TTModCrashGuard", "Cannot read process exit reasons", th);
        }
        return null;
    }

    public static String a(Application application) {
        String processName;
        if (Build.VERSION.SDK_INT >= 28 && (processName = Application.getProcessName()) != null && !processName.isEmpty()) {
            return processName;
        }
        try (FileInputStream fileInputStream = new FileInputStream("/proc/self/cmdline")) {
            byte[] bArr = new byte[256];
            int read = fileInputStream.read(bArr);
            int i = 0;
            while (i < Math.max(read, 0) && bArr[i] != 0) {
                i++;
            }
            if (i > 0) {
                return new String(bArr, 0, i, StandardCharsets.UTF_8);
            }
        } catch (IOException e) {
        }
        return application.getPackageName();
    }

    public static void a() {
        new Handler(Looper.getMainLooper()).postDelayed(NativeCrashGuard::b, 15000L);
    }

    public static void a(ApplicationExitInfo applicationExitInfo, File file) {
        long j = 0;
        try (InputStream traceInputStream = applicationExitInfo.getTraceInputStream()) {
            if (traceInputStream == null) {
                Log.w("TTModCrashGuard", "Tombstone is not available yet for pid " + applicationExitInfo.getPid());
                return;
            }
            try (FileOutputStream fileOutputStream = new FileOutputStream(file)) {
                byte[] bArr = new byte[65536];
                while (j < 16777216) {
                    int read = traceInputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, read);
                    j += (long) read;
                }
            }
        } catch (Throwable th) {
            Log.w("TTModCrashGuard", "Cannot save tombstone", th);
        }
        if (j == 0 && file.exists() && !file.delete()) {
            Log.w("TTModCrashGuard", "Cannot delete " + file);
        }
    }

    public static void a(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                a(file2);
            }
        }
        if (file.exists() && !file.delete()) {
            Log.w("TTModCrashGuard", "Cannot delete " + file);
        }
    }

    public static void a(File file, File file2, long j) throws IOException {
        try (RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
             FileOutputStream fileOutputStream = new FileOutputStream(file2)) {
            long length = randomAccessFile.length();
            if (length > j) {
                randomAccessFile.seek(length - j);
            }
            byte[] bArr = new byte[65536];
            while (true) {
                int read = randomAccessFile.read(bArr);
                if (read == -1) {
                    return;
                }
                fileOutputStream.write(bArr, 0, read);
            }
        }
    }

    public static void a(File file, String str) throws IOException {
        try (FileOutputStream fileOutputStream = new FileOutputStream(file, false)) {
            fileOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
        }
    }

    public static boolean a(Context context, File file, String str, String str2, File file2, HashMap map, HashMap map2, Object obj) throws IOException {
        boolean zEquals;
        int pid;
        boolean z = true;
        if (map != null) {
            zEquals = "1".equals(map.get("hooks"));
        } else {
            zEquals = map2 != null && "1".equals(map2.get("hooks"));
        }
        boolean z2 = map == null || "1".equals(map.get("startup"));
        boolean z3 = map != null && "1".equals(map.get("ttmod_frame"));
        if (!zEquals || (!z2 && !z3)) {
            z = false;
        }
        File file3 = new File(file, "reports");
        File file4 = new File(file3, new SimpleDateFormat("yyyyMMdd-HHmmss-SSS", Locale.US).format(new Date()) + "_" + str);
        if (!file4.isDirectory() && !file4.mkdirs()) {
            throw new IOException("Cannot create " + file4);
        }
        File file5 = new File(file4, "report.txt");
        if (map != null && !file2.renameTo(file5)) {
            a(file2, file5, Long.MAX_VALUE);
        }
        String str3 = map != null ? (String) map.get("pid") : null;
        if (str3 != null) {
            try {
                pid = Integer.parseInt(str3.trim());
            } catch (NumberFormatException e) {
                pid = -1;
            }
        } else {
            pid = -1;
        }
        if (obj != null && Build.VERSION.SDK_INT >= 30) {
            ApplicationExitInfo applicationExitInfo = (ApplicationExitInfo) obj;
            if (pid <= 0) {
                pid = applicationExitInfo.getPid();
            }
            a(new File(file4, "exit_info.txt"), applicationExitInfo.toString() + "\n");
            if (map == null) {
                a(file5, "signal=?\npid=" + applicationExitInfo.getPid() + "\nstartup=1\nhooks=" + (zEquals ? "1" : "0") + "\ncontext=no in-process report, see " + "tombstone.pb" + "\n\n" + applicationExitInfo.getDescription() + "\n");
            }
            a(applicationExitInfo, new File(file4, "tombstone.pb"));
        }
        File file6 = new File(context.getFilesDir(), "tiktokyoulogs");
        if (pid > 0) {
            final String str4 = "_pid" + pid + ".log";
            File[] fileArrListFiles = file6.listFiles((file7, str5) -> a(str4, file7, str5));
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                Arrays.sort(fileArrListFiles, NativeCrashGuard::c);
                a(fileArrListFiles[0], new File(file4, "session.log"), 524288L);
            }
        }
        File file7 = new File(file6, "ttmod-native.log");
        if (file7.isFile()) {
            a(file7, new File(file4, "ttmod-native.log"), 524288L);
        }
        a(new File(file4, "meta.txt"), "process=" + str2 + "\nsafe_mode=" + (z ? "1" : "0") + "\nstable_version=" + 1795797831 + "\nandroid=" + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")\ndevice=" + Build.MANUFACTURER + " " + Build.MODEL + "\nfingerprint=" + Build.FINGERPRINT + "\nabis=" + Arrays.toString(Build.SUPPORTED_ABIS) + "\n");
        b(file3);
        return z;
    }

    public static boolean a(String str, File file, String str2) {
        return str2.startsWith("session_") && str2.endsWith(str);
    }

    public static boolean areHooksDisabled() {
        return a;
    }

    public static void attachTombstone(Context context, File file) {
        if (Build.VERSION.SDK_INT < 30) {
            return;
        }
        File file2 = new File(file, "tombstone.pb");
        if (file2.isFile()) {
            return;
        }
        String str = (String) c(new File(file, "report.txt")).get("pid");
        int i = -1;
        if (str != null) {
            try {
                i = Integer.parseInt(str.trim());
            } catch (NumberFormatException e) {
                i = -1;
            }
        }
        String str2 = (String) c(new File(file, "meta.txt")).get("process");
        if (i <= 0 || str2 == null) {
            return;
        }
        Object objA = a(context, str2, i, 0L);
        if (objA != null) {
            a((ApplicationExitInfo) objA, file2);
        }
    }

    public static int b(File file, File file2) {
        return file2.getName().compareTo(file.getName());
    }

    public static void b() {
        HookBridge.setCrashStartup(false);
        File file = b;
        if (file != null && file.exists() && !file.delete()) {
            Log.w("TTModCrashGuard", "Cannot delete " + file);
        }
    }

    public static void b(File file) {
        File[] listFiles = file.listFiles(new NativeCrashGuard$$ExternalSyntheticLambda1());
        if (listFiles == null || listFiles.length <= 10) {
            return;
        }
        Arrays.sort(listFiles, NativeCrashGuard::a);
        for (int i = 10; i < listFiles.length; i++) {
            a(listFiles[i]);
        }
    }

    public static int c(File file, File file2) {
        return file2.getName().compareTo(file.getName());
    }

    public static HashMap c(File file) {
        HashMap hashMap = new HashMap();
        if (!file.isFile()) {
            return hashMap;
        }
        int min = (int) Math.min(file.length(), 8192L);
        byte[] bArr = new byte[min];
        try (FileInputStream fileInputStream = new FileInputStream(file)) {
            int i = 0;
            while (i < min) {
                int read = fileInputStream.read(bArr, i, min - i);
                if (read == -1) {
                    break;
                }
                i += read;
            }
            for (String str : new String(bArr, 0, i, StandardCharsets.UTF_8).split("\n")) {
                if (str.isEmpty()) {
                    break;
                }
                int indexOf = str.indexOf(61);
                if (indexOf > 0) {
                    hashMap.put(str.substring(0, indexOf), str.substring(indexOf + 1));
                }
            }
        } catch (IOException e) {
            Log.w("TTModCrashGuard", "Cannot read " + file, e);
        }
        return hashMap;
    }

    public static boolean disabledHooks(File file) {
        return "1".equals(c(new File(file, "meta.txt")).get("safe_mode"));
    }

    public static void markSeen(File file) {
        try {
            a(new File(file, "seen"), Long.toString(System.currentTimeMillis()));
        } catch (IOException e) {
            Log.w("TTModCrashGuard", "Cannot mark native crash report as seen", e);
        }
    }

    public static List<File> pendingReports(Context context) {
        File[] listFiles = reportsDir(context).listFiles(new NativeCrashGuard$$ExternalSyntheticLambda1());
        ArrayList arrayList = new ArrayList();
        if (listFiles != null) {
            Arrays.sort(listFiles, NativeCrashGuard::b);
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
}
