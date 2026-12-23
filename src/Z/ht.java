package Z;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

public final class ht {
    public final t5 a;
    public final hi b;

    public ht(t5 t5Var, hi hiVar) {
        this.a = t5Var;
        this.b = hiVar;
    }

    public final void a(View view, final String[] strArr, String[] strArr2, final int i, final IntConsumer intConsumer) {
        int a;
        int i2;
        String[] strArr3 = strArr2;
        if (strArr3.length == 0 || strArr.length != strArr3.length || this.a.isFinishing()) {
            return;
        }
        int a2 = hi.a(this.b.a, 16.0f);
        FrameLayout frameLayout = new FrameLayout(this.a);
        frameLayout.setPadding(a2, a2, a2, a2);
        frameLayout.setClipToPadding(false);
        final LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(hi.a(this.b.a, 4.0f), hi.a(this.b.a, 4.0f), hi.a(this.b.a, 4.0f), hi.a(this.b.a, 4.0f));
        hi hiVar = this.b;
        int i3 = hiVar.b ? -13882324 : -1;
        float a3 = hi.a(hiVar.a, 16.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i3);
        gradientDrawable.setCornerRadius(a3);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setClipToOutline(true);
        float f = 12.0f;
        linearLayout.setElevation(hi.a(this.b.a, 12.0f));
        final PopupWindow popupWindow = new PopupWindow((View) frameLayout, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setAnimationStyle(0);
        final boolean[] zArr = {false};
        Consumer consumer = new Consumer() {
            @Override
            public final void accept(Object obj) {
                ht.a(zArr, linearLayout, popupWindow, (Runnable) obj);
            }
        };
        final ImageView[] imageViewArr = new ImageView[strArr3.length];
        PopupWindow popupWindow2 = popupWindow;
        final IntConsumer intConsumer2 = new IntConsumer() {
            @Override
            public final void accept(int i4) {
                ht.this.a(imageViewArr, strArr, i4);
            }
        };
        Consumer consumer2 = consumer;
        final boolean[] zArr2 = {false};
        int i4 = 0;
        while (i4 < strArr3.length) {
            LinearLayout linearLayout2 = new LinearLayout(this.a);
            linearLayout2.setGravity(16);
            final Consumer consumer3 = consumer2;
            linearLayout2.setPadding(hi.a(this.b.a, f), hi.a(this.b.a, f), hi.a(this.b.a, 12.0f), hi.a(this.b.a, 12.0f));
            linearLayout2.setMinimumHeight(hi.a(this.b.a, 44.0f));
            ImageView imageView = new ImageView(this.a);
            imageViewArr[i4] = imageView;
            linearLayout2.addView(imageView, new LinearLayout.LayoutParams(hi.a(this.b.a, 20.0f), hi.a(this.b.a, 20.0f)));
            TextView textView = new TextView(this.a);
            textView.setText(strArr2[i4]);
            textView.setTextColor(this.b.e());
            textView.setTextSize(2, 14.0f);
            textView.setTypeface(hi.f());
            textView.setIncludeFontPadding(false);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams.setMarginStart(hi.a(this.b.a, 12.0f));
            linearLayout2.addView(textView, layoutParams);
            final int i5 = i4;
            ImageView[] imageViewArr2 = imageViewArr;
            PopupWindow popupWindow3 = popupWindow2;
            linearLayout2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    ht.a(zArr, zArr2, i5, i, consumer3, intConsumer2, linearLayout, intConsumer, view2);
                }
            });
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            if (i5 > 0) {
                layoutParams2.topMargin = hi.a(this.b.a, 4.0f);
            }
            linearLayout.addView(linearLayout2, layoutParams2);
            i4 = i5 + 1;
            popupWindow2 = popupWindow3;
            consumer2 = consumer3;
            imageViewArr = imageViewArr2;
            f = 12.0f;
            strArr3 = strArr2;
        }
        final Consumer consumer4 = consumer2;
        PopupWindow popupWindow4 = popupWindow2;
        intConsumer2.accept(i);
        DisplayMetrics displayMetrics = this.a.getResources().getDisplayMetrics();
        int i6 = displayMetrics.widthPixels;
        int i7 = displayMetrics.heightPixels;
        int a4 = hi.a(this.b.a, 16.0f);
        int min = Math.min(hi.a(this.b.a, 252.0f), i6 - (a4 * 2));
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = linearLayout.getMeasuredHeight();
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(min, -2));
        popupWindow4.setTouchInterceptor(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return ht.a(linearLayout, consumer4, view2, motionEvent);
            }
        });
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int b = hi.b((Context) this.a);
        int c = hi.c(this.a);
        int i8 = i7 - b;
        int a5 = ((i8 - hi.a(this.b.a, 12.0f)) - iArr[1]) - view.getHeight();
        boolean z = a5 < measuredHeight && iArr[1] - c > a5;
        int max = Math.max(a4 - a2, Math.min(((i6 - min) - a4) - a2, (((view.getWidth() + iArr[0]) - min) - a2) - hi.a(this.b.a, 8.0f)));
        if (z) {
            a = ((iArr[1] - hi.a(this.b.a, 4.0f)) - measuredHeight) - a2;
        } else {
            a = (hi.a(this.b.a, 4.0f) + (view.getHeight() + iArr[1])) - a2;
        }
        int max2 = Math.max((hi.a(this.b.a, 8.0f) + c) - a2, Math.min(((i8 - measuredHeight) - hi.a(this.b.a, 8.0f)) - a2, a));
        linearLayout.setPivotX(min);
        linearLayout.setPivotY(z ? measuredHeight : 0.0f);
        linearLayout.setAlpha(0.0f);
        linearLayout.setScaleX(0.6f);
        linearLayout.setScaleY(0.6f);
        if (z) {
            i2 = hi.a(this.b.a, 8.0f);
        } else {
            i2 = -hi.a(this.b.a, 8.0f);
        }
        for (int i9 = 0; i9 < linearLayout.getChildCount(); i9++) {
            View childAt = linearLayout.getChildAt(i9);
            childAt.setAlpha(0.0f);
            childAt.setTranslationY(i2);
            childAt.animate().alpha(1.0f).translationY(0.0f).setStartDelay((i9 * 30) + 60).setDuration(220L).setInterpolator(new DecelerateInterpolator(2.0f)).start();
        }
        popupWindow4.showAtLocation(view, 51, max, max2);
        linearLayout.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(new DecelerateInterpolator(2.0f)).start();
    }

    public static  void a(boolean[] zArr, LinearLayout linearLayout, final PopupWindow popupWindow, final Runnable runnable) {
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        linearLayout.animate().cancel();
        linearLayout.animate().alpha(0.0f).scaleX(0.85f).scaleY(0.85f).setStartDelay(0L).setDuration(130L).setInterpolator(new AccelerateInterpolator()).withEndAction(new Runnable() {
            @Override
            public final void run() {
                ht.a(popupWindow, runnable);
            }
        }).start();
    }

    public static  void a(PopupWindow popupWindow, Runnable runnable) {
        try {
            popupWindow.dismiss();
        } catch (Throwable th) {
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void a(ImageView[] imageViewArr, String[] strArr, int i) {
        int i2;
        int i3 = 0;
        while (i3 < imageViewArr.length) {
            ImageView imageView = imageViewArr[i3];
            View view = (View) imageView.getParent();
            boolean z = i3 == i;
            view.setSelected(z);
            hi hiVar = this.b;
            if (z) {
                i2 = hiVar.b ? -12961222 : hi.d;
            } else {
                i2 = 0;
            }
            float a = hi.a(hiVar.a, 12.0f);
            hiVar.getClass();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(i2);
            gradientDrawable.setCornerRadius(a);
            view.setBackground(gradientDrawable);
            imageView.setImageBitmap(hi.a(this.b.a, z ? "dm_feed/menu_check" : strArr[i3]));
            if (z) {
                imageView.setColorFilter(this.b.e());
            } else {
                imageView.clearColorFilter();
            }
            i3++;
        }
    }

    public static  void a(boolean[] zArr, boolean[] zArr2, final int i, int i2, final Consumer consumer, IntConsumer intConsumer, LinearLayout linearLayout, final IntConsumer intConsumer2, View view) {
        if (zArr[0] || zArr2[0]) {
            return;
        }
        if (i != i2) {
            zArr2[0] = true;
            intConsumer.accept(i);
            linearLayout.postDelayed(new Runnable() {
                @Override
                public final void run() {
                    consumer.accept(new Runnable() {
                        @Override
                        public final void run() {
                            r1.accept(r2);
                        }
                    });
                }
            }, 110L);
            return;
        }
        consumer.accept(null);
    }

    public static  boolean a(LinearLayout linearLayout, Consumer consumer, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 4) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (motionEvent.getX() >= linearLayout.getLeft() && motionEvent.getX() <= linearLayout.getRight() && motionEvent.getY() >= linearLayout.getTop() && motionEvent.getY() <= linearLayout.getBottom()) {
                return false;
            }
        }
        consumer.accept(null);
        return true;
    }
}
