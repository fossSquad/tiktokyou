package com.windukk.mod;

import Z.ResultCompat;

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
import Z.el;
import Z.f3;
import Z.fs;
import Z.g6;
import Z.g7;
import Z.gs;
import Z.h2;
import Z.i7;
import Z.il;
import Z.in;
import Z.j7;
import Z.js;
import Z.k2;
import Z.kg;
import Z.le;
import Z.lm;
import Z.m5;
import Z.m7;
import Z.mi;
import Z.ml;
import com.windukk.mod.hooks.MandatoryLoginHooks;
import com.windukk.mod.hooks.CommentSelectionHooks;
import Z.o6;
import Z.of;
import Z.pj;
import Z.pk;
import Z.qd;
import com.windukk.mod.hooks.UnlockLimitsHooks;
import Z.qp;
import Z.qs;
import Z.re;
import Z.rf;
import Z.rm;
import com.windukk.mod.hooks.DmFeedHooks;
import Z.rs;
import Z.sn;
import Z.ss;
import Z.u2;
import Z.v1;
import Z.v3;
import Z.xl;
import Z.yc;
import com.windukk.mod.hooks.SearchHooks;
import Z.ye;
import Z.z2;
import Z.zh;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import com.ss.android.ugc.aweme.utils.CommonUtils;
import com.windukk.hook.HookBridge;
import com.windukk.stable.NativeCrashGuard;
import com.windukk.stable.RemoteConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import ni.shikatu.kotlin.Metadata;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.io.FilesKt;
import ni.shikatu.kotlin.jvm.JvmStatic;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Ref;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0007b\u0002\b\fJ\f\u0010\u0011\u001a\u00020\u000eH\u0007b\u0002\b\fJ\u0014\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u0007b\u0002\b\fJ\u001c\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u000eH\u0007b\u0002\b\fJ!\u0010\u0019\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00052\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u001cH\u0082\bJ \u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0015\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0007¢\u0006\u0002\n\u0000R\u0015\u0010\b\u001a\u00020\t8\u0006X\u0087D\u0092\u0002\u0002\b\u0007¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e\u0092\u0002\u0002\b\u0007¢\u0006\u0002\n\u0000Ê\u0001\u0010\b\"\u0012\f\b#\u0012\b\b\fJ\u0004\b\b($¨\u0006!"}, d2 = {"Lcom/windukk/mod/Main;", "", "<init>", "()V", "REAL_VERSION", "", "MOD_VERSION", "Lkotlin/jvm/JvmField;", "versionCode", "", "userAgent", "component", "Lkotlin/jvm/JvmStatic;", "appContext", "Landroid/content/Context;", "mainApplication", "Landroid/app/Application;", "getApplicationContext", "dp", "px", "", "start", "", "application", "baseContext", "installHook", "feature", "install", "Lkotlin/Function0;", "registerApiLifecycle", "hooksEnabled", "", "dmFeedInstalled", "ttmod:mod_release", "Landroid/annotation/SuppressLint;", "value", "StaticFieldLeak"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class Main {
    public static final Main INSTANCE;
    public static final String MOD_VERSION;
    public static final int versionCode;
    public static Context appContext;
    public static Application mainApplication;

    static {
        INSTANCE = new Main();
        MOD_VERSION = "v5.3";
        versionCode = 1797959742;
    }

    public static final void a(Runnable runnable, boolean z, Ref.BooleanRef booleanRef) {
        LinkedHashSet linkedHashSet = gs.a;
        if (!linkedHashSet.isEmpty()) {
            rs rsVar = ss.c;
            fs fsVar = new fs(RemoteConfig.INSTANCE);
            rsVar.getClass();
            List listA = rs.a(fsVar);
            Iterator it = CollectionsKt.toList(linkedHashSet).iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(listA);
            }
        }
        a(z, booleanRef);
        runnable.run();
    }

    public static final void b(Ref.BooleanRef booleanRef) {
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

    @JvmStatic
    public static final void start(Application application, final Context context) {
        ComponentName componentName;
        mainApplication = application;
        appContext = context;
        File filesDir = context.getFilesDir();
        g7.b(FilesKt.resolve(filesDir, "tiktokyoulogs"));
        f3.a(application);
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
        int i = UnlockLimitsHooks.a;
        boolean z = true;
        try {
            ArrayList arrayListA = j7.a(context);
            if (!arrayListA.isEmpty()) {
                String strA = j7.a();
                int size = arrayListA.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        componentName = null;
                        break;
                    }
                    Object obj = arrayListA.get(i2);
                    i2++;
                    i7 i7Var = (i7) obj;
                    if (i7Var.a.equals(strA)) {
                        componentName = i7Var.b;
                        break;
                    }
                }
                if (componentName == null) {
                    strA = "default";
                    int size2 = arrayListA.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj2 = arrayListA.get(i3);
                        i3++;
                        i7 i7Var2 = (i7) obj2;
                        if (i7Var2.a.equals("default")) {
                            componentName = i7Var2.b;
                            break;
                        }
                    }
                }
                if (componentName != null && context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                    j7.a(context, strA);
                }
            }
        } catch (Throwable th2) {
            g7.a(6, "Reconcile failed", th2);
        }
        boolean z2 = !NativeCrashGuard.areHooksDisabled() && RemoteConfig.isFeatureEnabled("hooks");
        if (z2) {
            try {
                if (RemoteConfig.isFeatureEnabled("hooks")) {
                    o6.a();
                }
                if (RemoteConfig.isFeatureEnabled("hooks")) {
                    mi.c();
                }
                if (RemoteConfig.isFeatureEnabled("hooks")) {
                    le.a();
                }
                if (RemoteConfig.isFeatureEnabled("hooks")) {
                    k2.a();
                }
                if (RemoteConfig.isFeatureEnabled("ui_hide")) {
                    pj.g();
                }
                if (RemoteConfig.isFeatureEnabled("hooks")) {
                    ml.a();
                }
                if (RemoteConfig.isFeatureEnabled("hooks")) {
                    bg.f();
                }
                if (RemoteConfig.isFeatureEnabled("hooks")) {
                    Z.n.a();
                }
                if (RemoteConfig.isFeatureEnabled("hooks")) {
                    m7.a();
                }
                if (RemoteConfig.isFeatureEnabled("badges")) {
                    v1.h();
                }
                if (RemoteConfig.isFeatureEnabled("comment_sticker_download")) {
                    z2.a();
                }
                if (RemoteConfig.isFeatureEnabled("config_hooks")) {
                    b3.a();
                }
                if (RemoteConfig.isFeatureEnabled("region_spoof")) {
                    ye.a();
                }
                if (RemoteConfig.isFeatureEnabled("feed")) {
                    m5.b();
                }
                if (RemoteConfig.isFeatureEnabled("dm_feed")) {
                    DmFeedHooks.a.getClass();
                    DmFeedHooks.g();
                } else {
                    z = false;
                }
                try {
                    if (RemoteConfig.isFeatureEnabled("hooks")) {
                        SearchHooks.a();
                    }
                    if (RemoteConfig.isFeatureEnabled("hooks")) {
                        kg.a();
                    }
                    if (RemoteConfig.isFeatureEnabled("search_cleanup")) {
                        of.e();
                    }
                    if (RemoteConfig.isFeatureEnabled("downloads")) {
                        v3.d();
                    }
                    if (RemoteConfig.isFeatureEnabled("hooks")) {
                        qd.i();
                    }
                    if (RemoteConfig.isFeatureEnabled("hooks")) {
                        u2.a();
                    }
                    if (RemoteConfig.isFeatureEnabled("hooks")) {
                        String[] strArr = el.a;
                        CommentSelectionHooks.a();
                        el.a(m.a, m.b, m.c, m.d, null, false);
                        el.a(i.a, l.a, i.b, i.e, i.c, true);
                    }
                    if (RemoteConfig.isFeatureEnabled("hooks")) {
                        il.a();
                    }
                    if (RemoteConfig.isFeatureEnabled("save_photo")) {
                        df.a();
                    }
                    if (RemoteConfig.isFeatureEnabled("hooks")) {
                        rf.a();
                    }
                    if (RemoteConfig.isFeatureEnabled("caption_ad_skip") || RemoteConfig.isFeatureEnabled("audio_banner_skip")) {
                        pk.c();
                    }
                    if (RemoteConfig.isFeatureEnabled("hooks")) {
                        bk.d();
                    }
                    if (RemoteConfig.isFeatureEnabled("hooks")) {
                        yc.a();
                    }
                    if (RemoteConfig.isFeatureEnabled("hooks")) {
                        Z.y.a();
                    }
                    if (RemoteConfig.isFeatureEnabled("hooks")) {
                        d7.a();
                    }
                    if (RemoteConfig.isFeatureEnabled("hooks")) {
                        MandatoryLoginHooks.a();
                    }
                    if (RemoteConfig.isFeatureEnabled("unsent_messages")) {
                        sn.c();
                    }
                    if (RemoteConfig.isFeatureEnabled("ghost_mode")) {
                        xl.g();
                    }
                    if (RemoteConfig.isFeatureEnabled("profile_block_bypass")) {
                        lm.a();
                    }
                    if (RemoteConfig.isFeatureEnabled("profile_cleanup")) {
                        rm.a();
                    }
                    if (RemoteConfig.isFeatureEnabled("hooks")) {
                        int i4 = in.a;
                    }
                    if (RemoteConfig.isFeatureEnabled("hooks")) {
                        zh.b();
                    }
                    if (RemoteConfig.isFeatureEnabled("hooks")) {
                        g6.a();
                    }
                    if (RemoteConfig.isFeatureEnabled("hooks")) {
                        h2.c();
                    }
                    if (RemoteConfig.isFeatureEnabled("hooks")) {
                        ac.a.getClass();
                        if (ac.e().x) {
                            re.b();
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    g7.a(6, g7.a("Exception during hooks setup", new Object[0]), e);
                }
            } catch (Exception e3) {
                e = e3;
                z = false;
            }
        } else {
            g7.a(6, g7.a("Hooks are disabled for this launch", new Object[0]), null);
            z = false;
        }
        dg dgVar = dg.a;
        ac.a.getClass();
        if (!ac.e().H) {
            dg dgVar2 = dg.a;
            dg.a(0);
        }
        INSTANCE.getClass();
        a(application, z2, z);
    }

    public static final String userAgent(String str) {
        String str2 = MOD_VERSION;
        return qp.a("84pSMU5kaVewbBOqZR99vJ7+/F3RlaryfbZjEbXpwV8=", "WF0LqZojjYDVVfIc", "aes", new StringBuilder(), str).append("/").append(str2).append(" (").append(versionCode).append(")").toString();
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

    public static void a(Application application, final boolean z, boolean z2) {
        final Handler handler = new Handler(Looper.getMainLooper());
        Ref.IntRef intRef = new Ref.IntRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        booleanRef2.element = z2;
        final Runnable runnable = new Runnable() {
            @Override
            public final void run() {
                Main.a(booleanRef);
            }
        };
        final Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
        try {
            RemoteConfig.setChangeListener(new Runnable() {
                @Override
                public final void run() {
                    Main.a(handler, runnable, z, booleanRef3);
                }
            });
        } catch (NoSuchMethodError e2) {
            g7.a(4, g7.a("Live Remote Config requires a newer Stable APK", new Object[0]), null);
        }
        a(z, booleanRef3);
        application.registerActivityLifecycleCallbacks(new js(intRef, handler, new Runnable() {
            @Override
            public final void run() {
                Main.b(booleanRef);
            }
        }, booleanRef, booleanRef2, z, runnable));
    }

    public static final void a(Ref.BooleanRef booleanRef) {
        Object obj;
        if (booleanRef.element) {
            try {
                Result.Companion companion = Result.Companion;
                qs.a();
                obj = ResultCompat.constructor(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            Throwable th2 = ResultCompat.exceptionOrNull(obj);
            if (th2 != null) {
                g7.a(6, g7.a("Remote notice failed", new Object[0]), th2);
            }
        }
    }

    public static final void a(boolean z, Ref.BooleanRef booleanRef) {
        Object obj;
        boolean z2 = z && RemoteConfig.isFeatureEnabled("auto_streak");
        if (z2 == booleanRef.element) {
            return;
        }
        booleanRef.element = z2;
        try {
            Result.Companion companion = Result.Companion;
            if (z2) {
                Z.b0.a();
            } else {
                Z.b0.b();
            }
            obj = ResultCompat.constructor(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            g7.a(6, g7.a("Auto streak scheduling failed", new Object[0]), th2);
        }
    }

    public static final void a(Handler handler, final Runnable runnable, final boolean z, final Ref.BooleanRef booleanRef) {
        handler.post(new Runnable() {
            @Override
            public final void run() {
                Main.a(runnable, z, booleanRef);
            }
        });
    }
}
