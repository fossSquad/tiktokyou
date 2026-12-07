package com.windukk.stable;

import a.e;
import a.g;
import a.i;
import a.j;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.windukk.hook.HookBridge;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

public final class StableBootstrap {
    public static boolean a;

    public static void a(final g gVar, final e eVar) {
        new Handler(Looper.getMainLooper()).postDelayed(() -> b(gVar, eVar), 10000L);
    }

    public static void a(Application application, Context context, ClassLoader classLoader) throws ReflectiveOperationException {
        Class.forName("com.windukk.mod.Main", true, classLoader).getMethod("start", Application.class, Context.class).invoke(null, application, context);
    }

    public static void b(g gVar, e eVar) {
        try {
            gVar.a(eVar);
            Log.i("TTModBootstrap", "Dynamic module health confirmed (" + eVar.e + ")");
        } catch (IOException e) {
            Log.e("TTModBootstrap", "Cannot confirm dynamic module health", e);
        }
    }

    public static synchronized void start(Application application, Context context) {
        if (a) {
            return;
        }
        a = true;
        j.a = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        startCrashGuard(application, context);
        g gVar = new g(context);
        e eVar = null;
        try {
            e eVarM = gVar.m();
            eVar = eVarM;
            HookBridge.disableHiddenApiRestrictions();
            ClassLoader classLoader = application.getClassLoader();
            i.a(context, classLoader, eVarM.b);
            File file = eVarM.c == null ? null : new File(eVarM.c, "resources");
            ResourceOverlay.a = (file == null || !file.isDirectory()) ? null : file;
            a(application, context, classLoader);
            if (eVarM.d) {
                a(gVar, eVarM);
            } else {
                gVar.a(eVarM);
            }
            Log.i("TTModBootstrap", "Dynamic module started from " + eVarM.a + " (" + eVarM.e + ")");
        } catch (Throwable th) {
            Throwable cause = th;
            if (cause instanceof InvocationTargetException && cause.getCause() != null) {
                cause = cause.getCause();
            }
            Log.e("TTModBootstrap", "Dynamic module startup failed", cause);
            if (eVar != null) {
                gVar.a(eVar, cause);
            }
        }
        NativeCrashGuard.a();
    }

    /**
     * Native crash guard boot, inlined into start() in the original bytecode. A "pending" report
     * written by the native handler, or a startup marker left by a launch that never reached the
     * 15-second mark, means the previous start crashed; NativeCrashGuard.a then keeps hooks off.
     */
    private static void startCrashGuard(Application application, Context context) {
        try {
            String processName = NativeCrashGuard.a(application);
            String safeName = processName.replaceAll("[^A-Za-z0-9._-]", "_");
            File dir = new File(new File(context.getFilesDir(), "tty_crash"), "native");
            if (!dir.isDirectory() && !dir.mkdirs()) {
                return;
            }
            File pending = new File(dir, "pending_" + safeName + ".txt");
            File startup = new File(dir, "startup_" + safeName);
            HashMap pendingMap = pending.isFile() ? NativeCrashGuard.c(pending) : null;
            HashMap startupMap = startup.isFile() ? NativeCrashGuard.c(startup) : null;
            if (pendingMap != null || startupMap != null) {
                String pidText = pendingMap != null ? (String) pendingMap.get("pid") : null;
                int pid = -1;
                if (pidText != null) {
                    try {
                        pid = Integer.parseInt(pidText.trim());
                    } catch (NumberFormatException e) {
                        pid = -1;
                    }
                }
                long timeMs = 0;
                String timeText = startupMap != null ? (String) startupMap.get("time_ms") : null;
                if (timeText != null) {
                    try {
                        timeMs = Long.parseLong(timeText.trim());
                    } catch (NumberFormatException e2) {
                        timeMs = 0;
                    }
                }
                Object exitInfo = NativeCrashGuard.a(context, processName, pid, timeMs);
                if (pendingMap != null || exitInfo != null) {
                    NativeCrashGuard.a = NativeCrashGuard.a(context, dir, safeName, processName, pending, pendingMap, startupMap, exitInfo);
                }
            }
            if (pending.exists() && !pending.delete()) {
                Log.w("TTModCrashGuard", "Cannot delete " + pending);
            }
            NativeCrashGuard.a(startup, "time_ms=" + System.currentTimeMillis() + "\nhooks=" + (NativeCrashGuard.a ? "0" : "1") + "\n");
            NativeCrashGuard.b = startup;
            if (NativeCrashGuard.a) {
                Log.w("TTModCrashGuard", "Native crash during the previous start, hooks are disabled for this launch");
            }
            HookBridge.installCrashGuard(pending.getAbsolutePath(), !NativeCrashGuard.a);
        } catch (Throwable th) {
            Log.e("TTModCrashGuard", "Native crash guard boot failed", th);
        }
    }
}
