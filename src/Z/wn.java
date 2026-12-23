package Z;

import android.content.SharedPreferences;
import com.windukk.mod.Main;
import java.util.TimeZone;
import java.util.concurrent.ThreadLocalRandom;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;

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
        return !(b2 != null && b2.getLong(new StringBuilder().append("day_").append(str).toString(), Long.MIN_VALUE) == c());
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
