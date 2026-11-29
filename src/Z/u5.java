package Z;

import android.content.Context;
import android.content.Intent;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Objects;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class u5 {
    public final t5 a;
    public final hi b;
    public final zf c;
    public final w5 d;
    public TextView e;
    public TextView f;
    public TextView g;
    public TextView h;

    public u5(t5 t5Var, final hi hiVar) {
        this.a = t5Var;
        this.b = hiVar;
        this.c = new zf(t5Var, hiVar);
        this.d = new w5(t5Var, new Runnable() {
            @Override
            public final void run() {
                u5.this.a(hiVar);
            }
        });
    }

    public final void a(hi hiVar) {
        g();
        Runnable runnable = hiVar.c;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final LinearLayout b() {
        LinearLayout c = this.b.c();
        c.addView(this.c.a("ic_musordrop", k7.a("caption_ad_skip"), (TextView) null, new Runnable() {
            @Override
            public final void run() {
                u5.this.e();
            }
        }));
        this.e = this.c.a();
        c.addView(this.c.a("ic_pencil", k7.a("filter_words"), this.e, new Runnable() {
            @Override
            public final void run() {
                u5.this.f();
            }
        }));
        this.f = this.c.a();
        zf zfVar = this.c;
        String decrypt = "ic_like";
        String a = k7.a("filter_likes");
        TextView textView = this.f;
        final w5 w5Var = this.d;
        Objects.requireNonNull(w5Var);
        c.addView(zfVar.a(decrypt, a, textView, new Runnable() {
            @Override
            public final void run() {
                w5Var.b();
            }
        }));
        this.g = this.c.a();
        zf zfVar2 = this.c;
        String decrypt2 = "ic_views";
        String a2 = k7.a("filter_views");
        TextView textView2 = this.g;
        final w5 w5Var2 = this.d;
        Objects.requireNonNull(w5Var2);
        c.addView(zfVar2.a(decrypt2, a2, textView2, new Runnable() {
            @Override
            public final void run() {
                w5Var2.c();
            }
        }));
        this.h = this.c.a();
        zf zfVar3 = this.c;
        String decrypt3 = "ic_clock";
        String a3 = k7.a("filter_publish_date");
        TextView textView3 = this.h;
        final w5 w5Var3 = this.d;
        Objects.requireNonNull(w5Var3);
        c.addView(zfVar3.a(decrypt3, a3, textView3, new Runnable() {
            @Override
            public final void run() {
                w5Var3.a();
            }
        }));
        g();
        c.setClipToOutline(true);
        return c;
    }

    public final LinearLayout c() {
        LinearLayout c = this.b.c();
        final ac a = ac.a();
        zf zfVar = this.c;
        String decrypt = "ic_live";
        String a2 = k7.a("hide_lives");
        a.getClass();
        c.addView(zfVar.a(decrypt, a2, ac.e().c, new gi() {
            @Override
            public final void a(boolean z) {
                a.e(z);
            }
        }, false));
        c.addView(this.c.a("ic_photo_disable", k7.a("hide_photos"), ac.e().e, new gi() {
            @Override
            public final void a(boolean z) {
                a.f(z);
            }
        }, false));
        c.addView(this.c.a("ic_hidestory", k7.a("hide_stories"), ac.e().j, new gi() {
            @Override
            public final void a(boolean z) {
                a.g(z);
            }
        }, false));
        c.setClipToOutline(true);
        return c;
    }

    public final  void d() {
        this.a.startActivity(new Intent((Context) this.a, (Class<?>) t5.class).putExtra("ttmod_section", "anti_burnout"));
    }

    public final  void e() {
        this.a.startActivity(new Intent((Context) this.a, (Class<?>) t5.class).putExtra("ttmod_section", "caption_ad_skip"));
    }

    public final  void f() {
        this.a.startActivityForResult(new Intent((Context) this.a, (Class<?>) c6.class), 1004);
    }

    public final void g() {
        String str;
        ac a = ac.a();
        TextView textView = this.e;
        if (textView != null) {
            a.getClass();
            bc e = ac.e();
            if (e.R == null) {
                e.R = new LinkedHashSet();
            }
            LinkedHashSet linkedHashSet = e.R;
            textView.setText(String.valueOf(linkedHashSet.size()));
        }
        TextView textView2 = this.f;
        if (textView2 != null) {
            a.getClass();
            textView2.setText(String.valueOf(ac.e().B));
        }
        TextView textView3 = this.g;
        if (textView3 != null) {
            a.getClass();
            textView3.setText(String.valueOf(ac.e().C));
        }
        if (this.h != null) {
            a.getClass();
            long j = ac.e().D;
            TextView textView4 = this.h;
            if (j > 0) {
                str = new SimpleDateFormat("dd.MM.yyyy", Locale.US).format(new Date(j * 1000));
            } else {
                str = "";
            }
            textView4.setText(str);
        }
    }

    public final LinearLayout h() {
        LinearLayout c = this.b.c();
        final ac a = ac.a();
        zf zfVar = this.c;
        String decrypt = "ic_skip_download_selector";
        String a2 = k7.a("skip_quality_picker");
        a.getClass();
        c.addView(zfVar.a(decrypt, a2, ac.e().z, new gi() {
            @Override
            public final void a(boolean z) {
                a.h(z);
            }
        }, false));
        c.addView(this.c.a("ic_videoslider", k7.a("force_progress_bar"), ac.e().p, new gi() {
            @Override
            public final void a(boolean z) {
                a.a(z);
            }
        }, false));
        c.setClipToOutline(true);
        return c;
    }

    public final void a(LinearLayout linearLayout) {
        linearLayout.addView(a());
        linearLayout.addView(this.c.a(k7.a("section_content_filter")));
        linearLayout.addView(b());
        linearLayout.addView(this.c.a(k7.a("section_playback")));
        linearLayout.addView(h());
        linearLayout.addView(this.c.a(k7.a("section_hiding")));
        linearLayout.addView(c());
    }

    public final LinearLayout a() {
        LinearLayout c = this.b.c();
        c.addView(this.c.a("ic_lightbulb_off", k7.a("anti_burnout"), (TextView) null, new Runnable() {
            @Override
            public final void run() {
                u5.this.d();
            }
        }));
        c.setClipToOutline(true);
        return c;
    }
}
