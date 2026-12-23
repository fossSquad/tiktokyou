package Z;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ni.shikatu.kotlin.collections.CollectionsKt;
import ni.shikatu.kotlin.ranges.RangesKt;
import ni.shikatu.kotlin.Pair;
import ni.shikatu.kotlin.TuplesKt;
import ni.shikatu.kotlin.jvm.functions.Function0;

public abstract class si {
    public static WeakReference d;
    public static final float[] b = {0.18f, 0.66f, 0.5f, 0.34f, 0.82f, 0.66f};
    public static final float[] c = {0.18f, 0.34f, 0.5f, 0.66f, 0.82f, 0.34f};
    public static final Rect e = new Rect();
    public static final int[] f = new int[2];

// Shows (or reuses) the two floating navigator bubbles next to the highlighted view: the side panel with
    // up/down arrows (enabled for position < total and position > 1) and the second bubble above or below the
    // target. Tries side/vertical placements until the two bubbles do not overlap, then animates to them.
    public static void a(ViewGroup parent, View target, int position, int total, Function0 upAction, Function0 downAction, Function0 closeAction) {
        WeakReference ref = d;
        oi popup = ref != null ? (oi) ref.get() : null;
        if (popup != null && popup.a.getParent() != parent) {
            popup = null;
        }
        if (popup == null) {
            a();
            FrameLayout host = parent instanceof FrameLayout ? (FrameLayout) parent : null;
            if (host == null) {
                return;
            }
            popup = a(host);
            host.addView(popup.a);
            host.addView(popup.k);
            d = new WeakReference(popup);
        }
        popup.q = upAction;
        popup.r = downAction;
        popup.s = closeAction;
        ImageView up = popup.d;
        float[] upShape = b;
        boolean upEnabled = position < total;
        hi upTheme = popup.f;
        up.setImageDrawable(new zd(upEnabled ? upTheme.e() : popup.g, (float) hi.a(upTheme.a, 2.0f), hi.a(upTheme.a, 18.0f), upShape));
        up.setEnabled(upEnabled);
        ImageView down = popup.e;
        float[] downShape = c;
        boolean downEnabled = position > 1;
        hi downTheme = popup.f;
        down.setImageDrawable(new zd(downEnabled ? downTheme.e() : popup.g, (float) hi.a(downTheme.a, 2.0f), hi.a(downTheme.a, 18.0f), downShape));
        down.setEnabled(downEnabled);
        hi metrics = popup.f;
        int panelWidth = popup.h + popup.j;
        int panelHeight = popup.i;
        int gap = hi.a(metrics.a, 4.0f);
        int margin = hi.a(metrics.a, 8.0f);
        int[] location = f;
        parent.getLocationInWindow(location);
        int parentX = location[0];
        int parentY = location[1];
        target.getLocationInWindow(location);
        int targetLeft = location[0] - parentX;
        int targetTop = location[1] - parentY;
        int targetRight = target.getWidth() + targetLeft;
        int targetBottom = target.getHeight() + targetTop;
        int targetCenterY = (target.getHeight() / 2) + targetTop;
        int targetCenterX = (targetLeft + targetRight) / 2;
        int minY = hi.c(parent.getContext()) + margin;
        int bottomLimit = (parent.getHeight() - hi.b(parent.getContext())) - margin;
        int maxPanelY = RangesKt.coerceAtLeast(bottomLimit - panelHeight, minY);
        int halfArrow = popup.h / 2;
        ArrayList sides = new ArrayList();
        int leftX = (targetLeft - gap) - panelWidth;
        if (leftX >= margin) {
            sides.add(TuplesKt.to(Integer.valueOf(leftX), Boolean.TRUE));
        }
        int rightX = targetRight + gap;
        if (rightX + panelWidth <= parent.getWidth() - margin) {
            sides.add(TuplesKt.to(Integer.valueOf(rightX), Boolean.FALSE));
        }
        if (sides.isEmpty()) {
            sides.add(TuplesKt.to(Integer.valueOf(margin), Boolean.TRUE));
        }
        int lowY = Math.max(minY, (targetCenterY - panelHeight) + halfArrow);
        int highY = Math.min(maxPanelY, targetCenterY - halfArrow);
        int centeredY = RangesKt.coerceIn(targetCenterY - (panelHeight / 2), minY, maxPanelY);
        List panelYs;
        if (lowY <= highY) {
            panelYs = CollectionsKt.distinct(CollectionsKt.listOf(new Integer[]{Integer.valueOf(RangesKt.coerceIn(centeredY, lowY, highY)), Integer.valueOf(highY), Integer.valueOf(lowY)}));
        } else {
            panelYs = CollectionsKt.listOf(Integer.valueOf(centeredY));
        }
        int bubbleWidth = popup.n;
        int bubbleHeight = popup.o + popup.p;
        int bubbleMaxY = RangesKt.coerceAtLeast(bottomLimit - bubbleHeight, minY);
        int bubbleMaxX = RangesKt.coerceAtLeast((parent.getWidth() - bubbleWidth) - margin, margin);
        List verticalOptions = CollectionsKt.listOf(new Pair[]{TuplesKt.to(Integer.valueOf(targetBottom), Boolean.TRUE), TuplesKt.to(Integer.valueOf(targetTop - bubbleHeight), Boolean.FALSE)});
        ArrayList bubbleYs = new ArrayList();
        Iterator optionIterator = verticalOptions.iterator();
        while (optionIterator.hasNext()) {
            Object option = optionIterator.next();
            int y = ((Number) ((Pair) option).component1()).intValue();
            if (minY <= y && y <= bubbleMaxY) {
                bubbleYs.add(option);
            }
        }
        int panelX = ((Number) ((Pair) CollectionsKt.first((List) sides)).getFirst()).intValue();
        boolean panelOnLeft = ((Boolean) ((Pair) CollectionsKt.first((List) sides)).getSecond()).booleanValue();
        int panelY = ((Number) CollectionsKt.first(panelYs)).intValue();
        int bubbleX = ((Number) CollectionsKt.first(a(targetCenterX, bubbleWidth, margin, bubbleMaxX, panelWidth, gap, targetRight, targetLeft, panelX))).intValue();
        Pair firstBubbleY = (Pair) CollectionsKt.firstOrNull((List) bubbleYs);
        int bubbleY = firstBubbleY != null ? ((Number) firstBubbleY.getFirst()).intValue() : RangesKt.coerceIn(targetBottom - bubbleHeight, minY, bubbleMaxY);
        Pair firstBubbleSide = (Pair) CollectionsKt.firstOrNull((List) bubbleYs);
        boolean bubbleBelow = firstBubbleSide != null ? ((Boolean) firstBubbleSide.getSecond()).booleanValue() : true;
        int maxPanelX = (parent.getWidth() - margin) - panelWidth;
        Iterator passIterator = CollectionsKt.listOf(new Boolean[]{Boolean.FALSE, Boolean.TRUE}).iterator();
        search:
        while (passIterator.hasNext()) {
            boolean shiftPanel = ((Boolean) passIterator.next()).booleanValue();
            int sideCount = sides.size();
            for (int s = 0; s < sideCount; s++) {
                Pair side = (Pair) sides.get(s);
                int sideX = ((Number) side.component1()).intValue();
                boolean onLeft = ((Boolean) side.component2()).booleanValue();
                Iterator bubbleXIterator = a(targetCenterX, bubbleWidth, margin, bubbleMaxX, panelWidth, gap, targetRight, targetLeft, sideX).iterator();
                while (bubbleXIterator.hasNext()) {
                    int candidateBubbleX = ((Number) bubbleXIterator.next()).intValue();
                    int yCount = bubbleYs.size();
                    for (int v = 0; v < yCount; v++) {
                        Pair vertical = (Pair) bubbleYs.get(v);
                        int candidateBubbleY = ((Number) vertical.component1()).intValue();
                        boolean below = ((Boolean) vertical.component2()).booleanValue();
                        int candidatePanelX;
                        if (!shiftPanel) {
                            candidatePanelX = sideX;
                        } else if (onLeft) {
                            candidatePanelX = Math.min(sideX, (candidateBubbleX - gap) - panelWidth);
                        } else {
                            candidatePanelX = Math.max(sideX, candidateBubbleX + bubbleWidth + gap);
                        }
                        if (shiftPanel && (candidatePanelX == sideX || candidatePanelX < margin || candidatePanelX > maxPanelX)) {
                            continue;
                        }
                        Iterator panelYIterator = panelYs.iterator();
                        while (panelYIterator.hasNext()) {
                            int candidatePanelY = ((Number) panelYIterator.next()).intValue();
                            if (candidateBubbleX >= candidatePanelX + panelWidth || candidateBubbleX + bubbleWidth <= candidatePanelX
                                    || candidateBubbleY >= candidatePanelY + panelHeight || candidateBubbleY + bubbleHeight <= candidatePanelY) {
                                panelX = candidatePanelX;
                                bubbleY = candidateBubbleY;
                                bubbleX = candidateBubbleX;
                                bubbleBelow = below;
                                panelY = candidatePanelY;
                                panelOnLeft = onLeft;
                                break search;
                            }
                        }
                    }
                }
            }
        }
        float panelArrow = RangesKt.coerceIn((float) (targetCenterY - panelY), (float) halfArrow, (float) (panelHeight - halfArrow));
        popup.c.f = panelOnLeft;
        FrameLayout.LayoutParams panelParams = (FrameLayout.LayoutParams) popup.b.getLayoutParams();
        int leftMargin = panelOnLeft ? 0 : popup.j;
        if (panelParams.leftMargin != leftMargin) {
            panelParams.leftMargin = leftMargin;
            popup.b.setLayoutParams(panelParams);
            popup.a.invalidateOutline();
        }
        float halfBubbleArrow = popup.o / 2.0f;
        float bubbleArrow = RangesKt.coerceIn((float) (targetCenterX - bubbleX), halfBubbleArrow, bubbleWidth - halfBubbleArrow);
        popup.m.f = bubbleBelow;
        FrameLayout.LayoutParams bubbleParams = (FrameLayout.LayoutParams) popup.l.getLayoutParams();
        int topMargin = bubbleBelow ? popup.p : 0;
        if (bubbleParams.topMargin != topMargin) {
            bubbleParams.topMargin = topMargin;
            popup.l.setLayoutParams(bubbleParams);
            popup.k.invalidateOutline();
        }
        a(popup, (float) panelX, (float) panelY, panelArrow, (float) bubbleX, (float) bubbleY, bubbleArrow);
    }

