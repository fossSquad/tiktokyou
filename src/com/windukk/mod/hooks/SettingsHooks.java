package com.windukk.mod.hooks;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.bytedance.ies.foundation.activity.BaseActivity;
import java.io.File;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

public final class SettingsHooks {
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public final sf a;

    public SettingsHooks(sf sfVar) {
        this.a = sfVar;
    }

    public final  void a(fc fcVar) {
        fcVar.c(new Runnable() {
            @Override
            public final void run() {
                SettingsHooks.this.e();
            }
        });
    }

    public final  void b(fc fcVar) {
        fcVar.c(new Runnable() {
            @Override
            public final void run() {
                SettingsHooks.this.f();
            }
        });
    }

    public final  void c(fc fcVar) {
        fcVar.c(new Runnable() {
            @Override
            public final void run() {
                SettingsHooks.this.k();
            }
        });
    }

    public final  void d(fc fcVar) {
        fcVar.c(new Runnable() {
            @Override
            public final void run() {
                SettingsHooks.this.j();
            }
        });
    }

    public final void e() {
        String str;
        String str2;
        boolean a = v1.a(this.a.getApplicationContext(), true, new u1() {
            @Override
            public final void a(boolean z, int i, String str3) {
                SettingsHooks.this.a(z, i, str3);
            }
        });
        BaseActivity baseActivity = this.a;
        Toast.makeText((Context) baseActivity, (CharSequence) (a ? "Support list refresh started" : "Support list refresh already running"), 0).show();
    }

    public final void f() {
        int i;
        Context applicationContext = this.a.getApplicationContext();
        String str = v1.b;
        if (applicationContext == null) {
            i = 0;
        } else {
            File b2 = x0.b(applicationContext);
            i = (b2.exists() && b2.delete()) ? 1 : 0;
            File file = new File(x0.a(applicationContext), "supporters_fetch.stamp");
            if (file.exists() && file.delete()) {
                i++;
            }
            File file2 = new File(x0.a(applicationContext), "supporters_cache.etag");
            if (file2.exists() && file2.delete()) {
                i++;
            }
            v1.p.set(false);
        }
        Toast.makeText((Context) this.a, (CharSequence) ("Support list cache cleaned: " + i), 0).show();
    }

    public final void g() {
        final fc a = new fc(this.a).b("DEBUG").a((CharSequence) "Developer tools");
        LinearLayout a2 = a.a(4);
        a2.addView(a.a("ic_refresh", "Force refresh support list", null, null, new Runnable() {
            @Override
            public final void run() {
                SettingsHooks.this.a(a);
            }
        }));
        a2.addView(a.a("ic_refresh", "Clean support list cache", null, null, new Runnable() {
            @Override
            public final void run() {
                SettingsHooks.this.b(a);
            }
        }));
        a2.addView(a.a("ic_document", "Copy last statistics ping", null, null, new Runnable() {
            @Override
            public final void run() {
                SettingsHooks.this.d(a);
            }
        }));
        a2.addView(a.a("ic_document", k7.a("audio_banner_key"), null, null, new Runnable() {
            @Override
            public final void run() {
                SettingsHooks.this.c(a);
            }
        }));
        a2.addView(a.a("ic_document", "Export logs (.zip)", null, null, new Runnable() {
            @Override
            public final void run() {
                SettingsHooks.this.f(a);
            }
        }));
        a2.addView(a.a("ic_document", "Share logs (.zip)", null, null, new Runnable() {
            @Override
            public final void run() {
                SettingsHooks.this.e(a);
            }
        }));
        a2.addView(a.a("ic_document", "Export heap dump (.hprof)", null, null, new Runnable() {
            @Override
            public final void run() {
                SettingsHooks.this.g(a);
            }
        }));
        a.a().addView(a2);
        a.d(k7.a("ui_hide_close"), null);
        a.g();
    }

