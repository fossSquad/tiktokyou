package Z;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.windukk.stable.ResourceOverlay;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class hi {
    public static final int d = Color.parseColor("#F5F5F5");
    public static final int e = Color.parseColor("#1E1E1E");
    public static final int f = Color.parseColor("#858585");
    public static final int g = Color.parseColor("#888888");
    public static final int h = Color.parseColor("#777778");
    public final Context a;
    public final boolean b;
    public final Runnable c;

    public hi(Context context, boolean z, Runnable runnable) {
        this.a = context;
        this.b = z;
        this.c = runnable;
    }

    public static int b(Context context) {
        int identifier = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static int c(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static Typeface f() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Typeface.create(Typeface.SANS_SERIF, 600, false);
        }
        return Typeface.create("sans-serif-medium", 0);
    }

    public final int a(float f2) {
        return (int) TypedValue.applyDimension(1, f2, this.a.getResources().getDisplayMetrics());
    }

    public final void d() {
        Runnable runnable = this.c;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final int e() {
        return this.b ? -1 : -16777216;
    }

    public final BitmapDrawable b(String str) {
        Bitmap a = a(this.a, str);
        if (a != null) {
            return new BitmapDrawable(this.a.getResources(), a);
        }
        return null;
    }

    public final LinearLayout c() {
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.b ? e : -1);
        gradientDrawable.setCornerRadius(a(16.0f));
        linearLayout.setBackground(gradientDrawable);
        return linearLayout;
    }

    public static int a() {
        if (ac.a().g()) {
            return zh.a();
        }
        return Color.parseColor("#FE2B54");
    }

    public static Bitmap b(Context context, String str) {
        try {
            InputStream open = ResourceOverlay.open(context, str);
            try {
                Bitmap decodeStream = BitmapFactory.decodeStream(open);
                if (open != null) {
                    open.close();
                }
                return decodeStream;
            } finally {
            }
        } catch (IOException e2) {
            return null;
        }
    }

    public static boolean a(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static void a(Activity activity, boolean z) {
        Window window = activity.getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        int i = !z ? 9984 : 1792;
        if (!z) {
            i |= 16;
        }
        window.getDecorView().setSystemUiVisibility(i);
    }

    public static Bitmap a(Context context, String str) {
        try {
            InputStream open = ResourceOverlay.open(context, "mod_icons/" + str + ".png");
            try {
                Bitmap decodeStream = BitmapFactory.decodeStream(open);
                if (open != null) {
                    open.close();
                }
                return decodeStream;
            } finally {
            }
        } catch (IOException e2) {
            return null;
        }
    }

    public static StateListDrawable a(Context context, boolean z, int i) {
        String str;
        String str2;
        BitmapDrawable bitmapDrawable;
        int parseColor = Color.parseColor((z ? "#555555" : "#BBBBBB"));
        StateListDrawable stateListDrawable = new StateListDrawable();
        Bitmap a = a(context, "ic_check_active");
        BitmapDrawable bitmapDrawable2 = null;
        if (a == null) {
            bitmapDrawable = null;
        } else {
            bitmapDrawable = new BitmapDrawable(context.getResources(), a);
            bitmapDrawable.setColorFilter(i, PorterDuff.Mode.SRC_IN);
        }
        Bitmap a2 = a(context, "ic_check_inactive");
        if (a2 != null) {
            bitmapDrawable2 = new BitmapDrawable(context.getResources(), a2);
            bitmapDrawable2.setColorFilter(parseColor, PorterDuff.Mode.SRC_IN);
        }
        if (bitmapDrawable != null) {
            stateListDrawable.addState(new int[]{R.attr.state_checked}, bitmapDrawable);
        }
        if (bitmapDrawable2 != null) {
            stateListDrawable.addState(new int[0], bitmapDrawable2);
        }
        return stateListDrawable;
    }

    public final BitmapDrawable a(int i, String str) {
        BitmapDrawable b = b(str);
        if (b != null) {
            b.setColorFilter(i, PorterDuff.Mode.SRC_IN);
        }
        return b;
    }

    public final CheckBox a(String str, String str2, boolean z, final gi giVar) {
        CheckBox checkBox = new CheckBox(this.a);
        final boolean z2 = false;
        checkBox.setSaveEnabled(false);
        checkBox.setText(str);
        checkBox.setTextSize(2, 16.0f);
        checkBox.setTypeface(f());
        checkBox.setMinHeight(a(48.0f));
        checkBox.setTextColor(e());
        checkBox.setButtonDrawable((Drawable) null);
        checkBox.setBackground(null);
        checkBox.setPadding(a(16.0f), 0, a(16.0f), 0);
        StateListDrawable a = a(this.a, this.b, a());
        BitmapDrawable b = b(str2);
        int a2 = a(20.0f);
        if (b != null) {
            b.setBounds(0, 0, a2, a2);
        }
        a.setBounds(0, 0, a2, a2);
        checkBox.setCompoundDrawables(b, null, a, null);
        checkBox.setCompoundDrawablePadding(a(12.0f));
        checkBox.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        checkBox.setChecked(z);
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                hi.this.a(giVar, z2, compoundButton, z3);
            }
        });
        a(checkBox);
        return checkBox;
    }

    public final void a(gi giVar, boolean z, CompoundButton compoundButton, boolean z2) {
        Runnable runnable;
        if (giVar != null) {
            giVar.a(z2);
        }
        if (!z || (runnable = this.c) == null) {
            return;
        }
        runnable.run();
    }

    public final RadioButton a(int i, String str, String str2) {
        String str3;
        String str4;
        RadioButton radioButton = new RadioButton(this.a);
        radioButton.setId(i);
        radioButton.setSaveEnabled(false);
        radioButton.setText(str);
        radioButton.setTextSize(2, 16.0f);
        radioButton.setTypeface(f());
        radioButton.setMinHeight(a(48.0f));
        radioButton.setTextColor(e());
        radioButton.setButtonDrawable((Drawable) null);
        radioButton.setBackground(null);
        radioButton.setPadding(a(16.0f), 0, a(16.0f), 0);
        int parseColor = Color.parseColor((this.b ? "#555555" : "#BBBBBB"));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, a(a(), "ic_radio_active"));
        stateListDrawable.addState(new int[0], a(parseColor, "ic_radio_inactive"));
        BitmapDrawable b = b(str2);
        int a = a(20.0f);
        if (b != null) {
            b.setBounds(0, 0, a, a);
        }
        stateListDrawable.setBounds(0, 0, a, a);
        radioButton.setCompoundDrawables(b, null, stateListDrawable, null);
        radioButton.setCompoundDrawablePadding(a(12.0f));
        radioButton.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        a(radioButton);
        return radioButton;
    }

    public final LinearLayout a(String str, String str2, TextView textView, final Runnable runnable) {
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setMinimumHeight(a(48.0f));
        linearLayout.setPadding(a(16.0f), 0, a(16.0f), 0);
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        linearLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                runnable.run();
            }
        });
        a(linearLayout);
        ImageView imageView = new ImageView(this.a);
        imageView.setImageBitmap(a(this.a, str));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(a(20.0f), a(20.0f)));
        TextView textView2 = new TextView(this.a);
        textView2.setText(str2);
        textView2.setTextSize(2, 16.0f);
        textView2.setTypeface(f());
        textView2.setTextColor(e());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.leftMargin = a(12.0f);
        linearLayout.addView(textView2, layoutParams);
        if (textView != null) {
            textView.setTextSize(2, 14.0f);
            textView.setTextColor(f);
            textView.setSingleLine(true);
            linearLayout.addView(textView);
        }
        ImageView imageView2 = new ImageView(this.a);
        imageView2.setImageBitmap(a(this.a, "ic_arrow_right"));
        imageView2.setColorFilter(h);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(a(20.0f), a(20.0f));
        layoutParams2.leftMargin = a(8.0f);
        linearLayout.addView(imageView2, layoutParams2);
        return linearLayout;
    }

    public final FrameLayout a(BitmapDrawable bitmapDrawable, String str, final String str2, int i, View.OnClickListener onClickListener) {
        int a;
        FrameLayout frameLayout = new FrameLayout(this.a);
        int a2 = a(14.0f);
        frameLayout.setPadding(0, a2, 0, a2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.b ? e : -1);
        gradientDrawable.setCornerRadii(a(i));
        frameLayout.setBackground(gradientDrawable);
        boolean z = (str2 == null && onClickListener == null) ? false : true;
        if (z) {
            if (onClickListener == null) {
                onClickListener = new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        hi.this.a(str2, view);
                    }
                };
            }
            frameLayout.setOnClickListener(onClickListener);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(-1);
            gradientDrawable2.setCornerRadii(a(i));
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setColor(this.b ? e : -1);
            gradientDrawable3.setCornerRadii(a(i));
            frameLayout.setBackground(new RippleDrawable(ColorStateList.valueOf(this.b ? 872415231 : 520093696), gradientDrawable3, gradientDrawable2));
        }
        ImageView imageView = new ImageView(this.a);
        imageView.setImageDrawable(bitmapDrawable);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a(20.0f), a(20.0f));
        layoutParams.leftMargin = a(16.0f);
        layoutParams.gravity = 19;
        frameLayout.addView(imageView, layoutParams);
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(this.a);
        textView.setText(str);
        textView.setTextSize(2, 16.0f);
        textView.setTextColor(e());
        textView.setTypeface(f());
        linearLayout.addView(textView);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.leftMargin = a(48.0f);
        if (!z) {
            a = a(16.0f);
        } else {
            a = a(52.0f);
        }
        layoutParams2.rightMargin = a;
        layoutParams2.gravity = 19;
        frameLayout.addView(linearLayout, layoutParams2);
        if (z) {
            ImageView imageView2 = new ImageView(this.a);
            imageView2.setImageBitmap(a(this.a, "ic_arrow_right"));
            imageView2.setColorFilter(h);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(a(20.0f), a(20.0f));
            layoutParams3.rightMargin = a(16.0f);
            layoutParams3.gravity = 21;
            frameLayout.addView(imageView2, layoutParams3);
        }
        return frameLayout;
    }

    public final  void a(String str, View view) {
        this.a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    public final ImageView a(String str) {
        ImageView imageView = new ImageView(this.a);
        imageView.setImageBitmap(a(this.a, str));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setPadding(a(8.0f), a(8.0f), a(8.0f), a(8.0f));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(872415231);
        imageView.setBackground(gradientDrawable);
        imageView.setColorFilter(-1, PorterDuff.Mode.SRC_IN);
        return imageView;
    }

    public final void a(View view, float f2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.b ? e : -1);
        gradientDrawable.setCornerRadius(a(f2));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1);
        gradientDrawable2.setCornerRadius(a(f2));
        view.setBackground(new RippleDrawable(ColorStateList.valueOf(this.b ? 872415231 : 520093696), gradientDrawable, gradientDrawable2));
    }

    public final void a(View view) {
        view.setBackground(new RippleDrawable(ColorStateList.valueOf(this.b ? 872415231 : 520093696), null, new ColorDrawable(-1)));
    }

    public final float[] a(int i) {
        float a = a(8.0f);
        if (i == 0) {
            return new float[]{a, a, a, a, 0.0f, 0.0f, 0.0f, 0.0f};
        }
        if (i == 1) {
            return new float[]{0.0f, 0.0f, 0.0f, 0.0f, a, a, a, a};
        }
        if (i != 2) {
            return new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        }
        return new float[]{a, a, a, a, a, a, a, a};
    }
}
