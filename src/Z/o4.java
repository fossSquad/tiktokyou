package Z;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.text.StringsKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class o4 {
    public static final o4 a;
    public static final ExecutorService b;
    public static final Handler c;
    public static final ConcurrentHashMap d;

    static {
        a = new o4();
        b = Executors.newSingleThreadExecutor(new ThreadFactory() {
            @Override
            public final Thread newThread(Runnable runnable) {
                return o4.a(runnable);
            }
        });
        c = new Handler(Looper.getMainLooper());
        d = new ConcurrentHashMap();
    }

    public static final Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable, "TikTokYou-DownloadWeb");
        thread.setDaemon(true);
        return thread;
    }

    public static void a(Aweme aweme, final Video video, final Function1 function1) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = ResultCompat.constructor(aweme.aid);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        final String str = null;
        if (ResultCompat.isFailure(obj)) {
            obj = null;
        }
        String str2 = (String) obj;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            str = str2;
        }
        if (str == null) {
            function1.invoke(CollectionsKt.emptyList());
            return;
        }
        ConcurrentHashMap concurrentHashMap = d;
        n4 n4Var = (n4) concurrentHashMap.get(str);
        if (n4Var != null) {
            if (SystemClock.elapsedRealtime() - n4Var.b <= (!n4Var.a.isEmpty() ? 600000L : 60000L)) {
                function1.invoke(n4Var.a);
                return;
            }
            concurrentHashMap.remove(str, n4Var);
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final Function1 function12 = new Function1() {
            public final Object invoke(Object obj2) {
                return o4.a(atomicBoolean, function1, (List) obj2);
            }
        };
        c.postDelayed(new Runnable() {
            @Override
            public final void run() {
                o4.a(atomicBoolean, str, function1);
            }
        }, 2500L);
        b.execute(new Runnable() {
            @Override
            public final void run() {
                o4.a(str, function12, video);
            }
        });
    }

    public static final Unit a(AtomicBoolean atomicBoolean, final Function1 function1, final List list) {
        if (atomicBoolean.compareAndSet(false, true)) {
            c.post(new Runnable() {
                @Override
                public final void run() {
                    o4.a(function1, list);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final void a(Function1 function1, List list) {
        function1.invoke(list);
    }

    public static final void a(AtomicBoolean atomicBoolean, String str, Function1 function1) {
        if (atomicBoolean.compareAndSet(false, true)) {
            AtomicLong atomicLong = r4.a;
            r4.a(str, 2500L);
            function1.invoke(CollectionsKt.emptyList());
        }
    }

    public static final void a(String str, Function1 function1, Video video) {
        Object obj;
        Integer num;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        o4 o4Var = a;
        try {
            Result.Companion companion = Result.Companion;
            o4Var.getClass();
            obj = ResultCompat.constructor(a(str, video));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = ResultCompat.constructor(ResultKt.createFailure(th));
        }
        Throwable th2 = ResultCompat.exceptionOrNull(obj);
        if (th2 != null) {
            AtomicLong atomicLong = r4.a;
            r4.a(str, th2.toString());
        }
        List emptyList = CollectionsKt.emptyList();
        if (ResultCompat.isFailure(obj)) {
            obj = emptyList;
        }
        List list = (List) obj;
        d.put(str, new n4(list, SystemClock.elapsedRealtime()));
        AtomicLong atomicLong2 = r4.a;
        Boolean valueOf = Boolean.valueOf(!list.isEmpty());
        Long valueOf2 = Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime);
        Integer valueOf3 = Integer.valueOf(list.size());
        Iterator it = list.iterator();
        if (it.hasNext()) {
            Integer valueOf4 = Integer.valueOf(((o3) it.next()).l);
            while (it.hasNext()) {
                Integer valueOf5 = Integer.valueOf(((o3) it.next()).l);
                if (valueOf4.compareTo(valueOf5) < 0) {
                    valueOf4 = valueOf5;
                }
            }
            num = valueOf4;
        } else {
            num = null;
        }
        r4.a(str, valueOf, valueOf2, valueOf3, Integer.valueOf(num != null ? num.intValue() : 0));
        function1.invoke(list);
    }

    public static java.util.List a(java.lang.String r36, com.ss.android.ugc.aweme.feed.model.Video r37) {

        throw new UnsupportedOperationException("Method not decompiled: Z.o4.a(java.lang.String, com.ss.android.ugc.aweme.feed.model.Video):java.util.List");
    }
}
