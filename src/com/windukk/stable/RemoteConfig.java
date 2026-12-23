package com.windukk.stable;

import a.b;
import a.m;
import android.content.SharedPreferences;
import c.a;
import c.c;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import ni.shikatu.kotlin.Lazy;
import ni.shikatu.kotlin.LazyKt;
import ni.shikatu.kotlin.Metadata;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.JvmStatic;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.text.Regex;
import ni.shikatu.okhttp3.OkHttpClient;
import ni.shikatu.okhttp3.internal.url._UrlKt;

@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\"\u001a\u00020\u0007H\u0007b\u0002\b#J\f\u0010$\u001a\u00020\u0007H\u0007b\u0002\b#J\f\u0010%\u001a\u00020 H\u0007b\u0002\b#J\u0014\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020\u0005H\u0007b\u0002\b#J\u000e\u0010(\u001a\u0004\u0018\u00010\u0005H\u0007b\u0002\b#J\u0014\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001eH\u0007b\u0002\b#JJ\u0010,\u001a\u00020*2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020 2\u0006\u00104\u001a\u00020 2\u0006\u00105\u001a\u00020 H\u0001b\u0002\b#b\f\b6\u0012\b\b7\u0012\u0004\b\b(,J\f\u00108\u001a\u00020*H\u0007b\u0002\b#J\f\u00109\u001a\u00020*H\u0007b\u0002\b#J\u001e\u0010:\u001a\u00020*2\b\u0010;\u001a\u0004\u0018\u00010\u00052\u0006\u0010<\u001a\u00020 H\u0007b\u0002\b#J\u001a\u0010=\u001a\u00020*2\u0006\u0010>\u001a\u00020\u00052\b\u0010?\u001a\u0004\u0018\u00010\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n8\u0006X\u0087\u0004\u0092\u0002\u0002\b\u000b¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/windukk/stable/RemoteConfig;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "TAG", _UrlKt.FRAGMENT_ENCODE_SET, "INTERVAL", _UrlKt.FRAGMENT_ENCODE_SET, "BACKOFF", "HOSTS", _UrlKt.FRAGMENT_ENCODE_SET, "Lkotlin/jvm/JvmField;", "worker", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "fetching", "Ljava/util/concurrent/atomic/AtomicBoolean;", "client", "Lokhttp3/OkHttpClient;", "getClient", "()Lokhttp3/OkHttpClient;", "client$delegate", "Lkotlin/Lazy;", "target", "Lcom/windukk/stable/format/ConfigTarget;", "prefs", "Landroid/content/SharedPreferences;", "running", "Lcom/windukk/stable/RunningConfig;", "onChange", "Ljava/lang/Runnable;", "ready", _UrlKt.FRAGMENT_ENCODE_SET, "recovering", "revision", "Lkotlin/jvm/JvmStatic;", "dynamicVersion", "isRecovering", "isFeatureEnabled", "id", "payload", "setChangeListener", _UrlKt.FRAGMENT_ENCODE_SET, "listener", "boot", "context", "Landroid/content/Context;", "store", "Lcom/windukk/stable/DynamicStore;", "selection", "Lcom/windukk/stable/DynamicStore$Selection;", "crashed", "startupCrash", "mainProcess", "Lkotlin/jvm/JvmName;", "name", "retryNextLaunch", "confirmStartup", "refresh", "expectedEtag", "force", "fetch", "host", "etag", "ttmod:stable_release"}, k = 1, mv = {2, 4, 0}, xi = 48)

public final class RemoteConfig {
    public static final List<String> HOSTS;
    public static final RemoteConfig INSTANCE;

    /* renamed from: a, reason: collision with root package name */
    public static final ExecutorService f45a;

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f46b;

    /* renamed from: c, reason: collision with root package name */
    public static final Lazy f47c;
    public static c d;
    public static SharedPreferences e;
    public static volatile m f;
    public static volatile Runnable g;
    public static volatile boolean h;
    public static volatile boolean i;