    public static final void b(oi oiVar, View view) {
        oiVar.r.invoke();
    }

    public static final void c(oi oiVar, View view) {
        oiVar.s.invoke();
    }

    public static void a() {
        ValueAnimator valueAnimator;
        WeakReference weakReference = d;
        oi oiVar = weakReference != null ? (oi) weakReference.get() : null;
        d = null;
        if (oiVar != null && (valueAnimator = oiVar.u) != null) {
            valueAnimator.cancel();
        }
        ViewParent parent = oiVar != null ? oiVar.a.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(oiVar.a);
        }
        Object parent2 = oiVar != null ? oiVar.k.getParent() : null;
        ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup2 != null) {
            viewGroup2.removeView(oiVar.k);
        }
    }

    public static final List a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int min;
        int coerceIn = RangesKt.coerceIn(i - (i2 / 2), i3, i4);
        if (i9 < i) {
            min = Math.max(coerceIn, i9 + i5 + i6);
        } else {
            min = Math.min(coerceIn, (i9 - i6) - i2);
        }
        List listOf = CollectionsKt.listOf(new Integer[]{Integer.valueOf(coerceIn), Integer.valueOf(RangesKt.coerceIn(min, i3, i4)), Integer.valueOf(i7 - i2), Integer.valueOf(i8)});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOf, 10));
        Iterator it = listOf.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(RangesKt.coerceIn(((Number) it.next()).intValue(), i3, i4)));
        }
        return CollectionsKt.distinct(arrayList);
    }

    public static final void a(oi oiVar, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        oiVar.a.setX(((f3 - f2) * floatValue) + f2);
        oiVar.a.setY(((f5 - f4) * floatValue) + f4);
        niDrawable niVar = oiVar.c;
        niVar.g = ((f7 - f6) * floatValue) + f6;
        niVar.invalidateSelf();
        oiVar.k.setX(((f9 - f8) * floatValue) + f8);
        oiVar.k.setY(((f11 - f10) * floatValue) + f10);
        pi piVar = oiVar.m;
        piVar.g = ((f13 - f12) * floatValue) + f12;
        piVar.invalidateSelf();
    }

    public static oi a(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        boolean a = hi.a(context);
        hi hiVar = new hi(context, a, null);
        int a2 = (int) vo.a(context, 1, 38.0f);
        int a3 = (int) vo.a(context, 1, 80.0f);
        int a4 = (int) vo.a(context, 1, 6.0f);
        int i = a ? -10855842 : -3684404;
        niDrawable niVar = new niDrawable(a ? -14935010 : -1, a4, (int) vo.a(context, 1, 11.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setTag("UiHideDepthControl");
        frameLayout2.setClickable(true);
        frameLayout2.setBackground(niVar);
        frameLayout2.setElevation((int) vo.a(context, 1, 6.0f));
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(a2 + a4, a3, 8388659));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout2.addView(linearLayout, new FrameLayout.LayoutParams(a2, a3));
        frameLayout2.setOutlineProvider(new qi(linearLayout, a2, a3));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(k7.a("ui_hide_depth_up"));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        View view = new View(context);
        int i2 = a ? -12040118 : -3026474;
        float a5 = (int) vo.a(context, 1, 1.25f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i2);
        gradientDrawable.setCornerRadius(a5);
        view.setBackground(gradientDrawable);
        linearLayout.addView(view, new LinearLayout.LayoutParams((int) vo.a(context, 1, 14.0f), (int) vo.a(context, 1, 2.5f)));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setContentDescription(k7.a("ui_hide_depth_down"));
        linearLayout.addView(imageView2, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        int applyDimension = (int) TypedValue.applyDimension(1, 7.0f, context.getResources().getDisplayMetrics());
        int a6 = (int) vo.a(context, 1, 40.0f);
        pi piVar = new pi(a ? -14935010 : -1, applyDimension, (int) vo.a(context, 1, 14.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout3.setTag("UiHideDepthHide");
        frameLayout3.setClickable(true);
        frameLayout3.setBackground(piVar);
        frameLayout3.setElevation((int) vo.a(context, 1, 6.0f));
        frameLayout3.setContentDescription(k7.a("ui_hide_action"));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding((int) TypedValue.applyDimension(1, 18.0f, context.getResources().getDisplayMetrics()), 0, (int) vo.a(context, 1, 18.0f), 0);
        TextView textView = new TextView(context);
        textView.setText(k7.a("ui_hide_action"));
        textView.setTextSize(2, 15.0f);
        textView.setTextColor(hiVar.e());
        textView.setSingleLine(true);
        linearLayout2.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        linearLayout2.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(a6, 1073741824));
        int measuredWidth = linearLayout2.getMeasuredWidth();
        frameLayout3.addView(linearLayout2, new FrameLayout.LayoutParams(measuredWidth, a6));
        frameLayout3.setLayoutParams(new FrameLayout.LayoutParams(measuredWidth, a6 + applyDimension, 8388659));
        frameLayout3.setOutlineProvider(new ri(linearLayout2, measuredWidth, a6));
        final oi oiVar = new oi(frameLayout2, linearLayout, niVar, imageView, imageView2, hiVar, i, a2, a3, a4, frameLayout3, linearLayout2, piVar, measuredWidth, a6, applyDimension);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                si.a(oi.this, view2);
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                si.b(oi.this, view2);
            }
        });
        frameLayout3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                si.c(oi.this, view2);
            }
        });
        return oiVar;
    }

    public static final void a(oi oiVar, View view) {
        oiVar.q.invoke();
    }

    public static void a(final oi oiVar, final float f2, final float f3, final float f4, final float f5, final float f6, final float f7) {
        ValueAnimator valueAnimator = oiVar.u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        oiVar.u = null;
        if (!oiVar.t) {
            oiVar.t = true;
            oiVar.a.setX(f2);
            oiVar.a.setY(f3);
            niDrawable niVar = oiVar.c;
            niVar.g = f4;
            niVar.invalidateSelf();
            oiVar.k.setX(f5);
            oiVar.k.setY(f6);
            pi piVar = oiVar.m;
            piVar.g = f7;
            piVar.invalidateSelf();
            FrameLayout frameLayout = oiVar.a;
            frameLayout.setAlpha(0.0f);
            frameLayout.setScaleX(0.8f);
            frameLayout.setScaleY(0.8f);
            frameLayout.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(140L).setInterpolator(new DecelerateInterpolator()).start();
            FrameLayout frameLayout2 = oiVar.k;
            frameLayout2.setAlpha(0.0f);
            frameLayout2.setScaleX(0.8f);
            frameLayout2.setScaleY(0.8f);
            frameLayout2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(140L).setInterpolator(new DecelerateInterpolator()).start();
            return;
        }
        final float x = oiVar.a.getX();
        final float y = oiVar.a.getY();
        final float f8 = oiVar.c.g;
        final float x2 = oiVar.k.getX();
        final float y2 = oiVar.k.getY();
        final float f9 = oiVar.m.g;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(new DecelerateInterpolator(1.6f));
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                si.a(oi.this, x, f2, y, f3, f8, f4, x2, f5, y2, f6, f9, f7, valueAnimator2);
            }
        });
        oiVar.u = ofFloat;
        ofFloat.start();
    }
}
