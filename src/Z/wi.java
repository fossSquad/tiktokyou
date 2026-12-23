package Z;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.Property;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.windukk.hook.HookBridge;
import com.windukk.mod.Main;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ni.shikatu.kotlin.NoWhenBranchMatchedException;
import ni.shikatu.kotlin.Pair;
import ni.shikatu.kotlin.Result;
import ni.shikatu.kotlin.ResultKt;
import ni.shikatu.kotlin.TuplesKt;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.comparisons.ComparisonsKt;
import ni.shikatu.kotlin.jvm.functions.Function0;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.jvm.internal.Ref;
import ni.shikatu.kotlin.ranges.RangesKt;
import ni.shikatu.kotlin.text.StringsKt;

public abstract class wi {
    public static ObjectAnimator a;
    public static WeakReference b;
    public static WeakReference c;
    public static boolean e;
    public static ui g;
    public static ti d = ti.a;
    public static final Rect f = new Rect();
    public static float i = Float.NaN;
    public static float j = Float.NaN;
    public static final Runnable k = new Runnable() {
        @Override
        public final void run() {
            wi.f();
        }
    };

    public static final void a(hi hiVar, FrameLayout frameLayout, LinearLayout linearLayout, ImageView imageView, Activity activity) {
        float a2 = hi.a(hiVar.a, 10.0f);
        float a3 = hi.a(hiVar.a, 12.0f);
        float width = (frameLayout.getWidth() - linearLayout.getWidth()) - a3;
        boolean z = (((float) imageView.getWidth()) / 2.0f) + imageView.getX() > ((float) frameLayout.getWidth()) / 2.0f;
        linearLayout.setX(RangesKt.coerceIn(z ? (imageView.getX() + imageView.getWidth()) - linearLayout.getWidth() : imageView.getX(), a3, RangesKt.coerceAtLeast(width, a3)));
        float y = (imageView.getY() - a2) - linearLayout.getHeight();
        float y2 = imageView.getY() + imageView.getHeight() + a2;
        float c2 = hi.c(activity);
        if (y < c2) {
            y = y2;
        }
        linearLayout.setY(y);
        linearLayout.setPivotX(z ? linearLayout.getWidth() : 0.0f);
        linearLayout.setPivotY(y >= c2 ? linearLayout.getHeight() : 0.0f);
        linearLayout.setScaleX(0.9f);
        linearLayout.setScaleY(0.9f);
        linearLayout.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(160L).start();
        boolean z2 = y >= c2;
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            int i3 = z2 ? (childCount - 1) - i2 : i2;
            childAt.setAlpha(0.0f);
            childAt.setTranslationY(hi.a(hiVar.a, z2 ? 14.0f : -14.0f));
            childAt.setScaleX(0.92f);
            childAt.setScaleY(0.92f);
            childAt.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(i3 * 45).setDuration(260L).setInterpolator(new OvershootInterpolator(1.4f)).start();
        }
    }

    public static final void b(ImageView imageView) {
        ObjectAnimator objectAnimator = a;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        a = null;
        if (g == ui.a && imageView.isAttachedToWindow()) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ROTATION, 0.0f, -16.0f, 13.0f, -9.0f, 5.0f, -2.0f, 0.0f);
            ofFloat.setDuration(650L);
            ofFloat.setInterpolator(new DecelerateInterpolator());
            ofFloat.start();
            a = ofFloat;
        }
    }

    public static final Unit c() {
        return Unit.INSTANCE;
    }

    public static final void d() {
        a();
        WeakReference weakReference = b;
        ImageView imageView = weakReference != null ? (ImageView) weakReference.get() : null;
        b = null;
        d = ti.a;
        g = null;
        ObjectAnimator objectAnimator = a;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        a = null;
        ViewParent parent = imageView != null ? imageView.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(imageView);
        }
    }

    public static final void e() {
        Application application;
        if (e || (application = Main.mainApplication) == null) {
            return;
        }
        e = true;
        application.registerActivityLifecycleCallbacks(new vi());
    }

    public static final void f() {
        ImageView imageView;
        WeakReference weakReference = b;
        if (weakReference == null || (imageView = (ImageView) weakReference.get()) == null) {
            return;
        }
        Context context = imageView.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return;
        }
        a(activity, imageView);
    }

    public static final Unit c(Activity activity) {
        Object obj;
        Object obj2;
        a();
        pj pjVar = pj.a;
        if (!pj.g) {
            hi.a(activity);
            pj.o = hi.a();
            pj.a(false);
            pj.g = true;
            ArrayList arrayList = pj.h;
            synchronized (arrayList) {
                if (arrayList.isEmpty()) {
                    try {
                        Result.Companion companion = Result.Companion;
                        obj = ResultCompat.constructor(Boolean.valueOf(arrayList.add(HookBridge.hookMethod(Activity.class.getDeclaredMethod("dispatchTouchEvent", MotionEvent.class), new wi$before$1(pjVar)))));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = ResultCompat.constructor(ResultKt.createFailure(th));
                    }
                    Throwable th2 = ResultCompat.exceptionOrNull(obj);
                    if (th2 != null) {
                        g7.a(6, g7.a("Failed to hook Activity#dispatchTouchEvent", new Object[0]), th2);
                    }
                    pj pjVar2 = pj.a;
                    try {
                        Result.Companion companion3 = Result.Companion;
                        obj2 = ResultCompat.constructor(Boolean.valueOf(pj.h.add(HookBridge.hookMethod(ViewGroup.class.getDeclaredMethod("dispatchTouchEvent", MotionEvent.class), new wi$before$2(pjVar2)))));
                    } catch (Throwable th3) {
                        Result.Companion companion4 = Result.Companion;
                        obj2 = ResultCompat.constructor(ResultKt.createFailure(th3));
                    }
                    Throwable th4 = ResultCompat.exceptionOrNull(obj2);
                    if (th4 != null) {
                        g7.a(6, g7.a("Failed to hook ViewGroup#dispatchTouchEvent", new Object[0]), th4);
                    }
                }
            }
        }
        a(activity, ti.c);
        return Unit.INSTANCE;
    }

    public static final void f(Activity activity) {
        Object obj;
        if (StringsKt.startsWith$default(activity.getClass().getName(), "com.windukk.mod", false, 2, (Object) null)) {
            return;
        }
        Window window = activity.getWindow();
        View decorView = window != null ? window.getDecorView() : null;
        FrameLayout frameLayout = decorView instanceof FrameLayout ? (FrameLayout) decorView : null;
        if (frameLayout != null && frameLayout.findViewWithTag("UiHideFloatingButton") == null) {
            d();
            try {
                Result.Companion companion = Result.Companion;
                ImageView a2 = a(activity, frameLayout);
                frameLayout.addView(a2);
                b = new WeakReference(a2);
                a(activity, a2);
                obj = ResultCompat.constructor(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = ResultCompat.constructor(ResultKt.createFailure(th));
            }
            Throwable th2 = ResultCompat.exceptionOrNull(obj);
            if (th2 != null) {
                g7.a(6, g7.a("Failed to show UI hide button", new Object[0]), th2);
            }
        }
    }

    public static final Unit e(Activity activity) {
        a();
        a(activity, ti.a);
        yi.a(activity, false);
        return Unit.INSTANCE;
    }

    public static final Unit d(Activity activity) {
        a();
        a(activity, ti.a);
        tj.b(activity);
        return Unit.INSTANCE;
    }

    public static final Unit b() {
        pj pjVar = pj.a;
        pj.a(false);
        return Unit.INSTANCE;
    }

    public static void b(final Activity activity) {
        final ImageView imageView;
        int i2;
        WeakReference weakReference = b;
        if (weakReference == null || (imageView = (ImageView) weakReference.get()) == null) {
            return;
        }
        ViewParent parent = imageView.getParent();
        final FrameLayout frameLayout = parent instanceof FrameLayout ? (FrameLayout) parent : null;
        if (frameLayout == null) {
            return;
        }
        a();
        final hi hiVar = new hi(activity, hi.a(activity), null);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        frameLayout2.setTag("UiHideFloatingMenu");
        frameLayout2.setClickable(true);
        frameLayout2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                wi.a(activity, view);
            }
        });
        final LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClickable(true);
        linearLayout.setAlpha(0.0f);
        frameLayout2.addView(linearLayout, new FrameLayout.LayoutParams(-2, -2, 8388659));
        Pair a2 = a(activity, hiVar, "ic_editmode", k7.a("ui_hide_menu_hide"), null, new Function0() {
            public final Object invoke() {
                return wi.c(activity);
            }
        });
        String b2 = xj.b();
        List a3 = xj.a();
        if ((a3 instanceof Collection) && a3.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it = a3.iterator();
            i2 = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((wj) it.next()).d, b2) && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        String a4 = k7.a("ui_hide_section");
        Integer valueOf = Integer.valueOf(i2);
        if (i2 <= 0) {
            valueOf = null;
        }
        Pair a5 = a(activity, hiVar, "ic_list", a4, valueOf != null ? String.valueOf(valueOf.intValue()) : null, new Function0() {
            public final Object invoke() {
                return wi.d(activity);
            }
        });
        Pair a6 = a(activity, hiVar, "ic_startup_faq", k7.a("ui_hide_menu_guide"), null, new Function0() {
            public final Object invoke() {
                return wi.e(activity);
            }
        });
        int coerceAtMost = RangesKt.coerceAtMost(ComparisonsKt.maxOf(((Number) a2.getSecond()).intValue(), new int[]{((Number) a5.getSecond()).intValue(), ((Number) a6.getSecond()).intValue(), hi.a(hiVar.a, 232.0f)}), frameLayout.getWidth() - hi.a(hiVar.a, 24.0f));
        linearLayout.addView((View) a2.getFirst(), new LinearLayout.LayoutParams(coerceAtMost, hi.a(hiVar.a, 52.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(coerceAtMost, hi.a(hiVar.a, 52.0f));
        layoutParams.topMargin = hi.a(hiVar.a, 8.0f);
        linearLayout.addView((View) a5.getFirst(), layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(coerceAtMost, hi.a(hiVar.a, 52.0f));
        layoutParams2.topMargin = hi.a(hiVar.a, 8.0f);
        linearLayout.addView((View) a6.getFirst(), layoutParams2);
        frameLayout.addView(frameLayout2, RangesKt.coerceAtLeast(frameLayout.indexOfChild(imageView), 0), new FrameLayout.LayoutParams(-1, -1));
        c = new WeakReference(frameLayout2);
        a(activity, ti.b);
        linearLayout.post(new Runnable() {
            @Override
            public final void run() {
                wi.a(hi.this, frameLayout, linearLayout, imageView, activity);
            }
        });
    }

    public static void a(Activity activity, ti tiVar) {
        ImageView imageView;
        d = tiVar;
        WeakReference weakReference = b;
        if (weakReference == null || (imageView = (ImageView) weakReference.get()) == null) {
            return;
        }
        a(activity, imageView);
    }

    public static void a(Activity activity, ImageView button) {
        hi palette = new hi(activity, hi.a((Context) activity), (Runnable) null);
        int accent = hi.a();
        int size = (int) TypedValue.applyDimension(1, 56.0f, activity.getResources().getDisplayMetrics());
        int iconSize = (int) TypedValue.applyDimension(1, 20.0f, activity.getResources().getDisplayMetrics());
        if (d != ti.c) {
            pj pjVar = pj.a;
            if (pj.g) {
                d = ti.c;
            }
        }
        ui state;
        switch (d.ordinal()) {
            case 0:
                state = ui.a;
                break;
            case 1:
                state = ui.b;
                break;
            case 2: {
                pj pjVar2 = pj.a;
                state = pj.d() ? ui.d : ui.c;
                break;
            }
            default:
                throw new NoWhenBranchMatchedException();
        }
        switch (d.ordinal()) {
            case 0: {
                button.setImageDrawable(palette.a(-1, "ic_pencil"));
                GradientDrawable background = new GradientDrawable();
                background.setColor(accent);
                background.setCornerRadius(size / 2.0f);
                button.setBackground(background);
                button.setContentDescription(k7.a("ui_hide_section"));
                break;
            }
            case 1: {
                button.setImageDrawable(new g3((float) (int) TypedValue.applyDimension(1, 2.4f, activity.getResources().getDisplayMetrics()), iconSize));
                GradientDrawable background = new GradientDrawable();
                background.setColor(accent);
                background.setCornerRadius(size / 2.0f);
                button.setBackground(background);
                button.setContentDescription(k7.a("ui_hide_close"));
                break;
            }
            case 2: {
                pj pjVar3 = pj.a;
                if (pj.d()) {
                    button.setImageDrawable(palette.a(accent, "ic_restart"));
                    button.setContentDescription(k7.a("ui_hide_reset_selection"));
                } else {
                    button.setImageDrawable(new zd(accent, (float) (int) TypedValue.applyDimension(1, 2.4f, activity.getResources().getDisplayMetrics()), iconSize, new float[]{0.2f, 0.52f, 0.42f, 0.72f, 0.8f, 0.3f}));
                    button.setContentDescription(k7.a("ui_hide_confirm"));
                }
                GradientDrawable background = new GradientDrawable();
                background.setColor(-1);
                background.setCornerRadius(size / 2.0f);
                button.setBackground(background);
                break;
            }
            default:
                throw new NoWhenBranchMatchedException();
        }
        ui previous = g;
        g = state;
        if (previous == null) {
            a(button);
            return;
        }
        if (previous == state) {
            return;
        }
        ObjectAnimator running = a;
        if (running != null) {
            running.cancel();
        }
        a = null;
        button.setCameraDistance(button.getResources().getDisplayMetrics().density * 8000.0f);
        boolean wasOpen = previous == ui.a || previous == ui.b;
        boolean isOpen = state == ui.a || state == ui.b;
        boolean flip = wasOpen != isOpen;
        if (flip) {
            button.setRotation(0.0f);
            button.setRotationY(state == ui.a ? -90.0f : 90.0f);
            button.setScaleX(0.9f);
            button.setScaleY(0.9f);
        } else {
            float rotation;
            switch (state.ordinal()) {
                case 0:
                    rotation = -120.0f;
                    break;
                case 1:
                    rotation = 90.0f;
                    break;
                case 2:
                    rotation = 0.0f;
                    break;
                case 3:
                    rotation = -180.0f;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            button.setRotation(rotation);
            button.setRotationY(0.0f);
            float scale = state == ui.c ? 0.6f : 0.82f;
            button.setScaleX(scale);
            button.setScaleY(scale);
        }
        button.animate().rotation(0.0f).rotationY(0.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(0L).setDuration(flip ? 340L : 300L).setInterpolator(new OvershootInterpolator(flip ? 1.2f : 1.8f)).start();
    }

    public static void a(final ImageView imageView) {
        ObjectAnimator objectAnimator = a;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        a = null;
        imageView.setScaleX(0.0f);
        imageView.setScaleY(0.0f);
        imageView.setRotation(-60.0f);
        imageView.animate().scaleX(1.0f).scaleY(1.0f).rotation(0.0f).setStartDelay(0L).setDuration(420L).setInterpolator(new OvershootInterpolator(2.2f)).withEndAction(new Runnable() {
            @Override
            public final void run() {
                wi.b(imageView);
            }
        }).start();
    }

    public static void a(Activity activity) {
        pj pjVar = pj.a;
        cj cjVar = (cj) CollectionsKt.getOrNull(pj.l, pj.m);
        yj yjVar = null;
        if (cjVar != null) {
            if (cjVar.a.get() == null) {
                pj.a(false);
            } else {
                yjVar = new yj(cjVar.b, cjVar.c);
            }
        }
        if (yjVar == null) {
            pj.o();
            a(activity, ti.a);
        } else {
            zj.a(activity, yjVar, new Function0() {
                public final Object invoke() {
                    return wi.b();
                }
            }, new Function0() {
                public final Object invoke() {
                    return wi.c();
                }
            });
        }
    }

    public static final void a(Activity activity, View view) {
        a();
        a(activity, ti.a);
    }

    public static void a() {
        WeakReference weakReference = c;
        View view = weakReference != null ? (View) weakReference.get() : null;
        c = null;
        ViewParent parent = view != null ? view.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
    }

    public static Pair a(Activity activity, hi hiVar, String str, String str2, String str3, final Function0 function0) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(hi.a(hiVar.a, 18.0f), 0, hi.a(hiVar.a, 20.0f), 0);
        int i2 = hiVar.b ? -14935010 : -1;
        float a2 = hi.a(hiVar.a, 26.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i2);
        gradientDrawable.setCornerRadius(a2);
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setElevation(hi.a(hiVar.a, 4.0f));
        linearLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                wi.a(function0, view);
            }
        });
        int paddingRight = linearLayout.getPaddingRight() + linearLayout.getPaddingLeft();
        int a3 = hi.a(hiVar.a, 20.0f);
        ImageView imageView = new ImageView(activity);
        imageView.setImageDrawable(hiVar.a(hi.h, str));
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(a3, a3));
        TextView textView = new TextView(activity);
        textView.setText(str2);
        textView.setTextSize(2, 16.0f);
        textView.setTextColor(hiVar.e());
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginStart(hi.a(hiVar.a, 14.0f));
        linearLayout.addView(textView, layoutParams);
        textView.measure(makeMeasureSpec, makeMeasureSpec);
        int measuredWidth = textView.getMeasuredWidth() + layoutParams.getMarginStart() + paddingRight + a3;
        if (str3 != null) {
            TextView textView2 = new TextView(activity);
            textView2.setText(str3);
            textView2.setTextSize(2, 14.0f);
            textView2.setTextColor(hi.f);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMarginStart(hi.a(hiVar.a, 16.0f));
            linearLayout.addView(textView2, layoutParams2);
            textView2.measure(makeMeasureSpec, makeMeasureSpec);
            measuredWidth += textView2.getMeasuredWidth() + layoutParams2.getMarginStart();
        }
        return TuplesKt.to(linearLayout, Integer.valueOf(measuredWidth));
    }

    public static final void a(Function0 function0, View view) {
        function0.invoke();
    }

    public static ImageView a(final Activity activity, final FrameLayout frameLayout) {
        final hi hiVar = new hi(activity, hi.a(activity), null);
        final int applyDimension = (int) TypedValue.applyDimension(1, 56.0f, activity.getResources().getDisplayMetrics());
        int applyDimension2 = (applyDimension - ((int) TypedValue.applyDimension(1, 20.0f, activity.getResources().getDisplayMetrics()))) / 2;
        final ImageView imageView = new ImageView(activity);
        imageView.setTag("UiHideFloatingButton");
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(applyDimension2, applyDimension2, applyDimension2, applyDimension2);
        imageView.setElevation((int) TypedValue.applyDimension(1, 6.0f, activity.getResources().getDisplayMetrics()));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(applyDimension, applyDimension);
        layoutParams.gravity = 8388659;
        imageView.setLayoutParams(layoutParams);
        imageView.post(new Runnable() {
            @Override
            public final void run() {
                wi.a(frameLayout, applyDimension, hiVar, activity, imageView);
            }
        });
        final int scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        final Ref.FloatRef floatRef3 = new Ref.FloatRef();
        final Ref.FloatRef floatRef4 = new Ref.FloatRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.FloatRef floatRef5 = new Ref.FloatRef();
        imageView.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return wi.a(floatRef, floatRef2, floatRef5, floatRef3, floatRef4, booleanRef, scaledTouchSlop, activity, frameLayout, view, motionEvent);
            }
        });
        return imageView;
    }

    public static final void a(FrameLayout frameLayout, int i2, hi hiVar, Activity activity, ImageView imageView) {
        float coerceAtLeast = RangesKt.coerceAtLeast(frameLayout.getWidth() - i2, 0.0f);
        float coerceAtLeast2 = RangesKt.coerceAtLeast(frameLayout.getHeight() - i2, 0.0f);
        if (Float.isNaN(i) || Float.isNaN(j)) {
            i = coerceAtLeast - hi.a(hiVar.a, 16.0f);
            j = (coerceAtLeast2 - hi.a(hiVar.a, 160.0f)) - hi.b(activity);
        }
        imageView.setX(RangesKt.coerceIn(i, 0.0f, coerceAtLeast));
        imageView.setY(RangesKt.coerceIn(j, 0.0f, coerceAtLeast2));
    }

    public static final boolean a(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Ref.FloatRef floatRef3, Ref.FloatRef floatRef4, Ref.FloatRef floatRef5, Ref.BooleanRef booleanRef, int i2, Activity activity, FrameLayout frameLayout, View view, MotionEvent motionEvent) {
        switch (motionEvent.getActionMasked()) {
            case 0:
                floatRef.element = motionEvent.getRawX();
                floatRef2.element = motionEvent.getRawY();
                floatRef3.element = motionEvent.getRawX();
                floatRef4.element = view.getX();
                floatRef5.element = view.getY();
                booleanRef.element = false;
                view.animate().scaleX(0.92f).scaleY(0.92f).setStartDelay(0L).setDuration(80L).setInterpolator(new DecelerateInterpolator()).start();
                return true;
            case 1:
            case 3:
                if (booleanRef.element) {
                    view.animate().scaleX(1.0f).scaleY(1.0f).rotation(0.0f).setStartDelay(0L).setDuration(360L).setInterpolator(new OvershootInterpolator(3.0f)).start();
                } else {
                    view.animate().scaleX(1.0f).scaleY(1.0f).setStartDelay(0L).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
                }
                if (booleanRef.element) {
                    i = view.getX();
                    j = view.getY();
                } else if (motionEvent.getActionMasked() == 1) {
                    int ordinal = d.ordinal();
                    if (ordinal == 0) {
                        b(activity);
                    } else if (ordinal == 1) {
                        a();
                        a(activity, ti.a);
                    } else if (ordinal == 2) {
                        pj pjVar = pj.a;
                        if (pj.d()) {
                            pj.a(false);
                        } else {
                            pj.o();
                            a(activity, ti.a);
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                return true;
            case 2:
                float rawX = motionEvent.getRawX() - floatRef.element;
                float rawY = motionEvent.getRawY() - floatRef2.element;
                if (!booleanRef.element) {
                    if ((rawY * rawY) + (rawX * rawX) > i2 * i2) {
                        booleanRef.element = true;
                        ObjectAnimator objectAnimator = a;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        a = null;
                        if (d == ti.b) {
                            a();
                            a(activity, ti.a);
                        }
                        view.animate().cancel();
                        view.setRotationY(0.0f);
                        view.setScaleX(0.92f);
                        view.setScaleY(0.92f);
                    }
                }
                if (booleanRef.element) {
                    float coerceAtLeast = RangesKt.coerceAtLeast(frameLayout.getWidth() - view.getWidth(), 0.0f);
                    float coerceAtLeast2 = RangesKt.coerceAtLeast(frameLayout.getHeight() - view.getHeight(), 0.0f);
                    view.setX(RangesKt.coerceIn(floatRef4.element + rawX, 0.0f, coerceAtLeast));
                    view.setY(RangesKt.coerceIn(floatRef5.element + rawY, 0.0f, coerceAtLeast2));
                    view.setRotation((RangesKt.coerceIn((motionEvent.getRawX() - floatRef3.element) * 1.6f, -22.0f, 22.0f) * 0.25f) + (view.getRotation() * 0.75f));
                }
                floatRef3.element = motionEvent.getRawX();
                return true;
            default:
                return true;
        }
    }
}