    public final void h() {
        try {
            final File b2 = g7.b(this.a.getApplicationContext());
            this.a.runOnUiThread(new Runnable() {
                @Override
                public final void run() {
                    SettingsHooks.this.a(b2);
                }
            });
        } catch (Throwable th) {
            try {
                String decrypt = "Log archive for sharing failed";
                Object obj = g7.a;
                g7.a(6, String.valueOf(decrypt), th);
                this.a.runOnUiThread(new Runnable() {
                    @Override
                    public final void run() {
                        SettingsHooks.this.c(th);
                    }
                });
            } finally {
                c.set(false);
            }
        }
    }

    public final void i() {
        if (!c.compareAndSet(false, true)) {
            Toast.makeText((Context) this.a, (CharSequence) "Log export is already running", 0).show();
        } else {
            Toast.makeText((Context) this.a, (CharSequence) "Creating log archive...", 0).show();
            new Thread(new Runnable() {
                @Override
                public final void run() {
                    SettingsHooks.this.h();
                }
            }, "TTModLogShare").start();
        }
    }

    public final void j() {
        String str;
        String str2;
        ao.a.getClass();
        SharedPreferences e = ao.e();
        String string = e != null ? e.getString("last_payload", null) : null;
        boolean z = !TextUtils.isEmpty(string) && yn.a(this.a, string);
        BaseActivity baseActivity = this.a;
        Toast.makeText((Context) baseActivity, (CharSequence) k7.a((z ? "err_report_copied" : "stats_nothing_sent")), 0).show();
    }

    public final  void k() {
        a(this.a);
    }

    public final void a(boolean z, int i, String str) {
        if (z) {
            Toast.makeText((Context) this.a, (CharSequence) ("Support list refreshed: " + i), 1).show();
            return;
        }
        sf sfVar = this.a;
        String str2 = v1.b;
        Toast.makeText((Context) this.a, (CharSequence) (k7.a("support_refresh_failed") + ": " + str + (yn.a(sfVar, yn.a("support list refresh", v1.C)) ? "\n" + k7.a("err_report_copied") : "")), 1).show();
    }

    public final void b() {
        if (!c.compareAndSet(false, true)) {
            Toast.makeText((Context) this.a, (CharSequence) "Log export is already running", 0).show();
        } else {
            Toast.makeText((Context) this.a, (CharSequence) "Creating log archive...", 0).show();
            new Thread(new Runnable() {
                @Override
                public final void run() {
                    SettingsHooks.this.d();
                }
            }, "TTModLogExporter").start();
        }
    }

    public final  void c(Throwable th) {
        Toast.makeText((Context) this.a, (CharSequence) ("Log export failed: " + th.getMessage()), 1).show();
    }

    public final void d() {
        try {
            final f7 a = g7.a(this.a.getApplicationContext());
            this.a.runOnUiThread(new Runnable() {
                @Override
                public final void run() {
                    SettingsHooks.this.a(a);
                }
            });
        } catch (Throwable th) {
            try {
                String decrypt = "Log export failed";
                Object obj = g7.a;
                g7.a(6, String.valueOf(decrypt), th);
                this.a.runOnUiThread(new Runnable() {
                    @Override
                    public final void run() {
                        SettingsHooks.this.b(th);
                    }
                });
            } finally {
                c.set(false);
            }
        }
    }

    public final void c() {
        try {
            final p6 a = q6.a(this.a.getApplicationContext());
            this.a.runOnUiThread(new Runnable() {
                @Override
                public final void run() {
                    SettingsHooks.this.a(a);
                }
            });
        } catch (Throwable th) {
            try {
                String decrypt = "Heap dump export failed";
                Object obj = g7.a;
                g7.a(6, String.valueOf(decrypt), th);
                this.a.runOnUiThread(new Runnable() {
                    @Override
                    public final void run() {
                        SettingsHooks.this.a(th);
                    }
                });
            } finally {
                b.set(false);
            }
        }
    }

    public final  void f(fc fcVar) {
        fcVar.c(new Runnable() {
            @Override
            public final void run() {
                SettingsHooks.this.b();
            }
        });
    }

    public final  void e(fc fcVar) {
        fcVar.c(new Runnable() {
            @Override
            public final void run() {
                SettingsHooks.this.i();
            }
        });
    }

