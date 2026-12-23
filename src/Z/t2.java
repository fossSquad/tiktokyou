package Z;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.windukk.mod.Main;

public final class t2 extends FrameLayout {
    public final TextView a;
    public final ImageView b;
    public final ImageView c;

    public t2(Context context) {
        super(context);
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setTypeface(fc.f());
        textView.setTextSize(14.0f);
        float a = Main.dp(20.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-7829368);
        gradientDrawable.setCornerRadius(a);
        textView.setBackground(gradientDrawable);
        this.a = textView;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        addView(textView, -1, -1);
        addView(imageView, -1, -1);
        addView(imageView2, new FrameLayout.LayoutParams(Main.dp(24.0f), Main.dp(24.0f), 8388693));
    }

    public final void a(Z.pr r9) {

        throw new UnsupportedOperationException("Method not decompiled: Z.t2.a(Z.pr):void");
    }
}
