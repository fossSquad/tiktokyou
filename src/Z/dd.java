package Z;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.widget.Toast;
import com.windukk.mod.Main;
import com.windukk.stable.DynamicStatus;
import com.windukk.stable.DynamicUpdates;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.TuplesKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.MapsKt;
import ni.shikatu.kotlin.text.StringsKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class dd {
    public static final dd a;
    public static final ScheduledExecutorService b;
    public static final Handler c;
    public static ScheduledFuture d;
    public static final String e;
    public static volatile Throwable f;
    public static final String g;

    static {
        a = new dd();
        e = zm.b("api/v1/updates");
        g = Main.userAgent("Updates");
        b = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() {
            @Override
            public final Thread newThread(Runnable runnable) {
                return dd.a(runnable);
            }
        });
        c = new Handler(Looper.getMainLooper());
    }

    public static final Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, "TTModOta");
        thread.setDaemon(true);
        return thread;
    }

    public static final void b() {
        a.getClass();
        a(false, (bd) null);
    }

    public static final synchronized void c() {
        synchronized (dd.class) {
            ScheduledFuture scheduledFuture = d;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            d = null;
        }
    }

    public static final Unit d(Context context, ad adVar) {
        a.getClass();
        a(context, adVar, true);
        return Unit.INSTANCE;
    }

    public static final synchronized void a() {
        synchronized (dd.class) {
            ScheduledFuture scheduledFuture = d;
            if (scheduledFuture == null || scheduledFuture.isDone()) {
                d = b.schedule(new Runnable() {
                    @Override
                    public final void run() {
                        dd.b();
                    }
                }, q.a(), TimeUnit.MILLISECONDS);
            }
        }
    }

    public static final void b(bd bdVar) {
        a.getClass();
        a(true, bdVar);
    }

    public static final cd b(boolean z) {
        a.getClass();
        return a(z);
    }

    public static void c(final Context context, final ad adVar) {
        try {
            t.a(new Callable() {
                @Override
                public final Object call() {
                    return dd.d(context, adVar);
                }
            });
        } catch (Throwable th) {
            g7.a(6, g7.a("OTA install failed dynamic=%d", new Object[]{Long.valueOf(adVar.b)}), th);
            c.post(new Runnable() {
                @Override
                public final void run() {
                    dd.b(context);
                }
            });
        }
    }

    public static final void b(Context context, ad adVar) {
        a.getClass();
        c(context, adVar);
    }

    public static final void b(Context context) {
        Toast.makeText(context, k7.a("ota_install_failed"), 0).show();
    }

    public static final synchronized void a(final bd bdVar) {
        synchronized (dd.class) {
            ScheduledFuture scheduledFuture = d;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            d = null;
            b.execute(new Runnable() {
                @Override
                public final void run() {
                    dd.b(bdVar);
                }
            });
        }
    }

    public static void a(final boolean z, final bd bdVar) {
        final cd cdVar;
        f = null;
        try {
            cdVar = (cd) t.a(new Callable() {
                @Override
                public final Object call() {
                    return dd.b(z);
                }
            });
        } catch (Throwable th) {
            f = th;
            g7.a(6, g7.a("OTA check failed", new Object[0]), th);
            cdVar = cd.d;
        }
        if (cdVar != cd.d) {
            try {
                Result.Companion companion = Result.Companion;
                Main.getApplicationContext().getSharedPreferences("tty_ota_catalog", 0).edit().putLong("checked_at", System.currentTimeMillis()).apply();
                ResultCompat.constructor(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                ResultCompat.constructor(ResultKt.createFailure(th2));
            }
        }
        String lowerCase = cdVar.name().toLowerCase(Locale.ROOT);
        ao aoVar = ao.a;
        ao.a.a(ao.d, dm.a("phLtZ9KhPDltQkII28dMSBI1tRJ5ls9O0+MxHrAMf7c=", "U5h4sczKvnvOl21y", "aes", new StringBuilder(), lowerCase), 32);
        if (bdVar != null) {
            c.post(new Runnable() {
                @Override
                public final void run() {
                    dd.a(bdVar, cdVar);
                }
            });
        }
    }

    public static final void a(bd bdVar, cd cdVar) {
        bdVar.a(cdVar);
    }

    public static cd a(boolean z) {
        ArrayList a2;
        boolean z2;
        boolean z3;
        String str;
        URI uri;
        String host;
        final Context a3 = Main.getApplicationContext();
        String str2 = "aes";
        SharedPreferences sharedPreferences = a3.getSharedPreferences("tty_ota_catalog", 0);
        String string = sharedPreferences.getString("body", null);
        String string2 = sharedPreferences.getString("etag", null);
        if (string == null) {
            string2 = null;
        }
        s a4 = t.a(e, g, string2, 65536, MapsKt.plus(a(a3), MapsKt.mapOf(TuplesKt.to("Cache-Control", "no-cache"))));
        if (a4.a == 304 && string != null) {
            a2 = bo.a(string);
        } else {
            String a5 = a4.a();
            if (a5 != null) {
                String obj = StringsKt.trim(a5).toString();
                a2 = bo.a(obj);
                sharedPreferences.edit().putString("body", obj).putString("etag", a4.c).apply();
            } else {
                throw new IllegalStateException("Required value was null.".toString());
            }
        }
        long stableApiVersion = DynamicUpdates.stableApiVersion();
        long workingDynamicVersion = DynamicUpdates.workingDynamicVersion(a3);
        long highestAcceptedVersion = DynamicUpdates.highestAcceptedVersion(a3);
        long otaVersionFloor = DynamicUpdates.otaVersionFloor(a3);
        g7.a(4, g7.a("OTA catalog=%d stable=%d working=%d highest=%d floor=%d manual=%s", new Object[]{Integer.valueOf(a2.size()), Long.valueOf(stableApiVersion), Long.valueOf(workingDynamicVersion), Long.valueOf(highestAcceptedVersion), Long.valueOf(otaVersionFloor), Boolean.valueOf(z)}), null);
        if (highestAcceptedVersion > otaVersionFloor) {
            g7.a(4, g7.a("OTA: quarantined dynamic=%d can be installed again", new Object[]{Long.valueOf(highestAcceptedVersion)}), null);
        }
        int size = a2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = a2.get(i);
            i++;
            ad adVar = (ad) obj2;
            g7.a(4, g7.a("OTA entry stable=%d dynamic=%d url=%s", new Object[]{Long.valueOf(adVar.a), Long.valueOf(adVar.b), adVar.c}), null);
            str2 = str2;
        }
        String str3 = str2;
        int size2 = a2.size();
        final ad adVar2 = null;
        int i2 = 0;
        while (i2 < size2) {
            int i3 = i2 + 1;
            ad adVar3 = (ad) a2.get(i2);
            if (adVar3.a != stableApiVersion) {
                str = str3;
            } else if (adVar3.b <= otaVersionFloor) {
                str = str3;
            } else {
                String str4 = adVar3.c;
                try {
                    uri = new URI(str4);
                } catch (Throwable th) {
                    str = str3;
                }
                if (!StringsKt.equals("https", uri.getScheme(), true) || (host = uri.getHost()) == null) {
                    str = str3;
                } else if (StringsKt.isBlank(host)) {
                    str = str3;
                } else {
                    if (adVar2 != null) {
                        str = str3;
                        if (adVar3.b > adVar2.b) {
                        }
                    } else {
                        str = str3;
                    }
                    adVar2 = adVar3;
                    i2 = i3;
                    str3 = str;
                }
            }
            i2 = i3;
            str3 = str;
        }
        int size3 = a2.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size3) {
                z2 = false;
                break;
            }
            Object obj3 = a2.get(i4);
            i4++;
            if (((ad) obj3).a > stableApiVersion) {
                z2 = true;
                break;
            }
        }
        if (adVar2 != null && z) {
            ck.a(new Runnable() {
                @Override
                public final void run() {
                    dd.a(a3, adVar2);
                }
            });
            return cd.f;
        }
        ac.a.getClass();
        boolean z4 = ac.e().H && ac.e().F;
        if (adVar2 != null && z4) {
            try {
                a(a3, adVar2, false);
                return cd.b;
            } catch (Throwable th2) {
                f = th2;
                g7.a(6, g7.a("OTA install failed dynamic=%d", new Object[]{Long.valueOf(adVar2.b)}), th2);
                z3 = true;
            }
        } else if (adVar2 != null) {
            g7.a(4, g7.a("OTA: skip download dynamic=%d (consent/auto-update)", new Object[]{Long.valueOf(adVar2.b)}), null);
            z3 = false;
        } else {
            z3 = false;
            g7.a(4, g7.a("OTA: no matching dynamic package", new Object[0]), null);
        }
        if (!z2) {
            return z3 ? cd.d : cd.a;
        }
        boolean z5 = sf.j;
        ck.b(z);
        return cd.c;
    }

    public static final void a(final Context context, final ad adVar) {
        b.execute(new Runnable() {
            @Override
            public final void run() {
                dd.b(context, adVar);
            }
        });
    }

    public static void a(Context context, ad adVar, boolean z) {
        File file = new File(context.getCacheDir(), "tty_ota");
        if (!file.isDirectory() && !file.mkdirs()) {
            throw new IOException("Cannot create OTA cache directory");
        }
        File file2 = new File(file, "update.ttydyn");
        try {
            g7.a(4, g7.a("OTA: downloading stable=%d dynamic=%d", new Object[]{Long.valueOf(adVar.a), Long.valueOf(adVar.b)}), null);
            t.a(adVar.c, file2, g, a(context));
            DynamicUpdates.importPackage(context, file2);
            DynamicStatus status = DynamicUpdates.getStatus(context);
            if (status.pendingSha256 != null) {
                g7.a(4, g7.a("OTA: pending dynamic=%d sha=%s", new Object[]{Long.valueOf(adVar.b), status.pendingSha256}), null);
                ck.a(z);
                if (!file2.exists() || file2.delete()) {
                    return;
                }
                g7.a(6, g7.a("OTA: cannot delete %s", new Object[]{file2.getAbsolutePath()}), null);
                return;
            }
            throw new IOException("OTA package was not committed to the pending slot");
        } catch (Throwable th) {
            if (file2.exists() && !file2.delete()) {
                g7.a(6, g7.a("OTA: cannot delete %s", new Object[]{file2.getAbsolutePath()}), null);
            }
            throw th;
        }
    }

    public static Map a(Context context) {
        String decrypt;
        ac.a.getClass();
        if (ac.e().E) {
            decrypt = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } else {
            decrypt = "anonymous";
        }
        return (decrypt == null || StringsKt.isBlank(decrypt)) ? MapsKt.emptyMap() : MapsKt.mapOf(TuplesKt.to("X-SSAID", decrypt));
    }
}
