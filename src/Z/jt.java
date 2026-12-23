package Z;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.SeekBar;
import com.windukk.mod.Main;
import ni.shikatu.kotlin.jvm.internal.Intrinsics;

public abstract class jt {
    public static void a(String str) {
        final kt ktVar = kt.l;
        if (ktVar == null || Intrinsics.areEqual(ktVar.b, str)) {
            return;
        }
        ktVar.post(new Runnable() {
            @Override
            public final void run() {
                jt.a(kt.this);
            }
        });
    }

    public static void b(String str) {
        Window window;
        kt ktVar = kt.l;
        if (ktVar != null) {
            ktVar.a();
        }
        Activity activity = (Activity) f3.f.get();
        View decorView = (activity == null || (window = activity.getWindow()) == null) ? null : window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null && viewGroup.isShown() && viewGroup.getWidth() >= Main.dp(80.0f)) {
            final kt ktVar2 = new kt(viewGroup, str, a(viewGroup, false));
            kt.l = ktVar2;
            viewGroup.getOverlay().add(ktVar2);
            if (ktVar2.c != null) {
                viewGroup.getViewTreeObserver().addOnPreDrawListener(ktVar2);
            }
            ktVar2.setAlpha(0.0f);
            ktVar2.animate().alpha(1.0f).setDuration(120L).start();
            ktVar2.postDelayed(new Runnable() {
                @Override
                public final void run() {
                    jt.b(kt.this);
                }
            }, 1600L);
        }
    }

    public static final void c(kt ktVar) {
        kt ktVar2 = kt.l;
        ktVar.a();
    }

    public static final void a(kt ktVar) {
        kt ktVar2 = kt.l;
        ktVar.a();
    }

    public static SeekBar a(View view, boolean z) {
        if (view.getVisibility() == 0 && view.getAlpha() != 0.0f) {
            if (z && (view instanceof SeekBar)) {
                Rect rect = new Rect();
                if (view.getGlobalVisibleRect(rect)) {
                    SeekBar seekBar = (SeekBar) view;
                    if (rect.height() >= seekBar.getHeight() / 2) {
                        return seekBar;
                    }
                }
            }
            if (!(view instanceof ViewGroup)) {
                return null;
            }
            boolean z2 = z || Intrinsics.areEqual(view.getClass().getName(), "X.06XM");
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                SeekBar a = a(childAt, z2);
                if (a != null) {
                    return a;
                }
            }
        }
        return null;
    }

    public static final void b(final kt ktVar) {
        if (kt.l == ktVar) {
            ktVar.animate().alpha(0.0f).setDuration(160L).withEndAction(new Runnable() {
                @Override
                public final void run() {
                    jt.c(kt.this);
                }
            }).start();
        }
    }
}
