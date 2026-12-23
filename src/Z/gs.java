package Z;

import android.graphics.drawable.GradientDrawable;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.LinkedHashSet;
import java.util.List;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.collections.ArraysKt;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.jvm.internal.Ref;

public abstract class gs {
    public static final LinkedHashSet a = new LinkedHashSet();

    public static final CharSequence a(ss ssVar) {
        return k7.a(ssVar.b);
    }

    public static final void a(LinearLayout linearLayout, hi hiVar, final ss... ssVarArr) {
        final TextView textView = new TextView(linearLayout.getContext());
        textView.setVisibility(8);
        textView.setTextSize(14.0f);
        textView.setTextColor(hiVar.e());
        textView.setPadding(hi.a(hiVar.a, 16.0f), hi.a(hiVar.a, 12.0f), hi.a(hiVar.a, 16.0f), hi.a(hiVar.a, 12.0f));
        final int i = hiVar.b ? -15241 : -7715072;
        float a2 = hi.a(hiVar.a, 16.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor((16777215 & i) | 402653184);
        gradientDrawable.setCornerRadius(a2);
        textView.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = hi.a(hiVar.a, 8.0f);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(textView, layoutParams);
        textView.addOnAttachStateChangeListener(new es(new Function1() {
            public final Object invoke(Object obj) {
                return gs.a(ssVarArr, textView, i, (List) obj);
            }
        }));
    }

    public static final ni.shikatu.kotlin.Unit a(Z.ss[] r16, android.widget.TextView r17, int r18, java.util.List r19) {

        throw new UnsupportedOperationException("Method not decompiled: Z.gs.a(Z.ss[], android.widget.TextView, int, java.util.List):ni.shikatu.kotlin.Unit");
    }

    public static final void a(final TextView textView, final boolean z, ss... ssVarArr) {
        if (ssVarArr.length == 0) {
            return;
        }
        final CharSequence text = textView.getText();
        final List asList = ArraysKt.asList(ssVarArr);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        textView.addOnAttachStateChangeListener(new es(new Function1() {
            public final Object invoke(Object obj) {
                return gs.a(asList, objectRef, textView, text, z, (List) obj);
            }
        }));
    }

    public static final ni.shikatu.kotlin.Unit a(java.util.List r3, ni.shikatu.kotlin.jvm.internal.Ref.ObjectRef r4, android.widget.TextView r5, java.lang.CharSequence r6, boolean r7, java.util.List r8) {

        throw new UnsupportedOperationException("Method not decompiled: Z.gs.a(java.util.List, ni.shikatu.kotlin.jvm.internal.Ref$ObjectRef, android.widget.TextView, java.lang.CharSequence, boolean, java.util.List):ni.shikatu.kotlin.Unit");
    }
}
