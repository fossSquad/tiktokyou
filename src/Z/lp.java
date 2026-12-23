package Z;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.windukk.mod.hooks.CommentSelectionHooks;
import com.windukk.mod.hooks.commentimage.c;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

public final class lp {
    public final Context a;
    public final RecyclerView b;
    public final int d;
    public final boolean e;
    public final int f;
    public final int g;
    public final float h;
    public ViewGroup i;
    public mp j;
    public LinearLayout k;
    public TextView l;
    public ep m;
    public kp n;
    public Object o;
    public ip p;
    public ViewTreeObserver.OnPreDrawListener q;
    public boolean r;
    public float u;
    public float v;
    public boolean w;
    public final LinkedHashMap c = new LinkedHashMap();
    public int s = 0;
    public boolean t = false;
    public long x = -1;
    public int y = -1;
    public int z = -1;
    public int A = -1;
    public int B = 0;
    public int C = Integer.MIN_VALUE;

    public lp(Context context, RecyclerView recyclerView) {
        RecyclerView recyclerView2;
        this.a = context;
        this.b = recyclerView;
        int a = fl.a(recyclerView);
        this.f = a;
        if (recyclerView == null) {
            recyclerView2 = recyclerView;
        } else {
            Rect rect = new Rect();
            if (!recyclerView.getGlobalVisibleRect(rect)) {
                recyclerView2 = recyclerView;
            } else if (rect.width() <= 0) {
                recyclerView2 = recyclerView;
            } else {
                float f = recyclerView.getResources().getDisplayMetrics().density;
                int round = rect.bottom - Math.round(24.0f * f);
                int round2 = Math.round(rect.width() * 0.95f);
                int round3 = Math.round(32.0f * f);
                int round4 = Math.round(f * 160.0f);
                View rootView = recyclerView.getRootView();
                Object parent = recyclerView.getParent();
                View view = parent instanceof View ? (View) parent : null;
                int i = 0;
                while (i < 6 && view != null && view != rootView) {
                    if (!(view instanceof ViewGroup)) {
                        recyclerView2 = recyclerView;
                    } else {
                        recyclerView2 = recyclerView;
                        int a2 = fl.a((ViewGroup) view, recyclerView2, round, round2, round3, round4);
                        if (a2 != 0) {
                            a = a2;
                            break;
                        }
                    }
                    Object parent2 = view.getParent();
                    view = parent2 instanceof View ? (View) parent2 : null;
                    i++;
                    recyclerView = recyclerView2;
                }
                recyclerView2 = recyclerView;
            }
        }
        this.g = a;
        this.e = (((double) Color.blue(a)) * 0.114d) + ((((double) Color.green(a)) * 0.587d) + (((double) Color.red(a)) * 0.299d)) < 128.0d;
        ac a3 = ac.a();
        this.d = (a3 == null || !a3.g()) ? -185258 : zh.a();
        this.h = ViewConfiguration.get(recyclerView2.getContext()).getScaledTouchSlop();
    }