    public static void a(ec ecVar, fc fcVar, final Activity activity) {
        final String trim = ecVar.b.getText().toString().trim();
        fcVar.c((Runnable) null);
        if (trim.isEmpty()) {
            ns.a("");
            Toast.makeText(activity, k7.a("audio_banner_key_removed"), 0).show();
        } else {
            new Thread(new Runnable() {
                @Override
                public final void run() {
                    SettingsHooks.a(trim, activity);
                }
            }, "TTModBannerKey").start();
        }
    }

    public final  void b(Throwable th) {
        Toast.makeText((Context) this.a, (CharSequence) ("Log export failed: " + th.getMessage()), 1).show();
    }

    public static void a(String str, final Activity activity) {
        final String a;
        try {
            if (os.c(str)) {
                ns.a(str);
                cn.b();
                a = k7.a("audio_banner_key_saved");
            } else {
                a = k7.a("audio_banner_key_invalid");
            }
        } catch (Exception e) {
            String decrypt = "Audio banner key check failed";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), e);
            a = k7.a("audio_banner_key_failed");
        }
        activity.runOnUiThread(new Runnable() {
            @Override
            public final void run() {
                Toast.makeText(activity, a, 0).show();
            }
        });
    }

    public final  void g(fc fcVar) {
        fcVar.c(new Runnable() {
            @Override
            public final void run() {
                SettingsHooks.this.a();
            }
        });
    }

    public static void a(final sf sfVar) {
        final fc b2 = new fc(sfVar).b(k7.a("audio_banner_key"));
        b2.w = true;
        final ec ecVar = new ec(b2);
        ecVar.b.setHint(k7.a("audio_banner_key_hint"));
        ecVar.b.addTextChangedListener(new dc(ecVar));
        boolean z = ecVar.b.getText().length() == 0;
        ecVar.b.setTextSize(2, z ? 14.0f : 16.0f);
        ecVar.b.setTypeface(z ? fc.b() : fc.f());
        ecVar.b.setSingleLine(true);
        ecVar.b.setText(ns.d());
        b2.a().addView(ecVar.a);
        b2.a(k7.a("filter_save"), new Runnable() {
            @Override
            public final void run() {
                SettingsHooks.a(ec.this, b2, sfVar);
            }
        });
        b2.d(k7.a("filter_cancel"), null);
        b2.B.add(new Runnable() { @Override public final void run() { ecVar.a(); } });
        b2.g();
    }

    public final  void a(f7 f7Var) {
        Toast.makeText((Context) this.a, (CharSequence) String.format(Locale.US, "Logs exported: %s (%d files, %.1f KiB)", f7Var.a, Integer.valueOf(f7Var.c), Double.valueOf(f7Var.b / 1024.0d)), 1).show();
    }

    public final void a(File file) {
        try {
            jn.a(this.a, file, "application/zip", "Share logs");
        } catch (Throwable th) {
            String decrypt = "Log share failed";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
            Toast.makeText((Context) this.a, (CharSequence) ("Log share failed: " + th.getMessage()), 1).show();
        }
    }

    public final void a() {
        if (!b.compareAndSet(false, true)) {
            Toast.makeText((Context) this.a, (CharSequence) "Heap dump export is already running", 0).show();
        } else {
            Toast.makeText((Context) this.a, (CharSequence) "Creating heap dump. The app may pause for a moment...", 1).show();
            new Thread(new Runnable() {
                @Override
                public final void run() {
                    SettingsHooks.this.c();
                }
            }, "TTModHeapDumpExporter").start();
        }
    }

    public final  void a(p6 p6Var) {
        Toast.makeText((Context) this.a, (CharSequence) String.format(Locale.US, "Heap dump exported: %s (%.1f MiB)", p6Var.a, Double.valueOf(p6Var.b / 1048576.0d)), 1).show();
    }

    public final  void a(Throwable th) {
        Toast.makeText((Context) this.a, (CharSequence) ("Heap dump export failed: " + th.getMessage()), 1).show();
    }
}
