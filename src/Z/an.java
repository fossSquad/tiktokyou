package Z;

import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.windukk.mod.Main;
import ni.shikatu.kotlin.Unit;
import ni.shikatu.kotlin.jvm.functions.Function1;
import ni.shikatu.kotlin.math.MathKt;
import ni.shikatu.kotlin.ranges.RangesKt;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public final class an extends FrameLayout {
    public final gn a;
    public final View b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public int f;
    public tm g;
    public boolean h;
    public final  fn i;
    public final Drawable j;
    public final ImageView k;

    public an(final fn fnVar) {
        super(fnVar.a);
        this.i = fnVar;
        fnVar.g.getClass();
        float a = Main.dp(12.0f);
        fc fcVar = fnVar.g;
        gn gnVar = new gn(fcVar);
        gnVar.setForeground(new ColorDrawable(-1728053248));
        this.a = gnVar;
        View view = new View(fnVar.a);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        gradientDrawable.setCornerRadius(a);
        fnVar.g.getClass();
        gradientDrawable.setStroke(Main.dp(2.0f), fnVar.j);
        view.setBackground(gradientDrawable);
        this.b = view;
        Drawable.ConstantState constantState = fnVar.v;
        this.c = constantState != null ? constantState.newDrawable(getResources()) : null;
        Drawable.ConstantState constantState2 = fnVar.H;
        this.j = constantState2 != null ? constantState2.newDrawable(getResources()) : null;
        ImageView imageView = new ImageView(fnVar.a);
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImportantForAccessibility(2);
        this.k = imageView;
        ImageView imageView2 = new ImageView(fnVar.a);
        imageView2.setScaleType(scaleType);
        Drawable.ConstantState constantState3 = fnVar.I;
        imageView2.setImageDrawable(constantState3 != null ? constantState3.newDrawable(imageView2.getResources()) : null);
        fnVar.g.getClass();
        int a2 = Main.dp(4.0f);
        ColorStateList valueOf = ColorStateList.valueOf(872415231);
        fnVar.g.getClass();
        float a3 = Main.dp(16.0f);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(536870911);
        gradientDrawable2.setCornerRadius(a3);
        imageView2.setBackground(new InsetDrawable((Drawable) new RippleDrawable(valueOf, gradientDrawable2, null), a2));
        fnVar.g.getClass();
        int a4 = Main.dp(12.0f);
        imageView2.setPadding(a4, a4, a4, a4);
        TextView a5 = fnVar.g.a(14.0f, true, -1);
        a5.setMaxLines(2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        a5.setEllipsize(truncateAt);
        this.d = a5;
        TextView a6 = fnVar.g.a(12.0f, true, -1275068417);
        a6.setSingleLine(true);
        a6.setEllipsize(truncateAt);
        this.e = a6;
        setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        int i = fnVar.g.g;
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(i);
        gradientDrawable3.setCornerRadius(a);
        setBackground(gradientDrawable3);
        setClipToOutline(true);
        setFocusable(true);
        setImportantForAccessibility(1);
        ColorStateList valueOf2 = ColorStateList.valueOf(687865855);
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setColor(-1);
        gradientDrawable4.setCornerRadius(a);
        setForeground(new RippleDrawable(valueOf2, null, gradientDrawable4));
        addView(gnVar, new FrameLayout.LayoutParams(-1, -1));
        fnVar.g.getClass();
        int a7 = Main.dp(6.0f);
        LinearLayout linearLayout = new LinearLayout(fnVar.a);
        linearLayout.setOrientation(1);
        linearLayout.setImportantForAccessibility(4);
        linearLayout.setPadding(a7, a7, a7, a7);
        linearLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -1946157056}));
        fnVar.g.getClass();
        linearLayout.addView(a5, new LinearLayout.LayoutParams(-1, -2));
        fnVar.g.getClass();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        fnVar.g.getClass();
        layoutParams.topMargin = Main.dp(2.0f);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(a6, layoutParams);
        addView(linearLayout, new FrameLayout.LayoutParams(-1, -2, 80));
        addView(view, new FrameLayout.LayoutParams(-1, -1));
        fnVar.g.getClass();
        int a8 = Main.dp(20.0f);
        fnVar.g.getClass();
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(a8, Main.dp(20.0f), 8388661);
        layoutParams2.topMargin = a7;
        layoutParams2.setMarginEnd(a7);
        addView(imageView, layoutParams2);
        fnVar.g.getClass();
        int a9 = Main.dp(40.0f);
        fnVar.g.getClass();
        addView(imageView2, new FrameLayout.LayoutParams(a9, Main.dp(40.0f), 17));
        imageView2.setContentDescription(fn.a("profile_cleanup_preview", new Object[0]));
        imageView2.setFocusable(true);
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                an.b(fnVar, an.this, view2);
            }
        });
        setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                an.a(fnVar, an.this, view2);
            }
        });
    }

    public static final void a(fn fnVar, an anVar, View view) {
        int i = anVar.f;
        String str = ((tm) fnVar.y.get(i)).a;
        if (!fnVar.B.add(str)) {
            fnVar.B.remove(str);
        }
        int firstVisiblePosition = i - fnVar.J.getFirstVisiblePosition();
        if (firstVisiblePosition >= 0 && firstVisiblePosition < fnVar.J.getChildCount()) {
            View childAt = fnVar.J.getChildAt(firstVisiblePosition);
            an anVar2 = childAt instanceof an ? (an) childAt : null;
            if (anVar2 != null) {
                anVar2.a(fnVar.B.contains(str) ^ fnVar.C);
            }
        }
        fnVar.d();
    }

    public static final void b(fn fnVar, an anVar, View view) {
        Function1 function1 = fnVar.c;
        Object obj = fnVar.y.get(anVar.f);
        function1.invoke(obj);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.h);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(RangesKt.coerceAtLeast(MathKt.roundToInt((View.MeasureSpec.getSize(i) * 4.0f) / 3.0f), 1), 1073741824));
    }

    public final void a(boolean z) {
        this.h = z;
        this.b.setVisibility(z ? 0 : 4);
        this.k.setImageDrawable(z ? this.j : this.c);
    }
}