    static {
        INSTANCE = new RemoteConfig();
        HOSTS = CollectionsKt.listOf((Object[]) new String[]{"https://api.ttyou.app/", "https://tyfb.yze.ee/"});
        f45a = Executors.newSingleThreadExecutor(new ThreadFactory() {
            @Override
            public final Thread newThread(Runnable runnable) {
                return RemoteConfig.a(runnable);
            }
        });
        f46b = new AtomicBoolean();
        f47c = LazyKt.lazy(new Function0() {
            @Override
            public final Object invoke() {
                return RemoteConfig.a();
            }
        });
        f = new m(new b(null, null, false, false));
    }

    public static final Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, "TTModConfig");
        thread.setDaemon(true);
        return thread;
    }

    @ni.shikatu.kotlin.jvm.JvmStatic

    public static final void boot(android.content.Context r20, a.i r21, a.g r22, boolean r23, boolean r24, boolean r25) {

        throw new UnsupportedOperationException("Method not decompiled: com.windukk.stable.RemoteConfig.boot(android.content.Context, a.i, a.g, boolean, boolean, boolean):void");
    }

    @JvmStatic
    public static final void confirmStartup() {
        if (h) {
            b bVar = f.f21a;
            c.b bVar2 = bVar.f5a;
            SharedPreferences sharedPreferences = null;
            if (bVar2 == null || !bVar.d) {
                bVar2 = null;
            }
            if (bVar2 == null) {
                return;
            }
            SharedPreferences sharedPreferences2 = e;
            if (sharedPreferences2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
            } else {
                sharedPreferences = sharedPreferences2;
            }
            sharedPreferences.edit().putString("good", bVar2.f24a).remove("trial").apply();
        }
    }

    @JvmStatic
    public static final long dynamicVersion() {
        c cVar = d;
        if (cVar == null) {
            return 0L;
        }
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("target");
            cVar = null;
        }
        return cVar.f28b;
    }

    @JvmStatic
    public static final boolean isFeatureEnabled(String str) {
        Set set;
        Intrinsics.checkNotNullParameter(str, "id");
        m mVar = f;
        mVar.getClass();
        Intrinsics.checkNotNullParameter(str, "id");
        c.b bVar = mVar.f22b;
        return bVar == null || (set = bVar.f26c) == null || !(set.contains("hooks") || set.contains(str));
    }

    @JvmStatic
    public static final boolean isRecovering() {
        return i;
    }

    @JvmStatic
    public static final String payload() {
        c.b bVar = f.f22b;
        if (bVar != null) {
            return bVar.f24a;
        }
        return null;
    }

    @JvmStatic
    public static final void refresh(final String str, final boolean z) {
        if (h && f46b.compareAndSet(false, true)) {
            f45a.execute(new Runnable() {
                @Override
                public final void run() {
                    RemoteConfig.a(str, z);
                }
            });
        }
    }

    @JvmStatic
    public static final void retryNextLaunch() {
        if (h) {
            SharedPreferences sharedPreferences = e;
            if (sharedPreferences == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefs");
                sharedPreferences = null;
            }
            sharedPreferences.edit().putBoolean("hold", false).apply();
        }
    }

    @JvmStatic
    public static final long revision() {
        c.b bVar = f.f22b;
        if (bVar != null) {
            return bVar.f25b;
        }
        return 0L;
    }

    @JvmStatic
    public static final void setChangeListener(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "listener");
        g = runnable;
    }

    public static final OkHttpClient a() {
        return new OkHttpClient.Builder().followRedirects(false).followSslRedirects(false).callTimeout(8L, TimeUnit.SECONDS).build();
    }

    public static final c.b a(String str) {
        Object m6constructorimpl;
        SharedPreferences sharedPreferences = e;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        String string = sharedPreferences.getString(str, null);
        if (string == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            Regex regex = c.b.e;
            c cVar = d;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("target");
                cVar = null;
            }
            m6constructorimpl = ResultCompat.constructor(a.a(string, cVar));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m6constructorimpl = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        return (c.b) (ResultCompat.isFailure(m6constructorimpl) ? null : m6constructorimpl);
    }

    public static final void a(java.lang.String r12, boolean r13) {

        throw new UnsupportedOperationException("Method not decompiled: com.windukk.stable.RemoteConfig.a(java.lang.String, boolean):void");
    }

    public static void a(java.lang.String r13, java.lang.String r14) {

        throw new UnsupportedOperationException("Method not decompiled: com.windukk.stable.RemoteConfig.a(java.lang.String, java.lang.String):void");
    }
}
