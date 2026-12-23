package Z;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.windukk.mod.Main;
import ni.shikatu.kotlin.jvm.functions.Function0;

public final class nm {
    public final fc a;
    public final TextView b;
    public final TextView c;

    public nm(om omVar, String str, final Function0 function0) {
        fc fcVar = new fc(omVar.a);
        rm.a.getClass();
        fc b = fcVar.b(rm.a(omVar.c.b, new Object[0]));
        b.v = false;
        b.b.setCancelable(false);
        this.a = b;
        TextView c = b.c(str);
        this.b = c;
        TextView c2 = b.c(rm.a("filter_cancel", new Object[0]), (Runnable) null);
        this.c = c2;
        LinearLayout e = b.e();
        int a = Main.dp(20.0f);
        ProgressBar progressBar = new ProgressBar(omVar.a);
        progressBar.setIndeterminateTintList(ColorStateList.valueOf(b.e));
        e.addView(progressBar, new LinearLayout.LayoutParams(a, a));
        e.addView(c, fc.h());
        b.a().addView(e);
        c2.setOnClickListener(new View.OnClickListener() {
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
