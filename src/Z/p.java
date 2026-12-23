package Z;

import android.view.View;
import android.widget.LinearLayout;
public final class p {
    public final t5 a;
    public final hi b;
    public final zf c;
    public o d;
    public LinearLayout e;

    public p(t5 t5Var, hi hiVar) {
        this.a = t5Var;
        this.b = hiVar;
        this.c = new zf(t5Var, hiVar);
    }

    public final void a(LinearLayout linearLayout) {
        final ac a = ac.a();
        zf zfVar = this.c;
        String decrypt = "ic_antiburnin_show_on_main_page";
        String a2 = k7.a("antiburnout_show_on_main");
        a.getClass();
        linearLayout.addView(zfVar.a(decrypt, a2, ac.e().g, new gi() {
            @Override
            public final void a(boolean z) {
                p.this.a(a, z);
            }
        }, ss.d));
        LinearLayout c = this.b.c();
        c.setPadding(hi.a(this.b.a, 4.0f), hi.a(this.b.a, 4.0f), hi.a(this.b.a, 4.0f), hi.a(this.b.a, 4.0f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = hi.a(this.b.a, 8.0f);
        linearLayout.addView(c, layoutParams);
        o oVar = new o(this.a, this.b);
        this.d = oVar;
        oVar.setActive(ac.e().h);
        c.addView(this.d);
        LinearLayout linearLayout2 = new LinearLayout(this.a);
        linearLayout2.setOrientation(1);
        this.e = linearLayout2;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = hi.a(this.b.a, 4.0f);
        c.addView(linearLayout2, layoutParams2);
        View a3 = this.c.a("ic_phone", k7.a("antiburnout_hide_system_bars"), ac.e().i, new gi() {
            @Override
            public final void a(boolean z) {
                p.this.b(a, z);
            }
        }, true, new ss[0]);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.bottomMargin = hi.a(this.b.a, 4.0f);
        a3.setLayoutParams(layoutParams3);
        a3.setBackground(null);
        this.b.a(a3, 8.0f);
        linearLayout2.addView(a3);
        View a4 = this.c.a("ic_antiburnin_enable_on_start", k7.a("antiburnout_enable_on_start"), ac.e().h, new gi() {
            @Override
            public final void a(boolean z) {
                p.this.c(a, z);
            }
        }, true, new ss[0]);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.bottomMargin = hi.a(this.b.a, 4.0f);
        a4.setLayoutParams(layoutParams4);
        a4.setBackground(null);
        this.b.a(a4, 8.0f);
        linearLayout2.addView(a4);
        linearLayout2.addView(this.c.a("ic_hideui_opacity", k7.a("feed_overlay_opacity"), k7.a("feed_overlay_opacity_hint"), ac.e().s, new fi() {
            @Override
            public final void a(int i) {
                p.this.a(a, i);
            }
        }));
        ac.a().getClass();
        boolean z = ac.e().g;
        this.e.setAlpha(z ? 1.0f : 0.3f);
        zf.a(this.e, z);
        this.d.a();
    }

    public final void b(ac acVar, boolean z) {
        acVar.getClass();
        bc e = ac.e();
        e.i = z;
        cm.a("brq4mrQMx7kc54JJt8E6dmBe/WY/ckL51CkWFTCrSWFwgEGUBaSUrs2J811A9UgP", "05gA4qp17JjpiP9D", "aes", e.a.edit(), z);
        this.d.setActive(true);
        this.d.a();
    }

    public final void c(ac acVar, boolean z) {
        acVar.getClass();
        bc e = ac.e();
        e.h = z;
        cm.a("ZNU5fnJSglDQ7pXmdsVCj3PA+g64SvVXTW2+kTnO3C0Yg9BzeD+sKvX46c59zcqD", "P8UQZeWYloGFPZ7g", "aes", e.a.edit(), z);
        this.d.setActive(z);
    }

    public final void a(ac acVar, boolean z) {
        acVar.getClass();
        bc e = ac.e();
        e.g = z;
        cm.a("KqFioyX8cDeZcANFs/xHmZcehGWH8Y0j8MaQshH8HuQBUK9jFfX0WOr+dTamySDv", "AU9ulYr0cdmaasSt", "aes", e.a.edit(), z);
        ac.a().getClass();
        boolean z2 = ac.e().g;
        this.e.setAlpha(z2 ? 1.0f : 0.3f);
        zf.a(this.e, z2);
        this.d.a();
    }

    public final void a(ac acVar, int i) {
        acVar.getClass();
        ac.e().b(i);
        this.d.setActive(true);
        this.d.a();
    }
}
