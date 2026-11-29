package Z;

import android.view.View;
import android.widget.LinearLayout;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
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
        }));
        LinearLayout c = this.a.c();
        c.setPadding(this.a.a(4.0f), this.a.a(4.0f), this.a.a(4.0f), this.a.a(4.0f));
        a(c, "ic_hideonline", "ghost_hide_online", ac.e().L, new gi() {
            @Override
            public final void a(boolean z) {
                a.d(z);
            }
        });
        a(c, "ic_dots_anim", "ghost_hide_typing", ac.e().M, new gi() {
            @Override
            public final void a(boolean z) {
                a.m(z);
            }
        });
        a(c, "ic_eye_closed", "ghost_hide_read", ac.e().N, new gi() {
            @Override
            public final void a(boolean z) {
                a.k(z);
            }
        });
        a(c, "ic_viewers_off", "ghost_hide_profile_views", ac.e().O, new gi() {
            @Override
            public final void a(boolean z) {
                a.j(z);
            }
        });
        a(c, "ic_user_story_off", "ghost_hide_story_views", ac.e().P, new gi() {
            @Override
            public final void a(boolean z) {
                a.l(z);
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = this.a.a(8.0f);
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
        cm.a("ThSZrCBBsFrAYKUQd0k0LXHVJ8C4NUHAIIRY9uC1irU=", "Pmlugma9PnaL93jH", "aes", e.a.edit(), z);
        ac.a().getClass();
        boolean z2 = ac.e().K;
        this.c.setAlpha(z2 ? 1.0f : 0.3f);
        zf.a(this.c, z2);
    }

    public final void a(LinearLayout linearLayout, String str, String str2, boolean z, gi giVar) {
        View a = this.b.a(str, k7.a(str2), z, giVar, true);
        this.a.a(a, 8.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        if (linearLayout.getChildCount() > 0) {
            layoutParams.topMargin = this.a.a(4.0f);
        }
        linearLayout.addView(a, layoutParams);
    }
}
