package com.windukk.mod;

import Z.ei;
import Z.g7;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.windukk.stable.DynamicUpdates;
import java.util.Locale;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class p0 {
    public final Context a;
    public final Uri b;
    public final boolean c;
    public ei e;
    public String h;
    public boolean j;
    public boolean k;
    public boolean l;
    public final Handler d = new Handler(Looper.getMainLooper());
    public int f = 0;
    public String g = "dynamic_open_reading";
    public String i = "ic_dynamic_update";

    public p0(Context context, Uri uri, boolean z) {
        this.a = context;
        this.b = uri;
        this.c = z;
    }

    public final void a() {
        if (this.f != 1 || this.k) {
            return;
        }
        this.k = true;
        this.f = 0;
        this.g = "dynamic_import_progress_title";
        this.h = "dynamic_import_progress_message";
        ei eiVar = this.e;
        if (eiVar != null) {
            eiVar.c();
        }
        new Thread(new Runnable() {
            @Override
            public final void run() {
                p0.this.b();
            }
        }, "TTModTtyDynOpen").start();
    }

    public final void b() {
        try {
            DynamicUpdates.importFile(this.a, this.b);
            if (DynamicUpdates.getStatus(this.a).pendingSha256 != null) {
                b(2, "ota_ready_title", "dynamic_open_ready", "ic_dynamic_current", true);
                return;
            }
            throw new IllegalStateException("Dynamic package was not committed to the pending slot");
        } catch (Throwable th) {
            String decrypt = "Manual dynamic update failed";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
            if (a(th)) {
                String message = th.getMessage();
                if (message != null && ei.m.matcher(message).find()) {
                    b(2, "dynamic_manual_current_title", "dynamic_manual_current_subtitle", "ic_dynamic_current", false);
                    return;
                } else {
                    b(2, "dynamic_manual_incompatible_title", "dynamic_manual_incompatible_subtitle", "ic_dynamic_incompatible", false);
                    return;
                }
            }
            b(2, "dynamic_import_error", "dynamic_error_generic", "ic_dynamic_incompatible", false);
        }
    }

    public final void c() {
        String str;
        int columnIndex;
        if (this.b != null) {
            if (!this.c) {
                String str2 = null;
                try {
                    Cursor query = this.a.getContentResolver().query(this.b, new String[]{"_display_name"}, null, null, null);
                    if (query != null) {
                        try {
                            if (query.moveToFirst() && (columnIndex = query.getColumnIndex("_display_name")) >= 0) {
                                str2 = query.getString(columnIndex);
                            }
                        } finally {
                        }
                    }
                    if (query != null) {
                        query.close();
                    }
                } catch (Throwable th) {
                }
                if (str2 == null || !str2.toLowerCase(Locale.US).endsWith(".ttydyn")) {
                    String path = this.b.getPath();
                    if (path == null) {
                        str = "5CyCHnVDcxW2ZR4T";
                    } else if (!path.toLowerCase(Locale.US).endsWith(".ttydyn")) {
                        str = "5CyCHnVDcxW2ZR4T";
                    }
                }
            }
            try {
                DynamicUpdates.preview(this.a, this.b);
            } catch (Throwable th2) {
                if (a(th2)) {
                    String message = th2.getMessage();
                    if (message != null && ei.m.matcher(message).find()) {
                        b(2, "dynamic_manual_current_title", "dynamic_manual_current_subtitle", "ic_dynamic_current", false);
                        return;
                    } else {
                        b(2, "dynamic_manual_incompatible_title", "dynamic_manual_incompatible_subtitle", "ic_dynamic_incompatible", false);
                        return;
                    }
                }
            }
            b(1, "dynamic_manual_title", "dynamic_manual_subtitle", "ic_dynamic_update", false);
            return;
        }
        str = "5CyCHnVDcxW2ZR4T";
        b(2, "dynamic_manual_incompatible_title", "dynamic_manual_incompatible_subtitle", "ic_dynamic_incompatible", false);
    }

    public final void d() {
        if (this.j) {
            return;
        }
        this.j = true;
        new Thread(new Runnable() {
            @Override
            public final void run() {
                p0.this.c();
            }
        }, "TTModTtyDynPrepare").start();
    }

    public final void b(final int i, final String str, final String str2, final String str3, final boolean z) {
        this.d.post(new Runnable() {
            @Override
            public final void run() {
                p0.this.a(i, str, str2, str3, z);
            }
        });
    }

    public final  void a(int i, String str, String str2, String str3, boolean z) {
        this.f = i;
        this.g = str;
        this.h = str2;
        this.i = str3;
        this.l = z;
        this.k = false;
        ei eiVar = this.e;
        if (eiVar != null) {
            eiVar.c();
        }
    }

    public static boolean a(Throwable th) {
        String message = th.getMessage();
        if (message != null) {
            return message.startsWith("Variant mismatch") || message.startsWith("Stable API mismatch") || message.startsWith("Dynamic version ");
        }
        return false;
    }
}
