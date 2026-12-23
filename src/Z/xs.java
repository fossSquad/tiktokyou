package Z;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.windukk.mod.Main;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.jvm.functions.Function0;

public final class xs extends FrameLayout {
    public final t2 a;
    public final TextView b;
    public final ImageView c;
    public pr d;

    public xs(Context context, final c3 c3Var, final d3 d3Var) {
        super(context);
        t2 t2Var = new t2(context);
        this.a = t2Var;
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setTextSize(16.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        Bitmap a = hi.a(textView.getContext(), "dm_feed/chevron");
        if (a != null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable(textView.getResources(), a);
            bitmapDrawable.setBounds(0, 0, Main.dp(20.0f), Main.dp(20.0f));
            textView.setCompoundDrawablesRelative(null, null, bitmapDrawable, null);
        }
        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                xs.b(c3Var, view);
            }
        });
        this.b = textView;
        ImageView imageView = new ImageView(context);
        imageView.setPadding(Main.dp(10.0f), Main.dp(10.0f), Main.dp(10.0f), Main.dp(10.0f));
        imageView.setImageBitmap(hi.a(context, "dm_feed/chat"));
        imageView.setContentDescription(k7.a("dm_feed_open_chat"));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                xs.a(d3Var, view);
            }
        });
        this.c = imageView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(Main.dp(32.0f), Main.dp(32.0f), 8388627);
        layoutParams.setMarginStart(Main.dp(16.0f));
        Unit unit = Unit.INSTANCE;
        addView(t2Var, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, Main.dp(44.0f), 17);
        layoutParams2.setMarginStart(Main.dp(56.0f));
        layoutParams2.setMarginEnd(Main.dp(56.0f));
        addView(textView, layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(Main.dp(44.0f), Main.dp(44.0f), 8388629);
        layoutParams3.setMarginEnd(Main.dp(6.0f));
        addView(imageView, layoutParams3);
        t2Var.setVisibility(8);
        imageView.setVisibility(8);
    }

    public static final void a(Function0 function0, View view) {
        function0.invoke();
    }

    public static final void b(Function0 function0, View view) {
        function0.invoke();
    }

    public final void a(pr prVar) {
        if (prVar == this.d) {
            return;
        }
        this.d = prVar;
        this.a.a(prVar);
        this.a.setVisibility(prVar == null ? 8 : 0);
        this.c.setVisibility(this.a.getVisibility());
    }
}
