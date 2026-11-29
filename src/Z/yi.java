package Z;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.windukk.mod.Main;
import java.util.Iterator;
import java.util.List;
import ni.shikatu.kotlin.Triple;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.jvm.internal.Ref;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class yi {
    public static final List a = CollectionsKt.listOf(new Triple[]{new Triple("ic_pencil", "ui_hide_guide_step1_title", "ui_hide_guide_step1_text"), new Triple("ic_chevron_updown", "ui_hide_guide_step2_title", "ui_hide_guide_step2_text"), new Triple("ic_delete", "ui_hide_guide_step3_title", "ui_hide_guide_step3_text"), new Triple("ic_check_active", "ui_hide_guide_step4_title", "ui_hide_guide_step4_text")});

    public static final void a(u uVar) {
        if (y5.a().a.getBoolean("ui_hide_guide_shown", false) || uVar.isFinishing() || uVar.isDestroyed()) {
            return;
        }
        cm.a("O3g5w4SpucAqsU1iR6rsGpURtL1JUJ5/tdjtn0rFKAnvysu20AXpqpUuA4kifD2D", "Yf7Kg4VN69nGOlHM", "aes", y5.a().a.edit(), true);
        a((Activity) uVar, true);
    }

    public static final void a(Ref.IntRef intRef, fc fcVar) {
        if (intRef.element <= 0) {
            fcVar.c((Runnable) null);
        }
    }

    public static final void a(Handler handler, xi xiVar) {
        handler.removeCallbacks(xiVar);
    }

    public static final void a(Activity activity, boolean z) {
        fc fcVar = new fc(activity);
        fcVar.c.setTag("UiHideSheet");
        final fc a2 = fcVar.b((CharSequence) k7.a("ui_hide_guide_title")).a((CharSequence) k7.a("ui_hide_guide_subtitle"));
        LinearLayout a3 = a2.a(4);
        Iterator it = a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Triple triple = (Triple) it.next();
            LinearLayout a4 = a2.a((String) triple.component1(), k7.a((String) triple.component2()), k7.a((String) triple.component3()), null, null);
            ((LinearLayout.LayoutParams) a4.getChildAt(0).getLayoutParams()).setMarginEnd(Main.dp(4.0f));
            a3.addView(a4);
        }
        a2.a().addView(a3);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = z ? 5 : 0;
        TextView a5 = a2.a(k7.a("ui_hide_guide_done"), new Runnable() {
            @Override
            public final void run() {
                yi.a(intRef, a2);
            }
        });
        boolean z2 = intRef.element <= 0;
        a2.v = z2;
        a2.b.setCancelable(z2);
        if (z) {
            String a6 = k7.a("ui_hide_guide_accept");
            String a7 = k7.a("ui_hide_guide_done_in");
            final Handler handler = new Handler(Looper.getMainLooper());
            final xi xiVar = new xi(intRef, a5, a6, a2, a7, handler);
            a2 = a2;
            a2.x = new Runnable() {
                @Override
                public final void run() {
                    yi.a(handler, xiVar);
                }
            };
            xiVar.run();
        }
        a2.g();
    }
}
