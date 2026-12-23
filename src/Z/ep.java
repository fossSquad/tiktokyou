package Z;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.windukk.mod.Main;
import java.util.ArrayList;

public final class ep {
    public static volatile Typeface m;
    public final Activity a;
    public final fc b;
    public final bp c;
    public final ap d;
    public final LinearLayout e;
    public final float f;
    public int g;
    public int h;
    public boolean i;
    public boolean j;
    public boolean k;
    public ValueAnimator l;

    public ep(Activity activity, ArrayList arrayList, final Runnable runnable, final Runnable runnable2) {
        int i;
        float f;
        this.a = activity;
        this.f = ViewConfiguration.get(activity).getScaledMinimumFlingVelocity() * 4.0f;
        Typeface a = a(activity);
        if (!arrayList.isEmpty()) {
            i = ((com.windukk.mod.hooks.commentimage.c) arrayList.get(0)).b;
        } else {
            i = (activity.getResources().getConfiguration().uiMode & 48) == 32 ? -15592942 : -1;
        }
        fc b = new fc(activity).b(k7.a("comment_preview_title", "Сохранение комментария"));
        this.b = b;
        b.c.setPadding(Main.dp(8.0f), Main.dp(12.0f), Main.dp(8.0f), Main.dp(24.0f));
        TextView textView = b.q;
        float f2 = 16.0f;
        if (textView != null) {
            textView.setTypeface(a);
            ((LinearLayout.LayoutParams) textView.getLayoutParams()).topMargin = Main.dp(16.0f);
        }
        LinearLayout linearLayout = new LinearLayout(activity);
        this.e = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(i);
        linearLayout.setPadding(0, Main.dp(4.0f), 0, Main.dp(4.0f));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            com.windukk.mod.hooks.commentimage.c cVar = (com.windukk.mod.hooks.commentimage.c) obj;
            if (cVar == null) {
                f = f2;
            } else {
                Bitmap bitmap = cVar.a;
                if (bitmap == null) {
                    f = f2;
                } else if (bitmap.isRecycled()) {
                    f = f2;
                } else {
                    ImageView imageView = new ImageView(activity);
                    imageView.setImageBitmap(cVar.a);
                    imageView.setAdjustViewBounds(true);
                    imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    f = f2;
                    this.e.addView(imageView, new LinearLayout.LayoutParams(-1, -2));
                }
            }
            f2 = f;
        }
        float f3 = f2;
        ap apVar = new ap(activity);
        this.d = apVar;
        apVar.setVerticalScrollBarEnabled(false);
        apVar.setNestedScrollingEnabled(true);
        apVar.setOverScrollMode(2);
        apVar.addView(this.e, new FrameLayout.LayoutParams(-1, -2));
        bp bpVar = new bp(this, activity);
        this.c = bpVar;
        this.b.getClass();
        float a2 = Main.dp(f3);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(a2);
        bpVar.setBackground(gradientDrawable);
        bpVar.setClipToOutline(true);
        bpVar.addView(apVar, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout a3 = this.b.a();
        a3.addView(bpVar, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) a3.getLayoutParams();
        this.b.getClass();
        layoutParams.topMargin = Main.dp(f3);
        TextView a4 = this.b.a(k7.a("comment_select_save", "Сохранить"), new Runnable() {
            @Override
            public final void run() {
                ep.this.a(runnable);
            }
        });
        a4.setTypeface(a);
        if (a4.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) a4.getParent();
            this.b.getClass();
            int a5 = Main.dp(8.0f);
            this.b.getClass();
            viewGroup.setPadding(a5, 0, Main.dp(8.0f), 0);
            if (viewGroup.getLayoutParams() instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) viewGroup.getLayoutParams();
                this.b.getClass();
                layoutParams2.topMargin = Main.dp(f3);
            }
        }
        fc fcVar = this.b;
        fcVar.A = new cp(this);
        fcVar.x = new Runnable() {
            @Override
            public final void run() {
                ep.this.b(runnable2);
            }
        };
        this.b.c.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                ep.this.a(view, i3, i4, i5, i6, i7, i8, i9, i10);
            }
        });
    }

    public final void a(Runnable runnable) {
        if (this.k) {
            return;
        }
        this.k = true;
        this.b.c((Runnable) null);
        if (runnable != null) {
            runnable.run();
        }
    }

    public final  void b(Runnable runnable) {
        a();
        if (this.k || runnable == null) {
            return;
        }
        runnable.run();
    }

    public final int b(int i) {
        ViewGroup.LayoutParams layoutParams;
        int i2;
        if (i == 0 || !this.j || !this.b.j() || this.h <= this.g || (layoutParams = this.b.c.getLayoutParams()) == null || (i2 = layoutParams.height) <= 0) {
            return 0;
        }
        int max = Math.max(this.g, Math.min(this.h, i + i2));
        a(max, true);
        return max - i2;
    }

    public static Typeface a(Context context) {
        Typeface typeface = m;
        if (typeface != null) {
            return typeface;
        }
        Typeface f = fc.f();
        if (context != null) {
            try {
                Typeface build = new Typeface.Builder(context.getAssets(), "aweme_info/Inter.ttf").setFontVariationSettings("'wght' 600").build();
                if (build != null) {
                    m = build;
                    return build;
                }
            } catch (Throwable th) {
            }
        }
        m = f;
        return f;
    }

    public final void a(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        int systemWindowInsetTop;
        LinearLayout linearLayout = this.b.c;
        if (linearLayout.getHeight() <= 0 || this.c.getHeight() <= 0) {
            return;
        }
        View view2 = linearLayout.getParent() instanceof View ? (View) linearLayout.getParent() : null;
        if (view2 != null && view2.getHeight() > 0) {
            i9 = view2.getHeight();
        } else {
            i9 = this.a.getResources().getDisplayMetrics().heightPixels;
        }
        WindowInsets rootWindowInsets = linearLayout.getRootWindowInsets();
        if (rootWindowInsets == null) {
            systemWindowInsetTop = 0;
        } else if (Build.VERSION.SDK_INT >= 30) {
            systemWindowInsetTop = rootWindowInsets.getInsets(WindowInsets.Type.statusBars()).top;
        } else {
            systemWindowInsetTop = rootWindowInsets.getSystemWindowInsetTop();
        }
        int height = this.e.getHeight() + (linearLayout.getHeight() - this.c.getHeight());
        this.b.getClass();
        int a = Main.dp(200.0f);
        this.b.getClass();
        int min = Math.min(height, Math.max(a, i9 - Math.max(Main.dp(64.0f), systemWindowInsetTop)));
        int min2 = Math.min(min, Math.min(min, Math.round(i9 * 0.67f)));
        if (min == this.h && min2 == this.g) {
            return;
        }
        this.h = min;
        this.g = min2;
        if (min > min2) {
            LinearLayout a2 = this.b.a();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) a2.getLayoutParams();
            if (layoutParams.height != 0 || layoutParams.weight != 1.0f) {
                layoutParams.height = 0;
                layoutParams.weight = 1.0f;
                a2.setLayoutParams(layoutParams);
            }
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.c.getLayoutParams();
            if (layoutParams2.height != -1) {
                layoutParams2.height = -1;
                this.c.setLayoutParams(layoutParams2);
            }
            if (this.j || this.l != null) {
                return;
            }
            a(this.i ? this.h : this.g, false);
        }
    }

    public final void a(float f) {
        ViewGroup.LayoutParams layoutParams;
        int i;
        if (this.j) {
            this.j = false;
            if (!this.b.j() || this.h <= this.g || (layoutParams = this.b.c.getLayoutParams()) == null || (i = layoutParams.height) <= 0) {
                return;
            }
            if (i <= this.g) {
                this.i = false;
            } else if (i >= this.h) {
                this.i = true;
            } else if (Math.abs(f) >= this.f) {
                this.i = f > 0.0f;
            } else {
                this.i = i - this.g >= this.h - i;
            }
            a(this.i ? this.h : this.g);
        }
    }

    public final void a(int i) {
        int i2;
        a();
        ViewGroup.LayoutParams layoutParams = this.b.c.getLayoutParams();
        if (layoutParams == null || (i2 = layoutParams.height) <= 0 || i2 == i) {
            return;
        }
        long max = Math.max(120L, Math.min(260L, (Math.abs(i - i2) * 260) / Math.max(1, this.h - this.g)));
        ValueAnimator ofInt = ValueAnimator.ofInt(i2, i);
        ofInt.setDuration(max);
        ofInt.setInterpolator(new DecelerateInterpolator());
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ep.this.a(valueAnimator);
            }
        });
        ofInt.addListener(new dp(this));
        this.l = ofInt;
        ofInt.start();
    }

    public final  void a(ValueAnimator valueAnimator) {
        a(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.l = null;
        }
    }

    public final void a(int i, boolean z) {
        int i2;
        ViewGroup.LayoutParams layoutParams = this.b.c.getLayoutParams();
        if (layoutParams == null || (i2 = layoutParams.height) == i) {
            return;
        }
        fc fcVar = this.b;
        fcVar.y = i;
        ViewGroup.LayoutParams layoutParams2 = fcVar.c.getLayoutParams();
        if (layoutParams2 != null && layoutParams2.height != i) {
            layoutParams2.height = i;
            fcVar.c.setLayoutParams(layoutParams2);
        }
        if (!z || i2 <= 0) {
            return;
        }
        this.b.c.offsetTopAndBottom(i2 - i);
    }
}
