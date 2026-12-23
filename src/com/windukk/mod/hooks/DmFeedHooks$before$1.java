package com.windukk.mod.hooks;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.windukk.hook.HookMethod;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import ni.shikatu.kotlin.Metadata;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;
import ni.shikatu.kotlin.math.MathKt;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006¸\u0006\u0000"}, d2 = {"ni/shikatu/extensions/HookUtilsKt$before$1", "Lcom/windukk/hook/HookMethod;", "beforeHookedMethod", "", "param", "Lcom/windukk/hook/HookMethod$HookMethodParam;", "ttmod:mod_release"}, k = 1, mv = {2, 4, 0}, xi = 48)

public final class DmFeedHooks$before$1 extends HookMethod {
    final  Method a;
    final  Class b;
    final  Method c;
    final  Method d;
    final  Field e;
    final  Method f;
    final  Field g;
    final  Field h;
    final  int[] i;

    public DmFeedHooks$before$1(Method method, Class cls, Method method2, Method method3, Field field, Method method4, Field field2, Field field3, int[] iArr) {
        this.a = method;
        this.b = cls;
        this.c = method2;
        this.d = method3;
        this.e = field;
        this.f = method4;
        this.g = field2;
        this.h = field3;
        this.i = iArr;
    }

    public void beforeHookedMethod(HookMethod.HookMethodParam hookMethodParam) {
        View childAt;
        Layout layout;
        Rect bounds;
        try {
            Object obj = hookMethodParam.thisObject;
            ViewGroup viewGroup = (ViewGroup) obj;
            Object invoke = this.a.invoke(viewGroup, null);
            float floatValue = ((Float) invoke).floatValue();
            int i = (int) floatValue;
            if (floatValue == i && (childAt = viewGroup.getChildAt(i)) != null && this.b.isInstance(childAt)) {
                Method method = this.c;
                Object invoke2 = this.d.invoke(childAt, null);
                if (invoke2 != null && Intrinsics.areEqual(method.invoke(invoke2, null), "TopicDM")) {
                    Object obj2 = this.e.get(viewGroup);
                    ValueAnimator valueAnimator = obj2 instanceof ValueAnimator ? (ValueAnimator) obj2 : null;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        Object invoke3 = this.f.invoke(childAt, null);
                        TextView textView = invoke3 instanceof TextView ? (TextView) invoke3 : null;
                        if (textView != null && (layout = textView.getLayout()) != null) {
                            int i2 = this.g.getInt(viewGroup);
                            int i3 = this.h.getInt(viewGroup);
                            if (layout.getLineCount() != 0 && i2 >= 0 && i3 > i2) {
                                viewGroup.getLocationInWindow(this.i);
                                int[] iArr = this.i;
                                int i4 = iArr[0];
                                textView.getLocationInWindow(iArr);
                                Drawable drawable = textView.getCompoundDrawablesRelative()[2];
                                int roundToInt = MathKt.roundToInt(((((layout.getLineLeft(0) + layout.getLineRight(0)) + ((textView.getLayoutDirection() == 1 ? -1 : 1) * ((drawable == null || (bounds = drawable.getBounds()) == null) ? 0 : bounds.width()))) / 2.0f) + (((this.i[0] - i4) + textView.getCompoundPaddingLeft()) - textView.getScrollX())) - ((i2 + i3) / 2.0f));
                                if (roundToInt != 0) {
                                    this.g.setInt(viewGroup, i2 + roundToInt);
                                    this.h.setInt(viewGroup, i3 + roundToInt);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            g7.a(6, g7.a(dm.a("MaXhStNWAtc9+Dtloh8fUDXPv2EwCHEXCVWET+GRVBDcy4DZACOwSKfFqfPGV7Wx", "KLQh1DuB33q2Sjxg", "aes", new StringBuilder(), hookMethodParam.method.getName()), new Object[0]), th);
        }
    }
}
