package Z;

import android.animation.ValueAnimator;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.windukk.mod.Main;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class nn extends HorizontalScrollView {
    public static final String[] j = {"chat", "badge", "beta"};
    public final View[] a;
    public final int b;
    public final Runnable c;
    public final Runnable d;
    public int e;
    public int f;
    public int g;
    public boolean h;
    public ValueAnimator i;

    public nn(fc fcVar, String str) {
        super(fcVar.a);
        String[] strArr = j;
        this.a = new View[strArr.length * 3];
        this.c = new Runnable() {
            @Override
            public final void run() {
                nn.this.b();
            }
        };
        this.d = new Runnable() {
            @Override
            public final void run() {
                nn.this.a();
            }
        };
        this.e = strArr.length + 1;
        this.b = Main.dp(20.0f);
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        Drawable.ConstantState[] constantStateArr = new Drawable.ConstantState[strArr.length];
        int i = 0;
        while (true) {
            String[] strArr2 = j;
            Drawable.ConstantState constantState = null;
            if (i >= strArr2.length) {
                break;
            }
            BitmapDrawable a = fcVar.a("support_sheet/" + strArr2[i] + str);
            if (a != null) {
                constantState = a.getConstantState();
            }
            constantStateArr[i] = constantState;
            i++;
        }
        LinearLayout linearLayout = new LinearLayout(fcVar.a);
        linearLayout.setOrientation(0);
        int i2 = this.b;
        linearLayout.setPadding(i2, 0, i2, 0);
        for (int i3 = 0; i3 < this.a.length; i3++) {
            String[] strArr3 = j;
            int length = i3 % strArr3.length;
            Drawable.ConstantState constantState2 = constantStateArr[length];
            LinearLayout a2 = on.a(fcVar, constantState2 != null ? constantState2.newDrawable(getResources()) : null, strArr3[length]);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
            if (i3 > 0) {
                layoutParams.setMarginStart(Main.dp(4.0f));
            }
            linearLayout.addView(a2, layoutParams);
            this.a[i3] = a2;
        }
        addView(linearLayout, new FrameLayout.LayoutParams(-2, -2));
    }

    public final int a(int i) {
        View view = this.a[i];
        return view.getLeft() - ((getWidth() - view.getWidth()) / 2);
    }

    public final void b() {
        int scrollX = getScrollX() - a(this.e);
        b(Math.abs(scrollX) > Math.abs(a(this.e + 1) - a(this.e)) / 2 ? Integer.signum(scrollX) : 0);
    }

    public final void c(int i) {
        String[] strArr = j;
        int length = (i % strArr.length) + strArr.length;
        this.e = length;
        scrollTo(a(length), 0);
    }

    public final void d(int i) {
        removeCallbacks(this.c);
        removeCallbacks(this.d);
        if (!this.h && isAttachedToWindow() && isShown() && getWindowVisibility() == 0) {
            postDelayed(this.d, 2000L);
        }
        int a = a(i);
        if (a == getScrollX()) {
            c(i);
            return;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(getScrollX(), a);
        this.i = ofInt;
        ofInt.setDuration(220L);
        this.i.setInterpolator(new DecelerateInterpolator());
        this.i.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                nn.this.a(valueAnimator);
            }
        });
        this.i.addListener(new mn(this, i));
        this.i.start();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.h = true;
            removeCallbacks(this.c);
            removeCallbacks(this.d);
            ValueAnimator valueAnimator = this.i;
            if (valueAnimator != null) {
                valueAnimator.end();
            }
            this.g = 0;
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (actionMasked == 1) {
            this.h = false;
            int i = this.g;
            if (i != 0) {
                b(i);
                return dispatchTouchEvent;
            }
            b();
            return dispatchTouchEvent;
        }
        if (actionMasked != 3 && (actionMasked != 0 || dispatchTouchEvent)) {
            return dispatchTouchEvent;
        }
        this.h = false;
        d(this.e);
        return dispatchTouchEvent;
    }

    @Override
    public final void fling(int i) {
        int signum = Integer.signum(i);
        if (this.h) {
            this.g = signum;
        } else {
            b(signum);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        removeCallbacks(this.c);
        removeCallbacks(this.d);
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        this.h = false;
        super.onDetachedFromWindow();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (getWidth() != this.f) {
            this.f = getWidth();
            ValueAnimator valueAnimator = this.i;
            if (valueAnimator != null) {
                valueAnimator.end();
            }
            scrollTo(a(this.e), 0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int max = Math.max(1, View.MeasureSpec.getSize(i) - (this.b * 2));
        for (View view : this.a) {
            view.getLayoutParams().width = max;
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        int a = a(this.e - 1);
        int a2 = a(this.e + 1);
        super.onOverScrolled(Math.max(Math.min(a, a2), Math.min(i, Math.max(a, a2))), i2, z, z2);
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (i == i3 || this.h || this.i != null) {
            return;
        }
        removeCallbacks(this.c);
        removeCallbacks(this.d);
        postDelayed(this.c, 80L);
    }

    @Override
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        if (z) {
            removeCallbacks(this.d);
            if (!this.h && isAttachedToWindow() && isShown() && getWindowVisibility() == 0) {
                postDelayed(this.d, 2000L);
                return;
            }
            return;
        }
        removeCallbacks(this.d);
    }

    public final  void a(ValueAnimator valueAnimator) {
        scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        d(this.e + 1);
    }

    public final void b(int i) {
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        d((i * (getLayoutDirection() == 1 ? -1 : 1)) + this.e);
    }
}
