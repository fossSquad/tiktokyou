package com.windukk.mod.hooks;
import Z.*;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class EdgeSpeedupHooks {
    public static void a(jc jcVar, LinearLayout linearLayout, int i, float f, View view, com.windukk.mod.utils.a aVar) {
        if (jcVar == null || linearLayout == null) {
            return;
        }
        int i2 = view != null ? 0 : i;
        try {
            jcVar.a = linearLayout;
            jcVar.c = Math.max(0.0f, f);
            jcVar.h = new com.windukk.mod.utils.b(jcVar, linearLayout, aVar);
            linearLayout.getViewTreeObserver().addOnPreDrawListener(new hc(linearLayout, jcVar));
            a(jcVar.getWindow(), i, i2, 0.0f);
            if (view == null) {
                view = linearLayout;
            }
            a(view);
            linearLayout.addOnAttachStateChangeListener(new gc(jcVar, i, i2, 0.0f));
        } catch (Throwable th) {
            String decrypt = "Sheet window bind failed";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
        }
    }

    public static FrameLayout a(Context context, LinearLayout linearLayout, int i, View.OnClickListener onClickListener) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setFitsSystemWindows(false);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        if (onClickListener != null) {
            frameLayout.setOnClickListener(onClickListener);
        }
        linearLayout.setClickable(true);
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, i, 80));
        return frameLayout;
    }

    public static void a(final jc jcVar, float f, long j, TimeInterpolator timeInterpolator, Runnable runnable) {
        ValueAnimator valueAnimator = jcVar.g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(jcVar.d, f);
        ofFloat.setDuration(j);
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                EdgeSpeedupHooks.a(jcVar, ((Float) valueAnimator2.getAnimatedValue()).floatValue());
            }
        });
        ofFloat.addListener(new ic(jcVar, runnable));
        jcVar.g = ofFloat;
        ofFloat.start();
    }

    public static void a(jc jcVar, float f) {
        View view = jcVar.a;
        if (view == null) {
            return;
        }
        jcVar.d = f;
        int max = Math.max(1, view.getHeight());
        if (f >= 0.0f) {
            view.setTranslationY(f);
            view.setScaleY(1.0f);
        } else {
            float f3 = view.getResources().getDisplayMetrics().density * 28.0f;
            float exp = (1.0f - ((float) Math.exp(f / (2.0f * f3)))) * f3;
            view.setTranslationY(0.0f);
            float f2 = max;
            view.setPivotY(f2);
            view.setScaleY((exp / f2) + 1.0f);
        }
        if (jcVar.b != null) {
            jcVar.b.setAlpha(Math.round(jcVar.c * 255.0f * (1.0f - Math.max(0.0f, Math.min(1.0f, f / max)))));
        }
    }

    public static void a(Window window, int i, int i2, float f) {
        WindowInsetsController insetsController;
        if (window == null) {
            return;
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setWindowAnimations(0);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 80;
        if (f >= 0.0f) {
            attributes.dimAmount = f;
        }
        attributes.flags = (attributes.flags | (-2147483392)) & (-201327105);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
        if (f > 0.0f) {
            window.addFlags(2);
        } else if (f == 0.0f) {
            window.clearFlags(2);
        }
        View decorView = window.getDecorView();
        decorView.setFitsSystemWindows(false);
        if (i3 >= 30) {
            window.setDecorFitsSystemWindows(false);
        }
        View findViewById = window.findViewById(R.id.content);
        if (findViewById != null) {
            findViewById.setFitsSystemWindows(false);
            if (findViewById instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) findViewById;
                viewGroup.setClipToPadding(false);
                viewGroup.setClipChildren(false);
            }
        }
        boolean z = Color.luminance(i) > 0.5f;
        decorView.setSystemUiVisibility(z ? 1808 : 1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(i2);
        if (i3 >= 27) {
            window.setNavigationBarDividerColor(i2);
        }
        if (i3 >= 29) {
            window.setNavigationBarContrastEnforced(false);
        }
        if (i3 < 30 || (insetsController = window.getInsetsController()) == null) {
            return;
        }
        insetsController.setSystemBarsAppearance(z ? 16 : 0, 16);
    }

    public static void a(View view) {
        final int paddingLeft = view.getPaddingLeft();
        final int paddingTop = view.getPaddingTop();
        final int paddingRight = view.getPaddingRight();
        final int paddingBottom = view.getPaddingBottom();
        view.setFitsSystemWindows(false);
        view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
            @Override
            public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                return EdgeSpeedupHooks.a(paddingLeft, paddingTop, paddingRight, paddingBottom, view2, windowInsets);
            }
        });
        view.requestApplyInsets();
    }

    public static WindowInsets a(int i, int i2, int i3, int i4, View view, WindowInsets windowInsets) {
        int systemWindowInsetBottom;
        if (Build.VERSION.SDK_INT >= 30) {
            systemWindowInsetBottom = Math.max(windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom, windowInsets.getInsets(WindowInsets.Type.ime()).bottom);
        } else {
            systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
        }
        view.setPadding(i, i2, i3, i4 + systemWindowInsetBottom);
        return windowInsets;
    }
}
