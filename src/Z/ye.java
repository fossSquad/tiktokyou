package Z;

import android.telephony.TelephonyManager;
import com.windukk.hook.HookBridge;
import com.windukk.mod.hooks.StoryEngagementHooks;
import java.util.function.Supplier;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class ye {
    public static void a() {
        a("getNetworkType", new Supplier() {
            @Override
            public final Object get() {
                return ye.b();
            }
        });
        a("getDataNetworkType", new Supplier() {
            @Override
            public final Object get() {
                return ye.c();
            }
        });
        a("getVoiceNetworkType", new Supplier() {
            @Override
            public final Object get() {
                return ye.f();
            }
        });
        a("hasIccCard", new Supplier() {
            @Override
            public final Object get() {
                Object obj;
                obj = Boolean.TRUE;
                return obj;
            }
        });
        a("getSimState", new Supplier() {
            @Override
            public final Object get() {
                return ye.h();
            }
        });
        a("getPhoneType", new Supplier() {
            @Override
            public final Object get() {
                return ye.i();
            }
        });
        a("getSimCountryIso", new Supplier() {
            @Override
            public final Object get() {
                return ye.j();
            }
        });
        a("getNetworkCountryIso", new Supplier() {
            @Override
            public final Object get() {
                return ye.k();
            }
        });
        a("getSimOperator", new Supplier() {
            @Override
            public final Object get() {
                return ye.l();
            }
        });
        a("getNetworkOperator", new Supplier() {
            @Override
            public final Object get() {
                return ye.m();
            }
        });
        a("getSimOperatorName", new Supplier() {
            @Override
            public final Object get() {
                return ye.d();
            }
        });
        a("getNetworkOperatorName", new Supplier() {
            @Override
            public final Object get() {
                return ye.e();
            }
        });
    }

    public static  Object b() {
        return 13;
    }

    public static  Object c() {
        return 13;
    }

    public static  Object d() {
        ac.a().getClass();
        return ac.d().f;
    }

    public static  Object e() {
        ac.a().getClass();
        return ac.d().f;
    }

    public static  Object f() {
        return 13;
    }

    public static  Object h() {
        return 5;
    }

    public static  Object i() {
        return 1;
    }

    public static  Object j() {
        ac.a().getClass();
        return ac.d().d;
    }

    public static  Object k() {
        ac.a().getClass();
        return ac.d().d;
    }

    public static  Object l() {
        ac.a().getClass();
        return ac.d().e;
    }

    public static  Object m() {
        ac.a().getClass();
        return ac.d().e;
    }

    public static void a(String str, Supplier supplier) {
        try {
            HookBridge.hookAllMethods(TelephonyManager.class, str, new StoryEngagementHooks(supplier));
        } catch (Throwable th) {
            String a = d3.a("i2aF/Sv9GPrW7WM3JiWONvnIiXmSaBiYPqYlxMvLDQY=", "IU0U9HG6zQyORHzw", "aes", io.a("XqkU9Tttlo3KjLm2Btq96QzpgeOylr4kiyNeszw/V8u0nvk8ZJ1QX4fZtlu5XGAW", "DYPuji4nd5fQZXqt", "aes", new StringBuilder(), str));
            Object obj = g7.a;
            g7.a(6, String.valueOf(a), th);
        }
    }
}
