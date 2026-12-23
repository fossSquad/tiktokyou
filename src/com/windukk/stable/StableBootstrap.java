package com.windukk.stable;

import a.g;
import a.i;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.io.IOException;

public final class StableBootstrap {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f49a;

    static {
    }

    public static void a(final i iVar, final g gVar) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public final void run() {
                StableBootstrap.b(i.this, gVar);
            }
        }, 10000L);
    }

    public static  void b(i iVar, g gVar) {
        try {
            iVar.a(gVar);
            Log.i("TTModBootstrap", "Dynamic module health confirmed (" + gVar.e + ")");
        } catch (IOException e) {
            Log.e("TTModBootstrap", "Cannot confirm dynamic module health", e);
        }
    }

    public static synchronized void start(android.app.Application r12, android.content.Context r13) {

        throw new UnsupportedOperationException("Method not decompiled: com.windukk.stable.StableBootstrap.start(android.app.Application, android.content.Context):void");
    }

    public static void a(Application application, Context context, ClassLoader classLoader) throws ReflectiveOperationException {
        Class.forName("com.windukk.mod.Main", true, classLoader).getMethod("start", Application.class, Context.class).invoke(null, application, context);
    }
}
