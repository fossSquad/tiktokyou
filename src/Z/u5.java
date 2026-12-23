package Z;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

public final class u5 {
    public final t5 a;
    public final hi b;
    public final zf c;
    public final w5 d;
    public TextView e;
    public TextView f;
    public TextView g;
    public TextView h;
    public final ht i;
    public TextView j;

    public u5(t5 t5Var, final hi hiVar) {
        this.a = t5Var;
        this.b = hiVar;
        this.c = new zf(t5Var, hiVar);
        this.i = new ht(t5Var, hiVar);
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
                u5.this.f();
            }
        }, ss.g, ss.h));
        this.e = this.c.a();
        zf zfVar = this.c;
        String decrypt = "ic_pencil";
        String a = k7.a("filter_words");
        TextView textView = this.e;
        Runnable runnable = new Runnable() {
            @Override
            public final void run() {
                u5.this.e();
            }
        };
        ss ssVar = ss.f;
        c.addView(zfVar.a(decrypt, a, textView, runnable, ssVar));
        this.f = this.c.a();
        zf zfVar2 = this.c;
        String decrypt2 = "ic_like";
        String a2 = k7.a("filter_likes");
        TextView textView2 = this.f;
        final w5 w5Var = this.d;
        Objects.requireNonNull(w5Var);
        c.addView(zfVar2.a(decrypt2, a2, textView2, new Runnable() {
            @Override
            public final void run() {
                w5.this.b();
            }
        }, ssVar));
        this.g = this.c.a();
        zf zfVar3 = this.c;
        String decrypt3 = "ic_views";
        String a3 = k7.a("filter_views");
        TextView textView3 = this.g;
        final w5 w5Var2 = this.d;
        Objects.requireNonNull(w5Var2);
        c.addView(zfVar3.a(decrypt3, a3, textView3, new Runnable() {
            @Override
            public final void run() {
                w5.this.c();
            }
        }, ssVar));
        this.h = this.c.a();
        zf zfVar4 = this.c;
        String decrypt4 = "ic_clock";
        String a4 = k7.a("filter_publish_date");
        TextView textView4 = this.h;
        final w5 w5Var3 = this.d;
        Objects.requireNonNull(w5Var3);
        c.addView(zfVar4.a(decrypt4, a4, textView4, new Runnable() {
            @Override
            public final void run() {
                w5.this.a();
            }
        }, ssVar));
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
        boolean z = ac.e().c;
        gi giVar = new gi() {
            @Override
            public final void a(boolean z2) {
                ac.this.e(z2);
            }
        };
        ss ssVar = ss.f;
        c.addView(zfVar.a(decrypt, a2, z, giVar, false, ssVar));
        c.addView(this.c.a("ic_photo_disable", k7.a("hide_photos"), ac.e().e, new gi() {
            @Override
            public final void a(boolean z2) {
                ac.this.f(z2);
            }
        }, false, ssVar));
        c.addView(this.c.a("ic_hidestory", k7.a("hide_stories"), ac.e().j, new gi() {
            @Override
            public final void a(boolean z2) {
                ac.this.g(z2);
            }
        }, false, ssVar, ss.d));
        c.addView(this.c.a("ic_disable_series", k7.a("hide_series"), ac.e().R, new gi() {
            @Override
            public final void a(boolean z2) {
                ac.this.n(z2);
            }
        }, false, ssVar));
        c.setClipToOutline(true);
        return c;
    }

    public final  void d() {
        this.a.startActivity(new Intent((Context) this.a, (Class<?>) t5.class).putExtra("ttmod_section", "anti_burnout"));
    }

    public final  void e() {
        this.a.startActivityForResult(new Intent((Context) this.a, (Class<?>) c6.class), 1004);
    }

    public final  void f() {
        this.a.startActivity(new Intent((Context) this.a, (Class<?>) t5.class).putExtra("ttmod_section", "caption_ad_skip"));
    }

    public final void g() {
        String str;
        String a;
        ac a2 = ac.a();
        TextView textView = this.j;
        if (textView != null) {
            a2.getClass();
            int i = ac.e().S;
            if (i == 0) {
                a = k7.a("dm_feed_mode_hidden");
            } else if (i == 2) {
                a = k7.a("dm_feed_mode_friends");
            } else if (i != 3) {
                a = k7.a("dm_feed_mode_top");
            } else {
                a = k7.a("dm_feed_mode_everywhere");
            }
            textView.setText(a);
        }
        TextView textView2 = this.e;
        if (textView2 != null) {
            a2.getClass();
            bc e = ac.e();
            if (e.T == null) {
                e.T = new LinkedHashSet();
            }
            LinkedHashSet linkedHashSet = e.T;
            textView2.setText(String.valueOf(linkedHashSet.size()));
        }
        TextView textView3 = this.f;
        if (textView3 != null) {
            a2.getClass();
            textView3.setText(String.valueOf(ac.e().B));
        }
        TextView textView4 = this.g;
        if (textView4 != null) {
            a2.getClass();
            textView4.setText(String.valueOf(ac.e().C));
        }
        if (this.h != null) {
            a2.getClass();
            long j = ac.e().D;
            TextView textView5 = this.h;
            if (j > 0) {
                str = new SimpleDateFormat("dd.MM.yyyy", Locale.US).format(new Date(j * 1000));
            } else {
                str = "";
            }
            textView5.setText(str);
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
                ac.this.h(z);
            }
        }, false, ss.i));
        c.addView(this.c.a("ic_videoslider", k7.a("force_progress_bar"), ac.e().p, new gi() {
            @Override
            public final void a(boolean z) {
                ac.this.a(z);
            }
        }, false, ss.d));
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
        c.setPadding(hi.a(this.b.a, 4.0f), 0, 0, 0);
        c.addView(this.c.a("ic_lightbulb_off", k7.a("anti_burnout"), (TextView) null, new Runnable() {
            @Override
            public final void run() {
                u5.this.d();
            }
        }, ss.d));
        this.j = this.c.a();
        c.addView(this.c.a("dm_feed/chat_play", k7.a("dm_feed_tab"), this.j, new Consumer() {
            @Override
            public final void accept(Object obj) {
                u5.this.a((View) obj);
            }
        }, ss.p));
        c.setClipToOutline(true);
        return c;
    }

    public final void a(View view) {
        this.i.a(view, new String[]{"dm_feed/feed_off", "dm_feed/feed_top", "dm_feed/feed_tab", "dm_feed/feed_everywhere"}, new String[]{k7.a("dm_feed_mode_hidden"), k7.a("dm_feed_mode_top"), k7.a("dm_feed_mode_friends"), k7.a("dm_feed_mode_everywhere")}, y5.a().S, new IntConsumer() {
            @Override
            public final void accept(int i) {
                u5.this.a(i);
            }
        });
    }

    public final void a(int i) {
        ac.a().getClass();
        ac.e().d(i);
        g();
        Runnable runnable = this.b.c;
        if (runnable != null) {
            runnable.run();
        }
    }
}