    public final boolean a(RecyclerView.ViewHolder viewHolder, Comment comment) {
        View rootView = this.b.getRootView();
        if (!(rootView instanceof ViewGroup)) {
            return false;
        }
        this.i = (ViewGroup) rootView;
        try {
            CommentSelectionHooks.b();
            ViewGroup viewGroup = this.i;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                if ("TTModCommentSelectionGuard".equals(viewGroup.getChildAt(childCount).getTag())) {
                    viewGroup.removeViewAt(childCount);
                }
            }
            if (!b(viewHolder, comment)) {
                return false;
            }
            this.r = this.b.isNestedScrollingEnabled();
            this.b.setNestedScrollingEnabled(false);
            Context context = this.b.getContext();
            float f = context.getResources().getDisplayMetrics().density;
            float f2 = 4.0f * f;
            float f3 = 2.0f * f;
            float f4 = 16.0f * f;
            float f5 = 8.0f * f;
            float f6 = 34.0f * f;
            Paint paint = new Paint(1);
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            paint.setColor(this.e ? 385875967 : 234881024);
            Paint paint2 = new Paint(1);
            paint2.setStyle(style);
            paint2.setColor(this.e ? -14277082 : -921103);
            Paint paint3 = new Paint(1);
            paint3.setStyle(style);
            paint3.setColor(-1);
            Bitmap a = hi.a(context, "ic_check_active");
            Paint paint4 = new Paint(3);
            paint4.setColorFilter(new PorterDuffColorFilter(this.d, PorterDuff.Mode.SRC_IN));
            Paint paint5 = new Paint(1);
            paint5.setStyle(style);
            paint5.setColor(this.d);
            Paint paint6 = new Paint(1);
            paint6.setStyle(Paint.Style.STROKE);
            paint6.setStrokeWidth(1.9f * f);
            paint6.setStrokeCap(Paint.Cap.ROUND);
            paint6.setStrokeJoin(Paint.Join.ROUND);
            paint6.setColor(-1);
            Path path = new Path();
            this.n = new kp(this, new RectF(), f2, f3, f4, paint, f5, new Rect(), f, this.b.getLayoutDirection() == 1, f6, f3, paint2, a, paint3, new RectF(), paint4, paint5, path, paint6);
            e();
            this.b.getOverlay().add(this.n);
            Object a2 = a();
            this.o = a2;
            try {
                CommentSelectionHooks.c.invoke(this.b, a2);
                ip ipVar = new ip(this);
                this.p = ipVar;
                this.b.addOnAttachStateChangeListener(ipVar);
                this.q = new ViewTreeObserver.OnPreDrawListener() {
                    @Override
                    public final boolean onPreDraw() {
                        return lp.this.b();
                    }
                };
                this.b.getViewTreeObserver().addOnPreDrawListener(this.q);
                Context context2 = this.b.getContext();
                this.k = a(context2);
                mp mpVar = new mp(context2, this.b, this.k);
                this.j = mpVar;
                mpVar.addView(this.k);
                this.i.addView(this.j, new ViewGroup.LayoutParams(-1, -1));
                this.j.bringToFront();
                this.j.requestFocus();
                f();
                e();
                kp kpVar = this.n;
                if (kpVar != null) {
                    kpVar.invalidateSelf();
                }
                this.b.invalidate();
                return true;
            } catch (Throwable th) {
                String decrypt = "Comment selection addOnItemTouchListener failed";
                Object obj = g7.a;
                g7.a(6, String.valueOf(decrypt), th);
                return false;
            }
        } catch (Throwable th2) {
            String decrypt2 = "Comment selection touch reflection failed";
            Object obj2 = g7.a;
            g7.a(6, String.valueOf(decrypt2), th2);
            return false;
        }
    }

    public final boolean b() {
        if (!this.t && this.n != null) {
            int width = this.b.getWidth();
            int height = this.b.getHeight();
            int childCount = this.b.getChildCount();
            View childAt = childCount > 0 ? this.b.getChildAt(0) : null;
            int identityHashCode = System.identityHashCode(childAt);
            int top = childAt != null ? childAt.getTop() : Integer.MIN_VALUE;
            boolean z = (width == this.y && height == this.z) ? false : true;
            if (z || childCount != this.A || identityHashCode != this.B || top != this.C) {
                if (z) {
                    e();
                }
                this.A = childCount;
                this.B = identityHashCode;
                this.C = top;
                this.n.invalidateSelf();
            }
        }
        return true;
    }

    public final  void c() {
        mp mpVar;
        this.m = null;
        if (this.t || (mpVar = this.j) == null) {
            return;
        }
        mpVar.requestFocus();
    }

    public final void d() throws ReflectiveOperationException {
        Activity activity;
        Context baseContext;
        String str;
        hp hpVar;
        if (this.t || this.c.isEmpty() || this.m != null) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            RecyclerView.ViewHolder childViewHolder = this.b.getChildViewHolder(this.b.getChildAt(i));
            Comment a = fl.a(childViewHolder);
            if (a != null && (hpVar = (hp) this.c.get(fl.a(a))) != null) {
                int bindingAdapterPosition = childViewHolder.getBindingAdapterPosition();
                if (bindingAdapterPosition == -1 && (bindingAdapterPosition = childViewHolder.getLayoutPosition()) == -1) {
                    bindingAdapterPosition = Integer.MAX_VALUE;
                }
                if (bindingAdapterPosition != Integer.MAX_VALUE) {
                    hpVar.c = bindingAdapterPosition;
                }
                if (childViewHolder.itemView.getWidth() > 0 && childViewHolder.itemView.getHeight() > 0) {
                    try {
                        c a2 = fl.a(this.f, childViewHolder.itemView);
                        hpVar.d.a();
                        hpVar.d = a2;
                    } catch (Throwable th) {
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList(this.c.values());
        Collections.sort(arrayList, new jp());
        final ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i2 = 0;
        final String str2 = null;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            hp hpVar2 = (hp) obj;
            if (!hpVar2.d.a.isRecycled()) {
                arrayList2.add(hpVar2.d);
                if (str2 == null && (str = hpVar2.a) != null && !str.isEmpty()) {
                    str2 = hpVar2.a;
                }
            }
        }
        if (arrayList2.isEmpty()) {
            fl.b(this.a, k7.a("comment_image_failed", "Не удалось сохранить комментарий"));
            return;
        }
        Context context = this.b.getContext();
        while (context != null) {
            if (context instanceof Activity) {
                activity = (Activity) context;
                break;
            } else if (!(context instanceof ContextWrapper) || (baseContext = ((ContextWrapper) context).getBaseContext()) == context) {
                break;
            } else {
                context = baseContext;
            }
        }
        activity = (Activity) f3.f.get();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            ep epVar = new ep(activity, arrayList2, new Runnable() {
                @Override
                public final void run() {
                    lp.this.a(arrayList2, str2);
                }
            }, new Runnable() {
                @Override
                public final void run() {
                    lp.this.c();
                }
            });
            if (!epVar.b.g()) {
                epVar = null;
            }
            this.m = epVar;
            if (epVar != null) {
                return;
            }
        }
        this.m = null;
        this.c.clear();
        a(false);
        fl.a(this.a, arrayList2, str2);
    }

    public final void e() {
        if (this.n == null) {
            return;
        }
        int width = this.b.getWidth();
        int height = this.b.getHeight();
        this.y = width;
        this.z = height;
        this.n.setBounds(0, 0, Math.max(0, width), Math.max(0, height));
    }

    public final void f() {
        int size = this.c.size();
        TextView textView = this.l;
        if (textView != null) {
            boolean z = size > 0;
            if (z) {
                this.l.setText(String.format(Locale.getDefault(), k7.a("comment_select_save_count", "Сохранить %d"), Integer.valueOf(size)));
            } else {
                textView.setText(k7.a("comment_select_save", "Сохранить"));
            }
            this.l.setEnabled(z);
            this.l.setAlpha(z ? 1.0f : 0.45f);
        }
    }

    public final boolean b(RecyclerView.ViewHolder viewHolder, Comment comment) {
        if (comment == null) {
            return false;
        }
        if (this.c.size() >= 20) {
            fl.b(this.a, k7.a("comment_select_limit", "Достигнут лимит выбранных комментариев"));
            return false;
        }
        try {
            c a = fl.a(this.f, viewHolder.itemView);
            int i = 0;
            for (hp hpVar : this.c.values()) {
                if (!hpVar.d.a.isRecycled()) {
                    i += hpVar.d.a.getHeight();
                }
            }
            if (a.a.getHeight() + i > 16384) {
                a.a();
                fl.b(this.a, k7.a("comment_select_limit", "Достигнут лимит выбранных комментариев"));
                return false;
            }
            String a2 = fl.a(comment);
            int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
            if (bindingAdapterPosition == -1 && (bindingAdapterPosition = viewHolder.getLayoutPosition()) == -1) {
                bindingAdapterPosition = Integer.MAX_VALUE;
            }
            String cid = comment.getCid();
            int i2 = this.s;
            this.s = i2 + 1;
            this.c.put(a2, new hp(cid, bindingAdapterPosition, i2, a));
            return true;
        } catch (Throwable th) {
            String decrypt = "Comment snapshot failed during selection";
            Object obj = g7.a;
            g7.a(6, String.valueOf(decrypt), th);
            return false;
        }
    }

    public final  void b(View view) throws ReflectiveOperationException {
        d();
    }

    public final void a(List list, String str) {
        this.m = null;
        this.c.clear();
        a(false);
        fl.a(this.a, list, str);
    }

    public final void a(boolean z) {
        Method method;
        if (this.t) {
            return;
        }
        this.t = true;
        if (CommentSelectionHooks.a == this) {
            CommentSelectionHooks.a = null;
        }
        ep epVar = this.m;
        if (epVar != null) {
            this.m = null;
            epVar.k = true;
            epVar.a();
            if (epVar.b.j()) {
                epVar.b.c((Runnable) null);
            }
        }
        try {
            this.b.setNestedScrollingEnabled(this.r);
            if (this.n != null) {
                this.b.getOverlay().remove(this.n);
                this.n = null;
            }
            Object obj = this.o;
            if (obj != null && (method = CommentSelectionHooks.d) != null) {
                method.invoke(this.b, obj);
                this.o = null;
            }
            ip ipVar = this.p;
            if (ipVar != null) {
                this.b.removeOnAttachStateChangeListener(ipVar);
                this.p = null;
            }
            if (this.q != null) {
                ViewTreeObserver viewTreeObserver = this.b.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this.q);
                }
                this.q = null;
            }
            this.b.invalidate();
        } catch (Throwable th) {
        }
        mp mpVar = this.j;
        if (mpVar != null) {
            this.j = null;
            this.k = null;
            ViewParent parent = mpVar.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(mpVar);
            }
        }
        if (z) {
            Iterator it = this.c.values().iterator();
            while (it.hasNext()) {
                ((hp) it.next()).d.a();
            }
        }
        this.c.clear();
    }

    public final Object a() {
        return Proxy.newProxyInstance(CommentSelectionHooks.e.getClassLoader(), new Class[]{CommentSelectionHooks.e}, new InvocationHandler() {
            @Override
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                try {
                    return lp.this.a(obj, method, objArr);
                } catch (ReflectiveOperationException sneaky) {
                    throw SneakyThrow.sneakyThrow(sneaky);
                }
            }
        });
    }

    public final Object a(Object obj, Method method, Object[] objArr) throws ReflectiveOperationException {
        hp hpVar;
        if (method.getDeclaringClass() == Object.class) {
            String name = method.getName();
            int hashCode = name.hashCode();
            if (hashCode != -1776922004) {
                if (hashCode != -1295482945) {
                    if (hashCode == 147696667 && name.equals("hashCode")) {
                        return Integer.valueOf(System.identityHashCode(obj));
                    }
                } else if (name.equals("equals")) {
                    return Boolean.valueOf(objArr != null && objArr.length == 1 && obj == objArr[0]);
                }
            } else if (name.equals("toString")) {
                return "TTModCommentSelectionTouchListener";
            }
            return null;
        }
        if (method.getReturnType() == Boolean.TYPE && objArr != null && objArr.length == 2) {
            Object obj2 = objArr[0];
            if (obj2 instanceof RecyclerView) {
                Object obj3 = objArr[1];
                if (obj3 instanceof MotionEvent) {
                    RecyclerView recyclerView = (RecyclerView) obj2;
                    MotionEvent motionEvent = (MotionEvent) obj3;
                    if (!this.t) {
                        switch (motionEvent.getActionMasked()) {
                            case 0:
                                ViewParent parent = recyclerView.getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                                this.u = motionEvent.getX();
                                this.v = motionEvent.getY();
                                this.w = true;
                                r3 = false;
                                break;
                            case 1:
                                if (this.w && recyclerView.getScrollState() == 0) {
                                    this.w = false;
                                    if (motionEvent.getEventTime() != this.x) {
                                        View findChildViewUnder = recyclerView.findChildViewUnder(motionEvent.getX(), motionEvent.getY());
                                        RecyclerView.ViewHolder childViewHolder = findChildViewUnder != null ? recyclerView.getChildViewHolder(findChildViewUnder) : null;
                                        Comment a = fl.a(childViewHolder);
                                        if (a != null) {
                                            this.x = motionEvent.getEventTime();
                                            childViewHolder.itemView.cancelPendingInputEvents();
                                            fl.a(childViewHolder.itemView);
                                            recyclerView.performHapticFeedback(4);
                                            if (!this.t) {
                                                for (int i = 0; i < this.b.getChildCount(); i++) {
                                                    RecyclerView.ViewHolder childViewHolder2 = this.b.getChildViewHolder(this.b.getChildAt(i));
                                                    Comment a2 = fl.a(childViewHolder2);
                                                    if (a2 != null && (hpVar = (hp) this.c.get(fl.a(a2))) != null) {
                                                        int bindingAdapterPosition = childViewHolder2.getBindingAdapterPosition();
                                                        if (bindingAdapterPosition == -1 && (bindingAdapterPosition = childViewHolder2.getLayoutPosition()) == -1) {
                                                            bindingAdapterPosition = Integer.MAX_VALUE;
                                                        }
                                                        if (bindingAdapterPosition != Integer.MAX_VALUE) {
                                                            hpVar.c = bindingAdapterPosition;
                                                        }
                                                    }
                                                }
                                                hp hpVar2 = (hp) this.c.remove(fl.a(a));
                                                if (hpVar2 != null) {
                                                    hpVar2.d.a();
                                                } else {
                                                    b(childViewHolder, a);
                                                }
                                                f();
                                                e();
                                                kp kpVar = this.n;
                                                if (kpVar != null) {
                                                    kpVar.invalidateSelf();
                                                }
                                                this.b.invalidate();
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    this.w = false;
                                    r3 = false;
                                    break;
                                }
                                break;
                            case 2:
                                ViewParent parent2 = recyclerView.getParent();
                                if (parent2 != null) {
                                    parent2.requestDisallowInterceptTouchEvent(true);
                                }
                                if (this.w) {
                                    float x = motionEvent.getX() - this.u;
                                    float y = motionEvent.getY() - this.v;
                                    float f = (y * y) + (x * x);
                                    float f2 = this.h;
                                    if (f > f2 * f2) {
                                        this.w = false;
                                        break;
                                    }
                                }
                                break;
                            case 3:
                                this.w = false;
                                r3 = false;
                                break;
                        }
                        return Boolean.valueOf(r3);
                    }
                    r3 = false;
                    return Boolean.valueOf(r3);
                }
            }
        }
        return null;
    }

    public final LinearLayout a(Context context) {
        int i;
        WindowInsets rootWindowInsets;
        int max = Math.max(1, hi.a(context, 1.0f));
        int a = (int) vo.a(context, 1, 6.0f);
        int a2 = (int) vo.a(context, 1, 8.0f);
        int a3 = (int) vo.a(context, 1, 10.0f);
        int a4 = (int) vo.a(context, 1, 12.0f);
        int a5 = (int) vo.a(context, 1, 44.0f);
        int a6 = (int) vo.a(context, 1, 68.0f);
        ViewGroup viewGroup = this.i;
        if (viewGroup == null || (rootWindowInsets = viewGroup.getRootWindowInsets()) == null) {
            i = 0;
        } else if (Build.VERSION.SDK_INT >= 30) {
            i = rootWindowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom;
        } else {
            i = rootWindowInsets.getSystemWindowInsetBottom();
        }
        Typeface a7 = ep.a(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(this.g);
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        linearLayout.setElevation((int) TypedValue.applyDimension(1, 8.0f, context.getResources().getDisplayMetrics()));
        View view = new View(context);
        view.setBackgroundColor(this.e ? 536870911 : -986896);
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, max));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(a4, a2, a4, i + a2);
        TextView textView = new TextView(context);
        textView.setText(k7.a("comment_select_cancel", "Отмена"));
        textView.setTextSize(2, 16.0f);
        textView.setTypeface(a7);
        textView.setIncludeFontPadding(false);
        textView.setTextColor(this.e ? -1 : -16777216);
        textView.setGravity(17);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setPadding(a3, 0, a3, 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.e ? -13882324 : -657931);
        float f = a6;
        gradientDrawable.setCornerRadius(f);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1);
        gradientDrawable2.setCornerRadius(f);
        textView.setBackground(new RippleDrawable(ColorStateList.valueOf(this.e ? 587202559 : 402653184), gradientDrawable, gradientDrawable2));
        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                lp.this.a(view2);
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, a5, 1.0f);
        layoutParams.setMarginEnd(a);
        linearLayout2.addView(textView, layoutParams);
        TextView textView2 = new TextView(context);
        this.l = textView2;
        textView2.setText(k7.a("comment_select_save", "Сохранить"));
        this.l.setTextSize(2, 16.0f);
        this.l.setTypeface(a7);
        this.l.setIncludeFontPadding(false);
        this.l.setTextColor(-1);
        this.l.setGravity(17);
        this.l.setSingleLine(true);
        this.l.setEllipsize(truncateAt);
        this.l.setPadding(a3, 0, a3, 0);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(this.d);
        gradientDrawable3.setCornerRadius(f);
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setColor(-1);
        gradientDrawable4.setCornerRadius(f);
        this.l.setBackground(new RippleDrawable(ColorStateList.valueOf(872415231), gradientDrawable3, gradientDrawable4));
        this.l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                try {
                    lp.this.b(view2);
                } catch (ReflectiveOperationException sneaky) {
                    throw SneakyThrow.sneakyThrow(sneaky);
                }
            }
        });
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, a5, 1.0f);
        layoutParams2.setMarginStart(a);
        linearLayout2.addView(this.l, layoutParams2);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
        linearLayout.setAlpha(0.0f);
        linearLayout.setTranslationY((int) vo.a(context, 1, 48.0f));
        linearLayout.animate().alpha(1.0f).translationY(0.0f).setDuration(180L).setInterpolator(new DecelerateInterpolator()).start();
        return linearLayout;
    }

    public final  void a(View view) {
        a(true);
    }
}
