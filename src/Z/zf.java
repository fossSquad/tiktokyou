package Z;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Objects;
import java.util.function.Consumer;

public final class zf {
    public final sf a;
    public final hi b;

    public zf(sf sfVar, hi hiVar) {
        this.a = sfVar;
        this.b = hiVar;
    }

    public final TextView a(String str) {
        TextView textView = new TextView(this.a);
        textView.setText(str);
        textView.setTextSize(2, 12.0f);
        textView.setTextColor(-7171947);
        textView.setTypeface(hi.f());
        textView.setPadding(hi.a(this.b.a, 20.0f), hi.a(this.b.a, 20.0f), hi.a(this.b.a, 20.0f), hi.a(this.b.a, 12.0f));
        return textView;
    }

    public final LinearLayout a(String str, String str2, ss... ssVarArr) {
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setMinimumHeight(hi.a(this.b.a, 52.0f));
        linearLayout.setPadding(hi.a(this.b.a, 20.0f), hi.a(this.b.a, 12.0f), hi.a(this.b.a, 20.0f), hi.a(this.b.a, 12.0f));
        ImageView imageView = new ImageView(this.a);
        imageView.setImageBitmap(hi.a(this.b.a, str));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(hi.a(this.b.a, 20.0f), hi.a(this.b.a, 20.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.leftMargin = hi.a(this.b.a, 12.0f);
        linearLayout.addView(a(str2, ssVarArr), layoutParams);
        return linearLayout;
    }

    public final LinearLayout a(String str, String str2, TextView textView, final Runnable runnable, ss... ssVarArr) {
        LinearLayout a = a(str, str2, ssVarArr);
        a.setClickable(true);
        a.setFocusable(true);
        a.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                runnable.run();
            }
        });
        this.b.a(a);
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.leftMargin = hi.a(this.b.a, 12.0f);
            a.addView(textView, layoutParams2);
        }
        ImageView imageView = new ImageView(this.a);
        imageView.setImageBitmap(hi.a(this.b.a, "ic_arrow_right"));
        imageView.setColorFilter(-5461328);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(hi.a(this.b.a, 20.0f), hi.a(this.b.a, 20.0f));
        layoutParams3.leftMargin = hi.a(this.b.a, 12.0f);
        a.addView(imageView, layoutParams3);
        return a;
    }

    public final LinearLayout a(String str, String str2, TextView textView, final Consumer consumer, ss... ssVarArr) {
        LinearLayout a = a(str, str2, ssVarArr);
        a.setClickable(true);
        a.setFocusable(true);
        Objects.requireNonNull(consumer);
        a.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                consumer.accept(view);
            }
        });
        this.b.a(a);
        if (textView != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) a.getChildAt(1).getLayoutParams();
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setGravity(8388613);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams2.setMarginStart(hi.a(this.b.a, 12.0f));
            a.addView(textView, layoutParams2);
        }
        ImageView imageView = new ImageView(this.a);
        hi hiVar = this.b;
        imageView.setImageBitmap(hi.a(hiVar.a, "dm_feed/updown"));
        imageView.setColorFilter(-5461328);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(hi.a(this.b.a, 20.0f), hi.a(this.b.a, 20.0f));
        layoutParams3.leftMargin = hi.a(this.b.a, 12.0f);
        a.addView(imageView, layoutParams3);
        return a;
    }

    public final TextView a() {
        TextView textView = new TextView(this.a);
        textView.setTextSize(2, 12.0f);
        textView.setTextColor(-7171947);
        textView.setTypeface(hi.f());
        textView.setSingleLine(true);
        return textView;
    }

    public final CheckBox a(String str, String str2, boolean z, final gi giVar, boolean z2, ss... ssVarArr) {
        CheckBox checkBox = new CheckBox(this.a);
        checkBox.setSaveEnabled(false);
        checkBox.setText(str2);
        gs.a(checkBox, this.b.b, ssVarArr);
        checkBox.setTextSize(2, 16.0f);
        checkBox.setTypeface(hi.f());
        checkBox.setTextColor(this.b.e());
        checkBox.setButtonDrawable((Drawable) null);
        checkBox.setBackground(null);
        checkBox.setMinHeight(hi.a(this.b.a, 44.0f));
        checkBox.setMinimumHeight(hi.a(this.b.a, 44.0f));
        if (z2) {
            checkBox.setPadding(hi.a(this.b.a, 12.0f), hi.a(this.b.a, 12.0f), hi.a(this.b.a, 12.0f), hi.a(this.b.a, 12.0f));
        } else {
            checkBox.setPadding(hi.a(this.b.a, 20.0f), hi.a(this.b.a, 16.0f), hi.a(this.b.a, 20.0f), hi.a(this.b.a, 16.0f));
        }
        int a = hi.a(this.b.a, 20.0f);
        BitmapDrawable b = this.b.b(str);
        if (b != null) {
            b.setBounds(0, 0, a, a);
        }
        StateListDrawable a2 = hi.a((Context) this.a, this.b.b, hi.a());
        a2.setBounds(0, 0, a, a);
        checkBox.setCompoundDrawables(b, null, a2, null);
        checkBox.setCompoundDrawablePadding(hi.a(this.b.a, 12.0f));
        checkBox.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        checkBox.setChecked(z);
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                zf.this.a(giVar, compoundButton, z3);
            }
        });
        this.b.a(checkBox);
        return checkBox;
    }

    public final void a(gi giVar, CompoundButton compoundButton, boolean z) {
        if (giVar != null) {
            giVar.a(z);
        }
        Runnable runnable = this.b.c;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final LinearLayout a(String str, String str2, boolean z, final gi giVar, ss... ssVarArr) {
        LinearLayout c = this.b.c();
        c.setOrientation(0);
        c.setGravity(16);
        c.setPadding(hi.a(this.b.a, 20.0f), hi.a(this.b.a, 16.0f), hi.a(this.b.a, 20.0f), hi.a(this.b.a, 16.0f));
        ImageView imageView = new ImageView(this.a);
        imageView.setImageBitmap(hi.a(this.b.a, str));
        c.addView(imageView, new LinearLayout.LayoutParams(hi.a(this.b.a, 20.0f), hi.a(this.b.a, 20.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.leftMargin = hi.a(this.b.a, 12.0f);
        layoutParams.rightMargin = hi.a(this.b.a, 12.0f);
        c.addView(a(str2, ssVarArr), layoutParams);
        final yf yfVar = new yf(this.a, this.b, z);
        yfVar.setListener(new gi() {
            @Override
            public final void a(boolean z2) {
                zf.this.a(giVar, z2);
            }
        });
        c.addView(yfVar, new LinearLayout.LayoutParams(hi.a(this.b.a, 48.0f), hi.a(this.b.a, 26.0f)));
        c.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                zf.a(yf.this, view);
            }
        });
        return c;
    }

    public final void a(gi giVar, boolean z) {
        if (giVar != null) {
            giVar.a(z);
        }
        Runnable runnable = this.b.c;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final LinearLayout a(String str, String str2, String str3, int i, final fi fiVar) {
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(hi.a(this.b.a, 12.0f), hi.a(this.b.a, 12.0f), hi.a(this.b.a, 12.0f), hi.a(this.b.a, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(this.a);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        ImageView imageView = new ImageView(this.a);
        imageView.setImageBitmap(hi.a(this.b.a, str));
        linearLayout2.addView(imageView, new LinearLayout.LayoutParams(hi.a(this.b.a, 20.0f), hi.a(this.b.a, 20.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.leftMargin = hi.a(this.b.a, 12.0f);
        linearLayout2.addView(a(str2, new ss[0]), layoutParams);
        final TextView a = a();
        a.setText(i + "%");
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = hi.a(this.b.a, 12.0f);
        linearLayout2.addView(a, layoutParams2);
        linearLayout.addView(linearLayout2);
        xf xfVar = new xf(this.a, this.b, i);
        xfVar.setListener(new fi() {
            @Override
            public final void a(int i2) {
                zf.a(a, fiVar, i2);
            }
        });
        final hi hiVar = this.b;
        Objects.requireNonNull(hiVar);
        xfVar.setOnReleased(new Runnable() {
            @Override
            public final void run() {
                hi.this.d();
            }
        });
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, hi.a(this.b.a, 31.0f));
        layoutParams3.topMargin = hi.a(this.b.a, 4.0f);
        linearLayout.addView(xfVar, layoutParams3);
        if (str3 == null) {
            return linearLayout;
        }
        TextView textView = new TextView(this.a);
        textView.setText(str3);
        textView.setTextSize(2, 12.0f);
        textView.setTextColor(-7171947);
        textView.setTypeface(hi.f());
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = hi.a(this.b.a, 4.0f);
        linearLayout.addView(textView, layoutParams4);
        return linearLayout;
    }

    public static  void a(TextView textView, fi fiVar, int i) {
        textView.setText(i + "%");
        if (fiVar != null) {
            fiVar.a(i);
        }
    }

    public static void a(View view, boolean z) {
        view.setEnabled(z);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                a(viewGroup.getChildAt(i), z);
            }
        }
    }

    public final TextView a(String str, ss... ssVarArr) {
        TextView textView = new TextView(this.a);
        textView.setText(str);
        textView.setTextSize(2, 16.0f);
        textView.setTypeface(hi.f());
        textView.setTextColor(this.b.e());
        gs.a(textView, this.b.b, ssVarArr);
        return textView;
    }

    public static void a(yf yfVar, View view) {
        if (yfVar.isEnabled()) {
            boolean z = yfVar.f;
            yfVar.f = !z;
            yfVar.a(!z ? 1.0f : 0.0f);
            gi giVar = yfVar.i;
            if (giVar != null) {
                giVar.a(yfVar.f);
            }
        }
    }
}
