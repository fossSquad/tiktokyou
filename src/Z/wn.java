package Z;

import android.content.SharedPreferences;
import com.windukk.mod.Main;
import java.util.TimeZone;
import java.util.concurrent.ThreadLocalRandom;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class wn {
    public static final wn a;
    public static final TimeZone b;

    static {
        a = new wn();
        TimeZone timeZone = TimeZone.getTimeZone("Europe/Moscow");
        b = timeZone;
    }

    public static final boolean a(String str) {
        a.getClass();
        SharedPreferences b2 = b();
        return !(b2 != null && b2.getLong(dm.a("gRJ10rImgj35f3ujIT4uro/iTxlLik3yVP8qvtZUBlM=", "dTB5XbyzaC3VNdbJ", "aes", new StringBuilder(), str), Long.MIN_VALUE) == c());
    }

    public static SharedPreferences b() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor(Main.getApplicationContext().getSharedPreferences("tty_schedule", 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        if (ResultCompat.isFailure(obj)) {
            obj = null;
        }
        return (SharedPreferences) obj;
    }

    public static long c() {
        long currentTimeMillis = System.currentTimeMillis();
        return Math.floorDiv(currentTimeMillis + b.getOffset(currentTimeMillis), 86400000L);
    }

    public static final long a() {
        long j;
        synchronized (wn.class) {
            a.getClass();
            SharedPreferences b2 = b();
            j = 0;
            if (b2 != null) {
                long j2 = b2.getLong("install_seed", -1L);
                if (j2 < 0) {
                    j2 = ThreadLocalRandom.current().nextLong(Long.MAX_VALUE);
                    b2.edit().putLong("install_seed", j2).apply();
                }
                j = j2 % 7200000;
            }
        }
        return 86400000 - j;
    }
}
