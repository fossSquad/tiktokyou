package Z;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.windukk.mod.Main;
import ni.shikatu.kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class nm {
    public final fc a;
    public final TextView b;
    public final TextView c;

    public nm(om omVar, String str, final Function0 function0) {
        fc fcVar = new fc(omVar.a);
        rm.a.getClass();
        fc b = fcVar.b((CharSequence) rm.a(omVar.c.b, new Object[0]));
        b.v = false;
        b.b.setCancelable(false);
        this.a = b;
        TextView a = b.a(14.0f, true, b.h);
        a.setText(str);
        this.b = a;
        TextView c = b.c(rm.a("filter_cancel", new Object[0]), (Runnable) null);
        this.c = c;
        LinearLayout e = b.e();
        int a2 = Main.dp(20.0f);
        ProgressBar progressBar = new ProgressBar(omVar.a);
        progressBar.setIndeterminateTintList(ColorStateList.valueOf(b.e));
        e.addView(progressBar, new LinearLayout.LayoutParams(a2, a2));
        e.addView(a, fc.h());
        b.a().addView(e);
        c.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                nm.a(function0, nm.this, view);
            }
        });
    }

    public static final void a(Function0 function0, nm nmVar, View view) {
        function0.invoke();
        fc.a(view, false);
        TextView textView = nmVar.b;
        rm.a.getClass();
        textView.setText(rm.a("profile_cleanup_stopping", new Object[0]));
    }

    public static final void b(Function0 function0) {
        function0.invoke();
    }

    public final void a(final Function0 function0) {
        this.a.c(new Runnable() {
            @Override
            public final void run() {
                nm.b(function0);
            }
        });
    }
}
