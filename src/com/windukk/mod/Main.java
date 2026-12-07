package com.windukk.mod;

import Z.ac;
import Z.ao;
import Z.b3;
import Z.bg;
import Z.bk;
import Z.cn;
import Z.d7;
import Z.dd;
import Z.df;
import Z.dg;
import Z.e9;
import Z.el;
import Z.f3;
import Z.g6;
import Z.g7;
import Z.h2;
import Z.i7;
import Z.il;
import Z.in;
import Z.io;
import Z.j7;
import Z.k2;
import Z.k7;
import Z.kg;
import Z.l7;
import Z.le;
import Z.lm;
import Z.m5;
import Z.m7;
import Z.mi;
import Z.ml;
import com.windukk.mod.hooks.MandatoryLoginHooks;
import Z.o6;
import Z.of;
import Z.pj;
import Z.pk;
import Z.qd;
import com.windukk.mod.hooks.UnlockLimitsHooks;
import Z.re;
import Z.rf;
import Z.rm;
import Z.sn;
import Z.u2;
import Z.v1;
import Z.v3;
import Z.xl;
import Z.yc;
import com.windukk.mod.hooks.SearchHooks;
import Z.ye;
import Z.z2;
import Z.zh;
import Z.zn;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import com.ss.android.ugc.aweme.utils.CommonUtils;
import com.windukk.hook.HookBridge;
import com.windukk.stable.NativeCrashGuard;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.ScheduledFuture;
import ni.shikatu.kotlin.Metadata;
import ni.shikatu.kotlin.io.FilesKt;
import ni.shikatu.kotlin.jvm.JvmStatic;
import ni.shikatu.kotlin.jvm.internal.Ref;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0007b\u0002\b\fJ\f\u0010\u0011\u001a\u00020\u000eH\u0007b\u0002\b\fJ\u0014\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u0007b\u0002\b\fJ\u001c\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u000eH\u0007b\u0002\b\fJ\u0018\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0015\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0007¢\u0006\u0002\n\u0000R\u0015\u0010\b\u001a\u00020\t8\u0006X\u0087D\u0092\u0002\u0002\b\u0007¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e\u0092\u0002\u0002\b\u0007¢\u0006\u0002\n\u0000Ê\u0001\u0010\b\u001d\u0012\f\b\u001e\u0012\b\b\fJ\u0004\b\b(\u001f¨\u0006\u001c"}, d2 = {"Lcom/windukk/mod/Main;", "", "<init>", "()V", "REAL_VERSION", "", "MOD_VERSION", "Lkotlin/jvm/JvmField;", "versionCode", "", "userAgent", "component", "Lkotlin/jvm/JvmStatic;", "appContext", "Landroid/content/Context;", "mainApplication", "Landroid/app/Application;", "getApplicationContext", "dp", "px", "", "start", "", "application", "baseContext", "registerApiLifecycle", "hooksEnabled", "", "ttmod:mod_release", "Landroid/annotation/SuppressLint;", "value", "StaticFieldLeak"}, k = 1, mv = {2, 4, 0}, xi = 48)
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class Main {
    public static final Main INSTANCE;
    public static final String MOD_VERSION;
    public static final int versionCode;
    public static Context appContext;
    public static Application mainApplication;

    static {
        INSTANCE = new Main();
        MOD_VERSION = "v5.2";
        versionCode = 1795797831;
    }

    public static final String userAgent(String str) {
        String str2 = MOD_VERSION;
        return io.a("pqh3F4jNdKcy2gJ2raFWlMmoVW+X8RlyoUO+4tLxRf8=", "3jvHDF3KmZG0tZpr", "aes", new StringBuilder(), str).append("/").append(str2).append(" (").append(versionCode).append(")").toString();
    }

    @JvmStatic
    public static final void start(Application application, final Context context) {
        ComponentName componentName;
        mainApplication = application;
        appContext = context;
        File filesDir = context.getFilesDir();
        g7.b(FilesKt.resolve(filesDir, "tiktokyoulogs"));
        f3.a((ContextWrapper) application);
        f3.a((Context) application);
        CommonUtils.init(context);
        try {
            HookBridge.disableHiddenApiRestrictions();
        } catch (Throwable th) {
        }
        bg.a(new Runnable() {
            @Override
            public final void run() {
                Main.verifySignature(context);
            }
        });
        ac.a(context);
        l7 l7Var = k7.a;
        int i = UnlockLimitsHooks.a;
        try {
            ArrayList a2 = j7.a(context);
            if (!a2.isEmpty()) {
                String a3 = j7.a();
                int size = a2.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        componentName = null;
                        break;
                    }
                    Object obj = a2.get(i2);
                    i2++;
                    i7 i7Var = (i7) obj;
                    if (i7Var.a.equals(a3)) {
                        componentName = i7Var.b;
                        break;
                    }
                }
                if (componentName == null) {
                    a3 = "default";
                    int size2 = a2.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        Object obj2 = a2.get(i3);
                        i3++;
                        i7 i7Var2 = (i7) obj2;
                        if (i7Var2.a.equals("default")) {
                            componentName = i7Var2.b;
                            break;
                        }
                    }
                }
                if (componentName != null && context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                    j7.a(context, a3);
                }
            }
        } catch (Throwable th2) {
            g7.a(6, "Reconcile failed", th2);
        }
        boolean areHooksDisabled = NativeCrashGuard.areHooksDisabled();
        boolean z = !areHooksDisabled;
        if (areHooksDisabled) {
            g7.a(6, g7.a("Hooks are disabled for this launch after a native crash", new Object[0]), null);
        } else {
            try {
                o6.a();
                mi.c();
                le.a();
                k2.a();
                pj.g();
                ml.a();
                bg.f();
                Z.n.a();
                m7.a();
                v1.h();
                z2.a();
                b3.a();
                ye.a();
                m5.b();
                SearchHooks.a();
                kg.a();
                of.e();
                v3.d();
                qd.i();
                u2.a();
                String[] strArr = el.a;
                el.a(m.a, m.b, (e9) null, (e9) null);
                el.a(com.windukk.mod.i.a, l.a, com.windukk.mod.i.b, com.windukk.mod.i.c);
                il.a();
                df.a();
                rf.a();
                pk.c();
                bk.d();
                yc.a();
                Z.y.a();
                d7.a();
                MandatoryLoginHooks.a();
                Z.b0.a();
                sn.c();
                xl.g();
                lm.a();
                rm.a();
                int i4 = in.a;
                zh.b();
                g6.a();
                h2.c();
                ac.a.getClass();
                if (ac.e().x) {
                    re.b();
                }
            } catch (Exception e2) {
                g7.a(6, g7.a("Exception during hooks setup", new Object[0]), e2);
            }
        }
        dg dgVar = dg.a;
        ac.a.getClass();
        if (!ac.e().H) {
            dg.a.getClass();
            dg.a(0);
        }
        INSTANCE.getClass();
        a(application, z);
    }

    public static final Context getApplicationContext() {
        Context context = appContext;
        if (context != null) {
            return context;
        }
        Context applicationContext = mainApplication.getApplicationContext();
        appContext = applicationContext;
        return applicationContext;
    }

    public static final int dp(float f) {
        return (int) TypedValue.applyDimension(1, f, getApplicationContext().getResources().getDisplayMetrics());
    }

    public static final void verifySignature(Context context) {
        CommonUtils.verifySignatureNative(context);
    }

    public static void a(Application application, boolean z) {
        Handler handler = new Handler(Looper.getMainLooper());
        Ref.IntRef intRef = new Ref.IntRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        application.registerActivityLifecycleCallbacks(new zn(intRef, handler, new Runnable() {
            @Override
            public final void run() {
                Main.a(booleanRef);
            }
        }, booleanRef, z));
    }

    public static final void a(Ref.BooleanRef booleanRef) {
        booleanRef.element = false;
        synchronized (cn.class) {
            ScheduledFuture scheduledFuture = cn.c;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            cn.c = null;
        }
        dd.c();
        ao.a.c();
    }
}
