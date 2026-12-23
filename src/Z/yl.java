package Z;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class yl {
    public final hi a;
    public final zf b;
    public LinearLayout c;

    public yl(t5 t5Var, hi hiVar) {
        this.a = hiVar;
        this.b = new zf(t5Var, hiVar);
    }

    public final void a(LinearLayout linearLayout) {
        final ac a = ac.a();
        zf zfVar = this.b;
        String decrypt = "ic_ghost";
        String a2 = k7.a("ghost_mode");
        a.getClass();
        linearLayout.addView(zfVar.a(decrypt, a2, ac.e().K, new gi() {
            @Override
            public final void a(boolean z) {
                yl.this.a(a, z);
            }
        }, ss.l));
        LinearLayout c = this.a.c();
        c.setPadding(hi.a(this.a.a, 4.0f), hi.a(this.a.a, 4.0f), hi.a(this.a.a, 4.0f), hi.a(this.a.a, 4.0f));
        a(c, "ic_hideonline", "ghost_hide_online", ac.e().L, new gi() {
            @Override
            public final void a(boolean z) {
                ac.this.d(z);
            }
        });
        a(c, "ic_dots_anim", "ghost_hide_typing", ac.e().M, new gi() {
            @Override
            public final void a(boolean z) {
                ac.this.m(z);
            }
        });
        a(c, "ic_eye_closed", "ghost_hide_read", ac.e().N, new gi() {
            @Override
            public final void a(boolean z) {
                ac.this.k(z);
            }
        });
        TextView textView = new TextView(c.getContext());
        textView.setText(k7.a("ghost_dm_feed_note"));
        textView.setTextColor(-7171947);
        textView.setTextSize(12.0f);
        textView.setPaddingRelative(hi.a(this.a.a, 16.0f), 0, hi.a(this.a.a, 16.0f), hi.a(this.a.a, 8.0f));
        c.addView(textView);
        a(c, "ic_viewers_off", "ghost_hide_profile_views", ac.e().O, new gi() {
            @Override
            public final void a(boolean z) {
                ac.this.j(z);
            }
        });
        a(c, "ic_user_story_off", "ghost_hide_story_views", ac.e().P, new gi() {
            @Override
            public final void a(boolean z) {
                ac.this.l(z);
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = hi.a(this.a.a, 8.0f);
        linearLayout.addView(c, layoutParams);
        this.c = c;
        boolean z = y5.a().K;
        this.c.setAlpha(z ? 1.0f : 0.3f);
        zf.a(this.c, z);
    }

    public final void a(ac acVar, boolean z) {
        acVar.getClass();
        bc e = ac.e();
        e.K = z;
        cm.a("0gCXupfnbS0DU5XGzZB2qV4dE+BTnj+GYfLItkJ4bdg=", "To2NcwOIQXfZi9Ww", "aes", e.a.edit(), z);
        ac.a().getClass();
        boolean z2 = ac.e().K;
        this.c.setAlpha(z2 ? 1.0f : 0.3f);
        zf.a(this.c, z2);
    }

    public final void a(LinearLayout linearLayout, String str, String str2, boolean z, gi giVar) {
        View a = this.b.a(str, k7.a(str2), z, giVar, true, new ss[0]);
        this.a.a(a, 8.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        if (linearLayout.getChildCount() > 0) {
            layoutParams.topMargin = hi.a(this.a.a, 4.0f);
        }
        linearLayout.addView(a, layoutParams);
    }
}
