package Z;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.windukk.mod.hooks.j;
import com.windukk.mod.hooks.k;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.BiConsumer;
import java.util.function.Predicate;

public final class m implements View.OnAttachStateChangeListener, ViewTreeObserver.OnWindowFocusChangeListener, ViewTreeObserver.OnPreDrawListener {
    public final WeakReference a;
    public boolean c;
    public final WeakReference d;
    public boolean e;
    public boolean g;
    public ValueAnimator i;
    public boolean j;
    public final WeakHashMap b = new WeakHashMap();
    public float f = 1.0f;
    public float h = 1.0f;
    public final Runnable k = new Runnable() {
        @Override
        public final void run() {
            m.this.b();
        }
    };

    public m(ViewGroup viewGroup, Activity activity) {
        this.a = new WeakReference(viewGroup);
        this.d = new WeakReference(activity);
    }

    public final  boolean a(m mVar) {
        return mVar == this;
    }

    public final  boolean b(m mVar) {
        return mVar == this;
    }

    public final void c() {
        ViewGroup viewGroup = (ViewGroup) this.a.get();
        if (viewGroup == null || this.g) {
            return;
        }
        this.g = true;
        viewGroup.getViewTreeObserver().addOnPreDrawListener(this);
    }

    @Override
    public final boolean onPreDraw() {
        ViewGroup viewGroup = (ViewGroup) this.a.get();
        if (viewGroup == null) {
            return true;
        }
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        this.g = false;
        boolean z = this.c;
        a(false, true);
        if (this.c != z) {
            n.c();
        }
        return true;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        if (n.d()) {
            c();
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        view.removeOnAttachStateChangeListener(this);
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            if (this.g) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
            viewTreeObserver.removeOnWindowFocusChangeListener(this);
        }
        view.removeCallbacks(this.k);
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            this.i = null;
            valueAnimator.cancel();
        }
        a();
        n.b.remove(view);
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        if (z) {
            a(false, true);
        }
        n.c();
    }

    public final void a(boolean z, boolean z2) {
        ViewGroup viewGroup = (ViewGroup) this.a.get();
        if (viewGroup == null) {
            return;
        }
        boolean z3 = this.c;
        boolean z4 = n.d() && n.a((Activity) this.d.get());
        this.c = z4;
        if (!z4 && this.e) {
            viewGroup.removeCallbacks(this.k);
            this.e = false;
        }
        n.c(this);
        if (this.c && (z2 || !z3)) {
            a(viewGroup);
        }
        float max = (!this.c || this.e) ? 1.0f : (100 - Math.max(0, Math.min(100, y5.a().s))) / 100.0f;
        if (this.h != max) {
            a(max, z);
        } else if (z3 && !this.c && this.i == null) {
            a();
        }
    }

    public final  void b() {
        this.e = false;
        a(true, false);
    }

    public final void a(ViewGroup viewGroup) {
        n.d.values().removeIf(new Predicate() {
            @Override
            public final boolean test(Object obj) {
                return m.this.b((m) obj);
            }
        });
        final HashSet hashSet = new HashSet();
        n.a(viewGroup, this, hashSet, false);
        this.b.entrySet().removeIf(new Predicate() {
            @Override
            public final boolean test(Object obj) {
                return m.a(hashSet, (Map.Entry) obj);
            }
        });
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            j jVar = (j) this.b.get(view);
            if (jVar == null) {
                jVar = new j(this, view);
                this.b.put(view, jVar);
            }
            jVar.a(view, this.f);
        }
    }

    public static  boolean a(Set set, Map.Entry entry) {
        if (set.contains(entry.getKey())) {
            return false;
        }
        ((j) entry.getValue()).a((View) entry.getKey());
        return true;
    }

    public final void a(float f, boolean z) {
        this.h = f;
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            this.i = null;
            valueAnimator.cancel();
        }
        if (z) {
            float f2 = this.f;
            if (f2 != f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.i = ofFloat;
                ofFloat.setDuration(f > this.f ? 120L : 220L);
                this.i.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        m.this.a(valueAnimator2);
                    }
                });
                this.i.addListener(new k(this));
                this.i.start();
                return;
            }
        }
        a(f);
        if (this.c) {
            return;
        }
        a();
    }

    public final  void a(ValueAnimator valueAnimator) {
        a(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void a(final float f) {
        this.f = f;
        this.b.forEach(new BiConsumer() {
            @Override
            public final void accept(Object obj, Object obj2) {
                j jVar = (j) obj2;
                jVar.a((View) obj, f);
            }
        });
    }

    public final void a() {
        n.d.values().removeIf(new Predicate() {
            @Override
            public final boolean test(Object obj) {
                return m.this.a((m) obj);
            }
        });
        this.b.forEach(new BiConsumer() {
            @Override
            public final void accept(Object obj, Object obj2) {
                ((j) obj2).a((View) obj);
            }
        });
        this.b.clear();
    }
}
