package Z;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class cl {

    public static void a(u uVar, final hi hiVar, int i, final IntConsumer intConsumer) {
        final boolean z = zh.d;
        zh.d = false;
        final fc b = new fc(uVar).b((CharSequence) k7.a("color_custom_title"));
        b.x = new Runnable() {
            @Override
            public final void run() {
                zh.d = z;
            }
        };
        int a = hiVar.a(8.0f);
        b.c.setPadding(a, hiVar.a(12.0f), a, hiVar.a(24.0f));
        TextView textView = b.q;
        if (textView != null) {
            ((LinearLayout.LayoutParams) textView.getLayoutParams()).topMargin = hiVar.a(24.0f);
        }
        boolean z2 = hiVar.b;
        int i2 = z2 ? -13882324 : -1;
        final al alVar = new al(uVar, i, i2, z2);
        LinearLayout a2 = b.a();
        a2.addView(alVar, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout = new LinearLayout(uVar);
        linearLayout.setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i2);
        gradientDrawable.setCornerRadius(hiVar.a(16.0f));
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setPadding(hiVar.a(20.0f), 0, hiVar.a(20.0f), 0);
        final bl blVar = new bl(uVar, i);
        linearLayout.addView(blVar, new LinearLayout.LayoutParams(-1, hiVar.a(47.0f)));
        a2.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        ((LinearLayout.LayoutParams) a2.getLayoutParams()).topMargin = hiVar.a(24.0f);
        final TextView a3 = b.a(k7.a("filter_save"), (Runnable) null);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) a3.getLayoutParams();
        layoutParams.leftMargin = hiVar.a(8.0f);
        layoutParams.rightMargin = hiVar.a(8.0f);
        int i3 = blVar.h;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(i3);
        gradientDrawable2.setCornerRadius(hiVar.a(68.0f));
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(-1);
        gradientDrawable3.setCornerRadius(hiVar.a(68.0f));
        a3.setBackground(new RippleDrawable(ColorStateList.valueOf(872415231), gradientDrawable2, gradientDrawable3));
        final boolean[] zArr = {false};
        a3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                cl.a(blVar, zArr, intConsumer, b, view);
            }
        });
        blVar.i = new IntConsumer() {
            @Override
            public final void accept(int i4) {
                cl.a(zArr, alVar, a3, hiVar, i4);
            }
        };
        if (b.g()) {
            return;
        }
        zh.d = z;
    }

    public static void a(boolean[] zArr, al alVar, TextView textView, hi hiVar, int i) {
        zArr[0] = true;
        alVar.P = i;
        alVar.N = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        alVar.O = alVar.H ? al.a(1.0f, i) : null;
        alVar.invalidate();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(hiVar.a(68.0f));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1);
        gradientDrawable2.setCornerRadius(hiVar.a(68.0f));
        textView.setBackground(new RippleDrawable(ColorStateList.valueOf(872415231), gradientDrawable, gradientDrawable2));
    }

    public static void a(bl blVar, boolean[] zArr, IntConsumer intConsumer, fc fcVar, View view) {
        int i = blVar.h;
        if (zArr[0] && intConsumer != null) {
            intConsumer.accept(i);
        }
        fcVar.c((Runnable) null);
    }

    public static int a(int i, int i2, float f) {
        return Color.rgb(Math.round(((Color.red(i2) - Color.red(i)) * f) + Color.red(i)), Math.round(((Color.green(i2) - Color.green(i)) * f) + Color.green(i)), Math.round(((Color.blue(i2) - Color.blue(i)) * f) + Color.blue(i)));
    }
}
